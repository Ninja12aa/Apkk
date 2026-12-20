package io.flutter.plugins.googlemaps;

import O5.A;
import O5.B;
import O5.C;
import O5.C0975a;
import O5.C0977c;
import O5.C0978d;
import O5.D;
import O5.x;
import O5.y;
import O5.z;
import P5.InterfaceC1007b;
import Q5.C1019g;
import Q5.C1025m;
import Q5.C1027o;
import Q5.C1028p;
import Q5.C1029q;
import Q5.C1032u;
import Q5.C1034w;
import Q5.C1037z;
import Q5.F;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.os.Looper;
import android.os.Process;
import android.os.RemoteException;
import android.util.Log;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.InterfaceC1494q;
import androidx.lifecycle.Lifecycle;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import g8.b.a;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.BinaryMessenger;
import io.flutter.plugin.platform.PlatformView;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import kotlin.Result;
import p174kotlin.Unit;
import p174kotlin.jvm.functions.Function1;
import p275r5.C3247p;

/* JADX INFO: loaded from: classes3.dex */
class GoogleMapController implements ActivityPluginBinding.OnSaveInstanceStateListener, d8.c.e<MarkerBuilder>, d8.c.f<MarkerBuilder>, ClusterManagersController.OnClusterItemRendered<MarkerBuilder>, DefaultLifecycleObserver, GoogleMapListener, GoogleMapOptionsSink, MapsApi, MapsInspectorApi, O5.f, PlatformView {
    private static final String TAG = "GoogleMapController";
    private final BinaryMessenger binaryMessenger;
    private final CirclesController circlesController;
    private final ClusterManagersController clusterManagersController;
    private final Context context;
    final float density;
    private final MapsCallbackApi flutterApi;
    private C0977c googleMap;
    private final GroundOverlaysController groundOverlaysController;
    private final HeatmapsController heatmapsController;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private final int f29008id;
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
    private Function1<? super Result<Unit>, Unit> mapReadyCallback;
    private C0978d mapView;
    private g8.b.a markerCollection;
    private p103g8.b markerManager;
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

    public GoogleMapController(int i10, Context context, BinaryMessenger binaryMessenger, LifecycleProvider lifecycleProvider, GoogleMapOptions googleMapOptions, @NonNull PlatformMarkerType platformMarkerType) {
        this.f29008id = i10;
        this.context = context;
        this.options = googleMapOptions;
        this.mapView = new C0978d(context, googleMapOptions);
        float f10 = context.getResources().getDisplayMetrics().density;
        this.density = f10;
        this.binaryMessenger = binaryMessenger;
        MapsCallbackApi mapsCallbackApi = new MapsCallbackApi(binaryMessenger, Integer.toString(i10));
        this.flutterApi = mapsCallbackApi;
        MapsApi.INSTANCE.setUp(binaryMessenger, this, Integer.toString(i10));
        MapsInspectorApi.INSTANCE.setUp(binaryMessenger, this, Integer.toString(i10));
        AssetManager assets = context.getAssets();
        this.lifecycleProvider = lifecycleProvider;
        ClusterManagersController clusterManagersController = new ClusterManagersController(mapsCallbackApi, context, platformMarkerType);
        this.clusterManagersController = clusterManagersController;
        this.markersController = new MarkersController(mapsCallbackApi, clusterManagersController, assets, f10, new Convert.BitmapDescriptorFactoryWrapper(), platformMarkerType);
        this.polygonsController = new PolygonsController(mapsCallbackApi, f10);
        this.polylinesController = new PolylinesController(mapsCallbackApi, assets, f10);
        this.circlesController = new CirclesController(mapsCallbackApi, f10);
        this.heatmapsController = new HeatmapsController();
        this.tileOverlaysController = new TileOverlaysController(mapsCallbackApi);
        this.groundOverlaysController = new GroundOverlaysController(mapsCallbackApi, assets, f10);
    }

    public GoogleMapController(int i10, Context context, BinaryMessenger binaryMessenger, MapsCallbackApi mapsCallbackApi, LifecycleProvider lifecycleProvider, GoogleMapOptions googleMapOptions, ClusterManagersController clusterManagersController, MarkersController markersController, PolygonsController polygonsController, PolylinesController polylinesController, CirclesController circlesController, HeatmapsController heatmapsController, TileOverlaysController tileOverlaysController, GroundOverlaysController groundOverlaysController) {
        this.f29008id = i10;
        this.context = context;
        this.binaryMessenger = binaryMessenger;
        this.flutterApi = mapsCallbackApi;
        this.options = googleMapOptions;
        this.mapView = new C0978d(context, googleMapOptions);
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

    private int checkSelfPermission(String str) {
        if (str != null) {
            return this.context.checkPermission(str, Process.myPid(), Process.myUid());
        }
        throw new IllegalArgumentException("permission is null");
    }

    private void destroyMapViewIfNecessary() {
        C0978d c0978d = this.mapView;
        if (c0978d == null) {
            return;
        }
        O5.p pVar = c0978d.f5487a;
        O5.o oVar = pVar.f123a;
        if (oVar != null) {
            try {
                oVar.f5496b.L1();
            } catch (RemoteException e10) {
                throw new C1037z(e10);
            }
        } else {
            pVar.c(1);
        }
        this.mapView = null;
    }

    private static TextureView findTextureView(ViewGroup viewGroup) {
        TextureView textureViewFindTextureView;
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            if (childAt instanceof TextureView) {
                return (TextureView) childAt;
            }
            if ((childAt instanceof ViewGroup) && (textureViewFindTextureView = findTextureView((ViewGroup) childAt)) != null) {
                return textureViewFindTextureView;
            }
        }
        return null;
    }

