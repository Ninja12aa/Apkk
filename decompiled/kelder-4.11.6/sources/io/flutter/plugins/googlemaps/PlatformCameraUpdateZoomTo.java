package io.flutter.plugins.googlemaps;

import java.util.List;

/* loaded from: classes.dex */
public final class PlatformCameraUpdateZoomTo {
    public static final Companion Companion = new Companion(null);
    private final double zoom;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformCameraUpdateZoomTo fromList(List<? extends Object> list) {
            return new PlatformCameraUpdateZoomTo(((Double) android.support.v4.media.session.a.j(list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.Double")).doubleValue());
        }

        private Companion() {
        }
    }

    public PlatformCameraUpdateZoomTo(double d4) {
        this.zoom = d4;
    }

    public static /* synthetic */ PlatformCameraUpdateZoomTo copy$default(PlatformCameraUpdateZoomTo platformCameraUpdateZoomTo, double d4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            d4 = platformCameraUpdateZoomTo.zoom;
        }
        return platformCameraUpdateZoomTo.copy(d4);
    }

    public final double component1() {
        return this.zoom;
    }

    public final PlatformCameraUpdateZoomTo copy(double d4) {
        return new PlatformCameraUpdateZoomTo(d4);
    }

    public boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(PlatformCameraUpdateZoomTo.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return MessagesPigeonUtils.INSTANCE.deepEquals(Double.valueOf(this.zoom), Double.valueOf(((PlatformCameraUpdateZoomTo) obj).zoom));
    }

    public final double getZoom() {
        return this.zoom;
    }

    public int hashCode() {
        return (PlatformCameraUpdateZoomTo.class.hashCode() * 31) + MessagesPigeonUtils.INSTANCE.deepHash(Double.valueOf(this.zoom));
    }

    public final List<Object> toList() {
        return G4.l.e(Double.valueOf(this.zoom));
    }

    public String toString() {
        return "PlatformCameraUpdateZoomTo(zoom=" + this.zoom + ")";
    }
}
