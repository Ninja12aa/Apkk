package io.flutter.plugins.googlemaps;

import java.util.List;

/* loaded from: classes.dex */
public final class PlatformCameraUpdateNewLatLngZoom {
    public static final Companion Companion = new Companion(null);
    private final PlatformLatLng latLng;
    private final double zoom;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformCameraUpdateNewLatLngZoom fromList(List<? extends Object> list) {
            PlatformLatLng platformLatLng = (PlatformLatLng) android.support.v4.media.session.a.j(list, "pigeonVar_list", 0, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
            Object obj = list.get(1);
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.Double");
            return new PlatformCameraUpdateNewLatLngZoom(platformLatLng, ((Double) obj).doubleValue());
        }

        private Companion() {
        }
    }

    public PlatformCameraUpdateNewLatLngZoom(PlatformLatLng latLng, double d4) {
        kotlin.jvm.internal.l.f(latLng, "latLng");
        this.latLng = latLng;
        this.zoom = d4;
    }

    public static /* synthetic */ PlatformCameraUpdateNewLatLngZoom copy$default(PlatformCameraUpdateNewLatLngZoom platformCameraUpdateNewLatLngZoom, PlatformLatLng platformLatLng, double d4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            platformLatLng = platformCameraUpdateNewLatLngZoom.latLng;
        }
        if ((i5 & 2) != 0) {
            d4 = platformCameraUpdateNewLatLngZoom.zoom;
        }
        return platformCameraUpdateNewLatLngZoom.copy(platformLatLng, d4);
    }

    public final PlatformLatLng component1() {
        return this.latLng;
    }

    public final double component2() {
        return this.zoom;
    }

    public final PlatformCameraUpdateNewLatLngZoom copy(PlatformLatLng latLng, double d4) {
        kotlin.jvm.internal.l.f(latLng, "latLng");
        return new PlatformCameraUpdateNewLatLngZoom(latLng, d4);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(PlatformCameraUpdateNewLatLngZoom.class)) {
            if (this == obj) {
                return true;
            }
            PlatformCameraUpdateNewLatLngZoom platformCameraUpdateNewLatLngZoom = (PlatformCameraUpdateNewLatLngZoom) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(this.latLng, platformCameraUpdateNewLatLngZoom.latLng) && messagesPigeonUtils.deepEquals(Double.valueOf(this.zoom), Double.valueOf(platformCameraUpdateNewLatLngZoom.zoom))) {
                return true;
            }
        }
        return false;
    }

    public final PlatformLatLng getLatLng() {
        return this.latLng;
    }

    public final double getZoom() {
        return this.zoom;
    }

    public int hashCode() {
        int hashCode = PlatformCameraUpdateNewLatLngZoom.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((hashCode + messagesPigeonUtils.deepHash(this.latLng)) * 31) + messagesPigeonUtils.deepHash(Double.valueOf(this.zoom));
    }

    public final List<Object> toList() {
        return G4.l.f(this.latLng, Double.valueOf(this.zoom));
    }

    public String toString() {
        return "PlatformCameraUpdateNewLatLngZoom(latLng=" + this.latLng + ", zoom=" + this.zoom + ")";
    }
}
