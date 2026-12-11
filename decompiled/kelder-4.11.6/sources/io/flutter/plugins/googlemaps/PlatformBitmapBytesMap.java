package io.flutter.plugins.googlemaps;

import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class PlatformBitmapBytesMap {
    public static final Companion Companion = new Companion(null);
    private final PlatformMapBitmapScaling bitmapScaling;
    private final byte[] byteData;
    private final Double height;
    private final double imagePixelRatio;
    private final Double width;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformBitmapBytesMap fromList(List<? extends Object> list) {
            byte[] bArr = (byte[]) android.support.v4.media.session.a.j(list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.ByteArray");
            Object obj = list.get(1);
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformMapBitmapScaling");
            PlatformMapBitmapScaling platformMapBitmapScaling = (PlatformMapBitmapScaling) obj;
            Object obj2 = list.get(2);
            kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.Double");
            return new PlatformBitmapBytesMap(bArr, platformMapBitmapScaling, ((Double) obj2).doubleValue(), (Double) list.get(3), (Double) list.get(4));
        }

        private Companion() {
        }
    }

    public PlatformBitmapBytesMap(byte[] byteData, PlatformMapBitmapScaling bitmapScaling, double d4, Double d6, Double d7) {
        kotlin.jvm.internal.l.f(byteData, "byteData");
        kotlin.jvm.internal.l.f(bitmapScaling, "bitmapScaling");
        this.byteData = byteData;
        this.bitmapScaling = bitmapScaling;
        this.imagePixelRatio = d4;
        this.width = d6;
        this.height = d7;
    }

    public static /* synthetic */ PlatformBitmapBytesMap copy$default(PlatformBitmapBytesMap platformBitmapBytesMap, byte[] bArr, PlatformMapBitmapScaling platformMapBitmapScaling, double d4, Double d6, Double d7, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            bArr = platformBitmapBytesMap.byteData;
        }
        if ((i5 & 2) != 0) {
            platformMapBitmapScaling = platformBitmapBytesMap.bitmapScaling;
        }
        if ((i5 & 4) != 0) {
            d4 = platformBitmapBytesMap.imagePixelRatio;
        }
        if ((i5 & 8) != 0) {
            d6 = platformBitmapBytesMap.width;
        }
        if ((i5 & 16) != 0) {
            d7 = platformBitmapBytesMap.height;
        }
        double d8 = d4;
        return platformBitmapBytesMap.copy(bArr, platformMapBitmapScaling, d8, d6, d7);
    }

    public final byte[] component1() {
        return this.byteData;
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

    public final PlatformBitmapBytesMap copy(byte[] byteData, PlatformMapBitmapScaling bitmapScaling, double d4, Double d6, Double d7) {
        kotlin.jvm.internal.l.f(byteData, "byteData");
        kotlin.jvm.internal.l.f(bitmapScaling, "bitmapScaling");
        return new PlatformBitmapBytesMap(byteData, bitmapScaling, d4, d6, d7);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(PlatformBitmapBytesMap.class)) {
            if (this == obj) {
                return true;
            }
            PlatformBitmapBytesMap platformBitmapBytesMap = (PlatformBitmapBytesMap) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(this.byteData, platformBitmapBytesMap.byteData) && messagesPigeonUtils.deepEquals(this.bitmapScaling, platformBitmapBytesMap.bitmapScaling) && messagesPigeonUtils.deepEquals(Double.valueOf(this.imagePixelRatio), Double.valueOf(platformBitmapBytesMap.imagePixelRatio)) && messagesPigeonUtils.deepEquals(this.width, platformBitmapBytesMap.width) && messagesPigeonUtils.deepEquals(this.height, platformBitmapBytesMap.height)) {
                return true;
            }
        }
        return false;
    }

    public final PlatformMapBitmapScaling getBitmapScaling() {
        return this.bitmapScaling;
    }

    public final byte[] getByteData() {
        return this.byteData;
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
        int hashCode = PlatformBitmapBytesMap.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((((((hashCode + messagesPigeonUtils.deepHash(this.byteData)) * 31) + messagesPigeonUtils.deepHash(this.bitmapScaling)) * 31) + messagesPigeonUtils.deepHash(Double.valueOf(this.imagePixelRatio))) * 31) + messagesPigeonUtils.deepHash(this.width)) * 31) + messagesPigeonUtils.deepHash(this.height);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<Object> toList() {
        return G4.l.f(this.byteData, this.bitmapScaling, Double.valueOf(this.imagePixelRatio), this.width, this.height);
    }

    public String toString() {
        return "PlatformBitmapBytesMap(byteData=" + Arrays.toString(this.byteData) + ", bitmapScaling=" + this.bitmapScaling + ", imagePixelRatio=" + this.imagePixelRatio + ", width=" + this.width + ", height=" + this.height + ")";
    }

    public /* synthetic */ PlatformBitmapBytesMap(byte[] bArr, PlatformMapBitmapScaling platformMapBitmapScaling, double d4, Double d6, Double d7, int i5, kotlin.jvm.internal.f fVar) {
        this(bArr, platformMapBitmapScaling, d4, (i5 & 8) != 0 ? null : d6, (i5 & 16) != 0 ? null : d7);
    }
}
