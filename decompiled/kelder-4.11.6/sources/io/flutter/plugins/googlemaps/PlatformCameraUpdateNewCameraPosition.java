package io.flutter.plugins.googlemaps;

import java.util.List;

/* loaded from: classes.dex */
public final class PlatformCameraUpdateNewCameraPosition {
    public static final Companion Companion = new Companion(null);
    private final PlatformCameraPosition cameraPosition;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformCameraUpdateNewCameraPosition fromList(List<? extends Object> list) {
            return new PlatformCameraUpdateNewCameraPosition((PlatformCameraPosition) android.support.v4.media.session.a.j(list, "pigeonVar_list", 0, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraPosition"));
        }

        private Companion() {
        }
    }

    public PlatformCameraUpdateNewCameraPosition(PlatformCameraPosition cameraPosition) {
        kotlin.jvm.internal.l.f(cameraPosition, "cameraPosition");
        this.cameraPosition = cameraPosition;
    }

    public static /* synthetic */ PlatformCameraUpdateNewCameraPosition copy$default(PlatformCameraUpdateNewCameraPosition platformCameraUpdateNewCameraPosition, PlatformCameraPosition platformCameraPosition, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            platformCameraPosition = platformCameraUpdateNewCameraPosition.cameraPosition;
        }
        return platformCameraUpdateNewCameraPosition.copy(platformCameraPosition);
    }

    public final PlatformCameraPosition component1() {
        return this.cameraPosition;
    }

    public final PlatformCameraUpdateNewCameraPosition copy(PlatformCameraPosition cameraPosition) {
        kotlin.jvm.internal.l.f(cameraPosition, "cameraPosition");
        return new PlatformCameraUpdateNewCameraPosition(cameraPosition);
    }

    public boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(PlatformCameraUpdateNewCameraPosition.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return MessagesPigeonUtils.INSTANCE.deepEquals(this.cameraPosition, ((PlatformCameraUpdateNewCameraPosition) obj).cameraPosition);
    }

    public final PlatformCameraPosition getCameraPosition() {
        return this.cameraPosition;
    }

    public int hashCode() {
        return (PlatformCameraUpdateNewCameraPosition.class.hashCode() * 31) + MessagesPigeonUtils.INSTANCE.deepHash(this.cameraPosition);
    }

    public final List<Object> toList() {
        return G4.l.e(this.cameraPosition);
    }

    public String toString() {
        return "PlatformCameraUpdateNewCameraPosition(cameraPosition=" + this.cameraPosition + ")";
    }
}
