package io.flutter.plugins.googlemaps;

import android.content.res.AssetManager;
import com.google.android.gms.maps.model.LatLng;
import e3.o;
import e3.p;
import io.flutter.plugins.googlemaps.Convert;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
class MarkersController {
    private final AssetManager assetManager;
    private final Convert.BitmapDescriptorFactoryWrapper bitmapDescriptorFactoryWrapper;
    private final ClusterManagersController clusterManagersController;
    private final float density;
    private final MapsCallbackApi flutterApi;
    private A3.b markerCollection;
    private final PlatformMarkerType markerType;
    private final HashMap<String, MarkerBuilder> markerIdToMarkerBuilder = new HashMap<>();
    private final HashMap<String, MarkerController> markerIdToController = new HashMap<>();
    private final HashMap<String, String> googleMapsMarkerIdToDartMarkerId = new HashMap<>();

    public MarkersController(MapsCallbackApi mapsCallbackApi, ClusterManagersController clusterManagersController, AssetManager assetManager, float f6, Convert.BitmapDescriptorFactoryWrapper bitmapDescriptorFactoryWrapper, PlatformMarkerType platformMarkerType) {
        this.flutterApi = mapsCallbackApi;
        this.clusterManagersController = clusterManagersController;
        this.assetManager = assetManager;
        this.density = f6;
        this.bitmapDescriptorFactoryWrapper = bitmapDescriptorFactoryWrapper;
        this.markerType = platformMarkerType;
    }

    private void addMarker(PlatformMarker platformMarker) {
        MarkerBuilder markerBuilder = new MarkerBuilder(platformMarker.getMarkerId(), platformMarker.getClusterManagerId(), this.markerType);
        Convert.interpretMarkerOptions(platformMarker, markerBuilder, this.assetManager, this.density, this.bitmapDescriptorFactoryWrapper);
        addMarker(markerBuilder);
    }

    private void addMarkerBuilderForCluster(MarkerBuilder markerBuilder) {
        this.clusterManagersController.addItem(markerBuilder);
    }

    private void addMarkerToCollection(String str, MarkerBuilder markerBuilder) {
        p build = markerBuilder.build();
        A3.b bVar = this.markerCollection;
        o a3 = bVar.f38g.f39S.a(build);
        bVar.f32a.add(a3);
        bVar.f33b.f40T.put(a3, bVar);
        createControllerForMarker(str, a3, markerBuilder.consumeTapEvents());
    }

