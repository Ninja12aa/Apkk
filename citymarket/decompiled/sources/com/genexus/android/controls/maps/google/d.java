package com.genexus.android.controls.maps.google;

import android.content.Context;
import android.location.Location;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.firebase.analytics.FirebaseAnalytics;

/* loaded from: classes.dex */
public final class d extends z5.j {

    /* renamed from: d0, reason: collision with root package name */
    private int f6477d0;

    /* renamed from: e0, reason: collision with root package name */
    private final n9.h f6478e0;

    /* renamed from: f0, reason: collision with root package name */
    private final GoogleMap.OnMarkerDragListener f6479f0;

    /* renamed from: g0, reason: collision with root package name */
    private final GoogleMap.OnMapClickListener f6480g0;

    /* renamed from: h0, reason: collision with root package name */
    private final GoogleMap.OnCameraChangeListener f6481h0;

    /* renamed from: i0, reason: collision with root package name */
    private final GoogleMap.OnCameraMoveListener f6482i0;

    /* renamed from: j0, reason: collision with root package name */
    private final GoogleMap.OnCameraIdleListener f6483j0;

    /* renamed from: k0, reason: collision with root package name */
    private final GoogleMap.OnMyLocationChangeListener f6484k0;

    static final class a extends aa.l implements z9.a {
        a() {
            super(0);
        }

