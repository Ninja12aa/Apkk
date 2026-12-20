package io.flutter.plugins.googlemaps;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Messages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\b\u0018\u0000  2\u00020\u0001:\u0001 B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\tJ\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010\u0018\u001a\u00020\u0019H\u0096\u0080\u0004J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J7\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0001J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformCluster;", "", "clusterManagerId", "", "position", "Lio/flutter/plugins/googlemaps/PlatformLatLng;", "bounds", "Lio/flutter/plugins/googlemaps/PlatformLatLngBounds;", "markerIds", "", "<init>", "(Ljava/lang/String;Lio/flutter/plugins/googlemaps/PlatformLatLng;Lio/flutter/plugins/googlemaps/PlatformLatLngBounds;Ljava/util/List;)V", "getClusterManagerId", "()Ljava/lang/String;", "getPosition", "()Lio/flutter/plugins/googlemaps/PlatformLatLng;", "getBounds", "()Lio/flutter/plugins/googlemaps/PlatformLatLngBounds;", "getMarkerIds", "()Ljava/util/List;", "toList", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "component4", "copy", "toString", "Companion", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlatformCluster {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final PlatformLatLngBounds bounds;

    @NotNull
    private final String clusterManagerId;

    @NotNull
    private final List<String> markerIds;

    @NotNull
    private final PlatformLatLng position;

    /* JADX INFO: compiled from: Messages.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\b"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformCluster$Companion;", "", "<init>", "()V", "fromList", "Lio/flutter/plugins/googlemaps/PlatformCluster;", "pigeonVar_list", "", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PlatformCluster fromList(@NotNull List<? extends Object> pigeonVar_list) {
            String str = (String) androidx.camera.camera2.pipe.internal.j.j(pigeonVar_list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.String");
            Object obj = pigeonVar_list.get(1);
            Intrinsics.d(obj, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
            Object obj2 = pigeonVar_list.get(2);
            Intrinsics.d(obj2, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLngBounds");
            Object obj3 = pigeonVar_list.get(3);
            Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
            return new PlatformCluster(str, (PlatformLatLng) obj, (PlatformLatLngBounds) obj2, (List) obj3);
        }
    }

    public PlatformCluster(@NotNull String clusterManagerId, @NotNull PlatformLatLng position, @NotNull PlatformLatLngBounds bounds, @NotNull List<String> markerIds) {
        Intrinsics.checkNotNullParameter(clusterManagerId, "clusterManagerId");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        Intrinsics.checkNotNullParameter(markerIds, "markerIds");
        this.clusterManagerId = clusterManagerId;
        this.position = position;
        this.bounds = bounds;
        this.markerIds = markerIds;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlatformCluster copy$default(PlatformCluster platformCluster, String str, PlatformLatLng platformLatLng, PlatformLatLngBounds platformLatLngBounds, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = platformCluster.clusterManagerId;
        }
        if ((i10 & 2) != 0) {
            platformLatLng = platformCluster.position;
        }
        if ((i10 & 4) != 0) {
            platformLatLngBounds = platformCluster.bounds;
        }
        if ((i10 & 8) != 0) {
            list = platformCluster.markerIds;
        }
        return platformCluster.copy(str, platformLatLng, platformLatLngBounds, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getClusterManagerId() {
        return this.clusterManagerId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PlatformLatLng getPosition() {
        return this.position;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PlatformLatLngBounds getBounds() {
        return this.bounds;
    }

    @NotNull
    public final List<String> component4() {
        return this.markerIds;
    }

    @NotNull
    public final PlatformCluster copy(@NotNull String clusterManagerId, @NotNull PlatformLatLng position, @NotNull PlatformLatLngBounds bounds, @NotNull List<String> markerIds) {
        Intrinsics.checkNotNullParameter(clusterManagerId, "clusterManagerId");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        Intrinsics.checkNotNullParameter(markerIds, "markerIds");
        return new PlatformCluster(clusterManagerId, position, bounds, markerIds);
    }

    public boolean equals(@Nullable Object other) {
        if (other == null || !other.getClass().equals(PlatformCluster.class)) {
            return false;
        }
        if (this == other) {
            return true;
        }
        PlatformCluster platformCluster = (PlatformCluster) other;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return messagesPigeonUtils.deepEquals(this.clusterManagerId, platformCluster.clusterManagerId) && messagesPigeonUtils.deepEquals(this.position, platformCluster.position) && messagesPigeonUtils.deepEquals(this.bounds, platformCluster.bounds) && messagesPigeonUtils.deepEquals(this.markerIds, platformCluster.markerIds);
    }

    @NotNull
    public final PlatformLatLngBounds getBounds() {
        return this.bounds;
    }

    @NotNull
    public final String getClusterManagerId() {
        return this.clusterManagerId;
    }

    @NotNull
    public final List<String> getMarkerIds() {
        return this.markerIds;
    }

    @NotNull
    public final PlatformLatLng getPosition() {
        return this.position;
    }

    public int hashCode() {
        int iHashCode = PlatformCluster.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((((iHashCode + messagesPigeonUtils.deepHash(this.clusterManagerId)) * 31) + messagesPigeonUtils.deepHash(this.position)) * 31) + messagesPigeonUtils.deepHash(this.bounds)) * 31) + messagesPigeonUtils.deepHash(this.markerIds);
    }

    @NotNull
    public final List<Object> toList() {
        return p174kotlin.collections.p.g(this.clusterManagerId, this.position, this.bounds, this.markerIds);
    }

    @NotNull
    public String toString() {
        return "PlatformCluster(clusterManagerId=" + this.clusterManagerId + ", position=" + this.position + ", bounds=" + this.bounds + ", markerIds=" + this.markerIds + ")";
    }
}
