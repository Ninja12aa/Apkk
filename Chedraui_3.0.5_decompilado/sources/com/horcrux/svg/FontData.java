package com.horcrux.svg;

import com.drew.metadata.exif.makernotes.LeicaMakernoteDirectory;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.ViewProps;
import com.horcrux.svg.TextProperties;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class FontData {
    static final double DEFAULT_FONT_SIZE = 12.0d;
    private static final double DEFAULT_KERNING = 0.0d;
    private static final double DEFAULT_LETTER_SPACING = 0.0d;
    private static final double DEFAULT_WORD_SPACING = 0.0d;
    static final FontData Defaults = new FontData();
    private static final String FONT_DATA = "fontData";
    private static final String FONT_FEATURE_SETTINGS = "fontFeatureSettings";
    private static final String FONT_VARIANT_LIGATURES = "fontVariantLigatures";
    private static final String FONT_VARIATION_SETTINGS = "fontVariationSettings";
    private static final String KERNING = "kerning";
    private static final String LETTER_SPACING = "letterSpacing";
    private static final String TEXT_ANCHOR = "textAnchor";
    private static final String TEXT_DECORATION = "textDecoration";
    private static final String WORD_SPACING = "wordSpacing";
    int absoluteFontWeight;
    final ReadableMap fontData;
    final String fontFamily;
    final String fontFeatureSettings;
    final double fontSize;
    final TextProperties.FontStyle fontStyle;
    final TextProperties.FontVariantLigatures fontVariantLigatures;
    final String fontVariationSettings;
    TextProperties.FontWeight fontWeight;
    final double kerning;
    final double letterSpacing;
    final boolean manualKerning;
    final TextProperties.TextAnchor textAnchor;
    private final TextProperties.TextDecoration textDecoration;
    final double wordSpacing;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static class AbsoluteFontWeight {
        private static final TextProperties.FontWeight[] WEIGHTS = {TextProperties.FontWeight.w100, TextProperties.FontWeight.w100, TextProperties.FontWeight.w200, TextProperties.FontWeight.w300, TextProperties.FontWeight.Normal, TextProperties.FontWeight.w500, TextProperties.FontWeight.w600, TextProperties.FontWeight.Bold, TextProperties.FontWeight.w800, TextProperties.FontWeight.w900, TextProperties.FontWeight.w900};
        private static final int[] absoluteFontWeights = {400, 700, 100, 200, 300, 400, 500, 600, 700, LeicaMakernoteDirectory.TAG_CAMERA_TEMPERATURE, 900};
        static final int normal = 400;

        private static int bolder(int inherited) {
            if (inherited < 350) {
                return 400;
            }
            if (inherited < 550) {
                return 700;
            }
            if (inherited < 900) {
                return 900;
            }
            return inherited;
        }

        private static int lighter(int inherited) {
            if (inherited < 100) {
                return inherited;
            }
            if (inherited < 550) {
                return 100;
            }
            return inherited < 750 ? 400 : 700;
        }

        AbsoluteFontWeight() {
        }

        static TextProperties.FontWeight nearestFontWeight(int absoluteFontWeight) {
            return WEIGHTS[Math.round(absoluteFontWeight / 100.0f)];
        }

        static int from(TextProperties.FontWeight fontWeight, FontData parent) {
            if (fontWeight == TextProperties.FontWeight.Bolder) {
                return bolder(parent.absoluteFontWeight);
            }
            if (fontWeight == TextProperties.FontWeight.Lighter) {
                return lighter(parent.absoluteFontWeight);
            }
            return absoluteFontWeights[fontWeight.ordinal()];
        }
    }

    private FontData() {
        this.fontData = null;
        this.fontFamily = "";
        this.fontStyle = TextProperties.FontStyle.normal;
        this.fontWeight = TextProperties.FontWeight.Normal;
        this.absoluteFontWeight = 400;
        this.fontFeatureSettings = "";
        this.fontVariationSettings = "";
        this.fontVariantLigatures = TextProperties.FontVariantLigatures.normal;
        this.textAnchor = TextProperties.TextAnchor.start;
        this.textDecoration = TextProperties.TextDecoration.None;
        this.manualKerning = false;
        this.kerning = 0.0d;
        this.fontSize = DEFAULT_FONT_SIZE;
        this.wordSpacing = 0.0d;
        this.letterSpacing = 0.0d;
    }

    private double toAbsolute(ReadableMap font, String prop, double scale, double fontSize, double relative) {
        if (font.getType(prop) == ReadableType.Number) {
            return font.getDouble(prop);
        }
        return PropHelper.fromRelative(font.getString(prop), relative, scale, fontSize);
    }

    private void setInheritedWeight(FontData parent) {
        this.absoluteFontWeight = parent.absoluteFontWeight;
        this.fontWeight = parent.fontWeight;
    }

    private void handleNumericWeight(FontData parent, double number) {
        long round = Math.round(number);
        if (round >= 1 && round <= 1000) {
            int i = (int) round;
            this.absoluteFontWeight = i;
            this.fontWeight = AbsoluteFontWeight.nearestFontWeight(i);
            return;
        }
        setInheritedWeight(parent);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public FontData(ReadableMap font, FontData parent, double scale) {
        double d = parent.fontSize;
        if (font.hasKey(ViewProps.FONT_SIZE)) {
            this.fontSize = toAbsolute(font, ViewProps.FONT_SIZE, 1.0d, d, d);
        } else {
            this.fontSize = d;
        }
        if (font.hasKey(ViewProps.FONT_WEIGHT)) {
            if (font.getType(ViewProps.FONT_WEIGHT) == ReadableType.Number) {
                handleNumericWeight(parent, font.getDouble(ViewProps.FONT_WEIGHT));
            } else {
                String string = font.getString(ViewProps.FONT_WEIGHT);
                if (TextProperties.FontWeight.hasEnum(string)) {
                    int from = AbsoluteFontWeight.from(TextProperties.FontWeight.get(string), parent);
                    this.absoluteFontWeight = from;
                    this.fontWeight = AbsoluteFontWeight.nearestFontWeight(from);
                } else if (string != null) {
                    handleNumericWeight(parent, Double.parseDouble(string));
                } else {
                    setInheritedWeight(parent);
                }
            }
        } else {
            setInheritedWeight(parent);
        }
        this.fontData = font.hasKey(FONT_DATA) ? font.getMap(FONT_DATA) : parent.fontData;
        this.fontFamily = font.hasKey(ViewProps.FONT_FAMILY) ? font.getString(ViewProps.FONT_FAMILY) : parent.fontFamily;
        this.fontStyle = font.hasKey(ViewProps.FONT_STYLE) ? TextProperties.FontStyle.valueOf(font.getString(ViewProps.FONT_STYLE)) : parent.fontStyle;
        this.fontFeatureSettings = font.hasKey(FONT_FEATURE_SETTINGS) ? font.getString(FONT_FEATURE_SETTINGS) : parent.fontFeatureSettings;
        this.fontVariationSettings = font.hasKey(FONT_VARIATION_SETTINGS) ? font.getString(FONT_VARIATION_SETTINGS) : parent.fontVariationSettings;
        this.fontVariantLigatures = font.hasKey(FONT_VARIANT_LIGATURES) ? TextProperties.FontVariantLigatures.valueOf(font.getString(FONT_VARIANT_LIGATURES)) : parent.fontVariantLigatures;
        this.textAnchor = font.hasKey(TEXT_ANCHOR) ? TextProperties.TextAnchor.valueOf(font.getString(TEXT_ANCHOR)) : parent.textAnchor;
        this.textDecoration = font.hasKey(TEXT_DECORATION) ? TextProperties.TextDecoration.getEnum(font.getString(TEXT_DECORATION)) : parent.textDecoration;
        boolean hasKey = font.hasKey(KERNING);
        this.manualKerning = hasKey || parent.manualKerning;
        this.kerning = hasKey ? toAbsolute(font, KERNING, scale, this.fontSize, 0.0d) : parent.kerning;
        this.wordSpacing = font.hasKey(WORD_SPACING) ? toAbsolute(font, WORD_SPACING, scale, this.fontSize, 0.0d) : parent.wordSpacing;
        this.letterSpacing = font.hasKey("letterSpacing") ? toAbsolute(font, "letterSpacing", scale, this.fontSize, 0.0d) : parent.letterSpacing;
    }
}
