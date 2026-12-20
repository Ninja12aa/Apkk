package com.genexus.android.controls.maps.google;

import android.content.Intent;
import android.os.Bundle;
import com.genexus.android.controls.maps.google.LocationPickerActivity;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.widget.Autocomplete;
import com.google.android.libraries.places.widget.model.AutocompleteActivityMode;
import java.util.Arrays;
import u3.g0;

/* loaded from: classes.dex */
public class LocationPickerActivity extends z5.p implements GoogleMap.OnMapClickListener, GoogleMap.OnMarkerDragListener {
    public LocationPickerActivity() {
        super(new t2.o());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m0(boolean z10, i4.e eVar, i4.d dVar, int i10, GoogleMap googleMap) {
        h0(googleMap);
        googleMap.setOnMapClickListener(this);
        googleMap.setOnMarkerDragListener(this);
        googleMap.setMyLocationEnabled(z10);
        googleMap.setMapType(b.f(eVar));
        if (dVar != null) {
            n0(dVar, i10);
        }
    }

    @Override // z5.p
    public void f0(Bundle bundle, final boolean z10, final i4.e eVar, final int i10, final i4.d dVar) {
        MapView mapView = (MapView) d0();
        if (!b.c(this) || mapView == null) {
            return;
        }
        mapView.onCreate(bundle);
        mapView.getMapAsync(new OnMapReadyCallback() { // from class: t2.n
            @Override // com.google.android.gms.maps.OnMapReadyCallback
            public final void onMapReady(GoogleMap googleMap) {
                LocationPickerActivity.this.m0(z10, eVar, dVar, i10, googleMap);
            }
        });
    }

    @Override // z5.p
    public void k0() {
        startActivityForResult(new Autocomplete.IntentBuilder(AutocompleteActivityMode.OVERLAY, Arrays.asList(Place.Field.ID, Place.Field.NAME, Place.Field.LAT_LNG, Place.Field.ADDRESS)).build(this), 2291);
    }

    public void n0(i4.m mVar, int i10) {
        GoogleMap googleMap = (GoogleMap) c0();
        if (googleMap == null) {
            return;
        }
        LatLng latLng = new LatLng(mVar.b(), mVar.a());
        if (e0() != null) {
            googleMap.clear();
            i0(null);
        }
        MarkerOptions markerOptions = new MarkerOptions();
        markerOptions.position(latLng);
        markerOptions.icon(BitmapDescriptorFactory.defaultMarker(210.0f));
        markerOptions.draggable(true);
        googleMap.moveCamera(i10 > 0 ? CameraUpdateFactory.newLatLngZoom(latLng, i10) : CameraUpdateFactory.newLatLng(latLng));
        i0(googleMap.addMarker(markerOptions));
        j0(new i(latLng));
    }

    @Override // androidx.fragment.app.e, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 2291) {
            if (intent == null) {
                throw new IllegalArgumentException("Place data returned is empty");
            }
            if (i11 != -1) {
                if (i11 == 2) {
                    g0.f34465j.c(Autocomplete.getStatusFromIntent(intent).toString());
                    return;
                }
                return;
            }
            Place placeFromIntent = Autocomplete.getPlaceFromIntent(intent);
            g0.f34465j.b("Place selected: " + placeFromIntent.toString());
            if (placeFromIntent.getLatLng() == null) {
                g0.f34465j.d("Place data doesn't contain LatLng value");
            } else {
                n0(new i(placeFromIntent.getLatLng()), 0);
            }
        }
    }

    @Override // z5.p, com.genexus.android.core.activities.y, androidx.appcompat.app.d, androidx.fragment.app.e, android.app.Activity
    protected void onDestroy() {
        MapView mapView = (MapView) d0();
        if (mapView != null) {
            mapView.onDestroy();
        }
        super.onDestroy();
    }

    @Override // com.google.android.gms.maps.GoogleMap.OnMapClickListener
    public void onMapClick(LatLng latLng) {
        n0(new i(latLng), 0);
    }

    @Override // com.google.android.gms.maps.GoogleMap.OnMarkerDragListener
    public void onMarkerDrag(Marker marker) {
        j0(new i(marker.getPosition()));
    }

    @Override // com.google.android.gms.maps.GoogleMap.OnMarkerDragListener
    public void onMarkerDragEnd(Marker marker) {
        j0(new i(marker.getPosition()));
    }

    @Override // com.google.android.gms.maps.GoogleMap.OnMarkerDragListener
    public void onMarkerDragStart(Marker marker) {
        j0(new i(marker.getPosition()));
    }

    @Override // z5.p, androidx.fragment.app.e, android.app.Activity
    protected void onPause() {
        MapView mapView = (MapView) d0();
        if (mapView != null) {
            mapView.onPause();
        }
        super.onPause();
    }

    @Override // com.genexus.android.core.activities.y, androidx.fragment.app.e, android.app.Activity
    protected void onResume() {
        super.onResume();
        MapView mapView = (MapView) d0();
        if (mapView != null) {
            mapView.onResume();
        }
    }
}
