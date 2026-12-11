package io.flutter.plugins.googlemaps;

import java.util.List;

/* loaded from: classes.dex */
public final class PlatformBitmapAssetMap {
    public static final Companion Companion = new Companion(null);
    private final String assetName;
    private final PlatformMapBitmapScaling bitmapScaling;
    private final Double height;
    private final double imagePixelRatio;
    private final Double width;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformBitmapAssetMap fromList(List<? extends Object> list) {
            String str = (String) android.support.v4.media.session.a.j(list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.String");
            Object obj = list.get(1);
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformMapBitmapScaling");
            PlatformMapBitmapScaling platformMapBitmapScaling = (PlatformMapBitmapScaling) obj;
            Object obj2 = list.get(2);
            kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.Double");
            return new PlatformBitmapAssetMap(str, platformMapBitmapScaling, ((Double) obj2).doubleValue(), (Double) list.get(3), (Double) list.get(4));
        }

        private Companion() {
        }
    }

    public PlatformBitmapAssetMap(String assetName, PlatformMapBitmapScaling bitmapScaling, double d4, Double d6, Double d7) {
        kotlin.jvm.internal.l.f(assetName, "assetName");
        kotlin.jvm.internal.l.f(bitmapScaling, "bitmapScaling");
        this.assetName = assetName;
        this.bitmapScaling = bitmapScaling;
        this.imagePixelRatio = d4;
        this.width = d6;
        this.height = d7;
    }

    public static /* synthetic */ PlatformBitmapAssetMap copy$default(PlatformBitmapAssetMap platformBitmapAssetMap, String str, PlatformMapBitmapScaling platformMapBitmapScaling, double d4, Double d6, Double d7, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = platformBitmapAssetMap.assetName;
        }
        if ((i5 & 2) != 0) {
            platformMapBitmapScaling = platformBitmapAssetMap.bitmapScaling;
        }
        if ((i5 & 4) != 0) {
            d4 = platformBitmapAssetMap.imagePixelRatio;
        }
        if ((i5 & 8) != 0) {
            d6 = platformBitmapAssetMap.width;
        }
        if ((i5 & 16) != 0) {
            d7 = platformBitmapAssetMap.height;
        }
        double d8 = d4;
        return platformBitmapAssetMap.copy(str, platformMapBitmapScaling, d8, d6, d7);
    }

    public final String component1() {
        return this.assetName;
    }

    public final PlatformMapBitmapScaling component2() {
        return this.bitmapScaling;
    }

    public final double component3() {
        return this.imagePixelRatio;
    }

    public final Double component4() {
        return this.width;
    }

    public final Double component5() {
        return this.height;
    }

    public final PlatformBitmapAssetMap copy(String assetName, PlatformMapBitmapScaling bitmapScaling, double d4, Double d6, Double d7) {
        kotlin.jvm.internal.l.f(assetName, "assetName");
        kotlin.jvm.internal.l.f(bitmapScaling, "bitmapScaling");
        return new PlatformBitmapAssetMap(assetName, bitmapScaling, d4, d6, d7);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(PlatformBitmapAssetMap.class)) {
            if (this == obj) {
                return true;
            }
            PlatformBitmapAssetMap platformBitmapAssetMap = (PlatformBitmapAssetMap) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(this.assetName, platformBitmapAssetMap.assetName) && messagesPigeonUtils.deepEquals(this.bitmapScaling, platformBitmapAssetMap.bitmapScaling) && messagesPigeonUtils.deepEquals(Double.valueOf(this.imagePixelRatio), Double.valueOf(platformBitmapAssetMap.imagePixelRatio)) && messagesPigeonUtils.deepEquals(this.width, platformBitmapAssetMap.width) && messagesPigeonUtils.deepEquals(this.height, platformBitmapAssetMap.height)) {
                return true;
            }
        }
        return false;
    }

    public final String getAssetName() {
        return this.assetName;
    }

    public final PlatformMapBitmapScaling getBitmapScaling() {
        return this.bitmapScaling;
    }

    public final Double getHeight() {
        return this.height;
    }

    public final double getImagePixelRatio() {
        return this.imagePixelRatio;
    }

    public final Double getWidth() {
        return this.width;
    }

    public int hashCode() {
        int hashCode = PlatformBitmapAssetMap.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((((((hashCode + messagesPigeonUtils.deepHash(this.assetName)) * 31) + messagesPigeonUtils.deepHash(this.bitmapScaling)) * 31) + messagesPigeonUtils.deepHash(Double.valueOf(this.imagePixelRatio))) * 31) + messagesPigeonUtils.deepHash(this.width)) * 31) + messagesPigeonUtils.deepHash(this.height);
    }

    public final List<Object> toList() {
        return G4.l.f(this.assetName, this.bitmapScaling, Double.valueOf(this.imagePixelRatio), this.width, this.height);
    }

    public String toString() {
        return "PlatformBitmapAssetMap(assetName=" + this.assetName + ", bitmapScaling=" + this.bitmapScaling + ", imagePixelRatio=" + this.imagePixelRatio + ", width=" + this.width + ", height=" + this.height + ")";
    }

    public /* synthetic */ PlatformBitmapAssetMap(String str, PlatformMapBitmapScaling platformMapBitmapScaling, double d4, Double d6, Double d7, int i5, kotlin.jvm.internal.f fVar) {
        this(str, platformMapBitmapScaling, d4, (i5 & 8) != 0 ? null : d6, (i5 & 16) != 0 ? null : d7);
    }
}
