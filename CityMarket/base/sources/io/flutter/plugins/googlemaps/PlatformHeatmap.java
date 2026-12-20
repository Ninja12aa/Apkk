package io.flutter.plugins.googlemaps;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Messages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u0000 ,2\u00020\u0001:\u0001,BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005J\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010!\u001a\u00020\"H\u0096\u0080\u0004J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010&\u001a\u00020\nHÆ\u0003J\t\u0010'\u001a\u00020\fHÆ\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001bJT\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010*J\n\u0010+\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\r\u001a\u0004\u0018\u00010\n¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001b¨\u0006-"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformHeatmap;", "", "heatmapId", "", "data", "", "Lio/flutter/plugins/googlemaps/PlatformWeightedLatLng;", "gradient", "Lio/flutter/plugins/googlemaps/PlatformHeatmapGradient;", "opacity", "", "radius", "", "maxIntensity", "<init>", "(Ljava/lang/String;Ljava/util/List;Lio/flutter/plugins/googlemaps/PlatformHeatmapGradient;DJLjava/lang/Double;)V", "getHeatmapId", "()Ljava/lang/String;", "getData", "()Ljava/util/List;", "getGradient", "()Lio/flutter/plugins/googlemaps/PlatformHeatmapGradient;", "getOpacity", "()D", "getRadius", "()J", "getMaxIntensity", "()Ljava/lang/Double;", "Ljava/lang/Double;", "toList", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/util/List;Lio/flutter/plugins/googlemaps/PlatformHeatmapGradient;DJLjava/lang/Double;)Lio/flutter/plugins/googlemaps/PlatformHeatmap;", "toString", "Companion", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlatformHeatmap {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final List<PlatformWeightedLatLng> data;

    @Nullable
    private final PlatformHeatmapGradient gradient;

    @NotNull
    private final String heatmapId;

    @Nullable
    private final Double maxIntensity;
    private final double opacity;
    private final long radius;

    /* JADX INFO: compiled from: Messages.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\b"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformHeatmap$Companion;", "", "<init>", "()V", "fromList", "Lio/flutter/plugins/googlemaps/PlatformHeatmap;", "pigeonVar_list", "", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PlatformHeatmap fromList(@NotNull List<? extends Object> pigeonVar_list) {
            String str = (String) androidx.camera.camera2.pipe.internal.j.j(pigeonVar_list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.String");
            Object obj = pigeonVar_list.get(1);
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformWeightedLatLng>");
            List list = (List) obj;
            PlatformHeatmapGradient platformHeatmapGradient = (PlatformHeatmapGradient) pigeonVar_list.get(2);
            Object obj2 = pigeonVar_list.get(3);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.Double");
            double dDoubleValue = ((Double) obj2).doubleValue();
            Object obj3 = pigeonVar_list.get(4);
            Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.Long");
            return new PlatformHeatmap(str, list, platformHeatmapGradient, dDoubleValue, ((Long) obj3).longValue(), (Double) pigeonVar_list.get(5));
        }
    }

    public PlatformHeatmap(@NotNull String heatmapId, @NotNull List<PlatformWeightedLatLng> data, @Nullable PlatformHeatmapGradient platformHeatmapGradient, double d10, long j10, @Nullable Double d11) {
        Intrinsics.checkNotNullParameter(heatmapId, "heatmapId");
        Intrinsics.checkNotNullParameter(data, "data");
        this.heatmapId = heatmapId;
        this.data = data;
        this.gradient = platformHeatmapGradient;
        this.opacity = d10;
        this.radius = j10;
        this.maxIntensity = d11;
    }

    public /* synthetic */ PlatformHeatmap(String str, List list, PlatformHeatmapGradient platformHeatmapGradient, double d10, long j10, Double d11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, (i10 & 4) != 0 ? null : platformHeatmapGradient, d10, j10, (i10 & 32) != 0 ? null : d11);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getHeatmapId() {
        return this.heatmapId;
    }

    @NotNull
    public final List<PlatformWeightedLatLng> component2() {
        return this.data;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PlatformHeatmapGradient getGradient() {
        return this.gradient;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getOpacity() {
        return this.opacity;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final long getRadius() {
        return this.radius;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Double getMaxIntensity() {
        return this.maxIntensity;
    }

    @NotNull
    public final PlatformHeatmap copy(@NotNull String heatmapId, @NotNull List<PlatformWeightedLatLng> data, @Nullable PlatformHeatmapGradient gradient, double opacity, long radius, @Nullable Double maxIntensity) {
        Intrinsics.checkNotNullParameter(heatmapId, "heatmapId");
        Intrinsics.checkNotNullParameter(data, "data");
        return new PlatformHeatmap(heatmapId, data, gradient, opacity, radius, maxIntensity);
    }

    public boolean equals(@Nullable Object other) {
        if (other == null || !other.getClass().equals(PlatformHeatmap.class)) {
            return false;
        }
        if (this == other) {
            return true;
        }
        PlatformHeatmap platformHeatmap = (PlatformHeatmap) other;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return messagesPigeonUtils.deepEquals(this.heatmapId, platformHeatmap.heatmapId) && messagesPigeonUtils.deepEquals(this.data, platformHeatmap.data) && messagesPigeonUtils.deepEquals(this.gradient, platformHeatmap.gradient) && messagesPigeonUtils.deepEquals(Double.valueOf(this.opacity), Double.valueOf(platformHeatmap.opacity)) && messagesPigeonUtils.deepEquals(Long.valueOf(this.radius), Long.valueOf(platformHeatmap.radius)) && messagesPigeonUtils.deepEquals(this.maxIntensity, platformHeatmap.maxIntensity);
    }

    @NotNull
    public final List<PlatformWeightedLatLng> getData() {
        return this.data;
    }

    @Nullable
    public final PlatformHeatmapGradient getGradient() {
        return this.gradient;
    }

    @NotNull
    public final String getHeatmapId() {
        return this.heatmapId;
    }

    @Nullable
    public final Double getMaxIntensity() {
        return this.maxIntensity;
    }

    public final double getOpacity() {
        return this.opacity;
    }

    public final long getRadius() {
        return this.radius;
    }

    public int hashCode() {
        int iHashCode = PlatformHeatmap.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((((((((iHashCode + messagesPigeonUtils.deepHash(this.heatmapId)) * 31) + messagesPigeonUtils.deepHash(this.data)) * 31) + messagesPigeonUtils.deepHash(this.gradient)) * 31) + messagesPigeonUtils.deepHash(Double.valueOf(this.opacity))) * 31) + messagesPigeonUtils.deepHash(Long.valueOf(this.radius))) * 31) + messagesPigeonUtils.deepHash(this.maxIntensity);
    }

    @NotNull
    public final List<Object> toList() {
        return p174kotlin.collections.p.g(this.heatmapId, this.data, this.gradient, Double.valueOf(this.opacity), Long.valueOf(this.radius), this.maxIntensity);
    }

    @NotNull
    public String toString() {
        return "PlatformHeatmap(heatmapId=" + this.heatmapId + ", data=" + this.data + ", gradient=" + this.gradient + ", opacity=" + this.opacity + ", radius=" + this.radius + ", maxIntensity=" + this.maxIntensity + ")";
    }
}
