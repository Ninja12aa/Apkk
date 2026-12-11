package io.flutter.plugins.googlemaps;

import java.util.List;

/* loaded from: classes.dex */
public final class PlatformCluster {
    public static final Companion Companion = new Companion(null);
    private final PlatformLatLngBounds bounds;
    private final String clusterManagerId;
    private final List<String> markerIds;
    private final PlatformLatLng position;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformCluster fromList(List<? extends Object> list) {
            String str = (String) android.support.v4.media.session.a.j(list, "pigeonVar_list", 0, "null cannot be cast to non-null type kotlin.String");
            Object obj = list.get(1);
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLng");
            Object obj2 = list.get(2);
            kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformLatLngBounds");
            Object obj3 = list.get(3);
            kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
            return new PlatformCluster(str, (PlatformLatLng) obj, (PlatformLatLngBounds) obj2, (List) obj3);
        }

        private Companion() {
        }
    }

    public PlatformCluster(String clusterManagerId, PlatformLatLng position, PlatformLatLngBounds bounds, List<String> markerIds) {
        kotlin.jvm.internal.l.f(clusterManagerId, "clusterManagerId");
        kotlin.jvm.internal.l.f(position, "position");
        kotlin.jvm.internal.l.f(bounds, "bounds");
        kotlin.jvm.internal.l.f(markerIds, "markerIds");
        this.clusterManagerId = clusterManagerId;
        this.position = position;
        this.bounds = bounds;
        this.markerIds = markerIds;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlatformCluster copy$default(PlatformCluster platformCluster, String str, PlatformLatLng platformLatLng, PlatformLatLngBounds platformLatLngBounds, List list, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = platformCluster.clusterManagerId;
        }
        if ((i5 & 2) != 0) {
            platformLatLng = platformCluster.position;
        }
        if ((i5 & 4) != 0) {
            platformLatLngBounds = platformCluster.bounds;
        }
        if ((i5 & 8) != 0) {
            list = platformCluster.markerIds;
        }
        return platformCluster.copy(str, platformLatLng, platformLatLngBounds, list);
    }

    public final String component1() {
        return this.clusterManagerId;
    }

    public final PlatformLatLng component2() {
        return this.position;
    }

    public final PlatformLatLngBounds component3() {
        return this.bounds;
    }

    public final List<String> component4() {
        return this.markerIds;
    }

    public final PlatformCluster copy(String clusterManagerId, PlatformLatLng position, PlatformLatLngBounds bounds, List<String> markerIds) {
        kotlin.jvm.internal.l.f(clusterManagerId, "clusterManagerId");
        kotlin.jvm.internal.l.f(position, "position");
        kotlin.jvm.internal.l.f(bounds, "bounds");
        kotlin.jvm.internal.l.f(markerIds, "markerIds");
        return new PlatformCluster(clusterManagerId, position, bounds, markerIds);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(PlatformCluster.class)) {
            if (this == obj) {
                return true;
            }
            PlatformCluster platformCluster = (PlatformCluster) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(this.clusterManagerId, platformCluster.clusterManagerId) && messagesPigeonUtils.deepEquals(this.position, platformCluster.position) && messagesPigeonUtils.deepEquals(this.bounds, platformCluster.bounds) && messagesPigeonUtils.deepEquals(this.markerIds, platformCluster.markerIds)) {
                return true;
            }
        }
        return false;
    }

    public final PlatformLatLngBounds getBounds() {
        return this.bounds;
    }

    public final String getClusterManagerId() {
        return this.clusterManagerId;
    }

    public final List<String> getMarkerIds() {
        return this.markerIds;
    }

    public final PlatformLatLng getPosition() {
        return this.position;
    }

    public int hashCode() {
        int hashCode = PlatformCluster.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((((hashCode + messagesPigeonUtils.deepHash(this.clusterManagerId)) * 31) + messagesPigeonUtils.deepHash(this.position)) * 31) + messagesPigeonUtils.deepHash(this.bounds)) * 31) + messagesPigeonUtils.deepHash(this.markerIds);
    }

    public final List<Object> toList() {
        return G4.l.f(this.clusterManagerId, this.position, this.bounds, this.markerIds);
    }

    public String toString() {
        return "PlatformCluster(clusterManagerId=" + this.clusterManagerId + ", position=" + this.position + ", bounds=" + this.bounds + ", markerIds=" + this.markerIds + ")";
    }
}