    private boolean hasLocationPermission() {
        return checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0 || checkSelfPermission("android.permission.ACCESS_COARSE_LOCATION") == 0;
    }

    private void installInvalidator() {
        C0978d c0978d = this.mapView;
        if (c0978d == null) {
            return;
        }
        TextureView textureViewFindTextureView = findTextureView(c0978d);
        if (textureViewFindTextureView == null) {
            Log.i(TAG, "No TextureView found. Likely using the LEGACY renderer.");
            return;
        }
        Log.i(TAG, "Installing custom TextureView driven invalidator.");
        final TextureView.SurfaceTextureListener surfaceTextureListener = textureViewFindTextureView.getSurfaceTextureListener();
        final C0978d c0978d2 = this.mapView;
        textureViewFindTextureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: io.flutter.plugins.googlemaps.GoogleMapController.1
            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureAvailable(@NonNull SurfaceTexture surfaceTexture, int i10, int i11) {
                TextureView.SurfaceTextureListener surfaceTextureListener2 = surfaceTextureListener;
                if (surfaceTextureListener2 != null) {
                    surfaceTextureListener2.onSurfaceTextureAvailable(surfaceTexture, i10, i11);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public boolean onSurfaceTextureDestroyed(@NonNull SurfaceTexture surfaceTexture) {
                TextureView.SurfaceTextureListener surfaceTextureListener2 = surfaceTextureListener;
                if (surfaceTextureListener2 != null) {
                    return surfaceTextureListener2.onSurfaceTextureDestroyed(surfaceTexture);
                }
                return true;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureSizeChanged(@NonNull SurfaceTexture surfaceTexture, int i10, int i11) {
                TextureView.SurfaceTextureListener surfaceTextureListener2 = surfaceTextureListener;
                if (surfaceTextureListener2 != null) {
                    surfaceTextureListener2.onSurfaceTextureSizeChanged(surfaceTexture, i10, i11);
                }
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public void onSurfaceTextureUpdated(@NonNull SurfaceTexture surfaceTexture) {
                TextureView.SurfaceTextureListener surfaceTextureListener2 = surfaceTextureListener;
                if (surfaceTextureListener2 != null) {
                    surfaceTextureListener2.onSurfaceTextureUpdated(surfaceTexture);
                }
                c0978d2.invalidate();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Unit lambda$onCameraIdle$4(Result result) {
        return Unit.f31176a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Unit lambda$onCameraMove$3(Result result) {
        return Unit.f31176a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Unit lambda$onCameraMoveStarted$2(Result result) {
        return Unit.f31176a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Unit lambda$onMapClick$0(Result result) {
        return Unit.f31176a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Unit lambda$onMapLongClick$1(Result result) {
        return Unit.f31176a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$takeSnapshot$5(Function1 function1, Bitmap bitmap) {
        if (bitmap == null) {
            ResultUtilsKt.completeWithError(function1, new FlutterError("Snapshot failure", "Unable to take snapshot", null));
            return;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        bitmap.recycle();
        ResultUtilsKt.completeWithValue(function1, byteArray);
    }

    private void setGoogleMapListener(GoogleMapListener googleMapListener) {
        C0977c c0977c = this.googleMap;
        if (c0977c == null) {
            Log.v(TAG, "Controller was disposed before GoogleMap was ready.");
            return;
        }
        InterfaceC1007b interfaceC1007b = c0977c.f5484a;
        try {
            if (googleMapListener == null) {
                interfaceC1007b.L(null);
            } else {
                interfaceC1007b.L(new A(c0977c, googleMapListener));
            }
            C0977c c0977c2 = this.googleMap;
            InterfaceC1007b interfaceC1007b2 = c0977c2.f5484a;
            try {
                if (googleMapListener == null) {
                    interfaceC1007b2.n1(null);
                } else {
                    interfaceC1007b2.n1(new B(c0977c2, googleMapListener));
                }
                C0977c c0977c3 = this.googleMap;
                InterfaceC1007b interfaceC1007b3 = c0977c3.f5484a;
                try {
                    if (googleMapListener == null) {
                        interfaceC1007b3.w2(null);
                    } else {
                        interfaceC1007b3.w2(new C(c0977c3, googleMapListener));
                    }
                    C0977c c0977c4 = this.googleMap;
                    InterfaceC1007b interfaceC1007b4 = c0977c4.f5484a;
                    try {
                        if (googleMapListener == null) {
                            interfaceC1007b4.i3(null);
                        } else {
                            interfaceC1007b4.i3(new x(c0977c4, googleMapListener));
                        }
                        C0977c c0977c5 = this.googleMap;
                        InterfaceC1007b interfaceC1007b5 = c0977c5.f5484a;
                        try {
                            if (googleMapListener == null) {
                                interfaceC1007b5.o0(null);
                            } else {
                                interfaceC1007b5.o0(new y(c0977c5, googleMapListener));
                            }
                            C0977c c0977c6 = this.googleMap;
                            InterfaceC1007b interfaceC1007b6 = c0977c6.f5484a;
                            try {
                                if (googleMapListener == null) {
                                    interfaceC1007b6.G(null);
                                } else {
                                    interfaceC1007b6.G(new O5.w(c0977c6, googleMapListener));
                                }
                                C0977c c0977c7 = this.googleMap;
                                InterfaceC1007b interfaceC1007b7 = c0977c7.f5484a;
                                try {
                                    if (googleMapListener == null) {
                                        interfaceC1007b7.g1(null);
                                    } else {
                                        interfaceC1007b7.g1(new D(c0977c7, googleMapListener));
                                    }
                                    C0977c c0977c8 = this.googleMap;
                                    InterfaceC1007b interfaceC1007b8 = c0977c8.f5484a;
                                    try {
                                        if (googleMapListener == null) {
                                            interfaceC1007b8.P3(null);
                                        } else {
                                            interfaceC1007b8.P3(new O5.k(c0977c8, googleMapListener));
                                        }
                                        C0977c c0977c9 = this.googleMap;
                                        InterfaceC1007b interfaceC1007b9 = c0977c9.f5484a;
                                        try {
                                            if (googleMapListener == null) {
                                                interfaceC1007b9.c3(null);
                                            } else {
                                                interfaceC1007b9.c3(new O5.v(c0977c9, googleMapListener));
                                            }
                                        } catch (RemoteException e10) {
                                            throw new C1037z(e10);
                                        }
                                    } catch (RemoteException e11) {
                                        throw new C1037z(e11);
                                    }
                                } catch (RemoteException e12) {
                                    throw new C1037z(e12);
                                }
                            } catch (RemoteException e13) {
                                throw new C1037z(e13);
                            }
                        } catch (RemoteException e14) {
                            throw new C1037z(e14);
                        }
                    } catch (RemoteException e15) {
                        throw new C1037z(e15);
                    }
                } catch (RemoteException e16) {
                    throw new C1037z(e16);
                }
            } catch (RemoteException e17) {
                throw new C1037z(e17);
            }
        } catch (RemoteException e18) {
            throw new C1037z(e18);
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
        C1028p c1028p = (str == null || str.isEmpty()) ? null : new C1028p(str);
        C0977c c0977c = this.googleMap;
        Objects.requireNonNull(c0977c);
        try {
            boolean zY0 = c0977c.f5484a.Y0(c1028p);
            this.lastSetStyleSucceeded = zY0;
            return zY0;
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @SuppressLint({"MissingPermission"})
    private void updateMyLocationSettings() {
        if (!hasLocationPermission()) {
            Log.e(TAG, "Cannot enable MyLocation layer as location permissions are not granted");
            return;
        }
        C0977c c0977c = this.googleMap;
        boolean z10 = this.myLocationEnabled;
        c0977c.getClass();
        try {
            c0977c.f5484a.setMyLocationEnabled(z10);
            O5.i iVarE = this.googleMap.e();
            boolean z11 = this.myLocationButtonEnabled;
            iVarE.getClass();
            try {
                iVarE.f5491a.setMyLocationButtonEnabled(z11);
            } catch (RemoteException e10) {
                throw new C1037z(e10);
            }
        } catch (RemoteException e11) {
            throw new C1037z(e11);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MapsApi
    public void animateCamera(@NonNull PlatformCameraUpdate platformCameraUpdate, Long l9) {
        if (this.googleMap == null) {
            throw new FlutterError("GoogleMap uninitialized", "animateCamera called prior to map initialization", null);
        }
        C0975a c0975aCameraUpdateFromPigeon = Convert.cameraUpdateFromPigeon(platformCameraUpdate, this.density);
        if (l9 == null) {
            C0977c c0977c = this.googleMap;
            c0977c.getClass();
            try {
                C3247p.i(c0975aCameraUpdateFromPigeon, "CameraUpdate must not be null.");
                c0977c.f5484a.N3(c0975aCameraUpdateFromPigeon.f5482a);
                return;
            } catch (RemoteException e10) {
                throw new C1037z(e10);
            }
        }
        C0977c c0977c2 = this.googleMap;
        int iIntValue = l9.intValue();
        c0977c2.getClass();
        try {
            C3247p.i(c0975aCameraUpdateFromPigeon, "CameraUpdate must not be null.");
            c0977c2.f5484a.q3(c0975aCameraUpdateFromPigeon.f5482a, iIntValue, null);
        } catch (RemoteException e11) {
            throw new C1037z(e11);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MapsInspectorApi
    public boolean areBuildingsEnabled() {
        C0977c c0977c = this.googleMap;
        Objects.requireNonNull(c0977c);
        try {
            return c0977c.f5484a.E2();
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MapsInspectorApi
    public boolean areRotateGesturesEnabled() {
        C0977c c0977c = this.googleMap;
        Objects.requireNonNull(c0977c);
        O5.i iVarE = c0977c.e();
        iVarE.getClass();
        try {
            return iVarE.f5491a.n0();
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MapsInspectorApi
    public boolean areScrollGesturesEnabled() {
        C0977c c0977c = this.googleMap;
        Objects.requireNonNull(c0977c);
        O5.i iVarE = c0977c.e();
        iVarE.getClass();
        try {
            return iVarE.f5491a.h3();
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MapsInspectorApi
    public boolean areTiltGesturesEnabled() {
        C0977c c0977c = this.googleMap;
        Objects.requireNonNull(c0977c);
        O5.i iVarE = c0977c.e();
        iVarE.getClass();
        try {
            return iVarE.f5491a.E0();
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MapsInspectorApi
    public boolean areZoomControlsEnabled() {
        C0977c c0977c = this.googleMap;
        Objects.requireNonNull(c0977c);
        O5.i iVarE = c0977c.e();
        iVarE.getClass();
        try {
            return iVarE.f5491a.D3();
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MapsInspectorApi
    public boolean areZoomGesturesEnabled() {
        C0977c c0977c = this.googleMap;
        Objects.requireNonNull(c0977c);
        O5.i iVarE = c0977c.e();
        iVarE.getClass();
        try {
            return iVarE.f5491a.K0();
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MapsApi
    public void clearTileCache(@NonNull String str) {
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
        MapsApi.INSTANCE.setUp(this.binaryMessenger, null, Integer.toString(this.f29008id));
        MapsInspectorApi.INSTANCE.setUp(this.binaryMessenger, null, Integer.toString(this.f29008id));
        setGoogleMapListener(null);
        setMarkerCollectionListener(null);
        setClusterItemClickListener(null);
        setClusterItemInfoWindowClickListener(null);
        setClusterItemRenderedListener(null);
        destroyMapViewIfNecessary();
        Lifecycle lifecycle = this.lifecycleProvider.getLifecycle();
        if (lifecycle != null) {
            lifecycle.c(this);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MapsInspectorApi
    @NonNull
    public PlatformCameraPosition getCameraPosition() {
        C0977c c0977c = this.googleMap;
        Objects.requireNonNull(c0977c);
        return Convert.cameraPositionToPigeon(c0977c.c());
    }

    @Override // io.flutter.plugins.googlemaps.MapsInspectorApi
    @NonNull
    public List<PlatformCluster> getClusters(@NonNull String str) {
        Set<? extends p056d8.a<MarkerBuilder>> clustersWithClusterManagerId = this.clusterManagersController.getClustersWithClusterManagerId(str);
        ArrayList arrayList = new ArrayList(clustersWithClusterManagerId.size());
        Iterator<? extends p056d8.a<MarkerBuilder>> it = clustersWithClusterManagerId.iterator();
        while (it.hasNext()) {
            arrayList.add(Convert.clusterToPigeon(str, it.next()));
        }
        return arrayList;
    }

    @Override // io.flutter.plugins.googlemaps.MapsInspectorApi
    public PlatformGroundOverlay getGroundOverlayInfo(@NonNull String str) {
        C1025m groundOverlay = this.groundOverlaysController.getGroundOverlay(str);
        if (groundOverlay == null) {
            return null;
        }
        return Convert.groundOverlayToPigeon(groundOverlay, str, this.groundOverlaysController.isCreatedWithBounds(str));
    }

    @Override // io.flutter.plugins.googlemaps.MapsApi
    @NonNull
    public PlatformLatLng getLatLng(@NonNull PlatformPoint platformPoint) {
        C0977c c0977c = this.googleMap;
        if (c0977c == null) {
            throw new FlutterError("GoogleMap uninitialized", "getLatLng called prior to map initialization", null);
        }
        O5.g gVarD = c0977c.d();
        Point pointPointFromPigeon = Convert.pointFromPigeon(platformPoint);
        C3247p.h(pointPointFromPigeon);
        try {
            return Convert.latLngToPigeon(gVarD.f5489a.r2(A5.c.U3(pointPointFromPigeon)));
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MapsApi
    @NonNull
    public PlatformPoint getScreenCoordinate(@NonNull PlatformLatLng platformLatLng) {
        C0977c c0977c = this.googleMap;
        if (c0977c == null) {
            throw new FlutterError("GoogleMap uninitialized", "getScreenCoordinate called prior to map initialization", null);
        }
        O5.g gVarD = c0977c.d();
        LatLng latLngLatLngFromPigeon = Convert.latLngFromPigeon(platformLatLng);
        C3247p.h(latLngLatLngFromPigeon);
        try {
            return Convert.pointToPigeon((Point) A5.c.T3(gVarD.f5489a.P0(latLngLatLngFromPigeon)));
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MapsInspectorApi
    public PlatformTileLayer getTileOverlayInfo(@NonNull String str) {
        F tileOverlay = this.tileOverlaysController.getTileOverlay(str);
        if (tileOverlay == null) {
            return null;
        }
        I5.p pVar = tileOverlay.f6213a;
        try {
            try {
                try {
                    try {
                        return new PlatformTileLayer(pVar.b(), pVar.g(), pVar.zzd(), pVar.zze());
                    } catch (RemoteException e10) {
                        throw new C1037z(e10);
                    }
                } catch (RemoteException e11) {
                    throw new C1037z(e11);
                }
            } catch (RemoteException e12) {
                throw new C1037z(e12);
            }
        } catch (RemoteException e13) {
            throw new C1037z(e13);
        }
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public View getView() {
        return this.mapView;
    }

    @Override // io.flutter.plugins.googlemaps.MapsApi
    @NonNull
    public PlatformLatLngBounds getVisibleRegion() {
        C0977c c0977c = this.googleMap;
        if (c0977c == null) {
            throw new FlutterError("GoogleMap uninitialized", "getVisibleRegion called prior to map initialization", null);
        }
        try {
            return Convert.latLngBoundsToPigeon(c0977c.d().f5489a.getVisibleRegion().f6224e);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MapsApi
    public double getZoomLevel() {
        C0977c c0977c = this.googleMap;
        if (c0977c != null) {
            return c0977c.c().f19441b;
        }
        throw new FlutterError("GoogleMap uninitialized", "getZoomLevel called prior to map initialization", null);
    }

    @Override // io.flutter.plugins.googlemaps.MapsInspectorApi
    @NonNull
    public PlatformZoomRange getZoomRange() {
        C0977c c0977c = this.googleMap;
        Objects.requireNonNull(c0977c);
        try {
            Double dValueOf = Double.valueOf(c0977c.f5484a.M());
            C0977c c0977c2 = this.googleMap;
            Objects.requireNonNull(c0977c2);
            try {
                return new PlatformZoomRange(dValueOf, Double.valueOf(c0977c2.f5484a.p3()));
            } catch (RemoteException e10) {
                throw new C1037z(e10);
            }
        } catch (RemoteException e11) {
            throw new C1037z(e11);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MapsApi
    public void hideInfoWindow(@NonNull String str) {
        this.markersController.hideMarkerInfoWindow(str);
    }

    public void init() {
        this.lifecycleProvider.getLifecycle().a(this);
        C0978d c0978d = this.mapView;
        c0978d.getClass();
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("getMapAsync() must be called on the main thread");
        }
        O5.p pVar = c0978d.f5487a;
        O5.o oVar = pVar.f123a;
        if (oVar == null) {
            pVar.f5502i.add(this);
            return;
        }
        try {
            oVar.f5496b.K1(new O5.n(oVar, this));
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MapsApi
    public boolean isAdvancedMarkersAvailable() {
        C0977c c0977c = this.googleMap;
        if (c0977c == null) {
            throw new FlutterError("GoogleMap uninitialized", "isAdvancedMarkersAvailable() called prior to map initialization", null);
        }
        if (c0977c.f5485b == null) {
            try {
                c0977c.f5485b = new C1027o(c0977c.f5484a.r1());
            } catch (RemoteException e10) {
                throw new C1037z(e10);
            }
        }
        C1027o c1027o = c0977c.f5485b;
        c1027o.getClass();
        try {
            return c1027o.f6259a.zzd();
        } catch (RemoteException e11) {
            throw new C1037z(e11);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MapsInspectorApi
    public boolean isCompassEnabled() {
        C0977c c0977c = this.googleMap;
        Objects.requireNonNull(c0977c);
        O5.i iVarE = c0977c.e();
        iVarE.getClass();
        try {
            return iVarE.f5491a.isCompassEnabled();
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MapsApi
    public boolean isInfoWindowShown(@NonNull String str) {
        return this.markersController.isInfoWindowShown(str);
    }

    @Override // io.flutter.plugins.googlemaps.MapsInspectorApi
    public Boolean isLiteModeEnabled() {
        return this.options.f19428k;
    }

    @Override // io.flutter.plugins.googlemaps.MapsInspectorApi
    public boolean isMapToolbarEnabled() {
        C0977c c0977c = this.googleMap;
        Objects.requireNonNull(c0977c);
        O5.i iVarE = c0977c.e();
        iVarE.getClass();
        try {
            return iVarE.f5491a.isMapToolbarEnabled();
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MapsInspectorApi
    public boolean isMyLocationButtonEnabled() {
        C0977c c0977c = this.googleMap;
        Objects.requireNonNull(c0977c);
        O5.i iVarE = c0977c.e();
        iVarE.getClass();
        try {
            return iVarE.f5491a.isMyLocationButtonEnabled();
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MapsInspectorApi
    public boolean isTrafficEnabled() {
        C0977c c0977c = this.googleMap;
        Objects.requireNonNull(c0977c);
        try {
            return c0977c.f5484a.isTrafficEnabled();
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MapsApi
    public void moveCamera(@NonNull PlatformCameraUpdate platformCameraUpdate) {
        C0977c c0977c = this.googleMap;
        if (c0977c == null) {
            throw new FlutterError("GoogleMap uninitialized", "moveCamera called prior to map initialization", null);
        }
        C0975a c0975aCameraUpdateFromPigeon = Convert.cameraUpdateFromPigeon(platformCameraUpdate, this.density);
        try {
            C3247p.i(c0975aCameraUpdateFromPigeon, "CameraUpdate must not be null.");
            c0977c.f5484a.T1(c0975aCameraUpdateFromPigeon.f5482a);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapListener, O5.C0977c.InterfaceC0073c
    public void onCameraIdle() {
        this.clusterManagersController.onCameraIdle();
        this.flutterApi.onCameraIdle(new g(0));
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapListener, O5.C0977c.d
    public void onCameraMove() {
        if (this.trackCameraPosition) {
            this.flutterApi.onCameraMove(Convert.cameraPositionToPigeon(this.googleMap.c()), new a(2));
        }
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapListener, O5.C0977c.e
    public void onCameraMoveStarted(int i10) {
        this.flutterApi.onCameraMoveStarted(new b(2));
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapListener, O5.C0977c.f
    public void onCircleClick(C1019g c1019g) {
        CirclesController circlesController = this.circlesController;
        c1019g.getClass();
        try {
            circlesController.onCircleTap(c1019g.f6232a.d());
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // d8.c.e
    public boolean onClusterItemClick(MarkerBuilder markerBuilder) {
        return this.markersController.onMarkerTap(markerBuilder.markerId());
    }

    @Override // d8.c.f
    public void onClusterItemInfoWindowClick(MarkerBuilder markerBuilder) {
        this.markersController.onClusterItemInfoWindowTap(markerBuilder.markerId());
    }

    @Override // io.flutter.plugins.googlemaps.ClusterManagersController.OnClusterItemRendered
    public void onClusterItemRendered(@NonNull MarkerBuilder markerBuilder, @NonNull C1029q c1029q) {
        this.markersController.onClusterItemRendered(markerBuilder, c1029q);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onCreate(@NonNull InterfaceC1494q interfaceC1494q) {
        if (this.disposed) {
            return;
        }
        this.mapView.a(null);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onDestroy(@NonNull InterfaceC1494q interfaceC1494q) {
        interfaceC1494q.getLifecycle().c(this);
        if (this.disposed) {
            return;
        }
        destroyMapViewIfNecessary();
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapListener, O5.C0977c.g
    public void onGroundOverlayClick(@NonNull C1025m c1025m) {
        GroundOverlaysController groundOverlaysController = this.groundOverlaysController;
        c1025m.getClass();
        try {
            groundOverlaysController.onGroundOverlayTap(c1025m.f6246a.j());
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapListener, O5.C0977c.h
    public void onInfoWindowClick(C1029q c1029q) {
        this.markersController.onInfoWindowTap(c1029q.a());
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapListener, O5.C0977c.j
    public void onMapClick(@NonNull LatLng latLng) {
        this.flutterApi.onTap(Convert.latLngToPigeon(latLng), new a(1));
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapListener, O5.C0977c.k
    public void onMapLongClick(@NonNull LatLng latLng) {
        this.flutterApi.onLongPress(Convert.latLngToPigeon(latLng), new b(1));
    }

    @Override // O5.f
    public void onMapReady(@NonNull C0977c c0977c) {
        this.googleMap = c0977c;
        boolean z10 = this.indoorEnabled;
        c0977c.getClass();
        try {
            c0977c.f5484a.setIndoorEnabled(z10);
            C0977c c0977c2 = this.googleMap;
            boolean z11 = this.trafficEnabled;
            c0977c2.getClass();
            try {
                c0977c2.f5484a.setTrafficEnabled(z11);
                C0977c c0977c3 = this.googleMap;
                boolean z12 = this.buildingsEnabled;
                c0977c3.getClass();
                try {
                    c0977c3.f5484a.setBuildingsEnabled(z12);
                    installInvalidator();
                    Function1<? super Result<Unit>, Unit> function1 = this.mapReadyCallback;
                    if (function1 != null) {
                        ResultUtilsKt.completeWithUnitSuccess(function1);
                        this.mapReadyCallback = null;
                    }
                    setGoogleMapListener(this);
                    p103g8.b bVar = new p103g8.b(c0977c);
                    this.markerManager = bVar;
                    this.markerCollection = bVar.new a();
                    updateMyLocationSettings();
                    this.markersController.setCollection(this.markerCollection);
                    this.clusterManagersController.init(c0977c, this.markerManager);
                    this.polygonsController.setGoogleMap(c0977c);
                    this.polylinesController.setGoogleMap(c0977c);
                    this.circlesController.setGoogleMap(c0977c);
                    this.heatmapsController.setGoogleMap(c0977c);
                    this.tileOverlaysController.setGoogleMap(c0977c);
                    this.groundOverlaysController.setGoogleMap(c0977c);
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
                } catch (RemoteException e10) {
                    throw new C1037z(e10);
                }
            } catch (RemoteException e11) {
                throw new C1037z(e11);
            }
        } catch (RemoteException e12) {
            throw new C1037z(e12);
        }
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapListener, O5.C0977c.l
    public boolean onMarkerClick(C1029q c1029q) {
        return this.markersController.onMapsMarkerTap(c1029q.a());
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapListener, O5.C0977c.m
    public void onMarkerDrag(C1029q c1029q) {
        this.markersController.onMarkerDrag(c1029q.a(), c1029q.b());
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapListener, O5.C0977c.m
    public void onMarkerDragEnd(C1029q c1029q) {
        this.markersController.onMarkerDragEnd(c1029q.a(), c1029q.b());
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapListener, O5.C0977c.m
    public void onMarkerDragStart(C1029q c1029q) {
        this.markersController.onMarkerDragStart(c1029q.a(), c1029q.b());
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onPause(@NonNull InterfaceC1494q interfaceC1494q) {
        if (this.disposed) {
            return;
        }
        O5.p pVar = this.mapView.f5487a;
        pVar.getClass();
        pVar.d(null, new A5.h(pVar));
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapListener, O5.C0977c.n
    public void onPolygonClick(C1032u c1032u) {
        PolygonsController polygonsController = this.polygonsController;
        c1032u.getClass();
        try {
            polygonsController.onPolygonTap(c1032u.f6292a.e());
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapListener, O5.C0977c.o
    public void onPolylineClick(C1034w c1034w) {
        PolylinesController polylinesController = this.polylinesController;
        c1034w.getClass();
        try {
            polylinesController.onPolylineTap(c1034w.f6304a.d());
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding.OnSaveInstanceStateListener
    public void onRestoreInstanceState(Bundle bundle) {
        if (this.disposed) {
            return;
        }
        this.mapView.a(bundle);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onResume(@NonNull InterfaceC1494q interfaceC1494q) {
        if (this.disposed) {
            return;
        }
        O5.p pVar = this.mapView.f5487a;
        pVar.getClass();
        pVar.d(null, new A5.h(pVar));
    }

    @Override // io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding.OnSaveInstanceStateListener
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        if (this.disposed) {
            return;
        }
        O5.p pVar = this.mapView.f5487a;
        O5.o oVar = pVar.f123a;
        if (oVar == null) {
            Bundle bundle2 = pVar.f124b;
            if (bundle2 != null) {
                bundle.putAll(bundle2);
                return;
            }
            return;
        }
        try {
            Bundle bundle3 = new Bundle();
            P5.t.b(bundle, bundle3);
            oVar.f5496b.onSaveInstanceState(bundle3);
            P5.t.b(bundle3, bundle);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStart(@NonNull InterfaceC1494q interfaceC1494q) {
        if (this.disposed) {
            return;
        }
        O5.p pVar = this.mapView.f5487a;
        pVar.getClass();
        pVar.d(null, new A5.g(pVar));
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStop(@NonNull InterfaceC1494q interfaceC1494q) {
        if (this.disposed) {
            return;
        }
        O5.p pVar = this.mapView.f5487a;
        O5.o oVar = pVar.f123a;
        if (oVar == null) {
            pVar.c(4);
            return;
        }
        try {
            oVar.f5496b.B2();
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setBuildingsEnabled(boolean z10) {
        this.buildingsEnabled = z10;
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setCameraTargetBounds(LatLngBounds latLngBounds) {
        C0977c c0977c = this.googleMap;
        c0977c.getClass();
        try {
            c0977c.f5484a.Z(latLngBounds);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    public void setClusterItemClickListener(d8.c.e<MarkerBuilder> eVar) {
        if (this.googleMap == null) {
            Log.v(TAG, "Controller was disposed before GoogleMap was ready.");
        } else {
            this.clusterManagersController.setClusterItemClickListener(eVar);
        }
    }

    public void setClusterItemInfoWindowClickListener(d8.c.f<MarkerBuilder> fVar) {
        if (this.googleMap == null) {
            Log.v(TAG, "Controller was disposed before GoogleMap was ready.");
        } else {
            this.clusterManagersController.setClusterItemInfoWindowClickListener(fVar);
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
    public void setCompassEnabled(boolean z10) {
        O5.i iVarE = this.googleMap.e();
        iVarE.getClass();
        try {
            iVarE.f5491a.setCompassEnabled(z10);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setIndoorEnabled(boolean z10) {
        this.indoorEnabled = z10;
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setInitialCircles(@NonNull List<PlatformCircle> list) {
        this.initialCircles = list;
        if (this.googleMap != null) {
            updateInitialCircles();
        }
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setInitialClusterManagers(@NonNull List<PlatformClusterManager> list) {
        this.initialClusterManagers = list;
        if (this.googleMap != null) {
            updateInitialClusterManagers();
        }
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setInitialGroundOverlays(@NonNull List<PlatformGroundOverlay> list) {
        this.initialGroundOverlays = list;
        if (this.googleMap != null) {
            updateInitialGroundOverlays();
        }
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setInitialHeatmaps(@NonNull List<PlatformHeatmap> list) {
        this.initialHeatmaps = list;
        if (this.googleMap != null) {
            updateInitialHeatmaps();
        }
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setInitialMarkers(@NonNull List<PlatformMarker> list) {
        this.initialMarkers = list;
        if (this.googleMap != null) {
            updateInitialMarkers();
        }
    }

    public void setInitialPadding(float f10, float f11, float f12, float f13) {
        List<Float> list = this.initialPadding;
        if (list == null) {
            this.initialPadding = new ArrayList();
        } else {
            list.clear();
        }
        this.initialPadding.add(Float.valueOf(f10));
        this.initialPadding.add(Float.valueOf(f11));
        this.initialPadding.add(Float.valueOf(f12));
        this.initialPadding.add(Float.valueOf(f13));
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setInitialPolygons(@NonNull List<PlatformPolygon> list) {
        this.initialPolygons = list;
        if (this.googleMap != null) {
            updateInitialPolygons();
        }
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setInitialPolylines(@NonNull List<PlatformPolyline> list) {
        this.initialPolylines = list;
        if (this.googleMap != null) {
            updateInitialPolylines();
        }
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setInitialTileOverlays(@NonNull List<PlatformTileOverlay> list) {
        this.initialTileOverlays = list;
        if (this.googleMap != null) {
            updateInitialTileOverlays();
        }
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setLiteModeEnabled(boolean z10) {
        this.options.f19428k = Boolean.valueOf(z10);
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
    public void setMapToolbarEnabled(boolean z10) {
        O5.i iVarE = this.googleMap.e();
        iVarE.getClass();
        try {
            iVarE.f5491a.setMapToolbarEnabled(z10);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setMapType(int i10) {
        C0977c c0977c = this.googleMap;
        c0977c.getClass();
        try {
            c0977c.f5484a.setMapType(i10);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    public void setMarkerCollectionListener(GoogleMapListener googleMapListener) {
        if (this.googleMap == null) {
            Log.v(TAG, "Controller was disposed before GoogleMap was ready.");
            return;
        }
        g8.b.a aVar = this.markerCollection;
        aVar.f27539e = googleMapListener;
        aVar.f27540f = googleMapListener;
        aVar.f27537c = googleMapListener;
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setMinMaxZoomPreference(Float f10, Float f11) {
        C0977c c0977c = this.googleMap;
        c0977c.getClass();
        try {
            c0977c.f5484a.Y1();
            if (f10 != null) {
                C0977c c0977c2 = this.googleMap;
                float fFloatValue = f10.floatValue();
                c0977c2.getClass();
                try {
                    c0977c2.f5484a.M1(fFloatValue);
                } catch (RemoteException e10) {
                    throw new C1037z(e10);
                }
            }
            if (f11 != null) {
                C0977c c0977c3 = this.googleMap;
                float fFloatValue2 = f11.floatValue();
                c0977c3.getClass();
                try {
                    c0977c3.f5484a.B1(fFloatValue2);
                } catch (RemoteException e11) {
                    throw new C1037z(e11);
                }
            }
        } catch (RemoteException e12) {
            throw new C1037z(e12);
        }
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setMyLocationButtonEnabled(boolean z10) {
        if (this.myLocationButtonEnabled == z10) {
            return;
        }
        this.myLocationButtonEnabled = z10;
        if (this.googleMap != null) {
            updateMyLocationSettings();
        }
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setMyLocationEnabled(boolean z10) {
        if (this.myLocationEnabled == z10) {
            return;
        }
        this.myLocationEnabled = z10;
        if (this.googleMap != null) {
            updateMyLocationSettings();
        }
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setPadding(float f10, float f11, float f12, float f13) {
        C0977c c0977c = this.googleMap;
        if (c0977c == null) {
            setInitialPadding(f10, f11, f12, f13);
            return;
        }
        float f14 = this.density;
        try {
            c0977c.f5484a.x0((int) (f11 * f14), (int) (f10 * f14), (int) (f13 * f14), (int) (f12 * f14));
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setRotateGesturesEnabled(boolean z10) {
        O5.i iVarE = this.googleMap.e();
        iVarE.getClass();
        try {
            iVarE.f5491a.setRotateGesturesEnabled(z10);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setScrollGesturesEnabled(boolean z10) {
        O5.i iVarE = this.googleMap.e();
        iVarE.getClass();
        try {
            iVarE.f5491a.setScrollGesturesEnabled(z10);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MapsApi
    public boolean setStyle(@NonNull String str) {
        return updateMapStyle(str);
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setTiltGesturesEnabled(boolean z10) {
        O5.i iVarE = this.googleMap.e();
        iVarE.getClass();
        try {
            iVarE.f5491a.setTiltGesturesEnabled(z10);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setTrackCameraPosition(boolean z10) {
        this.trackCameraPosition = z10;
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setTrafficEnabled(boolean z10) {
        this.trafficEnabled = z10;
        C0977c c0977c = this.googleMap;
        if (c0977c == null) {
            return;
        }
        try {
            c0977c.f5484a.setTrafficEnabled(z10);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    public void setView(C0978d c0978d) {
        this.mapView = c0978d;
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setZoomControlsEnabled(boolean z10) {
        if (this.zoomControlsEnabled == z10) {
            return;
        }
        this.zoomControlsEnabled = z10;
        C0977c c0977c = this.googleMap;
        if (c0977c != null) {
            O5.i iVarE = c0977c.e();
            iVarE.getClass();
            try {
                iVarE.f5491a.setZoomControlsEnabled(z10);
            } catch (RemoteException e10) {
                throw new C1037z(e10);
            }
        }
    }

    @Override // io.flutter.plugins.googlemaps.GoogleMapOptionsSink
    public void setZoomGesturesEnabled(boolean z10) {
        O5.i iVarE = this.googleMap.e();
        iVarE.getClass();
        try {
            iVarE.f5491a.setZoomGesturesEnabled(z10);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MapsApi
    public void showInfoWindow(@NonNull String str) {
        this.markersController.showMarkerInfoWindow(str);
    }

    @Override // io.flutter.plugins.googlemaps.MapsApi
    public void takeSnapshot(@NonNull Function1<? super Result<byte[]>, Unit> function1) {
        C0977c c0977c = this.googleMap;
        if (c0977c == null) {
            ResultUtilsKt.completeWithError(function1, new FlutterError("GoogleMap uninitialized", "takeSnapshot", null));
            return;
        }
        try {
            c0977c.f5484a.u3(new z(c0977c, new f(function1, 0)), null);
        } catch (RemoteException e10) {
            throw new C1037z(e10);
        }
    }

    @Override // io.flutter.plugins.googlemaps.MapsApi
    public void updateCircles(@NonNull List<PlatformCircle> list, @NonNull List<PlatformCircle> list2, @NonNull List<String> list3) {
        this.circlesController.addCircles(list);
        this.circlesController.changeCircles(list2);
        this.circlesController.removeCircles(list3);
    }

    @Override // io.flutter.plugins.googlemaps.MapsApi
    public void updateClusterManagers(@NonNull List<PlatformClusterManager> list, @NonNull List<String> list2) {
        this.clusterManagersController.addClusterManagers(list);
        this.clusterManagersController.removeClusterManagers(list2);
    }

    @Override // io.flutter.plugins.googlemaps.MapsApi
    public void updateGroundOverlays(@NonNull List<PlatformGroundOverlay> list, @NonNull List<PlatformGroundOverlay> list2, @NonNull List<String> list3) {
        this.groundOverlaysController.addGroundOverlays(list);
        this.groundOverlaysController.changeGroundOverlays(list2);
        this.groundOverlaysController.removeGroundOverlays(list3);
    }

    @Override // io.flutter.plugins.googlemaps.MapsApi
    public void updateHeatmaps(@NonNull List<PlatformHeatmap> list, @NonNull List<PlatformHeatmap> list2, @NonNull List<String> list3) {
        this.heatmapsController.addHeatmaps(list);
        this.heatmapsController.changeHeatmaps(list2);
        this.heatmapsController.removeHeatmaps(list3);
    }

    @Override // io.flutter.plugins.googlemaps.MapsApi
    public void updateMapConfiguration(@NonNull PlatformMapConfiguration platformMapConfiguration) {
        Convert.interpretMapConfiguration(platformMapConfiguration, this);
    }

    @Override // io.flutter.plugins.googlemaps.MapsApi
    public void updateMarkers(@NonNull List<PlatformMarker> list, @NonNull List<PlatformMarker> list2, @NonNull List<String> list3) {
        this.markersController.addMarkers(list);
        this.markersController.changeMarkers(list2);
        this.markersController.removeMarkers(list3);
    }

    @Override // io.flutter.plugins.googlemaps.MapsApi
    public void updatePolygons(@NonNull List<PlatformPolygon> list, @NonNull List<PlatformPolygon> list2, @NonNull List<String> list3) {
        this.polygonsController.addPolygons(list);
        this.polygonsController.changePolygons(list2);
        this.polygonsController.removePolygons(list3);
    }

    @Override // io.flutter.plugins.googlemaps.MapsApi
    public void updatePolylines(@NonNull List<PlatformPolyline> list, @NonNull List<PlatformPolyline> list2, @NonNull List<String> list3) {
        this.polylinesController.addPolylines(list);
        this.polylinesController.changePolylines(list2);
        this.polylinesController.removePolylines(list3);
    }

    @Override // io.flutter.plugins.googlemaps.MapsApi
    public void updateTileOverlays(@NonNull List<PlatformTileOverlay> list, @NonNull List<PlatformTileOverlay> list2, @NonNull List<String> list3) {
        this.tileOverlaysController.addTileOverlays(list);
        this.tileOverlaysController.changeTileOverlays(list2);
        this.tileOverlaysController.removeTileOverlays(list3);
    }

    @Override // io.flutter.plugins.googlemaps.MapsApi
    public void waitForMap(@NonNull Function1<? super Result<Unit>, Unit> function1) {
        if (this.googleMap == null) {
            this.mapReadyCallback = function1;
        } else {
            ResultUtilsKt.completeWithUnitSuccess(function1);
        }
    }
}