    private void changeMarker(PlatformMarker platformMarker) {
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

    private void createControllerForMarker(String str, o oVar, boolean z2) {
        this.markerIdToController.put(str, new MarkerController(oVar, z2));
        this.googleMapsMarkerIdToDartMarkerId.put(oVar.a(), str);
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
    public static /* synthetic */ F4.p lambda$onClusterItemInfoWindowTap$9(F4.j jVar) {
        return F4.p.f1660a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ F4.p lambda$onInfoWindowTap$8(F4.j jVar) {
        return F4.p.f1660a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ F4.p lambda$onMarkerDrag$6(F4.j jVar) {
        return F4.p.f1660a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ F4.p lambda$onMarkerDragEnd$7(F4.j jVar) {
        return F4.p.f1660a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ F4.p lambda$onMarkerDragStart$5(F4.j jVar) {
        return F4.p.f1660a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ F4.p lambda$onMarkerTap$4(F4.j jVar) {
        return F4.p.f1660a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List lambda$removeMarkers$3(String str) {
        return new ArrayList();
    }

    private void removeMarker(String str) {
        A3.b bVar;
        MarkerBuilder remove = this.markerIdToMarkerBuilder.remove(str);
        if (remove == null) {
            return;
        }
        MarkerController remove2 = this.markerIdToController.remove(str);
        if (remove.clusterManagerId() != null) {
            this.clusterManagersController.removeItem(remove);
        } else if (remove2 != null && (bVar = this.markerCollection) != null) {
            remove2.removeFromCollection(bVar);
        }
        if (remove2 != null) {
            this.googleMapsMarkerIdToDartMarkerId.remove(remove2.getGoogleMapsMarkerId());
        }
    }

    public void addMarkers(List<PlatformMarker> list) {
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (PlatformMarker platformMarker : list) {
            String markerId = platformMarker.getMarkerId();
            String clusterManagerId = platformMarker.getClusterManagerId();
            MarkerBuilder markerBuilder = new MarkerBuilder(markerId, clusterManagerId, this.markerType);
            Convert.interpretMarkerOptions(platformMarker, markerBuilder, this.assetManager, this.density, this.bitmapDescriptorFactoryWrapper);
            this.markerIdToMarkerBuilder.put(markerId, markerBuilder);
            if (clusterManagerId == null) {
                arrayList.add(markerBuilder);
            } else {
                ((List) hashMap.computeIfAbsent(clusterManagerId, new j(1))).add(markerBuilder);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            MarkerBuilder markerBuilder2 = (MarkerBuilder) it.next();
            addMarkerToCollection(markerBuilder2.markerId(), markerBuilder2);
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            this.clusterManagersController.addItems((String) entry.getKey(), (List) entry.getValue());
        }
    }

    public void changeMarkers(List<PlatformMarker> list) {
        MarkerController remove;
        A3.b bVar;
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        for (PlatformMarker platformMarker : list) {
            String markerId = platformMarker.getMarkerId();
            MarkerBuilder markerBuilder = this.markerIdToMarkerBuilder.get(markerId);
            if (markerBuilder != null) {
                String clusterManagerId = platformMarker.getClusterManagerId();
                String clusterManagerId2 = markerBuilder.clusterManagerId();
                if (Objects.equals(clusterManagerId, clusterManagerId2)) {
                    Convert.interpretMarkerOptions(platformMarker, markerBuilder, this.assetManager, this.density, this.bitmapDescriptorFactoryWrapper);
                    MarkerController markerController = this.markerIdToController.get(markerId);
                    if (markerController != null) {
                        Convert.interpretMarkerOptions(platformMarker, markerController, this.assetManager, this.density, this.bitmapDescriptorFactoryWrapper);
                    }
                } else {
                    if (clusterManagerId2 != null) {
                        ((List) hashMap2.computeIfAbsent(clusterManagerId2, new j(2))).add(markerBuilder);
                    }
                    MarkerBuilder markerBuilder2 = new MarkerBuilder(markerId, clusterManagerId, this.markerType);
                    Convert.interpretMarkerOptions(platformMarker, markerBuilder2, this.assetManager, this.density, this.bitmapDescriptorFactoryWrapper);
                    this.markerIdToMarkerBuilder.put(markerId, markerBuilder2);
                    if (clusterManagerId != null) {
                        ((List) hashMap.computeIfAbsent(clusterManagerId, new j(3))).add(markerBuilder2);
                    } else {
                        addMarkerToCollection(markerId, markerBuilder2);
                    }
                    if (clusterManagerId2 == null && (remove = this.markerIdToController.remove(markerId)) != null && (bVar = this.markerCollection) != null) {
                        remove.removeFromCollection(bVar);
                        this.googleMapsMarkerIdToDartMarkerId.remove(remove.getGoogleMapsMarkerId());
                    }
                }
            }
        }
        for (Map.Entry entry : hashMap2.entrySet()) {
            this.clusterManagersController.removeItems((String) entry.getKey(), (List) entry.getValue());
        }
        for (Map.Entry entry2 : hashMap.entrySet()) {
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
        this.flutterApi.onInfoWindowTap(str, new a(13));
    }

    public void onClusterItemRendered(MarkerBuilder markerBuilder, o oVar) {
        if (this.markerIdToMarkerBuilder.get(markerBuilder.markerId()) == markerBuilder) {
            createControllerForMarker(markerBuilder.markerId(), oVar, markerBuilder.consumeTapEvents());
        }
    }

    public void onInfoWindowTap(String str) {
        String str2 = this.googleMapsMarkerIdToDartMarkerId.get(str);
        if (str2 == null) {
            return;
        }
        this.flutterApi.onInfoWindowTap(str2, new a(11));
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
        this.flutterApi.onMarkerDrag(str2, Convert.latLngToPigeon(latLng), new a(8));
    }

    public void onMarkerDragEnd(String str, LatLng latLng) {
        String str2 = this.googleMapsMarkerIdToDartMarkerId.get(str);
        if (str2 == null) {
            return;
        }
        this.flutterApi.onMarkerDragEnd(str2, Convert.latLngToPigeon(latLng), new a(10));
    }

    public void onMarkerDragStart(String str, LatLng latLng) {
        String str2 = this.googleMapsMarkerIdToDartMarkerId.get(str);
        if (str2 == null) {
            return;
        }
        this.flutterApi.onMarkerDragStart(str2, Convert.latLngToPigeon(latLng), new a(12));
    }

    public boolean onMarkerTap(String str) {
        this.flutterApi.onMarkerTap(str, new a(9));
        MarkerController markerController = this.markerIdToController.get(str);
        if (markerController != null) {
            return markerController.consumeTapEvents();
        }
        return false;
    }

    public void removeMarkers(List<String> list) {
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            MarkerBuilder markerBuilder = this.markerIdToMarkerBuilder.get(str);
            if (markerBuilder != null) {
                String clusterManagerId = markerBuilder.clusterManagerId();
                if (clusterManagerId != null) {
                    ((List) hashMap.computeIfAbsent(clusterManagerId, new j(0))).add(markerBuilder);
                } else {
                    MarkerController markerController = this.markerIdToController.get(str);
                    if (markerController != null) {
                        arrayList.add(markerController);
                    }
                }
            }
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            this.clusterManagersController.removeItems((String) entry.getKey(), (List) entry.getValue());
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            MarkerController markerController2 = (MarkerController) it.next();
            A3.b bVar = this.markerCollection;
            if (bVar != null) {
                markerController2.removeFromCollection(bVar);
            }
        }
        for (String str2 : list) {
            this.markerIdToMarkerBuilder.remove(str2);
            MarkerController remove = this.markerIdToController.remove(str2);
            if (remove != null) {
                this.googleMapsMarkerIdToDartMarkerId.remove(remove.getGoogleMapsMarkerId());
            }
        }
    }

    public void setCollection(A3.b bVar) {
        this.markerCollection = bVar;
    }

    public void showMarkerInfoWindow(String str) {
        MarkerController markerController = this.markerIdToController.get(str);
        if (markerController == null) {
            throw new FlutterError("Invalid markerId", "showInfoWindow called with invalid markerId", null);
        }
        markerController.showInfoWindow();
    }

    private void addMarker(MarkerBuilder markerBuilder) {
        if (markerBuilder == null) {
            return;
        }
        String markerId = markerBuilder.markerId();
        this.markerIdToMarkerBuilder.put(markerId, markerBuilder);
        if (markerBuilder.clusterManagerId() == null) {
            addMarkerToCollection(markerId, markerBuilder);
        } else {
            addMarkerBuilderForCluster(markerBuilder);
        }
    }
}
