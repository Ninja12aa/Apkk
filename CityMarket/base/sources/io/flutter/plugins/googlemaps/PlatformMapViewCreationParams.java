package io.flutter.plugins.googlemaps;

import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p174kotlin.Metadata;
import p174kotlin.jvm.internal.DefaultConstructorMarker;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Messages.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 92\u00020\u0001:\u00019B\u0087\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0007\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0007\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0007\u0012\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u000e\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007J\u0014\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\n\u0010*\u001a\u00020+H\u0096\u0080\u0004J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\u000f\u0010.\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u0010/\u001a\b\u0012\u0004\u0012\u00020\n0\u0007HÆ\u0003J\u000f\u00100\u001a\b\u0012\u0004\u0012\u00020\f0\u0007HÆ\u0003J\u000f\u00101\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007HÆ\u0003J\u000f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00100\u0007HÆ\u0003J\u000f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00120\u0007HÆ\u0003J\u000f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00140\u0007HÆ\u0003J\u000f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00160\u0007HÆ\u0003J\u009d\u0001\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00072\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00072\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u00072\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u00072\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0007HÆ\u0001J\n\u00107\u001a\u000208HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001eR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0007¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0007¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001eR\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u0007¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001eR\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u0007¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001eR\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0007¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001e¨\u0006:"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformMapViewCreationParams;", "", "initialCameraPosition", "Lio/flutter/plugins/googlemaps/PlatformCameraPosition;", "mapConfiguration", "Lio/flutter/plugins/googlemaps/PlatformMapConfiguration;", "initialCircles", "", "Lio/flutter/plugins/googlemaps/PlatformCircle;", "initialMarkers", "Lio/flutter/plugins/googlemaps/PlatformMarker;", "initialPolygons", "Lio/flutter/plugins/googlemaps/PlatformPolygon;", "initialPolylines", "Lio/flutter/plugins/googlemaps/PlatformPolyline;", "initialHeatmaps", "Lio/flutter/plugins/googlemaps/PlatformHeatmap;", "initialTileOverlays", "Lio/flutter/plugins/googlemaps/PlatformTileOverlay;", "initialClusterManagers", "Lio/flutter/plugins/googlemaps/PlatformClusterManager;", "initialGroundOverlays", "Lio/flutter/plugins/googlemaps/PlatformGroundOverlay;", "<init>", "(Lio/flutter/plugins/googlemaps/PlatformCameraPosition;Lio/flutter/plugins/googlemaps/PlatformMapConfiguration;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getInitialCameraPosition", "()Lio/flutter/plugins/googlemaps/PlatformCameraPosition;", "getMapConfiguration", "()Lio/flutter/plugins/googlemaps/PlatformMapConfiguration;", "getInitialCircles", "()Ljava/util/List;", "getInitialMarkers", "getInitialPolygons", "getInitialPolylines", "getInitialHeatmaps", "getInitialTileOverlays", "getInitialClusterManagers", "getInitialGroundOverlays", "toList", "equals", "", "other", "hashCode", "", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "toString", "", "Companion", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlatformMapViewCreationParams {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final PlatformCameraPosition initialCameraPosition;

    @NotNull
    private final List<PlatformCircle> initialCircles;

    @NotNull
    private final List<PlatformClusterManager> initialClusterManagers;

    @NotNull
    private final List<PlatformGroundOverlay> initialGroundOverlays;

    @NotNull
    private final List<PlatformHeatmap> initialHeatmaps;

    @NotNull
    private final List<PlatformMarker> initialMarkers;

    @NotNull
    private final List<PlatformPolygon> initialPolygons;

    @NotNull
    private final List<PlatformPolyline> initialPolylines;

    @NotNull
    private final List<PlatformTileOverlay> initialTileOverlays;

    @NotNull
    private final PlatformMapConfiguration mapConfiguration;

    /* JADX INFO: compiled from: Messages.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007¨\u0006\b"}, d2 = {"Lio/flutter/plugins/googlemaps/PlatformMapViewCreationParams$Companion;", "", "<init>", "()V", "fromList", "Lio/flutter/plugins/googlemaps/PlatformMapViewCreationParams;", "pigeonVar_list", "", "google_maps_flutter_android_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PlatformMapViewCreationParams fromList(@NotNull List<? extends Object> pigeonVar_list) {
            PlatformCameraPosition platformCameraPosition = (PlatformCameraPosition) androidx.camera.camera2.pipe.internal.j.j(pigeonVar_list, "pigeonVar_list", 0, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformCameraPosition");
            Object obj = pigeonVar_list.get(1);
            Intrinsics.d(obj, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformMapConfiguration");
            PlatformMapConfiguration platformMapConfiguration = (PlatformMapConfiguration) obj;
            Object obj2 = pigeonVar_list.get(2);
            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformCircle>");
            List list = (List) obj2;
            Object obj3 = pigeonVar_list.get(3);
            Intrinsics.d(obj3, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformMarker>");
            List list2 = (List) obj3;
            Object obj4 = pigeonVar_list.get(4);
            Intrinsics.d(obj4, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolygon>");
            List list3 = (List) obj4;
            Object obj5 = pigeonVar_list.get(5);
            Intrinsics.d(obj5, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformPolyline>");
            List list4 = (List) obj5;
            Object obj6 = pigeonVar_list.get(6);
            Intrinsics.d(obj6, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformHeatmap>");
            List list5 = (List) obj6;
            Object obj7 = pigeonVar_list.get(7);
            Intrinsics.d(obj7, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformTileOverlay>");
            List list6 = (List) obj7;
            Object obj8 = pigeonVar_list.get(8);
            Intrinsics.d(obj8, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformClusterManager>");
            Object obj9 = pigeonVar_list.get(9);
            Intrinsics.d(obj9, "null cannot be cast to non-null type kotlin.collections.List<io.flutter.plugins.googlemaps.PlatformGroundOverlay>");
            return new PlatformMapViewCreationParams(platformCameraPosition, platformMapConfiguration, list, list2, list3, list4, list5, list6, (List) obj8, (List) obj9);
        }
    }

    public PlatformMapViewCreationParams(@NotNull PlatformCameraPosition initialCameraPosition, @NotNull PlatformMapConfiguration mapConfiguration, @NotNull List<PlatformCircle> initialCircles, @NotNull List<PlatformMarker> initialMarkers, @NotNull List<PlatformPolygon> initialPolygons, @NotNull List<PlatformPolyline> initialPolylines, @NotNull List<PlatformHeatmap> initialHeatmaps, @NotNull List<PlatformTileOverlay> initialTileOverlays, @NotNull List<PlatformClusterManager> initialClusterManagers, @NotNull List<PlatformGroundOverlay> initialGroundOverlays) {
        Intrinsics.checkNotNullParameter(initialCameraPosition, "initialCameraPosition");
        Intrinsics.checkNotNullParameter(mapConfiguration, "mapConfiguration");
        Intrinsics.checkNotNullParameter(initialCircles, "initialCircles");
        Intrinsics.checkNotNullParameter(initialMarkers, "initialMarkers");
        Intrinsics.checkNotNullParameter(initialPolygons, "initialPolygons");
        Intrinsics.checkNotNullParameter(initialPolylines, "initialPolylines");
        Intrinsics.checkNotNullParameter(initialHeatmaps, "initialHeatmaps");
        Intrinsics.checkNotNullParameter(initialTileOverlays, "initialTileOverlays");
        Intrinsics.checkNotNullParameter(initialClusterManagers, "initialClusterManagers");
        Intrinsics.checkNotNullParameter(initialGroundOverlays, "initialGroundOverlays");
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

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PlatformCameraPosition getInitialCameraPosition() {
        return this.initialCameraPosition;
    }

    @NotNull
    public final List<PlatformGroundOverlay> component10() {
        return this.initialGroundOverlays;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final PlatformMapConfiguration getMapConfiguration() {
        return this.mapConfiguration;
    }

    @NotNull
    public final List<PlatformCircle> component3() {
        return this.initialCircles;
    }

    @NotNull
    public final List<PlatformMarker> component4() {
        return this.initialMarkers;
    }

    @NotNull
    public final List<PlatformPolygon> component5() {
        return this.initialPolygons;
    }

    @NotNull
    public final List<PlatformPolyline> component6() {
        return this.initialPolylines;
    }

    @NotNull
    public final List<PlatformHeatmap> component7() {
        return this.initialHeatmaps;
    }

    @NotNull
    public final List<PlatformTileOverlay> component8() {
        return this.initialTileOverlays;
    }

    @NotNull
    public final List<PlatformClusterManager> component9() {
        return this.initialClusterManagers;
    }

    @NotNull
    public final PlatformMapViewCreationParams copy(@NotNull PlatformCameraPosition initialCameraPosition, @NotNull PlatformMapConfiguration mapConfiguration, @NotNull List<PlatformCircle> initialCircles, @NotNull List<PlatformMarker> initialMarkers, @NotNull List<PlatformPolygon> initialPolygons, @NotNull List<PlatformPolyline> initialPolylines, @NotNull List<PlatformHeatmap> initialHeatmaps, @NotNull List<PlatformTileOverlay> initialTileOverlays, @NotNull List<PlatformClusterManager> initialClusterManagers, @NotNull List<PlatformGroundOverlay> initialGroundOverlays) {
        Intrinsics.checkNotNullParameter(initialCameraPosition, "initialCameraPosition");
        Intrinsics.checkNotNullParameter(mapConfiguration, "mapConfiguration");
        Intrinsics.checkNotNullParameter(initialCircles, "initialCircles");
        Intrinsics.checkNotNullParameter(initialMarkers, "initialMarkers");
        Intrinsics.checkNotNullParameter(initialPolygons, "initialPolygons");
        Intrinsics.checkNotNullParameter(initialPolylines, "initialPolylines");
        Intrinsics.checkNotNullParameter(initialHeatmaps, "initialHeatmaps");
        Intrinsics.checkNotNullParameter(initialTileOverlays, "initialTileOverlays");
        Intrinsics.checkNotNullParameter(initialClusterManagers, "initialClusterManagers");
        Intrinsics.checkNotNullParameter(initialGroundOverlays, "initialGroundOverlays");
        return new PlatformMapViewCreationParams(initialCameraPosition, mapConfiguration, initialCircles, initialMarkers, initialPolygons, initialPolylines, initialHeatmaps, initialTileOverlays, initialClusterManagers, initialGroundOverlays);
    }

    public boolean equals(@Nullable Object other) {
        if (other == null || !other.getClass().equals(PlatformMapViewCreationParams.class)) {
            return false;
        }
        if (this == other) {
            return true;
        }
        PlatformMapViewCreationParams platformMapViewCreationParams = (PlatformMapViewCreationParams) other;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return messagesPigeonUtils.deepEquals(this.initialCameraPosition, platformMapViewCreationParams.initialCameraPosition) && messagesPigeonUtils.deepEquals(this.mapConfiguration, platformMapViewCreationParams.mapConfiguration) && messagesPigeonUtils.deepEquals(this.initialCircles, platformMapViewCreationParams.initialCircles) && messagesPigeonUtils.deepEquals(this.initialMarkers, platformMapViewCreationParams.initialMarkers) && messagesPigeonUtils.deepEquals(this.initialPolygons, platformMapViewCreationParams.initialPolygons) && messagesPigeonUtils.deepEquals(this.initialPolylines, platformMapViewCreationParams.initialPolylines) && messagesPigeonUtils.deepEquals(this.initialHeatmaps, platformMapViewCreationParams.initialHeatmaps) && messagesPigeonUtils.deepEquals(this.initialTileOverlays, platformMapViewCreationParams.initialTileOverlays) && messagesPigeonUtils.deepEquals(this.initialClusterManagers, platformMapViewCreationParams.initialClusterManagers) && messagesPigeonUtils.deepEquals(this.initialGroundOverlays, platformMapViewCreationParams.initialGroundOverlays);
    }

    @NotNull
    public final PlatformCameraPosition getInitialCameraPosition() {
        return this.initialCameraPosition;
    }

    @NotNull
    public final List<PlatformCircle> getInitialCircles() {
        return this.initialCircles;
    }

    @NotNull
    public final List<PlatformClusterManager> getInitialClusterManagers() {
        return this.initialClusterManagers;
    }

    @NotNull
    public final List<PlatformGroundOverlay> getInitialGroundOverlays() {
        return this.initialGroundOverlays;
    }

    @NotNull
    public final List<PlatformHeatmap> getInitialHeatmaps() {
        return this.initialHeatmaps;
    }

    @NotNull
    public final List<PlatformMarker> getInitialMarkers() {
        return this.initialMarkers;
    }

    @NotNull
    public final List<PlatformPolygon> getInitialPolygons() {
        return this.initialPolygons;
    }

    @NotNull
    public final List<PlatformPolyline> getInitialPolylines() {
        return this.initialPolylines;
    }

    @NotNull
    public final List<PlatformTileOverlay> getInitialTileOverlays() {
        return this.initialTileOverlays;
    }

    @NotNull
    public final PlatformMapConfiguration getMapConfiguration() {
        return this.mapConfiguration;
    }

    public int hashCode() {
        int iHashCode = PlatformMapViewCreationParams.class.hashCode() * 31;
        MessagesPigeonUtils messagesPigeonUtils = MessagesPigeonUtils.INSTANCE;
        return ((((((((((((((((((iHashCode + messagesPigeonUtils.deepHash(this.initialCameraPosition)) * 31) + messagesPigeonUtils.deepHash(this.mapConfiguration)) * 31) + messagesPigeonUtils.deepHash(this.initialCircles)) * 31) + messagesPigeonUtils.deepHash(this.initialMarkers)) * 31) + messagesPigeonUtils.deepHash(this.initialPolygons)) * 31) + messagesPigeonUtils.deepHash(this.initialPolylines)) * 31) + messagesPigeonUtils.deepHash(this.initialHeatmaps)) * 31) + messagesPigeonUtils.deepHash(this.initialTileOverlays)) * 31) + messagesPigeonUtils.deepHash(this.initialClusterManagers)) * 31) + messagesPigeonUtils.deepHash(this.initialGroundOverlays);
    }

    @NotNull
    public final List<Object> toList() {
        return p174kotlin.collections.p.g(this.initialCameraPosition, this.mapConfiguration, this.initialCircles, this.initialMarkers, this.initialPolygons, this.initialPolylines, this.initialHeatmaps, this.initialTileOverlays, this.initialClusterManagers, this.initialGroundOverlays);
    }

    @NotNull
    public String toString() {
        return "PlatformMapViewCreationParams(initialCameraPosition=" + this.initialCameraPosition + ", mapConfiguration=" + this.mapConfiguration + ", initialCircles=" + this.initialCircles + ", initialMarkers=" + this.initialMarkers + ", initialPolygons=" + this.initialPolygons + ", initialPolylines=" + this.initialPolylines + ", initialHeatmaps=" + this.initialHeatmaps + ", initialTileOverlays=" + this.initialTileOverlays + ", initialClusterManagers=" + this.initialClusterManagers + ", initialGroundOverlays=" + this.initialGroundOverlays + ")";
    }
}
