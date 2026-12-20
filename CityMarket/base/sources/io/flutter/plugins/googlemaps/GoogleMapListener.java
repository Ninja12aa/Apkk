package io.flutter.plugins.googlemaps;

import O5.C0977c;
import Q5.C1019g;
import Q5.C1025m;
import Q5.C1029q;
import Q5.C1032u;
import Q5.C1034w;
import androidx.annotation.NonNull;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: loaded from: classes3.dex */
interface GoogleMapListener extends C0977c.InterfaceC0073c, C0977c.d, C0977c.e, C0977c.h, C0977c.l, C0977c.n, C0977c.o, C0977c.f, C0977c.j, C0977c.k, C0977c.m, C0977c.g {
    @Override // O5.C0977c.InterfaceC0073c
    /* synthetic */ void onCameraIdle();

    /* synthetic */ void onCameraMove();

    /* synthetic */ void onCameraMoveStarted(int i10);

    /* synthetic */ void onCircleClick(@NonNull C1019g c1019g);

    /* synthetic */ void onGroundOverlayClick(@NonNull C1025m c1025m);

    /* synthetic */ void onInfoWindowClick(@NonNull C1029q c1029q);

    /* synthetic */ void onMapClick(@NonNull LatLng latLng);

    /* synthetic */ void onMapLongClick(@NonNull LatLng latLng);

    /* synthetic */ boolean onMarkerClick(@NonNull C1029q c1029q);

    /* synthetic */ void onMarkerDrag(@NonNull C1029q c1029q);

    /* synthetic */ void onMarkerDragEnd(@NonNull C1029q c1029q);

    /* synthetic */ void onMarkerDragStart(@NonNull C1029q c1029q);

    /* synthetic */ void onPolygonClick(@NonNull C1032u c1032u);

    /* synthetic */ void onPolylineClick(@NonNull C1034w c1034w);
}
