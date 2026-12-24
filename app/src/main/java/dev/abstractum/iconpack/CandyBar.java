package dev.abstractum.iconpack;

import androidx.annotation.NonNull;

import candybar.lib.applications.CandyBarApplication;

public class CandyBar extends CandyBarApplication {

    @NonNull
    @Override
    public Class<?> getDrawableClass() {
        return R.drawable.class;
    }

    @NonNull
    @Override
    public Configuration onInit() {
        Configuration configuration = new Configuration();
        configuration.setGenerateAppFilter(true);
        configuration.setGenerateAppMap(true);
        configuration.setGenerateThemeResources(true);
        configuration.setShowTabAllIcons(true);
        configuration.setShowTabIconsCount(true);
        configuration.setHighQualityPreviewEnabled(true);
        configuration.setDashboardThemingEnabled(true);
        return configuration;
    }
}
