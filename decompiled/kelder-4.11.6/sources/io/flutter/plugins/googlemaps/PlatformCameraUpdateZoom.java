package io.flutter.plugins.googlemaps;

import java.util.List;

/* loaded from: classes.dex */
public final class PlatformCameraUpdateZoom {
    public static final Companion Companion = new Companion(null);
    private final boolean out;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformCameraUpdateZoom fromList(List<? extends Object> list) {
            return new PlatformCameraUpdateZoom(((Boolean) android.support.v4.media.session.a.j(list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.Boolean")).booleanValue());
        }

        private Companion() {
        }
    }

    public PlatformCameraUpdateZoom(boolean z2) {
        this.out = z2;
    }

    public static /* synthetic */ PlatformCameraUpdateZoom copy$default(PlatformCameraUpdateZoom platformCameraUpdateZoom, boolean z2, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            z2 = platformCameraUpdateZoom.out;
        }
        return platformCameraUpdateZoom.copy(z2);
    }

    public final boolean component1() {
        return this.out;
    }

    public final PlatformCameraUpdateZoom copy(boolean z2) {
        return new PlatformCameraUpdateZoom(z2);
    }

    public boolean equals(Object obj) {
        if (obj == null || !obj.getClass().equals(PlatformCameraUpdateZoom.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return MessagesPigeonUtils.INSTANCE.deepEquals(Boolean.valueOf(this.out), Boolean.valueOf(((PlatformCameraUpdateZoom) obj).out));
    }

    public final boolean getOut() {
        return this.out;
    }

    public int hashCode() {
        return (PlatformCameraUpdateZoom.class.hashCode() * 31) + MessagesPigeonUtils.INSTANCE.deepHash(Boolean.valueOf(this.out));
    }

    public final List<Object> toList() {
        return G4.l.e(Boolean.valueOf(this.out));
    }

    public String toString() {
        return "PlatformCameraUpdateZoom(out=" + this.out + ")";
    }
}
