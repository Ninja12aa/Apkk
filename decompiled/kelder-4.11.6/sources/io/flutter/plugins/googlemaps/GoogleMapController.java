package io.flutter.plugins.googlemaps;

import B.B0;
import F2.C;
import U2.C0184d;
import V2.C0209a;
import V2.r;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.Process;
import android.os.RemoteException;
import android.util.Log;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.AbstractC0691p;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.InterfaceC0695u;
import c0.C0714c;
import c3.C0741a;
import c3.InterfaceC0742b;
import c3.InterfaceC0743c;
import c3.InterfaceC0744d;
import c3.InterfaceC0745e;
import c3.InterfaceC0746f;
import c3.m;
import c3.n;
import c3.o;
import c3.p;
import c3.s;
import c3.u;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import d3.C1275b;
import e3.C1311f;
import e3.t;
import e3.v;
import e3.x;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.platform.PlatformView;
import io.flutter.plugins.googlemaps.ClusterManagersController;
import io.flutter.plugins.googlemaps.Convert;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import x3.InterfaceC1882a;

/* loaded from: classes.dex */
class GoogleMapController implements ActivityPluginBinding.OnSaveInstanceStateListener, x3.g, x3.h, ClusterManagersController.OnClusterItemRendered<MarkerBuilder>, DefaultLifecycleObserver, GoogleMapListener, GoogleMapOptionsSink, MapsApi, MapsInspectorApi, s, PlatformView {
    private static final String TAG = "GoogleMapController";
    private final BinaryMessenger binaryMessenger;
    private final CirclesController circlesController;
    private final ClusterManagersController clusterManagersController;
    private final Context context;
    final float density;
    private final MapsCallbackApi flutterApi;
    private o googleMap;
    private final GroundOverlaysController groundOverlaysController;
    private final HeatmapsController heatmapsController;
    private final int id;
    private List<PlatformCircle> initialCircles;
    private List<PlatformClusterManager> initialClusterManagers;
    private List<PlatformGroundOverlay> initialGroundOverlays;
    private List<PlatformHeatmap> initialHeatmaps;
    private String initialMapStyle;
    private List<PlatformMarker> initialMarkers;
    List<Float> initialPadding;
    private List<PlatformPolygon> initialPolygons;
    private List<PlatformPolyline> initialPolylines;
    private List<PlatformTileOverlay> initialTileOverlays;
    private boolean lastSetStyleSucceeded;
    private final LifecycleProvider lifecycleProvider;
    private R4.l mapReadyCallback;
    private p mapView;
    private A3.b markerCollection;
    private A3.c markerManager;
    private final MarkersController markersController;
    private final GoogleMapOptions options;
    private final PolygonsController polygonsController;
    private final PolylinesController polylinesController;
    private final TileOverlaysController tileOverlaysController;
    private boolean trackCameraPosition = false;
    private boolean myLocationEnabled = false;
    private boolean myLocationButtonEnabled = false;
    private boolean zoomControlsEnabled = true;
    private boolean indoorEnabled = true;
    private boolean trafficEnabled = false;
    private boolean buildingsEnabled = true;
    private boolean disposed = false;

    public GoogleMapController(int i5, Context context, BinaryMessenger binaryMessenger, LifecycleProvider lifecycleProvider, GoogleMapOptions googleMapOptions, PlatformMarkerType platformMarkerType) {
        this.id = i5;
        this.context = context;
        this.options = googleMapOptions;
        this.mapView = new p(context, googleMapOptions);
        float f6 = context.getResources().getDisplayMetrics().density;
        this.density = f6;
        this.binaryMessenger = binaryMessenger;
        MapsCallbackApi mapsCallbackApi = new MapsCallbackApi(binaryMessenger, Integer.toString(i5));
        this.flutterApi = mapsCallbackApi;
        MapsApi.Companion.setUp(binaryMessenger, this, Integer.toString(i5));
        MapsInspectorApi.Companion.setUp(binaryMessenger, this, Integer.toString(i5));
        AssetManager assets = context.getAssets();
        this.lifecycleProvider = lifecycleProvider;
        ClusterManagersController clusterManagersController = new ClusterManagersController(mapsCallbackApi, context, platformMarkerType);
        this.clusterManagersController = clusterManagersController;
        this.markersController = new MarkersController(mapsCallbackApi, clusterManagersController, assets, f6, new Convert.BitmapDescriptorFactoryWrapper(), platformMarkerType);
        this.polygonsController = new PolygonsController(mapsCallbackApi, f6);
        this.polylinesController = new PolylinesController(mapsCallbackApi, assets, f6);
        this.circlesController = new CirclesController(mapsCallbackApi, f6);
        this.heatmapsController = new HeatmapsController();
        this.tileOverlaysController = new TileOverlaysController(mapsCallbackApi);
        this.groundOverlaysController = new GroundOverlaysController(mapsCallbackApi, assets, f6);
    }

    private int checkSelfPermission(String str) {
        if (str != null) {
            return this.context.checkPermission(str, Process.myPid(), Process.myUid());
        }
        throw new IllegalArgumentException("permission is null");
    }

    private void destroyMapViewIfNecessary() {
        p pVar = this.mapView;
        if (pVar == null) {
            return;
        }
        pVar.b();
        this.mapView = null;
    }

