package io.flutter.plugins.googlemaps;

import java.util.List;

/* loaded from: classes.dex */
public final class PlatformCameraPosition {
    public static final Companion Companion = new Companion(null);
    private final double bearing;
    private final PlatformLatLng target;
    private final double tilt;
    private final double zoom;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformCameraPosition fromList(List<? extends Object> list) {
            double doubleValue = ((Double) android.support.v4.media.session.a.j(list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.Double")).doubleValue();
            Object obj = list.get(1);
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
            PlatformLatLng platformLatLng = (PlatformLatLng) obj;
            Object obj2 = list.get(2);
            kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.Double");
            double doubleValue2 = ((Double) obj2).doubleValue();
            Object obj3 = list.get(3);
            kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.Double");
            return new PlatformCameraPosition(doubleValue, platformLatLng, doubleValue2, ((Double) obj3).doubleValue());
        }

        private Companion() {
        }
    }

    public PlatformCameraPosition(double d4, PlatformLatLng target, double d6, double d7) {
        kotlin.jvm.internal.l.f(target, "target");
        this.bearing = d4;
        this.target = target;
        this.tilt = d6;
        this.zoom = d7;
    }

    public static /* synthetic */ PlatformCameraPosition copy$default(PlatformCameraPosition platformCameraPosition, double d4, PlatformLatLng platformLatLng, double d6, double d7, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            d4 = platformCameraPosition.bearing;
        }
        double d8 = d4;
        if ((i5 & 2) != 0) {
            platformLatLng = platformCameraPosition.target;
        }
        PlatformLatLng platformLatLng2 = platformLatLng;
        if ((i5 & 4) != 0) {
            d6 = platformCameraPosition.tilt;
        }
        double d9 = d6;
        if ((i5 & 8) != 0) {
            d7 = platformCameraPosition.zoom;
        }
        return platformCameraPosition.copy(d8, platformLatLng2, d9, d7);
    }

    public final double component1() {
        return this.bearing;
    }

    public final PlatformLatLng component2() {
        return this.target;
    }

    public final double component3() {
        return this.tilt;
    }

    public final double component4() {
        return this.zoom;
    }

    public final PlatformCameraPosition copy(double d4, PlatformLatLng target, double d6, double d7) {
        kotlin.jvm.internal.l.f(target, "target");
        return new PlatformCameraPosition(d4, target, d6, d7);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(PlatformCameraPosition.class)) {
            if (this == obj) {
                return true;
            }
            PlatformCameraPosition platformCameraPosition = (PlatformCameraPosition) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(Double.valueOf(this.bearing), Double.valueOf(platformCameraPosition.bearing)) && messagesPigeonUtils.deepEquals(this.target, platformCameraPosition.target) && messagesPigeonUtils.deepEquals(Double.valueOf(this.tilt), Double.valueOf(platformCameraPosition.tilt)) && messagesPigeonUtils.deepEquals(Double.valueOf(this.zoom), Double.valueOf(platformCameraPosition.zoom))) {
                return true;
            }
        }
        return false;
    }

    public final double getBearing() {
        return this.bearing;
    }

    public final PlatformLatLng getTarget() {
        return this.target;
    }

    public final double getTilt() {
        return this.tilt;
    }

    public final double getZoom() {
        return this.zoom;
    }

    public int hashCode() {
        int hashCode = PlatformCameraPosition.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((((hashCode + messagesPigeonUtils.deepHash(Double.valueOf(this.bearing))) * 31) + messagesPigeonUtils.deepHash(this.target)) * 31) + messagesPigeonUtils.deepHash(Double.valueOf(this.tilt))) * 31) + messagesPigeonUtils.deepHash(Double.valueOf(this.zoom));
    }

    public final List<Object> toList() {
        return G4.l.f(Double.valueOf(this.bearing), this.target, Double.valueOf(this.tilt), Double.valueOf(this.zoom));
    }

    public String toString() {
        return "PlatformCameraPosition(bearing=" + this.bearing + ", target=" + this.target + ", tilt=" + this.tilt + ", zoom=" + this.zoom + ")";
    }
}
