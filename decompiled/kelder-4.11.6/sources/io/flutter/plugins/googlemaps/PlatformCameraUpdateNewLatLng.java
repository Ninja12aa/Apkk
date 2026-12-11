package io.flutter.plugins.googlemaps;

import java.util.List;

/* loaded from: classes.dex */
public final class PlatformCameraUpdateNewLatLng {
    public static final Companion Companion = new Companion(null);
    private final PlatformLatLng latLng;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformCameraUpdateNewLatLng fromList(List<? extends Object> list) {
            return new PlatformCameraUpdateNewLatLng((PlatformLatLng) android.support.v4.media.session.a.j(list, "pigeonVar_list", 0, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng"));
        }

        private Companion() {
        }
    }

    public PlatformCameraUpdateNewLatLng(PlatformLatLng latLng) {
        kotlin.jvm.internal.l.f(latLng, "latLng");
        this.latLng = latLng;
    }

    public static /* synthetic */ PlatformCameraUpdateNewLatLng copy$default(PlatformCameraUpdateNewLatLng platformCameraUpdateNewLatLng, PlatformLatLng platformLatLng, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            platformLatLng = platformCameraUpdateNewLatLng.latLng;
        }
        return platformCameraUpdateNewLatLng.copy(platformLatLng);
    }

    public final PlatformLatLng component1() {
        return this.latLng;
    }

    public final PlatformCameraUpdateNewLatLng copy(PlatformLatLng latLng) {
        kotlin.jvm.internal.l.f(latLng, "latLng");
        return new PlatformCameraUpdateNewLatLng(latLng);
    }

    public boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(PlatformCameraUpdateNewLatLng.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return MessagesPigeonUtils.INSTANCE.deepEquals(this.latLng, ((PlatformCameraUpdateNewLatLng) obj).latLng);
    }

    public final PlatformLatLng getLatLng() {
        return this.latLng;
    }

    public int hashCode() {
        return (PlatformCameraUpdateNewLatLng.class.hashCode() * 31) + MessagesPigeonUtils.INSTANCE.deepHash(this.latLng);
    }

    public final List<Object> toList() {
        return G4.l.e(this.latLng);
    }

    public String toString() {
        return "PlatformCameraUpdateNewLatLng(latLng=" + this.latLng + ")";
    }
}