    private static TextureView findTextureView(ViewGroup viewGroup) {
        TextureView findTextureView;
        int childCount = viewGroup.getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = viewGroup.getChildAt(i5);
            if (childAt instanceof TextureView) {
                return (TextureView) childAt;
            }
            if ((childAt instanceof ViewGroup) && (findTextureView = findTextureView((ViewGroup) childAt)) != null) {
                return findTextureView;
            }
        }
        return null;
    }

    private boolean hasLocationPermission() {
        return checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0 || checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0;
    }

    private void installInvalidator() {
        p pVar = this.mapView;
        if (pVar == null) {
            return;
        }
        TextureView findTextureView = findTextureView(pVar);
        if (findTextureView == null) {
            Log.i(TAG, "No TextureView found. Likely using the LEGACY renderer.");
            return;
        }
        Log.i(TAG, "Installing custom TextureView driven invalidator.");
        final TextureView.SurfaceTextureListener surfaceTextureListener = findTextureView.getSurfaceTextureListener();
        final p pVar2 = this.mapView;
        findTextureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: io.flutter.plugins.googlemaps.GoogleMapController.1
            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i5, int i6) {
                TextureView.SurfaceTextureListener surfaceTextureListener2 = surfaceTextureListener;
                if (surfaceTextureListener2 != null) {
                    surfaceTextureListener2.onSurfaceTextureAvailable(surfaceTexture, i5, i6);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                TextureView.SurfaceTextureListener surfaceTextureListener2 = surfaceTextureListener;
                if (surfaceTextureListener2 != null) {
                    return surfaceTextureListener2.onSurfaceTextureDestroyed(surfaceTexture);
                }
                return true;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i5, int i6) {
                TextureView.SurfaceTextureListener surfaceTextureListener2 = surfaceTextureListener;
                if (surfaceTextureListener2 != null) {
                    surfaceTextureListener2.onSurfaceTextureSizeChanged(surfaceTexture, i5, i6);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                TextureView.SurfaceTextureListener surfaceTextureListener2 = surfaceTextureListener;
                if (surfaceTextureListener2 != null) {
                    surfaceTextureListener2.onSurfaceTextureUpdated(surfaceTexture);
                }
                pVar2.invalidate();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ F4.p lambda$onCameraIdle$4(F4.j jVar) {
        return F4.p.f1660a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ F4.p lambda$onCameraMove$3(F4.j jVar) {
        return F4.p.f1660a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ F4.p lambda$onCameraMoveStarted$2(F4.j jVar) {
        return F4.p.f1660a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ F4.p lambda$onMapClick$0(F4.j jVar) {
        return F4.p.f1660a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ F4.p lambda$onMapLongClick$1(F4.j jVar) {
        return F4.p.f1660a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$takeSnapshot$5(R4.l lVar, Bitmap bitmap) {
        if (bitmap == null) {
            ResultUtilsKt.completeWithError(lVar, new FlutterError("Snapshot failure", "Unable to take snapshot", null));
            return;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        bitmap.recycle();
        ResultUtilsKt.completeWithValue(lVar, byteArray);
    }

    private void setGoogleMapListener(GoogleMapListener googleMapListener) {
        o oVar = this.googleMap;
        if (oVar == null) {
            Log.v(TAG, "Controller was disposed before GoogleMap was ready.");
            return;
        }
        d3.g gVar = oVar.f6535a;
        try {
            if (googleMapListener == null) {
                Parcel K5 = gVar.K();
                r.d(K5, null);
                gVar.M(K5, 96);
            } else {
                u uVar = new u(oVar, (InterfaceC0744d) googleMapListener);
                Parcel K6 = gVar.K();
                r.d(K6, uVar);
                gVar.M(K6, 96);
            }
            o oVar2 = this.googleMap;
            d3.g gVar2 = oVar2.f6535a;
            try {
                if (googleMapListener == null) {
                    Parcel K7 = gVar2.K();
                    r.d(K7, null);
                    gVar2.M(K7, 97);
                } else {
                    u uVar2 = new u(oVar2, (InterfaceC0743c) googleMapListener);
                    Parcel K8 = gVar2.K();
                    r.d(K8, uVar2);
                    gVar2.M(K8, 97);
                }
                o oVar3 = this.googleMap;
                d3.g gVar3 = oVar3.f6535a;
                try {
                    if (googleMapListener == null) {
                        Parcel K9 = gVar3.K();
                        r.d(K9, null);
                        gVar3.M(K9, 99);
                    } else {
                        u uVar3 = new u(oVar3, (InterfaceC0742b) googleMapListener);
                        Parcel K10 = gVar3.K();
                        r.d(K10, uVar3);
                        gVar3.M(K10, 99);
                    }
                    o oVar4 = this.googleMap;
                    d3.g gVar4 = oVar4.f6535a;
                    try {
                        if (googleMapListener == null) {
                            Parcel K11 = gVar4.K();
                            r.d(K11, null);
                            gVar4.M(K11, 85);
                        } else {
                            u uVar4 = new u(oVar4, (m) googleMapListener);
                            Parcel K12 = gVar4.K();
                            r.d(K12, uVar4);
                            gVar4.M(K12, 85);
                        }
                        o oVar5 = this.googleMap;
                        d3.g gVar5 = oVar5.f6535a;
                        try {
                            if (googleMapListener == null) {
                                Parcel K13 = gVar5.K();
                                r.d(K13, null);
                                gVar5.M(K13, 87);
                            } else {
                                u uVar5 = new u(oVar5, (n) googleMapListener);
                                Parcel K14 = gVar5.K();
                                r.d(K14, uVar5);
                                gVar5.M(K14, 87);
                            }
                            o oVar6 = this.googleMap;
                            d3.g gVar6 = oVar6.f6535a;
                            try {
                                if (googleMapListener == null) {
                                    Parcel K15 = gVar6.K();
                                    r.d(K15, null);
                                    gVar6.M(K15, 89);
                                } else {
                                    u uVar6 = new u(oVar6, (InterfaceC0745e) googleMapListener);
                                    Parcel K16 = gVar6.K();
                                    r.d(K16, uVar6);
                                    gVar6.M(K16, 89);
                                }
                                o oVar7 = this.googleMap;
                                d3.g gVar7 = oVar7.f6535a;
                                try {
                                    if (googleMapListener == null) {
                                        Parcel K17 = gVar7.K();
                                        r.d(K17, null);
                                        gVar7.M(K17, 28);
                                    } else {
                                        u uVar7 = new u(oVar7, (c3.i) googleMapListener);
                                        Parcel K18 = gVar7.K();
                                        r.d(K18, uVar7);
                                        gVar7.M(K18, 28);
                                    }
                                    o oVar8 = this.googleMap;
                                    d3.g gVar8 = oVar8.f6535a;
                                    try {
                                        if (googleMapListener == null) {
                                            Parcel K19 = gVar8.K();
                                            r.d(K19, null);
                                            gVar8.M(K19, 29);
                                        } else {
                                            u uVar8 = new u(oVar8, (c3.j) googleMapListener);
                                            Parcel K20 = gVar8.K();
                                            r.d(K20, uVar8);
                                            gVar8.M(K20, 29);
                                        }
                                        o oVar9 = this.googleMap;
                                        d3.g gVar9 = oVar9.f6535a;
                                        try {
                                            if (googleMapListener == null) {
                                                Parcel K21 = gVar9.K();
                                                r.d(K21, null);
                                                gVar9.M(K21, 83);
                                            } else {
                                                u uVar9 = new u(oVar9, (InterfaceC0746f) googleMapListener);
                                                Parcel K22 = gVar9.K();
                                                r.d(K22, uVar9);
                                                gVar9.M(K22, 83);
                                            }
                                        } catch (RemoteException e6) {
                                            throw new x(e6);
                                        }
                                    } catch (RemoteException e7) {
                                        throw new x(e7);
                                    }
                                } catch (RemoteException e8) {
                                    throw new x(e8);
                                }
                            } catch (RemoteException e9) {
                                throw new x(e9);
                            }
                        } catch (RemoteException e10) {
                            throw new x(e10);
                        }
                    } catch (RemoteException e11) {
                        throw new x(e11);
                    }
                } catch (RemoteException e12) {
                    throw new x(e12);
                }
            } catch (RemoteException e13) {
                throw new x(e13);
            }
        } catch (RemoteException e14) {
            throw new x(e14);
        }
    }

    private void updateInitialCircles() {
        List<PlatformCircle> list = this.initialCircles;
        if (list != null) {
            this.circlesController.addCircles(list);
        }
    }

    private void updateInitialClusterManagers() {
        List<PlatformClusterManager> list = this.initialClusterManagers;
        if (list != null) {
            this.clusterManagersController.addClusterManagers(list);
        }
    }

    private void updateInitialGroundOverlays() {
        List<PlatformGroundOverlay> list = this.initialGroundOverlays;
        if (list != null) {
            this.groundOverlaysController.addGroundOverlays(list);
        }
    }

    private void updateInitialHeatmaps() {
        List<PlatformHeatmap> list = this.initialHeatmaps;
        if (list != null) {
            this.heatmapsController.addHeatmaps(list);
        }
    }

    private void updateInitialMarkers() {
        List<PlatformMarker> list = this.initialMarkers;
        if (list != null) {
            this.markersController.addMarkers(list);
        }
    }

    private void updateInitialPolygons() {
        List<PlatformPolygon> list = this.initialPolygons;
        if (list != null) {
            this.polygonsController.addPolygons(list);
        }
    }

    private void updateInitialPolylines() {
        List<PlatformPolyline> list = this.initialPolylines;
        if (list != null) {
            this.polylinesController.addPolylines(list);
        }
    }

    private void updateInitialTileOverlays() {
        List<PlatformTileOverlay> list = this.initialTileOverlays;
        if (list != null) {
            this.tileOverlaysController.addTileOverlays(list);
        }
    }

    private boolean updateMapStyle(String str) {
        e3.n nVar = (str == null || str.isEmpty()) ? null : new e3.n(str);
        o oVar = this.googleMap;
        Objects.requireNonNull(oVar);
        try {
            d3.g gVar = oVar.f6535a;
            Parcel K5 = gVar.K();
            r.c(K5, nVar);
            Parcel f6 = gVar.f(K5, 91);
            boolean z2 = f6.readInt() != 0;
            f6.recycle();
            this.lastSetStyleSucceeded = z2;
            return z2;
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @SuppressLint({"MissingPermission"})
    private void updateMyLocationSettings() {
        if (!hasLocationPermission()) {
            Log.e(TAG, "Cannot enable MyLocation layer as location permissions are not granted");
            return;
        }
        o oVar = this.googleMap;
        boolean z2 = this.myLocationEnabled;
        oVar.getClass();
        try {
            d3.g gVar = oVar.f6535a;
            Parcel K5 = gVar.K();
            int i5 = r.f3530a;
            K5.writeInt(z2 ? 1 : 0);
            gVar.M(K5, 22);
            C0184d e6 = this.googleMap.e();
            boolean z6 = this.myLocationButtonEnabled;
            e6.getClass();
            try {
                d3.c cVar = (d3.c) e6.f3142T;
                Parcel K6 = cVar.K();
                K6.writeInt(z6 ? 1 : 0);
                cVar.M(K6, 3);
            } catch (RemoteException e7) {
                throw new x(e7);
            }
        } catch (RemoteException e8) {
            throw new x(e8);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MapsApi
    public void animateCamera(PlatformCameraUpdate platformCameraUpdate, Long l6) {
        if (this.googleMap == null) {
            throw new FlutterError("GoogleMap uninitialized", "animateCamera called prior to map initialization", null);
        }
        C0741a cameraUpdateFromPigeon = Convert.cameraUpdateFromPigeon(platformCameraUpdate, this.density);
        if (l6 == null) {
            o oVar = this.googleMap;
            oVar.getClass();
            try {
                C.i(cameraUpdateFromPigeon, "CameraUpdate must not be null.");
                d3.g gVar = oVar.f6535a;
                O2.a aVar = cameraUpdateFromPigeon.f6534a;
                Parcel K5 = gVar.K();
                r.d(K5, aVar);
                gVar.M(K5, 5);
                return;
            } catch (RemoteException e6) {
                throw new x(e6);
            }
        }
        o oVar2 = this.googleMap;
        int intValue = l6.intValue();
        oVar2.getClass();
        try {
            C.i(cameraUpdateFromPigeon, "CameraUpdate must not be null.");
            d3.g gVar2 = oVar2.f6535a;
            O2.a aVar2 = cameraUpdateFromPigeon.f6534a;
            Parcel K6 = gVar2.K();
            r.d(K6, aVar2);
            K6.writeInt(intValue);
            K6.writeStrongBinder(null);
            gVar2.M(K6, 7);
        } catch (RemoteException e7) {
            throw new x(e7);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MapsInspectorApi
    public boolean areBuildingsEnabled() {
        o oVar = this.googleMap;
        Objects.requireNonNull(oVar);
        try {
            d3.g gVar = oVar.f6535a;
            Parcel f6 = gVar.f(gVar.K(), 40);
            int i5 = r.f3530a;
            boolean z2 = f6.readInt() != 0;
            f6.recycle();
            return z2;
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MapsInspectorApi
    public boolean areRotateGesturesEnabled() {
        o oVar = this.googleMap;
        Objects.requireNonNull(oVar);
        C0184d e6 = oVar.e();
        e6.getClass();
        try {
            d3.c cVar = (d3.c) e6.f3142T;
            Parcel f6 = cVar.f(cVar.K(), 15);
            int i5 = r.f3530a;
            boolean z2 = f6.readInt() != 0;
            f6.recycle();
            return z2;
        } catch (RemoteException e7) {
            throw new x(e7);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MapsInspectorApi
    public boolean areScrollGesturesEnabled() {
        o oVar = this.googleMap;
        Objects.requireNonNull(oVar);
        C0184d e6 = oVar.e();
        e6.getClass();
        try {
            d3.c cVar = (d3.c) e6.f3142T;
            Parcel f6 = cVar.f(cVar.K(), 12);
            int i5 = r.f3530a;
            boolean z2 = f6.readInt() != 0;
            f6.recycle();
            return z2;
        } catch (RemoteException e7) {
            throw new x(e7);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MapsInspectorApi
    public boolean areTiltGesturesEnabled() {
        o oVar = this.googleMap;
        Objects.requireNonNull(oVar);
        C0184d e6 = oVar.e();
        e6.getClass();
        try {
            d3.c cVar = (d3.c) e6.f3142T;
            Parcel f6 = cVar.f(cVar.K(), 14);
            int i5 = r.f3530a;
            boolean z2 = f6.readInt() != 0;
            f6.recycle();
            return z2;
        } catch (RemoteException e7) {
            throw new x(e7);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MapsInspectorApi
    public boolean areZoomControlsEnabled() {
        o oVar = this.googleMap;
        Objects.requireNonNull(oVar);
        C0184d e6 = oVar.e();
        e6.getClass();
        try {
            d3.c cVar = (d3.c) e6.f3142T;
            Parcel f6 = cVar.f(cVar.K(), 9);
            int i5 = r.f3530a;
            boolean z2 = f6.readInt() != 0;
            f6.recycle();
            return z2;
        } catch (RemoteException e7) {
            throw new x(e7);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MapsInspectorApi
    public boolean areZoomGesturesEnabled() {
        o oVar = this.googleMap;
        Objects.requireNonNull(oVar);
        C0184d e6 = oVar.e();
        e6.getClass();
        try {
            d3.c cVar = (d3.c) e6.f3142T;
            Parcel f6 = cVar.f(cVar.K(), 13);
            int i5 = r.f3530a;
            boolean z2 = f6.readInt() != 0;
            f6.recycle();
            return z2;
        } catch (RemoteException e7) {
            throw new x(e7);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MapsApi
    public void clearTileCache(String str) {
        this.tileOverlaysController.clearTileCache(str);
    }

    @Override // io.flutter.plugins.googlemaps.MapsApi
    public boolean didLastStyleSucceed() {
        return this.lastSetStyleSucceeded;
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public void dispose() {
        if (this.disposed) {
            return;
        }
        this.disposed = true;
        MapsApi.Companion.setUp(this.binaryMessenger, null, Integer.toString(this.id));
        MapsInspectorApi.Companion.setUp(this.binaryMessenger, null, Integer.toString(this.id));
        setGoogleMapListener(null);
        setMarkerCollectionListener(null);
        setClusterItemClickListener(null);
        setClusterItemInfoWindowClickListener(null);
        setClusterItemRenderedListener(null);
        destroyMapViewIfNecessary();
        AbstractC0691p lifecycle = this.lifecycleProvider.getLifecycle();
        if (lifecycle != null) {
            lifecycle.b(this);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MapsInspectorApi
    public PlatformCameraPosition getCameraPosition() {
        o oVar = this.googleMap;
        Objects.requireNonNull(oVar);
        return Convert.cameraPositionToPigeon(oVar.c());
    }

    @Override // io.flutter.plugins.googlemaps.MapsInspectorApi
    public List<PlatformCluster> getClusters(String str) {
        Set<? extends InterfaceC1882a> clustersWithClusterManagerId = this.clusterManagersController.getClustersWithClusterManagerId(str);
        ArrayList arrayList = new ArrayList(clustersWithClusterManagerId.size());
        Iterator<? extends InterfaceC1882a> it = clustersWithClusterManagerId.iterator();
        while (it.hasNext()) {
            arrayList.add(Convert.clusterToPigeon(str, it.next()));
        }
        return arrayList;
    }

    @Override // io.flutter.plugins.googlemaps.MapsInspectorApi
    public PlatformGroundOverlay getGroundOverlayInfo(String str) {
        e3.k groundOverlay = this.groundOverlaysController.getGroundOverlay(str);
        if (groundOverlay == null) {
            return null;
        }
        return Convert.groundOverlayToPigeon(groundOverlay, str, this.groundOverlaysController.isCreatedWithBounds(str));
    }

    @Override // io.flutter.plugins.googlemaps.MapsApi
    public PlatformLatLng getLatLng(PlatformPoint platformPoint) {
        o oVar = this.googleMap;
        if (oVar == null) {
            throw new FlutterError("GoogleMap uninitialized", "getLatLng called prior to map initialization", null);
        }
        C0184d d4 = oVar.d();
        Point pointFromPigeon = Convert.pointFromPigeon(platformPoint);
        C.h(pointFromPigeon);
        try {
            C1275b c1275b = (C1275b) d4.f3142T;
            O2.b bVar = new O2.b(pointFromPigeon);
            Parcel K5 = c1275b.K();
            r.d(K5, bVar);
            Parcel f6 = c1275b.f(K5, 1);
            LatLng latLng = (LatLng) r.a(f6, LatLng.CREATOR);
            f6.recycle();
            return Convert.latLngToPigeon(latLng);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MapsApi
    public PlatformPoint getScreenCoordinate(PlatformLatLng platformLatLng) {
        o oVar = this.googleMap;
        if (oVar == null) {
            throw new FlutterError("GoogleMap uninitialized", "getScreenCoordinate called prior to map initialization", null);
        }
        C0184d d4 = oVar.d();
        LatLng latLngFromPigeon = Convert.latLngFromPigeon(platformLatLng);
        C.h(latLngFromPigeon);
        try {
            C1275b c1275b = (C1275b) d4.f3142T;
            Parcel K5 = c1275b.K();
            r.c(K5, latLngFromPigeon);
            Parcel f6 = c1275b.f(K5, 2);
            O2.a M5 = O2.b.M(f6.readStrongBinder());
            f6.recycle();
            return Convert.pointToPigeon((Point) O2.b.N(M5));
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MapsInspectorApi
    public PlatformTileLayer getTileOverlayInfo(String str) {
        Parcel parcel;
        boolean z2;
        e3.C tileOverlay = this.tileOverlaysController.getTileOverlay(str);
        if (tileOverlay == null) {
            return null;
        }
        V2.o oVar = tileOverlay.f8625a;
        try {
            V2.m mVar = (V2.m) oVar;
            Parcel f6 = mVar.f(mVar.K(), 7);
            int i5 = r.f3530a;
            if (f6.readInt() != 0) {
                parcel = f6;
                z2 = true;
            } else {
                parcel = f6;
                z2 = false;
            }
            parcel.recycle();
            try {
                V2.m mVar2 = (V2.m) oVar;
                Parcel f7 = mVar2.f(mVar2.K(), 11);
                boolean z6 = f7.readInt() != 0;
                f7.recycle();
                try {
                    V2.m mVar3 = (V2.m) oVar;
                    Parcel f8 = mVar3.f(mVar3.K(), 13);
                    float readFloat = f8.readFloat();
                    f8.recycle();
                    double d4 = readFloat;
                    try {
                        V2.m mVar4 = (V2.m) oVar;
                        Parcel f9 = mVar4.f(mVar4.K(), 5);
                        float readFloat2 = f9.readFloat();
                        f9.recycle();
                        return new PlatformTileLayer(z2, z6, d4, readFloat2);
                    } catch (RemoteException e6) {
                        throw new x(e6);
                    }
                } catch (RemoteException e7) {
                    throw new x(e7);
                }
            } catch (RemoteException e8) {
                throw new x(e8);
            }
        } catch (RemoteException e9) {
            throw new x(e9);
        }
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public View getView() {
        return this.mapView;
    }

    @Override // io.flutter.plugins.googlemaps.MapsApi
    public PlatformLatLngBounds getVisibleRegion() {
        o oVar = this.googleMap;
        if (oVar != null) {
            return Convert.latLngBoundsToPigeon(oVar.d().e().f8636W);
        }
        throw new FlutterError("GoogleMap uninitialized", "getVisibleRegion called prior to map initialization", null);
    }

    @Override // io.flutter.plugins.googlemaps.MapsApi
    public double getZoomLevel() {
        if (this.googleMap != null) {
            return r0.c().f8010T;
        }
        throw new FlutterError("GoogleMap uninitialized", "getZoomLevel called prior to map initialization", null);
    }

    @Override // io.flutter.plugins.googlemaps.MapsInspectorApi
    public PlatformZoomRange getZoomRange() {
        o oVar = this.googleMap;
        Objects.requireNonNull(oVar);
        try {
            d3.g gVar = oVar.f6535a;
            Parcel f6 = gVar.f(gVar.K(), 3);
            float readFloat = f6.readFloat();
            f6.recycle();
            Double valueOf = Double.valueOf(readFloat);
            o oVar2 = this.googleMap;
            Objects.requireNonNull(oVar2);
            try {
                d3.g gVar2 = oVar2.f6535a;
                Parcel f7 = gVar2.f(gVar2.K(), 2);
                float readFloat2 = f7.readFloat();
                f7.recycle();
                return new PlatformZoomRange(valueOf, Double.valueOf(readFloat2));
            } catch (RemoteException e6) {
                throw new x(e6);
            }
        } catch (RemoteException e7) {
            throw new x(e7);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MapsApi
    public void hideInfoWindow(String str) {
        this.markersController.hideMarkerInfoWindow(str);
    }

    public void init() {
        this.lifecycleProvider.getLifecycle().a(this);
        p pVar = this.mapView;
        pVar.getClass();
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("getMapAsync() must be called on the main thread");
        }
        C0714c c0714c = pVar.f6538S;
        B0 b02 = (B0) c0714c.f6411a;
        if (b02 != null) {
            b02.n(this);
        } else {
            ((ArrayList) c0714c.f6419i).add(this);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MapsApi
    public boolean isAdvancedMarkersAvailable() {
        o oVar = this.googleMap;
        V2.c cVar = null;
        if (oVar == null) {
            throw new FlutterError("GoogleMap uninitialized", "isAdvancedMarkersAvailable() called prior to map initialization", null);
        }
        if (oVar.f6536b == null) {
            try {
                d3.g gVar = oVar.f6535a;
                Parcel f6 = gVar.f(gVar.K(), 109);
                IBinder readStrongBinder = f6.readStrongBinder();
                int i5 = V2.b.f3526d;
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMapCapabilitiesDelegate");
                    cVar = queryLocalInterface instanceof V2.c ? (V2.c) queryLocalInterface : new C0209a(readStrongBinder, "com.google.android.gms.maps.model.internal.IMapCapabilitiesDelegate", 3);
                }
                f6.recycle();
                oVar.f6536b = new C0184d(cVar);
            } catch (RemoteException e6) {
                throw new x(e6);
            }
        }
        C0184d c0184d = oVar.f6536b;
        c0184d.getClass();
        try {
            C0209a c0209a = (C0209a) ((V2.c) c0184d.f3142T);
            boolean z2 = true;
            Parcel f7 = c0209a.f(c0209a.K(), 1);
            int i6 = r.f3530a;
            if (f7.readInt() == 0) {
                z2 = false;
            }
            f7.recycle();
            return z2;
        } catch (RemoteException e7) {
            throw new x(e7);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MapsInspectorApi
    public boolean isCompassEnabled() {
        o oVar = this.googleMap;
        Objects.requireNonNull(oVar);
        C0184d e6 = oVar.e();
        e6.getClass();
        try {
            d3.c cVar = (d3.c) e6.f3142T;
            Parcel f6 = cVar.f(cVar.K(), 10);
            int i5 = r.f3530a;
            boolean z2 = f6.readInt() != 0;
            f6.recycle();
            return z2;
        } catch (RemoteException e7) {
            throw new x(e7);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MapsApi
    public boolean isInfoWindowShown(String str) {
        return this.markersController.isInfoWindowShown(str);
    }

    @Override // io.flutter.plugins.googlemaps.MapsInspectorApi
    public Boolean isLiteModeEnabled() {
        return this.options.f7999c0;
    }

    @Override // io.flutter.plugins.googlemaps.MapsInspectorApi
    public boolean isMapToolbarEnabled() {
        o oVar = this.googleMap;
        Objects.requireNonNull(oVar);
        C0184d e6 = oVar.e();
        e6.getClass();
        try {
            d3.c cVar = (d3.c) e6.f3142T;
            Parcel f6 = cVar.f(cVar.K(), 19);
            int i5 = r.f3530a;
            boolean z2 = f6.readInt() != 0;
            f6.recycle();
            return z2;
        } catch (RemoteException e7) {
            throw new x(e7);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MapsInspectorApi
    public boolean isMyLocationButtonEnabled() {
        o oVar = this.googleMap;
        Objects.requireNonNull(oVar);
        C0184d e6 = oVar.e();
        e6.getClass();
        try {
            d3.c cVar = (d3.c) e6.f3142T;
            Parcel f6 = cVar.f(cVar.K(), 11);
            int i5 = r.f3530a;
            boolean z2 = f6.readInt() != 0;
            f6.recycle();
            return z2;
        } catch (RemoteException e7) {
            throw new x(e7);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MapsInspectorApi
    public boolean isTrafficEnabled() {
        o oVar = this.googleMap;
        Objects.requireNonNull(oVar);
        try {
            d3.g gVar = oVar.f6535a;
            Parcel f6 = gVar.f(gVar.K(), 17);
            int i5 = r.f3530a;
            boolean z2 = f6.readInt() != 0;
            f6.recycle();
            return z2;
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MapsApi
    public void moveCamera(PlatformCameraUpdate platformCameraUpdate) {
        o oVar = this.googleMap;
        if (oVar == null) {
            throw new FlutterError("GoogleMap uninitialized", "moveCamera called prior to map initialization", null);
        }
        C0741a cameraUpdateFromPigeon = Convert.cameraUpdateFromPigeon(platformCameraUpdate, this.density);
        try {
            C.i(cameraUpdateFromPigeon, "CameraUpdate must not be null.");
            d3.g gVar = oVar.f6535a;
            O2.a aVar = cameraUpdateFromPigeon.f6534a;
            Parcel K5 = gVar.K();
            r.d(K5, aVar);
            gVar.M(K5, 4);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapListener, c3.InterfaceC0742b
    public void onCameraIdle() {
        this.clusterManagersController.onCameraIdle();
        this.flutterApi.onCameraIdle(new a(4));
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapListener, c3.InterfaceC0743c
    public void onCameraMove() {
        if (this.trackCameraPosition) {
            this.flutterApi.onCameraMove(Convert.cameraPositionToPigeon(this.googleMap.c()), new a(5));
        }
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapListener, c3.InterfaceC0744d
    public void onCameraMoveStarted(int i5) {
        this.flutterApi.onCameraMoveStarted(new a(6));
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapListener, c3.InterfaceC0745e
    public void onCircleClick(C1311f c1311f) {
        this.circlesController.onCircleTap(c1311f.a());
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onCreate(InterfaceC0695u interfaceC0695u) {
        if (this.disposed) {
            return;
        }
        this.mapView.a(null);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onDestroy(InterfaceC0695u interfaceC0695u) {
        interfaceC0695u.getLifecycle().b(this);
        if (this.disposed) {
            return;
        }
        destroyMapViewIfNecessary();
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapListener, c3.InterfaceC0746f
    public void onGroundOverlayClick(e3.k kVar) {
        this.groundOverlaysController.onGroundOverlayTap(kVar.b());
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapListener, c3.g
    public void onInfoWindowClick(e3.o oVar) {
        this.markersController.onInfoWindowTap(oVar.a());
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapListener, c3.i
    public void onMapClick(LatLng latLng) {
        this.flutterApi.onTap(Convert.latLngToPigeon(latLng), new a(2));
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapListener, c3.j
    public void onMapLongClick(LatLng latLng) {
        this.flutterApi.onLongPress(Convert.latLngToPigeon(latLng), new a(3));
    }

    @Override // c3.s
    public void onMapReady(o oVar) {
        this.googleMap = oVar;
        boolean z2 = this.indoorEnabled;
        oVar.getClass();
        try {
            d3.g gVar = oVar.f6535a;
            Parcel K5 = gVar.K();
            int i5 = r.f3530a;
            K5.writeInt(z2 ? 1 : 0);
            Parcel f6 = gVar.f(K5, 20);
            f6.readInt();
            f6.recycle();
            this.googleMap.f(this.trafficEnabled);
            o oVar2 = this.googleMap;
            boolean z6 = this.buildingsEnabled;
            oVar2.getClass();
            try {
                d3.g gVar2 = oVar2.f6535a;
                Parcel K6 = gVar2.K();
                K6.writeInt(z6 ? 1 : 0);
                gVar2.M(K6, 41);
                installInvalidator();
                R4.l lVar = this.mapReadyCallback;
                if (lVar != null) {
                    ResultUtilsKt.completeWithUnitSuccess(lVar);
                    this.mapReadyCallback = null;
                }
                setGoogleMapListener(this);
                A3.c cVar = new A3.c(oVar);
                this.markerManager = cVar;
                this.markerCollection = new A3.b(cVar);
                updateMyLocationSettings();
                this.markersController.setCollection(this.markerCollection);
                this.clusterManagersController.init(oVar, this.markerManager);
                this.polygonsController.setGoogleMap(oVar);
                this.polylinesController.setGoogleMap(oVar);
                this.circlesController.setGoogleMap(oVar);
                this.heatmapsController.setGoogleMap(oVar);
                this.tileOverlaysController.setGoogleMap(oVar);
                this.groundOverlaysController.setGoogleMap(oVar);
                setMarkerCollectionListener(this);
                setClusterItemClickListener(this);
                setClusterItemInfoWindowClickListener(this);
                setClusterItemRenderedListener(this);
                updateInitialClusterManagers();
                updateInitialMarkers();
                updateInitialPolygons();
                updateInitialPolylines();
                updateInitialCircles();
                updateInitialHeatmaps();
                updateInitialTileOverlays();
                updateInitialGroundOverlays();
                List<Float> list = this.initialPadding;
                if (list != null && list.size() == 4) {
                    setPadding(this.initialPadding.get(0).floatValue(), this.initialPadding.get(1).floatValue(), this.initialPadding.get(2).floatValue(), this.initialPadding.get(3).floatValue());
                }
                String str = this.initialMapStyle;
                if (str != null) {
                    updateMapStyle(str);
                    this.initialMapStyle = null;
                }
            } catch (RemoteException e6) {
                throw new x(e6);
            }
        } catch (RemoteException e7) {
            throw new x(e7);
        }
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapListener, c3.k
    public boolean onMarkerClick(e3.o oVar) {
        return this.markersController.onMapsMarkerTap(oVar.a());
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapListener, c3.l
    public void onMarkerDrag(e3.o oVar) {
        this.markersController.onMarkerDrag(oVar.a(), oVar.b());
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapListener, c3.l
    public void onMarkerDragEnd(e3.o oVar) {
        this.markersController.onMarkerDragEnd(oVar.a(), oVar.b());
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapListener, c3.l
    public void onMarkerDragStart(e3.o oVar) {
        this.markersController.onMarkerDragStart(oVar.a(), oVar.b());
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onPause(InterfaceC0695u interfaceC0695u) {
        if (this.disposed) {
            return;
        }
        C0714c c0714c = this.mapView.f6538S;
        c0714c.getClass();
        c0714c.d(null, new O2.e(c0714c, 1));
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapListener, c3.m
    public void onPolygonClick(t tVar) {
        this.polygonsController.onPolygonTap(tVar.a());
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapListener, c3.n
    public void onPolylineClick(v vVar) {
        this.polylinesController.onPolylineTap(vVar.a());
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding.OnSaveInstanceStateListener
    public void onRestoreInstanceState(Bundle bundle) {
        if (this.disposed) {
            return;
        }
        this.mapView.a(bundle);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onResume(InterfaceC0695u interfaceC0695u) {
        if (this.disposed) {
            return;
        }
        C0714c c0714c = this.mapView.f6538S;
        c0714c.getClass();
        c0714c.d(null, new O2.e(c0714c, 1));
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding.OnSaveInstanceStateListener
    public void onSaveInstanceState(Bundle bundle) {
        if (this.disposed) {
            return;
        }
        C0714c c0714c = this.mapView.f6538S;
        B0 b02 = (B0) c0714c.f6411a;
        if (b02 == null) {
            Bundle bundle2 = (Bundle) c0714c.f6412b;
            if (bundle2 != null) {
                bundle.putAll(bundle2);
                return;
            }
            return;
        }
        try {
            Bundle bundle3 = new Bundle();
            d3.d.b(bundle, bundle3);
            d3.h hVar = (d3.h) b02.f64U;
            Parcel K5 = hVar.K();
            r.c(K5, bundle3);
            Parcel f6 = hVar.f(K5, 7);
            if (f6.readInt() != 0) {
                bundle3.readFromParcel(f6);
            }
            f6.recycle();
            d3.d.b(bundle3, bundle);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStart(InterfaceC0695u interfaceC0695u) {
        if (this.disposed) {
            return;
        }
        C0714c c0714c = this.mapView.f6538S;
        c0714c.getClass();
        c0714c.d(null, new O2.e(c0714c, 0));
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStop(InterfaceC0695u interfaceC0695u) {
        if (this.disposed) {
            return;
        }
        C0714c c0714c = this.mapView.f6538S;
        B0 b02 = (B0) c0714c.f6411a;
        if (b02 == null) {
            c0714c.c(4);
            return;
        }
        try {
            d3.h hVar = (d3.h) b02.f64U;
            hVar.M(hVar.K(), 13);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setBuildingsEnabled(boolean z2) {
        this.buildingsEnabled = z2;
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setCameraTargetBounds(LatLngBounds latLngBounds) {
        o oVar = this.googleMap;
        oVar.getClass();
        try {
            d3.g gVar = oVar.f6535a;
            Parcel K5 = gVar.K();
            r.c(K5, latLngBounds);
            gVar.M(K5, 95);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    public void setClusterItemClickListener(x3.g gVar) {
        if (this.googleMap == null) {
            Log.v(TAG, "Controller was disposed before GoogleMap was ready.");
        } else {
            this.clusterManagersController.setClusterItemClickListener(gVar);
        }
    }

    public void setClusterItemInfoWindowClickListener(x3.h hVar) {
        if (this.googleMap == null) {
            Log.v(TAG, "Controller was disposed before GoogleMap was ready.");
        } else {
            this.clusterManagersController.setClusterItemInfoWindowClickListener(hVar);
        }
    }

    public void setClusterItemRenderedListener(ClusterManagersController.OnClusterItemRendered<MarkerBuilder> onClusterItemRendered) {
        if (this.googleMap == null) {
            Log.v(TAG, "Controller was disposed before GoogleMap was ready.");
        } else {
            this.clusterManagersController.setClusterItemRenderedListener(onClusterItemRendered);
        }
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setCompassEnabled(boolean z2) {
        C0184d e6 = this.googleMap.e();
        e6.getClass();
        try {
            d3.c cVar = (d3.c) e6.f3142T;
            Parcel K5 = cVar.K();
            int i5 = r.f3530a;
            K5.writeInt(z2 ? 1 : 0);
            cVar.M(K5, 2);
        } catch (RemoteException e7) {
            throw new x(e7);
        }
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setIndoorEnabled(boolean z2) {
        this.indoorEnabled = z2;
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setInitialCircles(List<PlatformCircle> list) {
        this.initialCircles = list;
        if (this.googleMap != null) {
            updateInitialCircles();
        }
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setInitialClusterManagers(List<PlatformClusterManager> list) {
        this.initialClusterManagers = list;
        if (this.googleMap != null) {
            updateInitialClusterManagers();
        }
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setInitialGroundOverlays(List<PlatformGroundOverlay> list) {
        this.initialGroundOverlays = list;
        if (this.googleMap != null) {
            updateInitialGroundOverlays();
        }
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setInitialHeatmaps(List<PlatformHeatmap> list) {
        this.initialHeatmaps = list;
        if (this.googleMap != null) {
            updateInitialHeatmaps();
        }
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setInitialMarkers(List<PlatformMarker> list) {
        this.initialMarkers = list;
        if (this.googleMap != null) {
            updateInitialMarkers();
        }
    }

    public void setInitialPadding(float f6, float f7, float f8, float f9) {
        List<Float> list = this.initialPadding;
        if (list == null) {
            this.initialPadding = new ArrayList();
        } else {
            list.clear();
        }
        this.initialPadding.add(Float.valueOf(f6));
        this.initialPadding.add(Float.valueOf(f7));
        this.initialPadding.add(Float.valueOf(f8));
        this.initialPadding.add(Float.valueOf(f9));
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setInitialPolygons(List<PlatformPolygon> list) {
        this.initialPolygons = list;
        if (this.googleMap != null) {
            updateInitialPolygons();
        }
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setInitialPolylines(List<PlatformPolyline> list) {
        this.initialPolylines = list;
        if (this.googleMap != null) {
            updateInitialPolylines();
        }
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setInitialTileOverlays(List<PlatformTileOverlay> list) {
        this.initialTileOverlays = list;
        if (this.googleMap != null) {
            updateInitialTileOverlays();
        }
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setLiteModeEnabled(boolean z2) {
        this.options.f7999c0 = Boolean.valueOf(z2);
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setMapStyle(String str) {
        if (this.googleMap == null) {
            this.initialMapStyle = str;
        } else {
            updateMapStyle(str);
        }
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setMapToolbarEnabled(boolean z2) {
        C0184d e6 = this.googleMap.e();
        e6.getClass();
        try {
            d3.c cVar = (d3.c) e6.f3142T;
            Parcel K5 = cVar.K();
            int i5 = r.f3530a;
            K5.writeInt(z2 ? 1 : 0);
            cVar.M(K5, 18);
        } catch (RemoteException e7) {
            throw new x(e7);
        }
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setMapType(int i5) {
        o oVar = this.googleMap;
        oVar.getClass();
        try {
            d3.g gVar = oVar.f6535a;
            Parcel K5 = gVar.K();
            K5.writeInt(i5);
            gVar.M(K5, 16);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    public void setMarkerCollectionListener(GoogleMapListener googleMapListener) {
        if (this.googleMap == null) {
            Log.v(TAG, "Controller was disposed before GoogleMap was ready.");
            return;
        }
        A3.b bVar = this.markerCollection;
        bVar.f36e = googleMapListener;
        bVar.f37f = googleMapListener;
        bVar.f34c = googleMapListener;
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setMinMaxZoomPreference(Float f6, Float f7) {
        o oVar = this.googleMap;
        oVar.getClass();
        try {
            d3.g gVar = oVar.f6535a;
            gVar.M(gVar.K(), 94);
            if (f6 != null) {
                o oVar2 = this.googleMap;
                float floatValue = f6.floatValue();
                oVar2.getClass();
                try {
                    d3.g gVar2 = oVar2.f6535a;
                    Parcel K5 = gVar2.K();
                    K5.writeFloat(floatValue);
                    gVar2.M(K5, 92);
                } catch (RemoteException e6) {
                    throw new x(e6);
                }
            }
            if (f7 != null) {
                o oVar3 = this.googleMap;
                float floatValue2 = f7.floatValue();
                oVar3.getClass();
                try {
                    d3.g gVar3 = oVar3.f6535a;
                    Parcel K6 = gVar3.K();
                    K6.writeFloat(floatValue2);
                    gVar3.M(K6, 93);
                } catch (RemoteException e7) {
                    throw new x(e7);
                }
            }
        } catch (RemoteException e8) {
            throw new x(e8);
        }
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setMyLocationButtonEnabled(boolean z2) {
        if (this.myLocationButtonEnabled == z2) {
            return;
        }
        this.myLocationButtonEnabled = z2;
        if (this.googleMap != null) {
            updateMyLocationSettings();
        }
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setMyLocationEnabled(boolean z2) {
        if (this.myLocationEnabled == z2) {
            return;
        }
        this.myLocationEnabled = z2;
        if (this.googleMap != null) {
            updateMyLocationSettings();
        }
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setPadding(float f6, float f7, float f8, float f9) {
        o oVar = this.googleMap;
        if (oVar == null) {
            setInitialPadding(f6, f7, f8, f9);
            return;
        }
        float f10 = this.density;
        int i5 = (int) (f7 * f10);
        int i6 = (int) (f6 * f10);
        int i7 = (int) (f9 * f10);
        int i8 = (int) (f8 * f10);
        oVar.getClass();
        try {
            d3.g gVar = oVar.f6535a;
            Parcel K5 = gVar.K();
            K5.writeInt(i5);
            K5.writeInt(i6);
            K5.writeInt(i7);
            K5.writeInt(i8);
            gVar.M(K5, 39);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setRotateGesturesEnabled(boolean z2) {
        C0184d e6 = this.googleMap.e();
        e6.getClass();
        try {
            d3.c cVar = (d3.c) e6.f3142T;
            Parcel K5 = cVar.K();
            int i5 = r.f3530a;
            K5.writeInt(z2 ? 1 : 0);
            cVar.M(K5, 7);
        } catch (RemoteException e7) {
            throw new x(e7);
        }
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setScrollGesturesEnabled(boolean z2) {
        C0184d e6 = this.googleMap.e();
        e6.getClass();
        try {
            d3.c cVar = (d3.c) e6.f3142T;
            Parcel K5 = cVar.K();
            int i5 = r.f3530a;
            K5.writeInt(z2 ? 1 : 0);
            cVar.M(K5, 4);
        } catch (RemoteException e7) {
            throw new x(e7);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MapsApi
    public boolean setStyle(String str) {
        return updateMapStyle(str);
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setTiltGesturesEnabled(boolean z2) {
        C0184d e6 = this.googleMap.e();
        e6.getClass();
        try {
            d3.c cVar = (d3.c) e6.f3142T;
            Parcel K5 = cVar.K();
            int i5 = r.f3530a;
            K5.writeInt(z2 ? 1 : 0);
            cVar.M(K5, 6);
        } catch (RemoteException e7) {
            throw new x(e7);
        }
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setTrackCameraPosition(boolean z2) {
        this.trackCameraPosition = z2;
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setTrafficEnabled(boolean z2) {
        this.trafficEnabled = z2;
        o oVar = this.googleMap;
        if (oVar == null) {
            return;
        }
        oVar.f(z2);
    }

    public void setView(p pVar) {
        this.mapView = pVar;
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setZoomControlsEnabled(boolean z2) {
        if (this.zoomControlsEnabled == z2) {
            return;
        }
        this.zoomControlsEnabled = z2;
        o oVar = this.googleMap;
        if (oVar != null) {
            C0184d e6 = oVar.e();
            e6.getClass();
            try {
                d3.c cVar = (d3.c) e6.f3142T;
                Parcel K5 = cVar.K();
                int i5 = r.f3530a;
                K5.writeInt(z2 ? 1 : 0);
                cVar.M(K5, 1);
            } catch (RemoteException e7) {
                throw new x(e7);
            }
        }
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setZoomGesturesEnabled(boolean z2) {
        C0184d e6 = this.googleMap.e();
        e6.getClass();
        try {
            d3.c cVar = (d3.c) e6.f3142T;
            Parcel K5 = cVar.K();
            int i5 = r.f3530a;
            K5.writeInt(z2 ? 1 : 0);
            cVar.M(K5, 5);
        } catch (RemoteException e7) {
            throw new x(e7);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MapsApi
    public void showInfoWindow(String str) {
        this.markersController.showMarkerInfoWindow(str);
    }

    @Override // io.flutter.plugins.googlemaps.MapsApi
    public void takeSnapshot(R4.l lVar) {
        o oVar = this.googleMap;
        if (oVar == null) {
            ResultUtilsKt.completeWithError(lVar, new FlutterError("GoogleMap uninitialized", "takeSnapshot", null));
            return;
        }
        c cVar = new c(lVar);
        try {
            d3.g gVar = oVar.f6535a;
            u uVar = new u(oVar, cVar);
            Parcel K5 = gVar.K();
            r.d(K5, uVar);
            K5.writeStrongBinder(null);
            gVar.M(K5, 38);
        } catch (RemoteException e6) {
            throw new x(e6);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MapsApi
    public void updateCircles(List<PlatformCircle> list, List<PlatformCircle> list2, List<String> list3) {
        this.circlesController.addCircles(list);
        this.circlesController.changeCircles(list2);
        this.circlesController.removeCircles(list3);
    }

    @Override // io.flutter.plugins.googlemaps.MapsApi
    public void updateClusterManagers(List<PlatformClusterManager> list, List<String> list2) {
        this.clusterManagersController.addClusterManagers(list);
        this.clusterManagersController.removeClusterManagers(list2);
    }

    @Override // io.flutter.plugins.googlemaps.MapsApi
    public void updateGroundOverlays(List<PlatformGroundOverlay> list, List<PlatformGroundOverlay> list2, List<String> list3) {
        this.groundOverlaysController.addGroundOverlays(list);
        this.groundOverlaysController.changeGroundOverlays(list2);
        this.groundOverlaysController.removeGroundOverlays(list3);
    }

    @Override // io.flutter.plugins.googlemaps.MapsApi
    public void updateHeatmaps(List<PlatformHeatmap> list, List<PlatformHeatmap> list2, List<String> list3) {
        this.heatmapsController.addHeatmaps(list);
        this.heatmapsController.changeHeatmaps(list2);
        this.heatmapsController.removeHeatmaps(list3);
    }

    @Override // io.flutter.plugins.googlemaps.MapsApi
    public void updateMapConfiguration(PlatformMapConfiguration platformMapConfiguration) {
        Convert.interpretMapConfiguration(platformMapConfiguration, this);
    }

    @Override // io.flutter.plugins.googlemaps.MapsApi
    public void updateMarkers(List<PlatformMarker> list, List<PlatformMarker> list2, List<String> list3) {
        this.markersController.addMarkers(list);
        this.markersController.changeMarkers(list2);
        this.markersController.removeMarkers(list3);
    }

    @Override // io.flutter.plugins.googlemaps.MapsApi
    public void updatePolygons(List<PlatformPolygon> list, List<PlatformPolygon> list2, List<String> list3) {
        this.polygonsController.addPolygons(list);
        this.polygonsController.changePolygons(list2);
        this.polygonsController.removePolygons(list3);
    }

    @Override // io.flutter.plugins.googlemaps.MapsApi
    public void updatePolylines(List<PlatformPolyline> list, List<PlatformPolyline> list2, List<String> list3) {
        this.polylinesController.addPolylines(list);
        this.polylinesController.changePolylines(list2);
        this.polylinesController.removePolylines(list3);
    }

    @Override // io.flutter.plugins.googlemaps.MapsApi
    public void updateTileOverlays(List<PlatformTileOverlay> list, List<PlatformTileOverlay> list2, List<String> list3) {
        this.tileOverlaysController.addTileOverlays(list);
        this.tileOverlaysController.changeTileOverlays(list2);
        this.tileOverlaysController.removeTileOverlays(list3);
    }

    @Override // io.flutter.plugins.googlemaps.MapsApi
    public void waitForMap(R4.l lVar) {
        if (this.googleMap == null) {
            this.mapReadyCallback = lVar;
        } else {
            ResultUtilsKt.completeWithUnitSuccess(lVar);
        }
    }

    @Override // x3.g
    public boolean onClusterItemClick(MarkerBuilder markerBuilder) {
        return this.markersController.onMarkerTap(markerBuilder.markerId());
    }

    @Override // x3.h
    public void onClusterItemInfoWindowClick(MarkerBuilder markerBuilder) {
        this.markersController.onClusterItemInfoWindowTap(markerBuilder.markerId());
    }

    @Override // io.flutter.plugins.googlemaps.ClusterManagersController.OnClusterItemRendered
    public void onClusterItemRendered(MarkerBuilder markerBuilder, e3.o oVar) {
        this.markersController.onClusterItemRendered(markerBuilder, oVar);
    }

    public GoogleMapController(int i5, Context context, BinaryMessenger binaryMessenger, MapsCallbackApi mapsCallbackApi, LifecycleProvider lifecycleProvider, GoogleMapOptions googleMapOptions, ClusterManagersController clusterManagersController, MarkersController markersController, PolygonsController polygonsController, PolylinesController polylinesController, CirclesController circlesController, HeatmapsController heatmapsController, TileOverlaysController tileOverlaysController, GroundOverlaysController groundOverlaysController) {
        this.id = i5;
        this.context = context;
        this.binaryMessenger = binaryMessenger;
        this.flutterApi = mapsCallbackApi;
        this.options = googleMapOptions;
        this.mapView = new p(context, googleMapOptions);
        this.density = context.getResources().getDisplayMetrics().density;
        this.lifecycleProvider = lifecycleProvider;
        this.clusterManagersController = clusterManagersController;
        this.markersController = markersController;
        this.polygonsController = polygonsController;
        this.polylinesController = polylinesController;
        this.circlesController = circlesController;
        this.heatmapsController = heatmapsController;
        this.tileOverlaysController = tileOverlaysController;
        this.groundOverlaysController = groundOverlaysController;
    }
}
