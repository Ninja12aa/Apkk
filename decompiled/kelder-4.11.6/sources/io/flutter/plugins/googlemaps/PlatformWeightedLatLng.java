package io.flutter.plugins.googlemaps;

import java.util.List;

/* loaded from: classes.dex */
public final class PlatformWeightedLatLng {
    public static final Companion Companion = new Companion(null);
    private final PlatformLatLng point;
    private final double weight;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformWeightedLatLng fromList(List<? extends Object> list) {
            PlatformLatLng platformLatLng = (PlatformLatLng) android.support.v4.media.session.a.j(list, "pigeonVar_list", 0, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
            Object obj = list.get(1);
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.Double");
            return new PlatformWeightedLatLng(platformLatLng, ((Double) obj).doubleValue());
        }

        private Companion() {
        }
    }

    public PlatformWeightedLatLng(PlatformLatLng point, double d4) {
        kotlin.jvm.internal.l.f(point, "point");
        this.point = point;
        this.weight = d4;
    }

    public static /* synthetic */ PlatformWeightedLatLng copy$default(PlatformWeightedLatLng platformWeightedLatLng, PlatformLatLng platformLatLng, double d4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            platformLatLng = platformWeightedLatLng.point;
        }
        if ((i5 & 2) != 0) {
            d4 = platformWeightedLatLng.weight;
        }
        return platformWeightedLatLng.copy(platformLatLng, d4);
    }

    public final PlatformLatLng component1() {
        return this.point;
    }

    public final double component2() {
        return this.weight;
    }

    public final PlatformWeightedLatLng copy(PlatformLatLng point, double d4) {
        kotlin.jvm.internal.l.f(point, "point");
        return new PlatformWeightedLatLng(point, d4);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(PlatformWeightedLatLng.class)) {
            if (this == obj) {
                return true;
            }
            PlatformWeightedLatLng platformWeightedLatLng = (PlatformWeightedLatLng) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(this.point, platformWeightedLatLng.point) && messagesPigeonUtils.deepEquals(Double.valueOf(this.weight), Double.valueOf(platformWeightedLatLng.weight))) {
                return true;
            }
        }
        return false;
    }

    public final PlatformLatLng getPoint() {
        return this.point;
    }

    public final double getWeight() {
        return this.weight;
    }

    public int hashCode() {
        int hashCode = PlatformWeightedLatLng.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((hashCode + messagesPigeonUtils.deepHash(this.point)) * 31) + messagesPigeonUtils.deepHash(Double.valueOf(this.weight));
    }

    public final List<Object> toList() {
        return G4.l.f(this.point, Double.valueOf(this.weight));
    }

    public String toString() {
        return "PlatformWeightedLatLng(point=" + this.point + ", weight=" + this.weight + ")";
    }
}
