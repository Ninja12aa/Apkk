package io.flutter.plugins.googlemaps;

import java.util.List;

/* loaded from: classes.dex */
public final class PlatformCameraUpdateNewLatLngBounds {
    public static final Companion Companion = new Companion(null);
    private final PlatformLatLngBounds bounds;
    private final double padding;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformCameraUpdateNewLatLngBounds fromList(List<? extends Object> list) {
            PlatformLatLngBounds platformLatLngBounds = (PlatformLatLngBounds) android.support.v4.media.session.a.j(list, "pigeonVar_list", 0, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLngBounds");
            Object obj = list.get(1);
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlin.Double");
            return new PlatformCameraUpdateNewLatLngBounds(platformLatLngBounds, ((Double) obj).doubleValue());
        }

        private Companion() {
        }
    }

    public PlatformCameraUpdateNewLatLngBounds(PlatformLatLngBounds bounds, double d4) {
        kotlin.jvm.internal.l.f(bounds, "bounds");
        this.bounds = bounds;
        this.padding = d4;
    }

    public static /* synthetic */ PlatformCameraUpdateNewLatLngBounds copy$default(PlatformCameraUpdateNewLatLngBounds platformCameraUpdateNewLatLngBounds, PlatformLatLngBounds platformLatLngBounds, double d4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            platformLatLngBounds = platformCameraUpdateNewLatLngBounds.bounds;
        }
        if ((i5 & 2) != 0) {
            d4 = platformCameraUpdateNewLatLngBounds.padding;
        }
        return platformCameraUpdateNewLatLngBounds.copy(platformLatLngBounds, d4);
    }

    public final PlatformLatLngBounds component1() {
        return this.bounds;
    }

    public final double component2() {
        return this.padding;
    }

    public final PlatformCameraUpdateNewLatLngBounds copy(PlatformLatLngBounds bounds, double d4) {
        kotlin.jvm.internal.l.f(bounds, "bounds");
        return new PlatformCameraUpdateNewLatLngBounds(bounds, d4);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(PlatformCameraUpdateNewLatLngBounds.class)) {
            if (this == obj) {
                return true;
            }
            PlatformCameraUpdateNewLatLngBounds platformCameraUpdateNewLatLngBounds = (PlatformCameraUpdateNewLatLngBounds) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(this.bounds, platformCameraUpdateNewLatLngBounds.bounds) && messagesPigeonUtils.deepEquals(Double.valueOf(this.padding), Double.valueOf(platformCameraUpdateNewLatLngBounds.padding))) {
                return true;
            }
        }
        return false;
    }

    public final PlatformLatLngBounds getBounds() {
        return this.bounds;
    }

    public final double getPadding() {
        return this.padding;
    }

    public int hashCode() {
        int hashCode = PlatformCameraUpdateNewLatLngBounds.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((hashCode + messagesPigeonUtils.deepHash(this.bounds)) * 31) + messagesPigeonUtils.deepHash(Double.valueOf(this.padding));
    }

    public final List<Object> toList() {
        return G4.l.f(this.bounds, Double.valueOf(this.padding));
    }

    public String toString() {
        return "PlatformCameraUpdateNewLatLngBounds(bounds=" + this.bounds + ", padding=" + this.padding + ")";
    }
}