        @Override // z9.a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final u2.c b() {
            if (!d.this.getMarkerClusteringEnabled()) {
                return null;
            }
            i4.f geographiesManager = d.this.getGeographiesManager();
            u2.b bVar = geographiesManager instanceof u2.b ? (u2.b) geographiesManager : null;
            if (bVar != null) {
                return bVar.F0();
            }
            return null;
        }
    }

    public static final class b implements GoogleMap.OnMarkerDragListener {
        b() {
        }

        @Override // com.google.android.gms.maps.GoogleMap.OnMarkerDragListener
        public void onMarkerDrag(Marker marker) {
            aa.k.f(marker, "marker");
            d.this.b0(marker);
        }

        @Override // com.google.android.gms.maps.GoogleMap.OnMarkerDragListener
        public void onMarkerDragEnd(Marker marker) {
            aa.k.f(marker, "marker");
            d.this.c0(marker);
        }

        @Override // com.google.android.gms.maps.GoogleMap.OnMarkerDragListener
        public void onMarkerDragStart(Marker marker) {
            aa.k.f(marker, "marker");
            d.this.d0(marker);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, d5.c cVar, h4.b bVar) {
        super(context, new t2.o(), bVar, cVar);
        n9.h a10;
        aa.k.f(context, "context");
        aa.k.f(cVar, "coordinator");
        aa.k.f(bVar, "definition");
        a10 = n9.j.a(new a());
        this.f6478e0 = a10;
        this.f6479f0 = new b();
        this.f6480g0 = new GoogleMap.OnMapClickListener() { // from class: t2.g
            @Override // com.google.android.gms.maps.GoogleMap.OnMapClickListener
            public final void onMapClick(LatLng latLng) {
                com.genexus.android.controls.maps.google.d.F0(com.genexus.android.controls.maps.google.d.this, latLng);
            }
        };
        this.f6481h0 = new GoogleMap.OnCameraChangeListener() { // from class: t2.h
            @Override // com.google.android.gms.maps.GoogleMap.OnCameraChangeListener
            public final void onCameraChange(CameraPosition cameraPosition) {
                com.genexus.android.controls.maps.google.d.B0(com.genexus.android.controls.maps.google.d.this, cameraPosition);
            }
        };
        this.f6482i0 = new GoogleMap.OnCameraMoveListener() { // from class: t2.i
            @Override // com.google.android.gms.maps.GoogleMap.OnCameraMoveListener
            public final void onCameraMove() {
                com.genexus.android.controls.maps.google.d.D0(com.genexus.android.controls.maps.google.d.this);
            }
        };
        this.f6483j0 = new GoogleMap.OnCameraIdleListener() { // from class: t2.j
            @Override // com.google.android.gms.maps.GoogleMap.OnCameraIdleListener
            public final void onCameraIdle() {
                com.genexus.android.controls.maps.google.d.C0(com.genexus.android.controls.maps.google.d.this);
            }
        };
        this.f6484k0 = new GoogleMap.OnMyLocationChangeListener() { // from class: t2.k
            @Override // com.google.android.gms.maps.GoogleMap.OnMyLocationChangeListener
            public final void onMyLocationChange(Location location) {
                com.genexus.android.controls.maps.google.d.I0(com.genexus.android.controls.maps.google.d.this, location);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B0(d dVar, CameraPosition cameraPosition) {
        aa.k.f(dVar, "this$0");
        aa.k.f(cameraPosition, "it");
        dVar.Y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C0(d dVar) {
        aa.k.f(dVar, "this$0");
        u2.c clusterManager = dVar.getClusterManager();
        if (clusterManager != null) {
            clusterManager.onCameraIdle();
        }
        dVar.Z(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D0(d dVar) {
        aa.k.f(dVar, "this$0");
        dVar.a0(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E0(d dVar) {
        aa.k.f(dVar, "this$0");
        GoogleMap googleMap = (GoogleMap) dVar.getMap();
        if (googleMap != null) {
            googleMap.setMyLocationEnabled(true);
            if (dVar.getMyLocationImageResourceId() != 0) {
                googleMap.setOnMyLocationChangeListener(dVar.f6484k0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F0(d dVar, LatLng latLng) {
        aa.k.f(dVar, "this$0");
        aa.k.f(latLng, "latLng");
        dVar.e0(new i(latLng.latitude, latLng.longitude));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H0(d dVar, GoogleMap googleMap) {
        aa.k.f(dVar, "this$0");
        aa.k.f(googleMap, "googleMap");
        googleMap.setOnCameraChangeListener(dVar.f6481h0);
        googleMap.setOnMapClickListener(dVar.f6480g0);
        googleMap.setOnCameraIdleListener(dVar.f6483j0);
        googleMap.setOnCameraMoveListener(dVar.f6482i0);
        dVar.r0(googleMap, dVar.f6479f0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I0(d dVar, Location location) {
        aa.k.f(dVar, "this$0");
        aa.k.f(location, FirebaseAnalytics.Param.LOCATION);
        dVar.getGeographiesManager().o(location, Integer.valueOf(dVar.getMyLocationImageResourceId()));
    }

    private final void J0(i4.e eVar) {
        this.f6477d0 = com.genexus.android.controls.maps.google.b.f(eVar);
        GoogleMap googleMap = (GoogleMap) getMap();
        if (googleMap == null) {
            return;
        }
        googleMap.setMapType(this.f6477d0);
    }

    private static /* synthetic */ void getCameraChangeListener$annotations() {
    }

    private final u2.c getClusterManager() {
        return (u2.c) this.f6478e0.getValue();
    }

    private static /* synthetic */ void getOnMyLocationChangeListener$annotations() {
    }

    @Override // z5.j
    /* renamed from: G0, reason: merged with bridge method [inline-methods] */
    public void f0(MapView mapView) {
        aa.k.f(mapView, "mapView");
        super.f0(mapView);
        mapView.onCreate(null);
        mapView.getMapAsync(new OnMapReadyCallback() { // from class: t2.m
            @Override // com.google.android.gms.maps.OnMapReadyCallback
            public final void onMapReady(GoogleMap googleMap) {
                com.genexus.android.controls.maps.google.d.H0(com.genexus.android.controls.maps.google.d.this, googleMap);
            }
        });
    }

    @Override // z5.j
    public void X() {
        super.X();
        GoogleMap googleMap = (GoogleMap) getMap();
        if (googleMap != null) {
            J0(getMapType());
            googleMap.setTrafficEnabled(getShowTrafficLayer());
        }
    }

    @Override // z5.j
    public Runnable getMyLocationRunnable() {
        return new Runnable() { // from class: t2.l
            @Override // java.lang.Runnable
            public final void run() {
                com.genexus.android.controls.maps.google.d.E0(com.genexus.android.controls.maps.google.d.this);
            }
        };
    }

    @Override // z5.z
    public void onDestroy() {
        ((MapView) getMapView()).onDestroy();
    }

    @Override // z5.z
    public void onPause() {
        ((MapView) getMapView()).onPause();
    }

    @Override // z5.z
    public void onResume() {
        ((MapView) getMapView()).onResume();
    }

    @Override // z5.z
    public void onStart() {
        ((MapView) getMapView()).onStart();
    }

    @Override // z5.z
    public void onStop() {
        ((MapView) getMapView()).onStop();
    }

    @Override // z5.j, i4.h
    public void setMapType(i4.e eVar) {
        aa.k.f(eVar, "type");
        if (((GoogleMap) getMap()) != null) {
            super.setMapType(eVar);
            J0(eVar);
        }
    }
}
