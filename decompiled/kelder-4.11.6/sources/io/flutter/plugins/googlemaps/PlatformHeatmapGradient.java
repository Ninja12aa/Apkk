package io.flutter.plugins.googlemaps;

import java.util.List;

/* loaded from: classes.dex */
public final class PlatformHeatmapGradient {
    public static final Companion Companion = new Companion(null);
    private final long colorMapSize;
    private final List<PlatformColor> colors;
    private final List<Double> startPoints;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformHeatmapGradient fromList(List<? extends Object> list) {
            List list2 = (List) android.support.v4.media.session.a.j(list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformColor>");
            Object obj = list.get(1);
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Double>");
            Object obj2 = list.get(2);
            kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.Long");
            return new PlatformHeatmapGradient(list2, (List) obj, ((Long) obj2).longValue());
        }

        private Companion() {
        }
    }

    public PlatformHeatmapGradient(List<PlatformColor> colors, List<Double> startPoints, long j) {
        kotlin.jvm.internal.l.f(colors, "colors");
        kotlin.jvm.internal.l.f(startPoints, "startPoints");
        this.colors = colors;
        this.startPoints = startPoints;
        this.colorMapSize = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlatformHeatmapGradient copy$default(PlatformHeatmapGradient platformHeatmapGradient, List list, List list2, long j, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            list = platformHeatmapGradient.colors;
        }
        if ((i5 & 2) != 0) {
            list2 = platformHeatmapGradient.startPoints;
        }
        if ((i5 & 4) != 0) {
            j = platformHeatmapGradient.colorMapSize;
        }
        return platformHeatmapGradient.copy(list, list2, j);
    }

    public final List<PlatformColor> component1() {
        return this.colors;
    }

    public final List<Double> component2() {
        return this.startPoints;
    }

    public final long component3() {
        return this.colorMapSize;
    }

    public final PlatformHeatmapGradient copy(List<PlatformColor> colors, List<Double> startPoints, long j) {
        kotlin.jvm.internal.l.f(colors, "colors");
        kotlin.jvm.internal.l.f(startPoints, "startPoints");
        return new PlatformHeatmapGradient(colors, startPoints, j);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(PlatformHeatmapGradient.class)) {
            if (this == obj) {
                return true;
            }
            PlatformHeatmapGradient platformHeatmapGradient = (PlatformHeatmapGradient) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(this.colors, platformHeatmapGradient.colors) && messagesPigeonUtils.deepEquals(this.startPoints, platformHeatmapGradient.startPoints) && messagesPigeonUtils.deepEquals(Long.valueOf(this.colorMapSize), Long.valueOf(platformHeatmapGradient.colorMapSize))) {
                return true;
            }
        }
        return false;
    }

    public final long getColorMapSize() {
        return this.colorMapSize;
    }

    public final List<PlatformColor> getColors() {
        return this.colors;
    }

    public final List<Double> getStartPoints() {
        return this.startPoints;
    }

    public int hashCode() {
        int hashCode = PlatformHeatmapGradient.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((hashCode + messagesPigeonUtils.deepHash(this.colors)) * 31) + messagesPigeonUtils.deepHash(this.startPoints)) * 31) + messagesPigeonUtils.deepHash(Long.valueOf(this.colorMapSize));
    }

    public final List<Object> toList() {
        return G4.l.f(this.colors, this.startPoints, Long.valueOf(this.colorMapSize));
    }

    public String toString() {
        List<PlatformColor> list = this.colors;
        List<Double> list2 = this.startPoints;
        long j = this.colorMapSize;
        StringBuilder sb = new StringBuilder("PlatformHeatmapGradient(colors=");
        sb.append(list);
        sb.append(", startPoints=");
        sb.append(list2);
        sb.append(", colorMapSize=");
        return android.support.v4.media.session.a.o(sb, j, ")");
    }
}
