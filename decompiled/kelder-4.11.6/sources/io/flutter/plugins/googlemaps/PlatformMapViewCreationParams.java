package io.flutter.plugins.googlemaps;

import java.util.List;

/* loaded from: classes.dex */
public final class PlatformMapViewCreationParams {
    public static final Companion Companion = new Companion(null);
    private final PlatformCameraPosition initialCameraPosition;
    private final List<PlatformCircle> initialCircles;
    private final List<PlatformClusterManager> initialClusterManagers;
    private final List<PlatformGroundOverlay> initialGroundOverlays;
    private final List<PlatformHeatmap> initialHeatmaps;
    private final List<PlatformMarker> initialMarkers;
    private final List<PlatformPolygon> initialPolygons;
    private final List<PlatformPolyline> initialPolylines;
    private final List<PlatformTileOverlay> initialTileOverlays;
    private final PlatformMapConfiguration mapConfiguration;

    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final PlatformMapViewCreationParams fromList(List<? extends Object> list) {
            PlatformCameraPosition platformCameraPosition = (PlatformCameraPosition) android.support.v4.media.session.a.j(list, "pigeonVar_list", 0, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraPosition");
            Object obj = list.get(1);
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformMapConfiguration");
            PlatformMapConfiguration platformMapConfiguration = (PlatformMapConfiguration) obj;
            Object obj2 = list.get(2);
            kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
            List list2 = (List) obj2;
            Object obj3 = list.get(3);
            kotlin.jvm.internal.l.d(obj3, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
            List list3 = (List) obj3;
            Object obj4 = list.get(4);
            kotlin.jvm.internal.l.d(obj4, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
            List list4 = (List) obj4;
            Object obj5 = list.get(5);
            kotlin.jvm.internal.l.d(obj5, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
            List list5 = (List) obj5;
            Object obj6 = list.get(6);
            kotlin.jvm.internal.l.d(obj6, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
            List list6 = (List) obj6;
            Object obj7 = list.get(7);
            kotlin.jvm.internal.l.d(obj7, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
            List list7 = (List) obj7;
            Object obj8 = list.get(8);
            kotlin.jvm.internal.l.d(obj8, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformClusterManager>");
            Object obj9 = list.get(9);
            kotlin.jvm.internal.l.d(obj9, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
            return new PlatformMapViewCreationParams(platformCameraPosition, platformMapConfiguration, list2, list3, list4, list5, list6, list7, (List) obj8, (List) obj9);
        }

        private Companion() {
        }
    }

    public PlatformMapViewCreationParams(PlatformCameraPosition initialCameraPosition, PlatformMapConfiguration mapConfiguration, List<PlatformCircle> initialCircles, List<PlatformMarker> initialMarkers, List<PlatformPolygon> initialPolygons, List<PlatformPolyline> initialPolylines, List<PlatformHeatmap> initialHeatmaps, List<PlatformTileOverlay> initialTileOverlays, List<PlatformClusterManager> initialClusterManagers, List<PlatformGroundOverlay> initialGroundOverlays) {
        kotlin.jvm.internal.l.f(initialCameraPosition, "initialCameraPosition");
        kotlin.jvm.internal.l.f(mapConfiguration, "mapConfiguration");
        kotlin.jvm.internal.l.f(initialCircles, "initialCircles");
        kotlin.jvm.internal.l.f(initialMarkers, "initialMarkers");
        kotlin.jvm.internal.l.f(initialPolygons, "initialPolygons");
        kotlin.jvm.internal.l.f(initialPolylines, "initialPolylines");
        kotlin.jvm.internal.l.f(initialHeatmaps, "initialHeatmaps");
        kotlin.jvm.internal.l.f(initialTileOverlays, "initialTileOverlays");
        kotlin.jvm.internal.l.f(initialClusterManagers, "initialClusterManagers");
        kotlin.jvm.internal.l.f(initialGroundOverlays, "initialGroundOverlays");
        this.initialCameraPosition = initialCameraPosition;
        this.mapConfiguration = mapConfiguration;
        this.initialCircles = initialCircles;
        this.initialMarkers = initialMarkers;
        this.initialPolygons = initialPolygons;
        this.initialPolylines = initialPolylines;
        this.initialHeatmaps = initialHeatmaps;
        this.initialTileOverlays = initialTileOverlays;
        this.initialClusterManagers = initialClusterManagers;
        this.initialGroundOverlays = initialGroundOverlays;
    }

    public static /* synthetic */ PlatformMapViewCreationParams copy$default(PlatformMapViewCreationParams platformMapViewCreationParams, PlatformCameraPosition platformCameraPosition, PlatformMapConfiguration platformMapConfiguration, List list, List list2, List list3, List list4, List list5, List list6, List list7, List list8, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            platformCameraPosition = platformMapViewCreationParams.initialCameraPosition;
        }
        if ((i5 & 2) != 0) {
            platformMapConfiguration = platformMapViewCreationParams.mapConfiguration;
        }
        if ((i5 & 4) != 0) {
            list = platformMapViewCreationParams.initialCircles;
        }
        if ((i5 & 8) != 0) {
            list2 = platformMapViewCreationParams.initialMarkers;
        }
        if ((i5 & 16) != 0) {
            list3 = platformMapViewCreationParams.initialPolygons;
        }
        if ((i5 & 32) != 0) {
            list4 = platformMapViewCreationParams.initialPolylines;
        }
        if ((i5 & 64) != 0) {
            list5 = platformMapViewCreationParams.initialHeatmaps;
        }
        if ((i5 & 128) != 0) {
            list6 = platformMapViewCreationParams.initialTileOverlays;
        }
        if ((i5 & 256) != 0) {
            list7 = platformMapViewCreationParams.initialClusterManagers;
        }
        if ((i5 & 512) != 0) {
            list8 = platformMapViewCreationParams.initialGroundOverlays;
        }
        List list9 = list7;
        List list10 = list8;
        List list11 = list5;
        List list12 = list6;
        List list13 = list3;
        List list14 = list4;
        return platformMapViewCreationParams.copy(platformCameraPosition, platformMapConfiguration, list, list2, list13, list14, list11, list12, list9, list10);
    }

    public final PlatformCameraPosition component1() {
        return this.initialCameraPosition;
    }

    public final List<PlatformGroundOverlay> component10() {
        return this.initialGroundOverlays;
    }

    public final PlatformMapConfiguration component2() {
        return this.mapConfiguration;
    }

    public final List<PlatformCircle> component3() {
        return this.initialCircles;
    }

    public final List<PlatformMarker> component4() {
        return this.initialMarkers;
    }

    public final List<PlatformPolygon> component5() {
        return this.initialPolygons;
    }

    public final List<PlatformPolyline> component6() {
        return this.initialPolylines;
    }

    public final List<PlatformHeatmap> component7() {
        return this.initialHeatmaps;
    }

    public final List<PlatformTileOverlay> component8() {
        return this.initialTileOverlays;
    }

    public final List<PlatformClusterManager> component9() {
        return this.initialClusterManagers;
    }

    public final PlatformMapViewCreationParams copy(PlatformCameraPosition initialCameraPosition, PlatformMapConfiguration mapConfiguration, List<PlatformCircle> initialCircles, List<PlatformMarker> initialMarkers, List<PlatformPolygon> initialPolygons, List<PlatformPolyline> initialPolylines, List<PlatformHeatmap> initialHeatmaps, List<PlatformTileOverlay> initialTileOverlays, List<PlatformClusterManager> initialClusterManagers, List<PlatformGroundOverlay> initialGroundOverlays) {
        kotlin.jvm.internal.l.f(initialCameraPosition, "initialCameraPosition");
        kotlin.jvm.internal.l.f(mapConfiguration, "mapConfiguration");
        kotlin.jvm.internal.l.f(initialCircles, "initialCircles");
        kotlin.jvm.internal.l.f(initialMarkers, "initialMarkers");
        kotlin.jvm.internal.l.f(initialPolygons, "initialPolygons");
        kotlin.jvm.internal.l.f(initialPolylines, "initialPolylines");
        kotlin.jvm.internal.l.f(initialHeatmaps, "initialHeatmaps");
        kotlin.jvm.internal.l.f(initialTileOverlays, "initialTileOverlays");
        kotlin.jvm.internal.l.f(initialClusterManagers, "initialClusterManagers");
        kotlin.jvm.internal.l.f(initialGroundOverlays, "initialGroundOverlays");
        return new PlatformMapViewCreationParams(initialCameraPosition, mapConfiguration, initialCircles, initialMarkers, initialPolygons, initialPolylines, initialHeatmaps, initialTileOverlays, initialClusterManagers, initialGroundOverlays);
    }

    public boolean equals(Object obj) {
        if (obj != null && obj.getClass().equals(PlatformMapViewCreationParams.class)) {
            if (this == obj) {
                return true;
            }
            PlatformMapViewCreationParams platformMapViewCreationParams = (PlatformMapViewCreationParams) obj;
            MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
            if (messagesPigeonUtils.deepEquals(this.initialCameraPosition, platformMapViewCreationParams.initialCameraPosition) && messagesPigeonUtils.deepEquals(this.mapConfiguration, platformMapViewCreationParams.mapConfiguration) && messagesPigeonUtils.deepEquals(this.initialCircles, platformMapViewCreationParams.initialCircles) && messagesPigeonUtils.deepEquals(this.initialMarkers, platformMapViewCreationParams.initialMarkers) && messagesPigeonUtils.deepEquals(this.initialPolygons, platformMapViewCreationParams.initialPolygons) && messagesPigeonUtils.deepEquals(this.initialPolylines, platformMapViewCreationParams.initialPolylines) && messagesPigeonUtils.deepEquals(this.initialHeatmaps, platformMapViewCreationParams.initialHeatmaps) && messagesPigeonUtils.deepEquals(this.initialTileOverlays, platformMapViewCreationParams.initialTileOverlays) && messagesPigeonUtils.deepEquals(this.initialClusterManagers, platformMapViewCreationParams.initialClusterManagers) && messagesPigeonUtils.deepEquals(this.initialGroundOverlays, platformMapViewCreationParams.initialGroundOverlays)) {
                return true;
            }
        }
        return false;
    }

    public final PlatformCameraPosition getInitialCameraPosition() {
        return this.initialCameraPosition;
    }

    public final List<PlatformCircle> getInitialCircles() {
        return this.initialCircles;
    }

    public final List<PlatformClusterManager> getInitialClusterManagers() {
        return this.initialClusterManagers;
    }

    public final List<PlatformGroundOverlay> getInitialGroundOverlays() {
        return this.initialGroundOverlays;
    }

    public final List<PlatformHeatmap> getInitialHeatmaps() {
        return this.initialHeatmaps;
    }

    public final List<PlatformMarker> getInitialMarkers() {
        return this.initialMarkers;
    }

    public final List<PlatformPolygon> getInitialPolygons() {
        return this.initialPolygons;
    }

    public final List<PlatformPolyline> getInitialPolylines() {
        return this.initialPolylines;
    }

    public final List<PlatformTileOverlay> getInitialTileOverlays() {
        return this.initialTileOverlays;
    }

    public final PlatformMapConfiguration getMapConfiguration() {
        return this.mapConfiguration;
    }

    public int hashCode() {
        int hashCode = PlatformMapViewCreationParams.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((((((((((((((((hashCode + messagesPigeonUtils.deepHash(this.initialCameraPosition)) * 31) + messagesPigeonUtils.deepHash(this.mapConfiguration)) * 31) + messagesPigeonUtils.deepHash(this.initialCircles)) * 31) + messagesPigeonUtils.deepHash(this.initialMarkers)) * 31) + messagesPigeonUtils.deepHash(this.initialPolygons)) * 31) + messagesPigeonUtils.deepHash(this.initialPolylines)) * 31) + messagesPigeonUtils.deepHash(this.initialHeatmaps)) * 31) + messagesPigeonUtils.deepHash(this.initialTileOverlays)) * 31) + messagesPigeonUtils.deepHash(this.initialClusterManagers)) * 31) + messagesPigeonUtils.deepHash(this.initialGroundOverlays);
    }

    public final List<Object> toList() {
        return G4.l.f(this.initialCameraPosition, this.mapConfiguration, this.initialCircles, this.initialMarkers, this.initialPolygons, this.initialPolylines, this.initialHeatmaps, this.initialTileOverlays, this.initialClusterManagers, this.initialGroundOverlays);
    }

    public String toString() {
        return "PlatformMapViewCreationParams(initialCameraPosition=" + this.initialCameraPosition + ", mapConfiguration=" + this.mapConfiguration + ", initialCircles=" + this.initialCircles + ", initialMarkers=" + this.initialMarkers + ", initialPolygons=" + this.initialPolygons + ", initialPolylines=" + this.initialPolylines + ", initialHeatmaps=" + this.initialHeatmaps + ", initialTileOverlays=" + this.initialTileOverlays + ", initialClusterManagers=" + this.initialClusterManagers + ", initialGroundOverlays=" + this.initialGroundOverlays + ")";
    }
}
