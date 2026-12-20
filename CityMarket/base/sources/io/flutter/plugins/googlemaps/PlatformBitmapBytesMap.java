package io.flutter.plugins.googlemaps;

import java.util.Arrays;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Messages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 &2\u00020\u0001:\u0001&B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0017J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u001b\u001a\u00020\u001cH\u0096\u0080\u0004J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010!\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0013JD\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010#J\n\u0010$\u001a\u00020%HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0015\u0010\u0013¨\u0006'"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformBitmapBytesMap;", "", "byteData", "", "bitmapScaling", "Lio/flutter/plugins/googlemaps/PlatformMapBitmapScaling;", "imagePixelRatio", "", "width", "height", "<init>", "([BLio/flutter/plugins/googlemaps/PlatformMapBitmapScaling;DLjava/lang/Double;Ljava/lang/Double;)V", "getByteData", "()[B", "getBitmapScaling", "()Lio/flutter/plugins/googlemaps/PlatformMapBitmapScaling;", "getImagePixelRatio", "()D", "getWidth", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getHeight", "toList", "", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "component4", "component5", "copy", "([BLio/flutter/plugins/googlemaps/PlatformMapBitmapScaling;DLjava/lang/Double;Ljava/lang/Double;)Lio/flutter/plugins/googlemaps/PlatformBitmapBytesMap;", "toString", "", "Companion", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlatformBitmapBytesMap {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final PlatformMapBitmapScaling bitmapScaling;

    @NotNull
    private final byte[] byteData;

    @Nullable
    private final Double height;
    private final double imagePixelRatio;

    @Nullable
    private final Double width;

    /* JADX INFO: compiled from: Messages.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\b"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformBitmapBytesMap$Companion;", "", "<init>", "()V", "fromList", "Lio/flutter/plugins/googlemaps/PlatformBitmapBytesMap;", "pigeonVar_list", "", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PlatformBitmapBytesMap fromList(@NotNull List<? extends Object> pigeonVar_list) {
            byte[] bArr = (byte[]) androidx.camera.camera2.pipe.internal.j.j(pigeonVar_list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.ByteArray");
            Object obj = pigeonVar_list.get(1);
            Intrinsics.d(obj, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformMapBitmapScaling");
            PlatformMapBitmapScaling platformMapBitmapScaling = (PlatformMapBitmapScaling) obj;
            Object obj2 = pigeonVar_list.get(2);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.Double");
            return new PlatformBitmapBytesMap(bArr, platformMapBitmapScaling, ((Double) obj2).doubleValue(), (Double) pigeonVar_list.get(3), (Double) pigeonVar_list.get(4));
        }
    }

    public PlatformBitmapBytesMap(@NotNull byte[] byteData, @NotNull PlatformMapBitmapScaling bitmapScaling, double d10, @Nullable Double d11, @Nullable Double d12) {
        Intrinsics.checkNotNullParameter(byteData, "byteData");
        Intrinsics.checkNotNullParameter(bitmapScaling, "bitmapScaling");
        this.byteData = byteData;
        this.bitmapScaling = bitmapScaling;
        this.imagePixelRatio = d10;
        this.width = d11;
        this.height = d12;
    }

    public /* synthetic */ PlatformBitmapBytesMap(byte[] bArr, PlatformMapBitmapScaling platformMapBitmapScaling, double d10, Double d11, Double d12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(bArr, platformMapBitmapScaling, d10, (i10 & 8) != 0 ? null : d11, (i10 & 16) != 0 ? null : d12);
    }

    public static /* synthetic */ PlatformBitmapBytesMap copy$default(PlatformBitmapBytesMap platformBitmapBytesMap, byte[] bArr, PlatformMapBitmapScaling platformMapBitmapScaling, double d10, Double d11, Double d12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bArr = platformBitmapBytesMap.byteData;
        }
        if ((i10 & 2) != 0) {
            platformMapBitmapScaling = platformBitmapBytesMap.bitmapScaling;
        }
        PlatformMapBitmapScaling platformMapBitmapScaling2 = platformMapBitmapScaling;
        if ((i10 & 4) != 0) {
            d10 = platformBitmapBytesMap.imagePixelRatio;
        }
        double d13 = d10;
        if ((i10 & 8) != 0) {
            d11 = platformBitmapBytesMap.width;
        }
        Double d14 = d11;
        if ((i10 & 16) != 0) {
            d12 = platformBitmapBytesMap.height;
        }
        return platformBitmapBytesMap.copy(bArr, platformMapBitmapScaling2, d13, d14, d12);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final byte[] getByteData() {
        return this.byteData;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PlatformMapBitmapScaling getBitmapScaling() {
        return this.bitmapScaling;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getImagePixelRatio() {
        return this.imagePixelRatio;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Double getWidth() {
        return this.width;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Double getHeight() {
        return this.height;
    }

    @NotNull
    public final PlatformBitmapBytesMap copy(@NotNull byte[] byteData, @NotNull PlatformMapBitmapScaling bitmapScaling, double imagePixelRatio, @Nullable Double width, @Nullable Double height) {
        Intrinsics.checkNotNullParameter(byteData, "byteData");
        Intrinsics.checkNotNullParameter(bitmapScaling, "bitmapScaling");
        return new PlatformBitmapBytesMap(byteData, bitmapScaling, imagePixelRatio, width, height);
    }

    public boolean equals(@Nullable Object other) {
        if (other == null || !other.getClass().equals(PlatformBitmapBytesMap.class)) {
            return false;
        }
        if (this == other) {
            return true;
        }
        PlatformBitmapBytesMap platformBitmapBytesMap = (PlatformBitmapBytesMap) other;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return messagesPigeonUtils.deepEquals(this.byteData, platformBitmapBytesMap.byteData) && messagesPigeonUtils.deepEquals(this.bitmapScaling, platformBitmapBytesMap.bitmapScaling) && messagesPigeonUtils.deepEquals(Double.valueOf(this.imagePixelRatio), Double.valueOf(platformBitmapBytesMap.imagePixelRatio)) && messagesPigeonUtils.deepEquals(this.width, platformBitmapBytesMap.width) && messagesPigeonUtils.deepEquals(this.height, platformBitmapBytesMap.height);
    }

    @NotNull
    public final PlatformMapBitmapScaling getBitmapScaling() {
        return this.bitmapScaling;
    }

    @NotNull
    public final byte[] getByteData() {
        return this.byteData;
    }

    @Nullable
    public final Double getHeight() {
        return this.height;
    }

    public final double getImagePixelRatio() {
        return this.imagePixelRatio;
    }

    @Nullable
    public final Double getWidth() {
        return this.width;
    }

    public int hashCode() {
        int iHashCode = PlatformBitmapBytesMap.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((((((iHashCode + messagesPigeonUtils.deepHash(this.byteData)) * 31) + messagesPigeonUtils.deepHash(this.bitmapScaling)) * 31) + messagesPigeonUtils.deepHash(Double.valueOf(this.imagePixelRatio))) * 31) + messagesPigeonUtils.deepHash(this.width)) * 31) + messagesPigeonUtils.deepHash(this.height);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final List<Object> toList() {
        return p174kotlin.collections.p.g(this.byteData, this.bitmapScaling, Double.valueOf(this.imagePixelRatio), this.width, this.height);
    }

    @NotNull
    public String toString() {
        return "PlatformBitmapBytesMap(byteData=" + Arrays.toString(this.byteData) + ", bitmapScaling=" + this.bitmapScaling + ", imagePixelRatio=" + this.imagePixelRatio + ", width=" + this.width + ", height=" + this.height + ")";
    }
}
