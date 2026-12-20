package io.flutter.plugins.googlemaps;

import Q5.C1029q;
import android.content.res.AssetManager;
import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.LatLng;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Result;
import p174kotlin.Unit;

/* JADX INFO: loaded from: classes3.dex */
class MarkersController {
    private final AssetManager assetManager;
    private final Convert.BitmapDescriptorFactoryWrapper bitmapDescriptorFactoryWrapper;
    private final ClusterManagersController clusterManagersController;
    private final float density;

    @NonNull
    private final MapsCallbackApi flutterApi;
    private g8.b.a markerCollection;

    @NonNull
    private final PlatformMarkerType markerType;
    private final HashMap<String, MarkerBuilder> markerIdToMarkerBuilder = new HashMap<>();
    private final HashMap<String, MarkerController> markerIdToController = new HashMap<>();
    private final HashMap<String, String> googleMapsMarkerIdToDartMarkerId = new HashMap<>();

    public MarkersController(@NonNull MapsCallbackApi mapsCallbackApi, ClusterManagersController clusterManagersController, AssetManager assetManager, float f10, Convert.BitmapDescriptorFactoryWrapper bitmapDescriptorFactoryWrapper, @NonNull PlatformMarkerType platformMarkerType) {
        this.flutterApi = mapsCallbackApi;
        this.clusterManagersController = clusterManagersController;
        this.assetManager = assetManager;
        this.density = f10;
        this.bitmapDescriptorFactoryWrapper = bitmapDescriptorFactoryWrapper;
        this.markerType = platformMarkerType;
    }

    private void addMarker(MarkerBuilder markerBuilder) {
        if (markerBuilder == null) {
            return;
        }
        String strMarkerId = markerBuilder.markerId();
        this.markerIdToMarkerBuilder.put(strMarkerId, markerBuilder);
        if (markerBuilder.clusterManagerId() == null) {
            addMarkerToCollection(strMarkerId, markerBuilder);
        } else {
            addMarkerBuilderForCluster(markerBuilder);
        }
    }

    private void addMarker(@NonNull PlatformMarker platformMarker) {
        MarkerBuilder markerBuilder = new MarkerBuilder(platformMarker.getMarkerId(), platformMarker.getClusterManagerId(), this.markerType);
        Convert.interpretMarkerOptions(platformMarker, markerBuilder, this.assetManager, this.density, this.bitmapDescriptorFactoryWrapper);
        addMarker(markerBuilder);
    }

    private void addMarkerBuilderForCluster(MarkerBuilder markerBuilder) {
        this.clusterManagersController.addItem(markerBuilder);
    }

    private void addMarkerToCollection(String str, MarkerBuilder markerBuilder) {
        Q5.r rVarBuild = markerBuilder.build();
        g8.b.a aVar = this.markerCollection;
        C1029q c1029qA = p103g8.b.this.f27532a.a(rVarBuild);
        aVar.f27535a.add(c1029qA);
        p103g8.a.this.f27533b.put(c1029qA, aVar);
        createControllerForMarker(str, c1029qA, markerBuilder.consumeTapEvents());
    }

    private void changeMarker(@NonNull PlatformMarker platformMarker) {
        String markerId = platformMarker.getMarkerId();
        MarkerBuilder markerBuilder = this.markerIdToMarkerBuilder.get(markerId);
        if (markerBuilder == null) {
            return;
        }
        if (!Objects.equals(platformMarker.getClusterManagerId(), markerBuilder.clusterManagerId())) {
            removeMarker(markerId);
            addMarker(platformMarker);
            return;
        }
        Convert.interpretMarkerOptions(platformMarker, markerBuilder, this.assetManager, this.density, this.bitmapDescriptorFactoryWrapper);
        MarkerController markerController = this.markerIdToController.get(markerId);
        if (markerController != null) {
            Convert.interpretMarkerOptions(platformMarker, markerController, this.assetManager, this.density, this.bitmapDescriptorFactoryWrapper);
        }
    }

