package io.flutter.plugins.googlemaps;

import java.util.List;

/* loaded from: classes.dex */
public final class PlatformCameraTargetBounds {
    public static final Companion Companion = new Companion(null);
    private final PlatformLatLngBounds bounds;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformCameraTargetBounds fromList(List<? extends Object> pigeonVar_list) {
            kotlin.jvm.internal.l.f(pigeonVar_list, "pigeonVar_list");
            return new PlatformCameraTargetBounds((PlatformLatLngBounds) pigeonVar_list.get(0));
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PlatformCameraTargetBounds() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ PlatformCameraTargetBounds copy$default(PlatformCameraTargetBounds platformCameraTargetBounds, PlatformLatLngBounds platformLatLngBounds, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            platformLatLngBounds = platformCameraTargetBounds.bounds;
        }
        return platformCameraTargetBounds.copy(platformLatLngBounds);
    }

    public final PlatformLatLngBounds component1() {
        return this.bounds;
    }

    public final PlatformCameraTargetBounds copy(PlatformLatLngBounds platformLatLngBounds) {
        return new PlatformCameraTargetBounds(platformLatLngBounds);
    }

    public boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(PlatformCameraTargetBounds.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return MessagesPigeonUtils.INSTANCE.deepEquals(this.bounds, ((PlatformCameraTargetBounds) obj).bounds);
    }

    public final PlatformLatLngBounds getBounds() {
        return this.bounds;
    }

    public int hashCode() {
        return (PlatformCameraTargetBounds.class.hashCode() * 31) + MessagesPigeonUtils.INSTANCE.deepHash(this.bounds);
    }

    public final List<Object> toList() {
        return G4.l.e(this.bounds);
    }

    public String toString() {
        return "PlatformCameraTargetBounds(bounds=" + this.bounds + ")";
    }

    public PlatformCameraTargetBounds(PlatformLatLngBounds platformLatLngBounds) {
        this.bounds = platformLatLngBounds;
    }

    public /* synthetic */ PlatformCameraTargetBounds(PlatformLatLngBounds platformLatLngBounds, int i5, kotlin.jvm.internal.f fVar) {
        this((i5 & 1) != 0 ? null : platformLatLngBounds);
    }
}
