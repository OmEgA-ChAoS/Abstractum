package dev.abstractum.iconpack;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import android.content.res.XmlResourceParser;
import org.xmlpull.v1.XmlPullParser;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Lightweight Original-vs-Themed icon comparison screen.
 *
 * Retrieves original application icons dynamically from Android PackageManager
 * (never bundles third-party copyrighted icons) and displays them side-by-side
 * with the mapped Abstractum themed icon or generic fallback status.
 */
public class CompareIconsActivity extends AppCompatActivity {

    private static final int FILTER_ALL = 0;
    private static final int FILTER_THEMED = 1;
    private static final int FILTER_GENERIC = 2;
    private static final int FILTER_MISSING = 3;

    private static final class Entry {
        final String label;
        final String component;
        final String pkg;
        @Nullable final String drawableName;
        final int drawableRes;
        final int status; // FILTER_THEMED, FILTER_GENERIC, or FILTER_MISSING
        Drawable originalIcon;

        Entry(String label, String component, String pkg, @Nullable String drawableName, int drawableRes, int status) {
            this.label = label;
            this.component = component;
            this.pkg = pkg;
            this.drawableName = drawableName;
            this.drawableRes = drawableRes;
            this.status = status;
        }
    }

    private final List<Entry> allEntries = new ArrayList<>();
    private final List<Entry> filteredEntries = new ArrayList<>();
    private int activeFilter = FILTER_ALL;
    private String query = "";
    private CompareAdapter adapter;
    private TextView summaryView;
    private final Button[] filterButtons = new Button[4];

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.parseColor("#0E1015"));
        root.setFitsSystemWindows(true);

        // Header
        LinearLayout header = new LinearLayout(this);
        header.setOrientation(LinearLayout.HORIZONTAL);
        header.setGravity(Gravity.CENTER_VERTICAL);
        header.setPadding(dp(16), dp(14), dp(16), dp(8));
        header.setBackgroundColor(Color.parseColor("#171923"));

        TextView title = new TextView(this);
        title.setText("Abstractum \u2022 Original vs. Themed");
        title.setTextColor(Color.parseColor("#F4F5FB"));
        title.setTextSize(TypedValue.COMPLEX_UNIT_SP, 18);
        title.setTypeface(Typeface.DEFAULT_BOLD);
        header.addView(title, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

        TextView close = new TextView(this);
        close.setText("Close");
        close.setTextColor(Color.parseColor("#9B8AFF"));
        close.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
        close.setPadding(dp(12), dp(6), dp(4), dp(6));
        close.setOnClickListener(v -> finish());
        header.addView(close);
        root.addView(header);

        summaryView = new TextView(this);
        summaryView.setText("Loading installed apps\u2026");
        summaryView.setTextColor(Color.parseColor("#9AA1BC"));
        summaryView.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);
        summaryView.setPadding(dp(16), dp(8), dp(16), dp(8));
        root.addView(summaryView);

        // Search box
        EditText search = new EditText(this);
        search.setHint("Search installed apps or icon names\u2026");
        search.setHintTextColor(Color.parseColor("#6D7490"));
        search.setTextColor(Color.parseColor("#F4F5FB"));
        search.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
        search.setSingleLine(true);
        search.setPadding(dp(14), dp(10), dp(14), dp(10));
        GradientDrawable searchBg = new GradientDrawable();
        searchBg.setColor(Color.parseColor("#171923"));
        searchBg.setCornerRadius(dp(12));
        searchBg.setStroke(dp(1), Color.parseColor("#262938"));
        search.setBackground(searchBg);
        LinearLayout.LayoutParams sp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        sp.setMargins(dp(16), dp(2), dp(16), dp(8));
        root.addView(search, sp);

        // Filter bar
        LinearLayout filterRow = new LinearLayout(this);
        filterRow.setOrientation(LinearLayout.HORIZONTAL);
        filterRow.setPadding(dp(16), 0, dp(16), dp(8));
        String[] labels = {"All", "Themed", "Generic", "Unthemed"};
        for (int i = 0; i < 4; i++) {
            final int f = i;
            Button btn = new Button(this);
            btn.setText(labels[i]);
            btn.setAllCaps(false);
            btn.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);
            btn.setPadding(dp(8), dp(4), dp(8), dp(4));
            btn.setMinimumHeight(dp(34));
            btn.setMinHeight(dp(34));
            btn.setOnClickListener(v -> {
                activeFilter = f;
                updateFilterStyles();
                applyFilter();
            });
            filterButtons[i] = btn;
            LinearLayout.LayoutParams bp = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
            bp.setMargins(i == 0 ? 0 : dp(4), 0, i == 3 ? 0 : dp(4), 0);
            filterRow.addView(btn, bp);
        }
        root.addView(filterRow);
        updateFilterStyles();

        // Column headers
        LinearLayout cols = new LinearLayout(this);
        cols.setOrientation(LinearLayout.HORIZONTAL);
        cols.setPadding(dp(16), dp(4), dp(16), dp(6));
        TextView hApp = makeColHeader("App", Gravity.START);
        TextView hOrig = makeColHeader("Original", Gravity.CENTER);
        TextView hTheme = makeColHeader("Abstractum", Gravity.CENTER);
        cols.addView(hApp, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        cols.addView(hOrig, new LinearLayout.LayoutParams(dp(64), ViewGroup.LayoutParams.WRAP_CONTENT));
        cols.addView(hTheme, new LinearLayout.LayoutParams(dp(64), ViewGroup.LayoutParams.WRAP_CONTENT));
        root.addView(cols);

        ListView list = new ListView(this);
        list.setDividerHeight(0);
        adapter = new CompareAdapter();
        list.setAdapter(adapter);
        root.addView(list, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));

        setContentView(root);

        search.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                query = s == null ? "" : s.toString().trim().toLowerCase(Locale.ROOT);
                applyFilter();
            }
            @Override public void afterTextChanged(Editable s) {}
        });

        loadEntriesAsync();
    }

    private TextView makeColHeader(String text, int gravity) {
        TextView tv = new TextView(this);
        tv.setText(text);
        tv.setGravity(gravity);
        tv.setTextColor(Color.parseColor("#7D85A2"));
        tv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11);
        tv.setTypeface(Typeface.DEFAULT_BOLD);
        return tv;
    }

    private void updateFilterStyles() {
        for (int i = 0; i < filterButtons.length; i++) {
            boolean sel = i == activeFilter;
            GradientDrawable bg = new GradientDrawable();
            bg.setCornerRadius(dp(10));
            bg.setColor(Color.parseColor(sel ? "#5B4CE0" : "#171923"));
            bg.setStroke(dp(1), Color.parseColor(sel ? "#9B8AFF" : "#262938"));
            filterButtons[i].setBackground(bg);
            filterButtons[i].setTextColor(Color.parseColor(sel ? "#FFFFFF" : "#AEB5CC"));
        }
    }

    private void loadEntriesAsync() {
        new Thread(() -> {
            Map<String, String> appFilter = parseAppFilter();
            PackageManager pm = getPackageManager();
            Intent mainIntent = new Intent(Intent.ACTION_MAIN, null);
            mainIntent.addCategory(Intent.CATEGORY_LAUNCHER);
            List<ResolveInfo> resolved = pm.queryIntentActivities(mainIntent, 0);

            List<Entry> loaded = new ArrayList<>();
            int themedCount = 0;
            int genericCount = 0;
            int missingCount = 0;
            String pkgName = getPackageName();

            for (ResolveInfo ri : resolved) {
                String p = ri.activityInfo.packageName;
                String a = ri.activityInfo.name;
                String comp = "ComponentInfo{" + p + "/" + a + "}";
                CharSequence cs = ri.loadLabel(pm);
                String label = cs == null ? p : cs.toString();
                String drw = appFilter.get(comp);
                int res = 0;
                int status = FILTER_MISSING;
                if (drw != null) {
                    res = getResources().getIdentifier(drw, "drawable", pkgName);
                    if (res != 0) {
                        if (drw.startsWith("generic_")) {
                            status = FILTER_GENERIC;
                            genericCount++;
                        } else {
                            status = FILTER_THEMED;
                            themedCount++;
                        }
                    } else {
                        missingCount++;
                    }
                } else {
                    missingCount++;
                }
                loaded.add(new Entry(label, comp, p, drw, res, status));
            }
            Collections.sort(loaded, (x, y) -> x.label.compareToIgnoreCase(y.label));

            int fThemed = themedCount;
            int fGeneric = genericCount;
            int fMissing = missingCount;
            runOnUiThread(() -> {
                allEntries.clear();
                allEntries.addAll(loaded);
                summaryView.setText(String.format(Locale.ROOT,
                        "%d installed apps \u2022 %d themed \u2022 %d generic fallback \u2022 %d unthemed",
                        loaded.size(), fThemed, fGeneric, fMissing));
                applyFilter();
            });
        }).start();
    }

    private Map<String, String> parseAppFilter() {
        Map<String, String> map = new HashMap<>();
        try (XmlResourceParser parser = getResources().getXml(R.xml.appfilter)) {
            int event = parser.getEventType();
            while (event != XmlPullParser.END_DOCUMENT) {
                if (event == XmlPullParser.START_TAG && "item".equals(parser.getName())) {
                    String comp = parser.getAttributeValue(null, "component");
                    String drw = parser.getAttributeValue(null, "drawable");
                    if (comp != null && drw != null) {
                        map.put(comp, drw);
                    }
                }
                event = parser.next();
            }
        } catch (Exception ignored) {
            // Keep UI functional even if XML parse encounters an unexpected entry
        }
        return map;
    }

    private void applyFilter() {
        filteredEntries.clear();
        for (Entry e : allEntries) {
            if (activeFilter != FILTER_ALL && e.status != activeFilter) continue;
            if (!query.isEmpty()) {
                boolean matchLabel = e.label.toLowerCase(Locale.ROOT).contains(query);
                boolean matchPkg = e.pkg.toLowerCase(Locale.ROOT).contains(query);
                boolean matchDrw = e.drawableName != null && e.drawableName.toLowerCase(Locale.ROOT).contains(query);
                if (!matchLabel && !matchPkg && !matchDrw) continue;
            }
            filteredEntries.add(e);
        }
        adapter.notifyDataSetChanged();
    }

    private int dp(int v) {
        return Math.round(TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP, v, getResources().getDisplayMetrics()));
    }

    private final class CompareAdapter extends BaseAdapter {
        @Override public int getCount() { return filteredEntries.size(); }
        @Override public Object getItem(int position) { return filteredEntries.get(position); }
        @Override public long getItemId(int position) { return position; }

        @NonNull
        @Override
        public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
            Holder h;
            if (convertView == null) {
                LinearLayout row = new LinearLayout(CompareIconsActivity.this);
                row.setOrientation(LinearLayout.HORIZONTAL);
                row.setGravity(Gravity.CENTER_VERTICAL);
                row.setPadding(dp(16), dp(8), dp(16), dp(8));

                GradientDrawable card = new GradientDrawable();
                card.setColor(Color.parseColor("#171923"));
                card.setCornerRadius(dp(12));
                card.setStroke(dp(1), Color.parseColor("#232635"));
                row.setBackground(card);

                LinearLayout info = new LinearLayout(CompareIconsActivity.this);
                info.setOrientation(LinearLayout.VERTICAL);
                TextView name = new TextView(CompareIconsActivity.this);
                name.setTextColor(Color.parseColor("#F4F5FB"));
                name.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
                name.setTypeface(Typeface.DEFAULT_BOLD);
                name.setSingleLine(true);

                TextView sub = new TextView(CompareIconsActivity.this);
                sub.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11);
                sub.setSingleLine(true);
                info.addView(name);
                info.addView(sub);

                ImageView orig = new ImageView(CompareIconsActivity.this);
                orig.setScaleType(ImageView.ScaleType.FIT_CENTER);

                ImageView themed = new ImageView(CompareIconsActivity.this);
                themed.setScaleType(ImageView.ScaleType.FIT_CENTER);

                row.addView(info, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
                LinearLayout.LayoutParams lp1 = new LinearLayout.LayoutParams(dp(44), dp(44));
                lp1.setMargins(dp(10), 0, dp(10), 0);
                row.addView(orig, lp1);
                LinearLayout.LayoutParams lp2 = new LinearLayout.LayoutParams(dp(44), dp(44));
                lp2.setMargins(dp(10), 0, dp(2), 0);
                row.addView(themed, lp2);

                LinearLayout outer = new LinearLayout(CompareIconsActivity.this);
                outer.setPadding(dp(12), dp(3), dp(12), dp(3));
                outer.addView(row, new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

                h = new Holder(name, sub, orig, themed);
                outer.setTag(h);
                convertView = outer;
            } else {
                h = (Holder) convertView.getTag();
            }

            Entry e = filteredEntries.get(position);
            h.name.setText(e.label);
            if (e.originalIcon == null) {
                try {
                    e.originalIcon = getPackageManager().getApplicationIcon(e.pkg);
                } catch (Exception ex) {
                    e.originalIcon = getApplicationInfo().loadIcon(getPackageManager());
                }
            }
            h.orig.setImageDrawable(e.originalIcon);

            if (e.status == FILTER_THEMED) {
                h.sub.setText("Themed \u2022 " + e.drawableName);
                h.sub.setTextColor(Color.parseColor("#70DD96"));
                h.themed.setImageResource(e.drawableRes);
                h.themed.setAlpha(1.0f);
            } else if (e.status == FILTER_GENERIC) {
                h.sub.setText("Generic fallback \u2022 " + e.drawableName);
                h.sub.setTextColor(Color.parseColor("#FFE073"));
                h.themed.setImageResource(e.drawableRes);
                h.themed.setAlpha(1.0f);
            } else {
                h.sub.setText("Unthemed (shows original)");
                h.sub.setTextColor(Color.parseColor("#9AA1BC"));
                h.themed.setImageDrawable(e.originalIcon);
                h.themed.setAlpha(0.45f);
            }
            return convertView;
        }
    }

    private static final class Holder {
        final TextView name;
        final TextView sub;
        final ImageView orig;
        final ImageView themed;

        Holder(TextView name, TextView sub, ImageView orig, ImageView themed) {
            this.name = name;
            this.sub = sub;
            this.orig = orig;
            this.themed = themed;
        }
    }
}
