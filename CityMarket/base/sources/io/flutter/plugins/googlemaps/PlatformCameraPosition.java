package io.flutter.plugins.googlemaps;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Messages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0011J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0015\u001a\u00020\u0016H\u0096\u0080\u0004J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J1\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001f"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformCameraPosition;", "", "bearing", "", "target", "Lio/flutter/plugins/googlemaps/PlatformLatLng;", "tilt", "zoom", "<init>", "(DLio/flutter/plugins/googlemaps/PlatformLatLng;DD)V", "getBearing", "()D", "getTarget", "()Lio/flutter/plugins/googlemaps/PlatformLatLng;", "getTilt", "getZoom", "toList", "", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "component4", "copy", "toString", "", "Companion", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlatformCameraPosition {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final double bearing;

    @NotNull
    private final PlatformLatLng target;
    private final double tilt;
    private final double zoom;

    /* JADX INFO: compiled from: Messages.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\b"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformCameraPosition$Companion;", "", "<init>", "()V", "fromList", "Lio/flutter/plugins/googlemaps/PlatformCameraPosition;", "pigeonVar_list", "", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PlatformCameraPosition fromList(@NotNull List<? extends Object> pigeonVar_list) {
            double dDoubleValue = ((Double) androidx.camera.camera2.pipe.internal.j.j(pigeonVar_list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.Double")).doubleValue();
            Object obj = pigeonVar_list.get(1);
            Intrinsics.d(obj, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
            PlatformLatLng platformLatLng = (PlatformLatLng) obj;
            Object obj2 = pigeonVar_list.get(2);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.Double");
            double dDoubleValue2 = ((Double) obj2).doubleValue();
            Object obj3 = pigeonVar_list.get(3);
            Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.Double");
            return new PlatformCameraPosition(dDoubleValue, platformLatLng, dDoubleValue2, ((Double) obj3).doubleValue());
        }
    }

    public PlatformCameraPosition(double d10, @NotNull PlatformLatLng target, double d11, double d12) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.bearing = d10;
        this.target = target;
        this.tilt = d11;
        this.zoom = d12;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final double getBearing() {
        return this.bearing;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PlatformLatLng getTarget() {
        return this.target;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final double getTilt() {
        return this.tilt;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final double getZoom() {
        return this.zoom;
    }

    @NotNull
    public final PlatformCameraPosition copy(double bearing, @NotNull PlatformLatLng target, double tilt, double zoom) {
        Intrinsics.checkNotNullParameter(target, "target");
        return new PlatformCameraPosition(bearing, target, tilt, zoom);
    }

    public boolean equals(@Nullable Object other) {
        if (other == null || !other.getClass().equals(PlatformCameraPosition.class)) {
            return false;
        }
        if (this == other) {
            return true;
        }
        PlatformCameraPosition platformCameraPosition = (PlatformCameraPosition) other;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return messagesPigeonUtils.deepEquals(Double.valueOf(this.bearing), Double.valueOf(platformCameraPosition.bearing)) && messagesPigeonUtils.deepEquals(this.target, platformCameraPosition.target) && messagesPigeonUtils.deepEquals(Double.valueOf(this.tilt), Double.valueOf(platformCameraPosition.tilt)) && messagesPigeonUtils.deepEquals(Double.valueOf(this.zoom), Double.valueOf(platformCameraPosition.zoom));
    }

    public final double getBearing() {
        return this.bearing;
    }

    @NotNull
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
        int iHashCode = PlatformCameraPosition.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((((iHashCode + messagesPigeonUtils.deepHash(Double.valueOf(this.bearing))) * 31) + messagesPigeonUtils.deepHash(this.target)) * 31) + messagesPigeonUtils.deepHash(Double.valueOf(this.tilt))) * 31) + messagesPigeonUtils.deepHash(Double.valueOf(this.zoom));
    }

    @NotNull
    public final List<Object> toList() {
        return p174kotlin.collections.p.g(Double.valueOf(this.bearing), this.target, Double.valueOf(this.tilt), Double.valueOf(this.zoom));
    }

    @NotNull
    public String toString() {
        return "PlatformCameraPosition(bearing=" + this.bearing + ", target=" + this.target + ", tilt=" + this.tilt + ", zoom=" + this.zoom + ")";
    }
}
