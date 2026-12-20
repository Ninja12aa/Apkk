package io.flutter.plugins.googlemaps;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Messages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u000f\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u0000 %2\u00020\u0001:\u0001%B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0017J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u001b\u001a\u00020\u001cH\u0096\u0080\u0004J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0010\u0010!\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0013JD\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010#J\n\u0010$\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0015\u0010\u0013¨\u0006&"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformBitmapAssetMap;", "", "assetName", "", "bitmapScaling", "Lio/flutter/plugins/googlemaps/PlatformMapBitmapScaling;", "imagePixelRatio", "", "width", "height", "<init>", "(Ljava/lang/String;Lio/flutter/plugins/googlemaps/PlatformMapBitmapScaling;DLjava/lang/Double;Ljava/lang/Double;)V", "getAssetName", "()Ljava/lang/String;", "getBitmapScaling", "()Lio/flutter/plugins/googlemaps/PlatformMapBitmapScaling;", "getImagePixelRatio", "()D", "getWidth", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getHeight", "toList", "", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Lio/flutter/plugins/googlemaps/PlatformMapBitmapScaling;DLjava/lang/Double;Ljava/lang/Double;)Lio/flutter/plugins/googlemaps/PlatformBitmapAssetMap;", "toString", "Companion", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlatformBitmapAssetMap {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String assetName;

    @NotNull
    private final PlatformMapBitmapScaling bitmapScaling;

    @Nullable
    private final Double height;
    private final double imagePixelRatio;

    @Nullable
    private final Double width;

    /* JADX INFO: compiled from: Messages.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\b"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformBitmapAssetMap$Companion;", "", "<init>", "()V", "fromList", "Lio/flutter/plugins/googlemaps/PlatformBitmapAssetMap;", "pigeonVar_list", "", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PlatformBitmapAssetMap fromList(@NotNull List<? extends Object> pigeonVar_list) {
            String str = (String) androidx.camera.camera2.pipe.internal.j.j(pigeonVar_list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.String");
            Object obj = pigeonVar_list.get(1);
            Intrinsics.d(obj, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformMapBitmapScaling");
            PlatformMapBitmapScaling platformMapBitmapScaling = (PlatformMapBitmapScaling) obj;
            Object obj2 = pigeonVar_list.get(2);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.Double");
            return new PlatformBitmapAssetMap(str, platformMapBitmapScaling, ((Double) obj2).doubleValue(), (Double) pigeonVar_list.get(3), (Double) pigeonVar_list.get(4));
        }
    }

    public PlatformBitmapAssetMap(@NotNull String assetName, @NotNull PlatformMapBitmapScaling bitmapScaling, double d10, @Nullable Double d11, @Nullable Double d12) {
        Intrinsics.checkNotNullParameter(assetName, "assetName");
        Intrinsics.checkNotNullParameter(bitmapScaling, "bitmapScaling");
        this.assetName = assetName;
        this.bitmapScaling = bitmapScaling;
        this.imagePixelRatio = d10;
        this.width = d11;
        this.height = d12;
    }

    public /* synthetic */ PlatformBitmapAssetMap(String str, PlatformMapBitmapScaling platformMapBitmapScaling, double d10, Double d11, Double d12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, platformMapBitmapScaling, d10, (i10 & 8) != 0 ? null : d11, (i10 & 16) != 0 ? null : d12);
    }

    public static /* synthetic */ PlatformBitmapAssetMap copy$default(PlatformBitmapAssetMap platformBitmapAssetMap, String str, PlatformMapBitmapScaling platformMapBitmapScaling, double d10, Double d11, Double d12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = platformBitmapAssetMap.assetName;
        }
        if ((i10 & 2) != 0) {
            platformMapBitmapScaling = platformBitmapAssetMap.bitmapScaling;
        }
        PlatformMapBitmapScaling platformMapBitmapScaling2 = platformMapBitmapScaling;
        if ((i10 & 4) != 0) {
            d10 = platformBitmapAssetMap.imagePixelRatio;
        }
        double d13 = d10;
        if ((i10 & 8) != 0) {
            d11 = platformBitmapAssetMap.width;
        }
        Double d14 = d11;
        if ((i10 & 16) != 0) {
            d12 = platformBitmapAssetMap.height;
        }
        return platformBitmapAssetMap.copy(str, platformMapBitmapScaling2, d13, d14, d12);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAssetName() {
        return this.assetName;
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
    public final PlatformBitmapAssetMap copy(@NotNull String assetName, @NotNull PlatformMapBitmapScaling bitmapScaling, double imagePixelRatio, @Nullable Double width, @Nullable Double height) {
        Intrinsics.checkNotNullParameter(assetName, "assetName");
        Intrinsics.checkNotNullParameter(bitmapScaling, "bitmapScaling");
        return new PlatformBitmapAssetMap(assetName, bitmapScaling, imagePixelRatio, width, height);
    }

    public boolean equals(@Nullable Object other) {
        if (other == null || !other.getClass().equals(PlatformBitmapAssetMap.class)) {
            return false;
        }
        if (this == other) {
            return true;
        }
        PlatformBitmapAssetMap platformBitmapAssetMap = (PlatformBitmapAssetMap) other;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return messagesPigeonUtils.deepEquals(this.assetName, platformBitmapAssetMap.assetName) && messagesPigeonUtils.deepEquals(this.bitmapScaling, platformBitmapAssetMap.bitmapScaling) && messagesPigeonUtils.deepEquals(Double.valueOf(this.imagePixelRatio), Double.valueOf(platformBitmapAssetMap.imagePixelRatio)) && messagesPigeonUtils.deepEquals(this.width, platformBitmapAssetMap.width) && messagesPigeonUtils.deepEquals(this.height, platformBitmapAssetMap.height);
    }

    @NotNull
    public final String getAssetName() {
        return this.assetName;
    }

    @NotNull
    public final PlatformMapBitmapScaling getBitmapScaling() {
        return this.bitmapScaling;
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
        int iHashCode = PlatformBitmapAssetMap.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((((((iHashCode + messagesPigeonUtils.deepHash(this.assetName)) * 31) + messagesPigeonUtils.deepHash(this.bitmapScaling)) * 31) + messagesPigeonUtils.deepHash(Double.valueOf(this.imagePixelRatio))) * 31) + messagesPigeonUtils.deepHash(this.width)) * 31) + messagesPigeonUtils.deepHash(this.height);
    }

    @NotNull
    public final List<Object> toList() {
        return p174kotlin.collections.p.g(this.assetName, this.bitmapScaling, Double.valueOf(this.imagePixelRatio), this.width, this.height);
    }

    @NotNull
    public String toString() {
        return "PlatformBitmapAssetMap(assetName=" + this.assetName + ", bitmapScaling=" + this.bitmapScaling + ", imagePixelRatio=" + this.imagePixelRatio + ", width=" + this.width + ", height=" + this.height + ")";
    }
}
