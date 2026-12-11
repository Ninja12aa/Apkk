package io.flutter.plugins.googlemaps;

import java.util.List;

/* loaded from: classes.dex */
public final class PlatformHeatmap {
    public static final Companion Companion = new Companion(null);
    private final List<PlatformWeightedLatLng> data;
    private final PlatformHeatmapGradient gradient;
    private final String heatmapId;
    private final Double maxIntensity;
    private final double opacity;
    private final long radius;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformHeatmap fromList(List<? extends Object> list) {
            String str = (String) android.support.v4.media.session.a.j(list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.String");
            Object obj = list.get(1);
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformWeightedLatLng>");
            List list2 = (List) obj;
            PlatformHeatmapGradient platformHeatmapGradient = (PlatformHeatmapGradient) list.get(2);
            Object obj2 = list.get(3);
            kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.Double");
            double doubleValue = ((Double) obj2).doubleValue();
            Object obj3 = list.get(4);
            kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.Long");
            return new PlatformHeatmap(str, list2, platformHeatmapGradient, doubleValue, ((Long) obj3).longValue(), (Double) list.get(5));
        }

        private Companion() {
        }
    }

    public PlatformHeatmap(String heatmapId, List<PlatformWeightedLatLng> data, PlatformHeatmapGradient platformHeatmapGradient, double d4, long j, Double d6) {
        kotlin.jvm.internal.l.f(heatmapId, "heatmapId");
        kotlin.jvm.internal.l.f(data, "data");
        this.heatmapId = heatmapId;
        this.data = data;
        this.gradient = platformHeatmapGradient;
        this.opacity = d4;
        this.radius = j;
        this.maxIntensity = d6;
    }

    public static /* synthetic */ PlatformHeatmap copy$default(PlatformHeatmap platformHeatmap, String str, List list, PlatformHeatmapGradient platformHeatmapGradient, double d4, long j, Double d6, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = platformHeatmap.heatmapId;
        }
        if ((i5 & 2) != 0) {
            list = platformHeatmap.data;
        }
        if ((i5 & 4) != 0) {
            platformHeatmapGradient = platformHeatmap.gradient;
        }
        if ((i5 & 8) != 0) {
            d4 = platformHeatmap.opacity;
        }
        if ((i5 & 16) != 0) {
            j = platformHeatmap.radius;
        }
        if ((i5 & 32) != 0) {
            d6 = platformHeatmap.maxIntensity;
        }
        Double d7 = d6;
        long j6 = j;
        PlatformHeatmapGradient platformHeatmapGradient2 = platformHeatmapGradient;
        return platformHeatmap.copy(str, list, platformHeatmapGradient2, d4, j6, d7);
    }

    public final String component1() {
        return this.heatmapId;
    }

    public final List<PlatformWeightedLatLng> component2() {
        return this.data;
    }

    public final PlatformHeatmapGradient component3() {
        return this.gradient;
    }

    public final double component4() {
        return this.opacity;
    }

    public final long component5() {
        return this.radius;
    }

    public final Double component6() {
        return this.maxIntensity;
    }

    public final PlatformHeatmap copy(String heatmapId, List<PlatformWeightedLatLng> data, PlatformHeatmapGradient platformHeatmapGradient, double d4, long j, Double d6) {
        kotlin.jvm.internal.l.f(heatmapId, "heatmapId");
        kotlin.jvm.internal.l.f(data, "data");
        return new PlatformHeatmap(heatmapId, data, platformHeatmapGradient, d4, j, d6);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(PlatformHeatmap.class)) {
            if (this == obj) {
                return true;
            }
            PlatformHeatmap platformHeatmap = (PlatformHeatmap) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(this.heatmapId, platformHeatmap.heatmapId) && messagesPigeonUtils.deepEquals(this.data, platformHeatmap.data) && messagesPigeonUtils.deepEquals(this.gradient, platformHeatmap.gradient) && messagesPigeonUtils.deepEquals(Double.valueOf(this.opacity), Double.valueOf(platformHeatmap.opacity)) && messagesPigeonUtils.deepEquals(Long.valueOf(this.radius), Long.valueOf(platformHeatmap.radius)) && messagesPigeonUtils.deepEquals(this.maxIntensity, platformHeatmap.maxIntensity)) {
                return true;
            }
        }
        return false;
    }

    public final List<PlatformWeightedLatLng> getData() {
        return this.data;
    }

    public final PlatformHeatmapGradient getGradient() {
        return this.gradient;
    }

    public final String getHeatmapId() {
        return this.heatmapId;
    }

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
        int hashCode = PlatformHeatmap.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((((((((hashCode + messagesPigeonUtils.deepHash(this.heatmapId)) * 31) + messagesPigeonUtils.deepHash(this.data)) * 31) + messagesPigeonUtils.deepHash(this.gradient)) * 31) + messagesPigeonUtils.deepHash(Double.valueOf(this.opacity))) * 31) + messagesPigeonUtils.deepHash(Long.valueOf(this.radius))) * 31) + messagesPigeonUtils.deepHash(this.maxIntensity);
    }

    public final List<Object> toList() {
        return G4.l.f(this.heatmapId, this.data, this.gradient, Double.valueOf(this.opacity), Long.valueOf(this.radius), this.maxIntensity);
    }

    public String toString() {
        return "PlatformHeatmap(heatmapId=" + this.heatmapId + ", data=" + this.data + ", gradient=" + this.gradient + ", opacity=" + this.opacity + ", radius=" + this.radius + ", maxIntensity=" + this.maxIntensity + ")";
    }

    public /* synthetic */ PlatformHeatmap(String str, List list, PlatformHeatmapGradient platformHeatmapGradient, double d4, long j, Double d6, int i5, kotlin.jvm.internal.f fVar) {
        this(str, list, (i5 & 4) != 0 ? null : platformHeatmapGradient, d4, j, (i5 & 32) != 0 ? null : d6);
    }
}
