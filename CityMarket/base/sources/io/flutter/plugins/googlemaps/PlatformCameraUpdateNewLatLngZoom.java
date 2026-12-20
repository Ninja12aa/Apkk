package io.flutter.plugins.googlemaps;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Messages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0007\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\rJ\u0014\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0011\u001a\u00020\u0012H\u0096\u0080\u0004J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0019"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformCameraUpdateNewLatLngZoom;", "", "latLng", "Lio/flutter/plugins/googlemaps/PlatformLatLng;", "zoom", "", "<init>", "(Lio/flutter/plugins/googlemaps/PlatformLatLng;D)V", "getLatLng", "()Lio/flutter/plugins/googlemaps/PlatformLatLng;", "getZoom", "()D", "toList", "", "equals", "", "other", "hashCode", "", "component1", "component2", "copy", "toString", "", "Companion", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlatformCameraUpdateNewLatLngZoom {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final PlatformLatLng latLng;
    private final double zoom;

    /* JADX INFO: compiled from: Messages.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\b"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformCameraUpdateNewLatLngZoom$Companion;", "", "<init>", "()V", "fromList", "Lio/flutter/plugins/googlemaps/PlatformCameraUpdateNewLatLngZoom;", "pigeonVar_list", "", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PlatformCameraUpdateNewLatLngZoom fromList(@NotNull List<? extends Object> pigeonVar_list) {
            PlatformLatLng platformLatLng = (PlatformLatLng) androidx.camera.camera2.pipe.internal.j.j(pigeonVar_list, "pigeonVar_list", 0, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
            Object obj = pigeonVar_list.get(1);
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.Double");
            return new PlatformCameraUpdateNewLatLngZoom(platformLatLng, ((Double) obj).doubleValue());
        }
    }

    public PlatformCameraUpdateNewLatLngZoom(@NotNull PlatformLatLng latLng, double d10) {
        Intrinsics.checkNotNullParameter(latLng, "latLng");
        this.latLng = latLng;
        this.zoom = d10;
    }

    public static /* synthetic */ PlatformCameraUpdateNewLatLngZoom copy$default(PlatformCameraUpdateNewLatLngZoom platformCameraUpdateNewLatLngZoom, PlatformLatLng platformLatLng, double d10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            platformLatLng = platformCameraUpdateNewLatLngZoom.latLng;
        }
        if ((i10 & 2) != 0) {
            d10 = platformCameraUpdateNewLatLngZoom.zoom;
        }
        return platformCameraUpdateNewLatLngZoom.copy(platformLatLng, d10);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PlatformLatLng getLatLng() {
        return this.latLng;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final double getZoom() {
        return this.zoom;
    }

    @NotNull
    public final PlatformCameraUpdateNewLatLngZoom copy(@NotNull PlatformLatLng latLng, double zoom) {
        Intrinsics.checkNotNullParameter(latLng, "latLng");
        return new PlatformCameraUpdateNewLatLngZoom(latLng, zoom);
    }

    public boolean equals(@Nullable Object other) {
        if (other == null || !other.getClass().equals(PlatformCameraUpdateNewLatLngZoom.class)) {
            return false;
        }
        if (this == other) {
            return true;
        }
        PlatformCameraUpdateNewLatLngZoom platformCameraUpdateNewLatLngZoom = (PlatformCameraUpdateNewLatLngZoom) other;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return messagesPigeonUtils.deepEquals(this.latLng, platformCameraUpdateNewLatLngZoom.latLng) && messagesPigeonUtils.deepEquals(Double.valueOf(this.zoom), Double.valueOf(platformCameraUpdateNewLatLngZoom.zoom));
    }

    @NotNull
    public final PlatformLatLng getLatLng() {
        return this.latLng;
    }

    public final double getZoom() {
        return this.zoom;
    }

    public int hashCode() {
        int iHashCode = PlatformCameraUpdateNewLatLngZoom.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((iHashCode + messagesPigeonUtils.deepHash(this.latLng)) * 31) + messagesPigeonUtils.deepHash(Double.valueOf(this.zoom));
    }

    @NotNull
    public final List<Object> toList() {
        return p174kotlin.collections.p.g(this.latLng, Double.valueOf(this.zoom));
    }

    @NotNull
    public String toString() {
        return "PlatformCameraUpdateNewLatLngZoom(latLng=" + this.latLng + ", zoom=" + this.zoom + ")";
    }
}
