package io.flutter.plugins.googlemaps;

import java.util.List;

/* loaded from: classes.dex */
public final class PlatformCameraUpdate {
    public static final Companion Companion = new Companion(null);
    private final Object cameraUpdate;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformCameraUpdate fromList(List<? extends Object> list) {
            return new PlatformCameraUpdate(android.support.v4.media.session.a.j(list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.Any"));
        }

        private Companion() {
        }
    }

    public PlatformCameraUpdate(Object cameraUpdate) {
        kotlin.jvm.internal.l.f(cameraUpdate, "cameraUpdate");
        this.cameraUpdate = cameraUpdate;
    }

    public static /* synthetic */ PlatformCameraUpdate copy$default(PlatformCameraUpdate platformCameraUpdate, Object obj, int i5, Object obj2) {
        if ((i5 & 1) != 0) {
            obj = platformCameraUpdate.cameraUpdate;
        }
        return platformCameraUpdate.copy(obj);
    }

    public final Object component1() {
        return this.cameraUpdate;
    }

    public final PlatformCameraUpdate copy(Object cameraUpdate) {
        kotlin.jvm.internal.l.f(cameraUpdate, "cameraUpdate");
        return new PlatformCameraUpdate(cameraUpdate);
    }

    public boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(PlatformCameraUpdate.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return MessagesPigeonUtils.INSTANCE.deepEquals(this.cameraUpdate, ((PlatformCameraUpdate) obj).cameraUpdate);
    }

    public final Object getCameraUpdate() {
        return this.cameraUpdate;
    }

    public int hashCode() {
        return (PlatformCameraUpdate.class.hashCode() * 31) + MessagesPigeonUtils.INSTANCE.deepHash(this.cameraUpdate);
    }

    public final List<Object> toList() {
        return G4.l.e(this.cameraUpdate);
    }

    public String toString() {
        return "PlatformCameraUpdate(cameraUpdate=" + this.cameraUpdate + ")";
    }
}
