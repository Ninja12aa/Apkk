package io.flutter.plugins.googlemaps;

import java.util.List;

/* loaded from: classes.dex */
public final class PlatformBitmapPinConfig {
    public static final Companion Companion = new Companion(null);
    private final PlatformColor backgroundColor;
    private final PlatformColor borderColor;
    private final PlatformBitmap glyphBitmap;
    private final PlatformColor glyphColor;
    private final String glyphText;
    private final PlatformColor glyphTextColor;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformBitmapPinConfig fromList(List<? extends Object> pigeonVar_list) {
            kotlin.jvm.internal.l.f(pigeonVar_list, "pigeonVar_list");
            return new PlatformBitmapPinConfig((PlatformColor) pigeonVar_list.get(0), (PlatformColor) pigeonVar_list.get(1), (PlatformColor) pigeonVar_list.get(2), (PlatformBitmap) pigeonVar_list.get(3), (String) pigeonVar_list.get(4), (PlatformColor) pigeonVar_list.get(5));
        }

        private Companion() {
        }
    }

    public PlatformBitmapPinConfig() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ PlatformBitmapPinConfig copy$default(PlatformBitmapPinConfig platformBitmapPinConfig, PlatformColor platformColor, PlatformColor platformColor2, PlatformColor platformColor3, PlatformBitmap platformBitmap, String str, PlatformColor platformColor4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            platformColor = platformBitmapPinConfig.backgroundColor;
        }
        if ((i5 & 2) != 0) {
            platformColor2 = platformBitmapPinConfig.borderColor;
        }
        if ((i5 & 4) != 0) {
            platformColor3 = platformBitmapPinConfig.glyphColor;
        }
        if ((i5 & 8) != 0) {
            platformBitmap = platformBitmapPinConfig.glyphBitmap;
        }
        if ((i5 & 16) != 0) {
            str = platformBitmapPinConfig.glyphText;
        }
        if ((i5 & 32) != 0) {
            platformColor4 = platformBitmapPinConfig.glyphTextColor;
        }
        String str2 = str;
        PlatformColor platformColor5 = platformColor4;
        return platformBitmapPinConfig.copy(platformColor, platformColor2, platformColor3, platformBitmap, str2, platformColor5);
    }

    public final PlatformColor component1() {
        return this.backgroundColor;
    }

    public final PlatformColor component2() {
        return this.borderColor;
    }

    public final PlatformColor component3() {
        return this.glyphColor;
    }

    public final PlatformBitmap component4() {
        return this.glyphBitmap;
    }

    public final String component5() {
        return this.glyphText;
    }

    public final PlatformColor component6() {
        return this.glyphTextColor;
    }

    public final PlatformBitmapPinConfig copy(PlatformColor platformColor, PlatformColor platformColor2, PlatformColor platformColor3, PlatformBitmap platformBitmap, String str, PlatformColor platformColor4) {
        return new PlatformBitmapPinConfig(platformColor, platformColor2, platformColor3, platformBitmap, str, platformColor4);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(PlatformBitmapPinConfig.class)) {
            if (this == obj) {
                return true;
            }
            PlatformBitmapPinConfig platformBitmapPinConfig = (PlatformBitmapPinConfig) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(this.backgroundColor, platformBitmapPinConfig.backgroundColor) && messagesPigeonUtils.deepEquals(this.borderColor, platformBitmapPinConfig.borderColor) && messagesPigeonUtils.deepEquals(this.glyphColor, platformBitmapPinConfig.glyphColor) && messagesPigeonUtils.deepEquals(this.glyphBitmap, platformBitmapPinConfig.glyphBitmap) && messagesPigeonUtils.deepEquals(this.glyphText, platformBitmapPinConfig.glyphText) && messagesPigeonUtils.deepEquals(this.glyphTextColor, platformBitmapPinConfig.glyphTextColor)) {
                return true;
            }
        }
        return false;
    }

    public final PlatformColor getBackgroundColor() {
        return this.backgroundColor;
    }

    public final PlatformColor getBorderColor() {
        return this.borderColor;
    }

    public final PlatformBitmap getGlyphBitmap() {
        return this.glyphBitmap;
    }

    public final PlatformColor getGlyphColor() {
        return this.glyphColor;
    }

    public final String getGlyphText() {
        return this.glyphText;
    }

    public final PlatformColor getGlyphTextColor() {
        return this.glyphTextColor;
    }

    public int hashCode() {
        int hashCode = PlatformBitmapPinConfig.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((((((((hashCode + messagesPigeonUtils.deepHash(this.backgroundColor)) * 31) + messagesPigeonUtils.deepHash(this.borderColor)) * 31) + messagesPigeonUtils.deepHash(this.glyphColor)) * 31) + messagesPigeonUtils.deepHash(this.glyphBitmap)) * 31) + messagesPigeonUtils.deepHash(this.glyphText)) * 31) + messagesPigeonUtils.deepHash(this.glyphTextColor);
    }

    public final List<Object> toList() {
        return G4.l.f(this.backgroundColor, this.borderColor, this.glyphColor, this.glyphBitmap, this.glyphText, this.glyphTextColor);
    }

    public String toString() {
        return "PlatformBitmapPinConfig(backgroundColor=" + this.backgroundColor + ", borderColor=" + this.borderColor + ", glyphColor=" + this.glyphColor + ", glyphBitmap=" + this.glyphBitmap + ", glyphText=" + this.glyphText + ", glyphTextColor=" + this.glyphTextColor + ")";
    }

    public PlatformBitmapPinConfig(PlatformColor platformColor, PlatformColor platformColor2, PlatformColor platformColor3, PlatformBitmap platformBitmap, String str, PlatformColor platformColor4) {
        this.backgroundColor = platformColor;
        this.borderColor = platformColor2;
        this.glyphColor = platformColor3;
        this.glyphBitmap = platformBitmap;
        this.glyphText = str;
        this.glyphTextColor = platformColor4;
    }

    public /* synthetic */ PlatformBitmapPinConfig(PlatformColor platformColor, PlatformColor platformColor2, PlatformColor platformColor3, PlatformBitmap platformBitmap, String str, PlatformColor platformColor4, int i5, kotlin.jvm.internal.f fVar) {
        this((i5 & 1) != 0 ? null : platformColor, (i5 & 2) != 0 ? null : platformColor2, (i5 & 4) != 0 ? null : platformColor3, (i5 & 8) != 0 ? null : platformBitmap, (i5 & 16) != 0 ? null : str, (i5 & 32) != 0 ? null : platformColor4);
    }
}