    private void createControllerForMarker(String str, C1029q c1029q, boolean z10) {
        this.markerIdToController.put(str, new MarkerController(c1029q, z10));
        this.googleMapsMarkerIdToDartMarkerId.put(c1029q.a(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$addMarkers$0(String str) {
        return new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$changeMarkers$1(String str) {
        return new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$changeMarkers$2(String str) {
        return new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Unit lambda$onClusterItemInfoWindowTap$9(Result result) {
        return Unit.f31176a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Unit lambda$onInfoWindowTap$8(Result result) {
        return Unit.f31176a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Unit lambda$onMarkerDrag$6(Result result) {
        return Unit.f31176a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Unit lambda$onMarkerDragEnd$7(Result result) {
        return Unit.f31176a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Unit lambda$onMarkerDragStart$5(Result result) {
        return Unit.f31176a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Unit lambda$onMarkerTap$4(Result result) {
        return Unit.f31176a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$removeMarkers$3(String str) {
        return new ArrayList();
    }

    private void removeMarker(String str) {
        g8.b.a aVar;
        MarkerBuilder markerBuilderRemove = this.markerIdToMarkerBuilder.remove(str);
        if (markerBuilderRemove == null) {
            return;
        }
        MarkerController markerControllerRemove = this.markerIdToController.remove(str);
        if (markerBuilderRemove.clusterManagerId() != null) {
            this.clusterManagersController.removeItem(markerBuilderRemove);
        } else if (markerControllerRemove != null && (aVar = this.markerCollection) != null) {
            markerControllerRemove.removeFromCollection(aVar);
        }
        if (markerControllerRemove != null) {
            this.googleMapsMarkerIdToDartMarkerId.remove(markerControllerRemove.getGoogleMapsMarkerId());
        }
    }

    public void addMarkers(@NonNull List<PlatformMarker> list) {
        HashMap map = new HashMap();
        ArrayList<MarkerBuilder> arrayList = new ArrayList();
        for (PlatformMarker platformMarker : list) {
            String markerId = platformMarker.getMarkerId();
            String clusterManagerId = platformMarker.getClusterManagerId();
            MarkerBuilder markerBuilder = new MarkerBuilder(markerId, clusterManagerId, this.markerType);
            Convert.interpretMarkerOptions(platformMarker, markerBuilder, this.assetManager, this.density, this.bitmapDescriptorFactoryWrapper);
            this.markerIdToMarkerBuilder.put(markerId, markerBuilder);
            if (clusterManagerId == null) {
                arrayList.add(markerBuilder);
            } else {
                ((List) map.computeIfAbsent(clusterManagerId, new s(1))).add(markerBuilder);
            }
        }
        for (MarkerBuilder markerBuilder2 : arrayList) {
            addMarkerToCollection(markerBuilder2.markerId(), markerBuilder2);
        }
        for (Map.Entry entry : map.entrySet()) {
            this.clusterManagersController.addItems((String) entry.getKey(), (List) entry.getValue());
        }
    }

    public void changeMarkers(@NonNull List<PlatformMarker> list) {
        MarkerController markerControllerRemove;
        g8.b.a aVar;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        for (PlatformMarker platformMarker : list) {
            String markerId = platformMarker.getMarkerId();
            MarkerBuilder markerBuilder = this.markerIdToMarkerBuilder.get(markerId);
            if (markerBuilder != null) {
                String clusterManagerId = platformMarker.getClusterManagerId();
                String strClusterManagerId = markerBuilder.clusterManagerId();
                if (Objects.equals(clusterManagerId, strClusterManagerId)) {
                    Convert.interpretMarkerOptions(platformMarker, markerBuilder, this.assetManager, this.density, this.bitmapDescriptorFactoryWrapper);
                    MarkerController markerController = this.markerIdToController.get(markerId);
                    if (markerController != null) {
                        Convert.interpretMarkerOptions(platformMarker, markerController, this.assetManager, this.density, this.bitmapDescriptorFactoryWrapper);
                    }
                } else {
                    if (strClusterManagerId != null) {
                        ((List) map2.computeIfAbsent(strClusterManagerId, new t())).add(markerBuilder);
                    }
                    MarkerBuilder markerBuilder2 = new MarkerBuilder(markerId, clusterManagerId, this.markerType);
                    Convert.interpretMarkerOptions(platformMarker, markerBuilder2, this.assetManager, this.density, this.bitmapDescriptorFactoryWrapper);
                    this.markerIdToMarkerBuilder.put(markerId, markerBuilder2);
                    if (clusterManagerId != null) {
                        ((List) map.computeIfAbsent(clusterManagerId, new u())).add(markerBuilder2);
                    } else {
                        addMarkerToCollection(markerId, markerBuilder2);
                    }
                    if (strClusterManagerId == null && (markerControllerRemove = this.markerIdToController.remove(markerId)) != null && (aVar = this.markerCollection) != null) {
                        markerControllerRemove.removeFromCollection(aVar);
                        this.googleMapsMarkerIdToDartMarkerId.remove(markerControllerRemove.getGoogleMapsMarkerId());
                    }
                }
            }
        }
        for (Map.Entry entry : map2.entrySet()) {
            this.clusterManagersController.removeItems((String) entry.getKey(), (List) entry.getValue());
        }
        for (Map.Entry entry2 : map.entrySet()) {
            this.clusterManagersController.addItems((String) entry2.getKey(), (List) entry2.getValue());
        }
    }

    public void hideMarkerInfoWindow(String str) {
        MarkerController markerController = this.markerIdToController.get(str);
        if (markerController == null) {
            throw new FlutterError("Invalid markerId", "hideInfoWindow called with invalid markerId", null);
        }
        markerController.hideInfoWindow();
    }

    public boolean isInfoWindowShown(String str) {
        MarkerController markerController = this.markerIdToController.get(str);
        if (markerController != null) {
            return markerController.isInfoWindowShown();
        }
        throw new FlutterError("Invalid markerId", "isInfoWindowShown called with invalid markerId", null);
    }

    public void onClusterItemInfoWindowTap(String str) {
        this.flutterApi.onInfoWindowTap(str, new b(3));
    }

    public void onClusterItemRendered(MarkerBuilder markerBuilder, C1029q c1029q) {
        if (this.markerIdToMarkerBuilder.get(markerBuilder.markerId()) == markerBuilder) {
            createControllerForMarker(markerBuilder.markerId(), c1029q, markerBuilder.consumeTapEvents());
        }
    }

    public void onInfoWindowTap(String str) {
        String str2 = this.googleMapsMarkerIdToDartMarkerId.get(str);
        if (str2 == null) {
            return;
        }
        this.flutterApi.onInfoWindowTap(str2, new g(2));
    }

    public boolean onMapsMarkerTap(String str) {
        String str2 = this.googleMapsMarkerIdToDartMarkerId.get(str);
        if (str2 == null) {
            return false;
        }
        return onMarkerTap(str2);
    }

    public void onMarkerDrag(String str, LatLng latLng) {
        String str2 = this.googleMapsMarkerIdToDartMarkerId.get(str);
        if (str2 == null) {
            return;
        }
        this.flutterApi.onMarkerDrag(str2, Convert.latLngToPigeon(latLng), new a(4));
    }

    public void onMarkerDragEnd(String str, LatLng latLng) {
        String str2 = this.googleMapsMarkerIdToDartMarkerId.get(str);
        if (str2 == null) {
            return;
        }
        this.flutterApi.onMarkerDragEnd(str2, Convert.latLngToPigeon(latLng), new a(5));
    }

    public void onMarkerDragStart(String str, LatLng latLng) {
        String str2 = this.googleMapsMarkerIdToDartMarkerId.get(str);
        if (str2 == null) {
            return;
        }
        this.flutterApi.onMarkerDragStart(str2, Convert.latLngToPigeon(latLng), new a(6));
    }

    public boolean onMarkerTap(String str) {
        this.flutterApi.onMarkerTap(str, new g(1));
        MarkerController markerController = this.markerIdToController.get(str);
        if (markerController != null) {
            return markerController.consumeTapEvents();
        }
        return false;
    }

    public void removeMarkers(@NonNull List<String> list) {
        HashMap map = new HashMap();
        ArrayList<MarkerController> arrayList = new ArrayList();
        for (String str : list) {
            MarkerBuilder markerBuilder = this.markerIdToMarkerBuilder.get(str);
            if (markerBuilder != null) {
                String strClusterManagerId = markerBuilder.clusterManagerId();
                if (strClusterManagerId != null) {
                    ((List) map.computeIfAbsent(strClusterManagerId, new s(0))).add(markerBuilder);
                } else {
                    MarkerController markerController = this.markerIdToController.get(str);
                    if (markerController != null) {
                        arrayList.add(markerController);
                    }
                }
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            this.clusterManagersController.removeItems((String) entry.getKey(), (List) entry.getValue());
        }
        for (MarkerController markerController2 : arrayList) {
            g8.b.a aVar = this.markerCollection;
            if (aVar != null) {
                markerController2.removeFromCollection(aVar);
            }
        }
        for (String str2 : list) {
            this.markerIdToMarkerBuilder.remove(str2);
            MarkerController markerControllerRemove = this.markerIdToController.remove(str2);
            if (markerControllerRemove != null) {
                this.googleMapsMarkerIdToDartMarkerId.remove(markerControllerRemove.getGoogleMapsMarkerId());
            }
        }
    }

    public void setCollection(g8.b.a aVar) {
        this.markerCollection = aVar;
    }

    public void showMarkerInfoWindow(String str) {
        MarkerController markerController = this.markerIdToController.get(str);
        if (markerController == null) {
            throw new FlutterError("Invalid markerId", "showInfoWindow called with invalid markerId", null);
        }
        markerController.showInfoWindow();
    }
}
