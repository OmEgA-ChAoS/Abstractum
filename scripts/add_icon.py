#!/usr/bin/env python3
"""Maintainable icon addition & validation helper for Abstractum.

Usage:
  python3 scripts/add_icon.py path/to/icon.svg [--dark path/to/icon_dark.svg] [--size 162]
  python3 scripts/add_icon.py --validate
"""
import argparse
import os
import re
import shutil
import subprocess
import sys
import xml.etree.ElementTree as ET
from PIL import Image

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
SVG_DIR = os.path.join(ROOT, "icons", "svgs")
LIGHT_DIR = os.path.join(ROOT, "icons", "light")
DARK_DIR = os.path.join(ROOT, "icons", "dark")
APPFILTER = os.path.join(ROOT, "app", "src", "main", "res", "xml", "appfilter.xml")
DRAWABLE = os.path.join(ROOT, "app", "src", "main", "res", "xml", "drawable.xml")
NAME_RE = re.compile(r"^[a-z0-9_]+$")


def render_and_check(svg_path, png_path):
    subprocess.run(["rsvg-convert", "-w", "192", "-h", "192", "-o", png_path, svg_path], check=True)
    im = Image.open(png_path).convert("RGBA")
    assert im.size == (192, 192), f"Expected 192x192, got {im.size}"
    bb = im.split()[3].point(lambda p: 255 if p > 20 else 0).getbbox()
    if bb:
        print(f"  Rendered {os.path.basename(png_path)}: optical bbox {bb[2]-bb[0]}x{bb[3]-bb[1]}px")


def add_icon(light_svg, dark_svg=None):
    name = os.path.splitext(os.path.basename(light_svg))[0].lower()
    if not NAME_RE.match(name):
        raise ValueError(f"Icon name '{name}' must match [a-z0-9_]+")
    dst_svg = os.path.join(SVG_DIR, f"{name}.svg")
    if os.path.abspath(light_svg) != os.path.abspath(dst_svg):
        shutil.copyfile(light_svg, dst_svg)
    render_and_check(dst_svg, os.path.join(LIGHT_DIR, f"{name}.png"))
    render_and_check(dark_svg or dst_svg, os.path.join(DARK_DIR, f"{name}.png"))
    print(f"Next steps: map '{name}' in appfilter.xml and add it to a category in drawable.xml.")


def validate():
    ok = True
    dark = {os.path.splitext(f)[0] for f in os.listdir(DARK_DIR) if f.endswith(".png")}
    bad_size = []
    for f in sorted(os.listdir(DARK_DIR)):
        if not f.endswith(".png"):
            continue
        im = Image.open(os.path.join(DARK_DIR, f))
        if im.size != (192, 192) or im.mode != "RGBA":
            bad_size.append((f, im.size, im.mode))
    if bad_size:
        ok = False
        print(f"ERROR: {len(bad_size)} dark PNGs are not 192x192 RGBA: {bad_size[:10]}")
    else:
        print(f"OK: All {len(dark)} icons/dark PNGs are 192x192 RGBA.")

    # appfilter.xml checks
    af = ET.parse(APPFILTER).getroot()
    comps = set()
    dups = 0
    missing = set()
    items = 0
    for el in af:
        if el.tag != "item":
            continue
        items += 1
        c = el.attrib.get("component")
        d = el.attrib.get("drawable")
        if c in comps:
            dups += 1
        comps.add(c)
        if d and d not in dark:
            missing.add(d)
    print(f"appfilter.xml: {items} items, {len(comps)} unique components, {dups} duplicates, {len(missing)} missing drawables")
    if dups or missing:
        ok = False
        if missing:
            print("  Missing drawables:", sorted(missing))

    # drawable.xml checks
    dr = ET.parse(DRAWABLE).getroot()
    d_items = [el.attrib["drawable"] for el in dr if el.tag == "item"]
    d_uniq = set(d_items)
    excl = dark - {"ic_splash_screen"}
    d_miss = excl - d_uniq
    d_extra = d_uniq - excl
    print(f"drawable.xml: {len(d_items)} items, {len(d_uniq)} unique, {len(d_miss)} uncovered, {len(d_extra)} missing PNG")
    if len(d_items) != len(d_uniq) or d_miss or d_extra:
        ok = False
    sys.exit(0 if ok else 1)


if __name__ == "__main__":
    p = argparse.ArgumentParser()
    p.add_argument("light_svg", nargs="?")
    p.add_argument("--dark", help="Optional dark-mode SVG source")
    p.add_argument("--validate", action="store_true", help="Validate icons, appfilter.xml, and drawable.xml")
    args = p.parse_args()
    if args.validate or not args.light_svg:
        validate()
    else:
        add_icon(args.light_svg, args.dark)
