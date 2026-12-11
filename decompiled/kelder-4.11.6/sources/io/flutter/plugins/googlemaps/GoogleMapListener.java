package io.flutter.plugins.googlemaps;

import c3.InterfaceC0742b;
import c3.InterfaceC0743c;
import c3.InterfaceC0744d;
import c3.InterfaceC0745e;
import c3.InterfaceC0746f;
import c3.m;
import c3.n;
import com.google.android.gms.maps.model.LatLng;
import e3.C1311f;
import e3.o;
import e3.t;
import e3.v;

/* loaded from: classes.dex */
interface GoogleMapListener extends InterfaceC0742b, InterfaceC0743c, InterfaceC0744d, c3.g, c3.k, m, n, InterfaceC0745e, c3.i, c3.j, c3.l, InterfaceC0746f {
    @Override // c3.InterfaceC0742b
    /* synthetic */ void onCameraIdle();

    /* synthetic */ void onCameraMove();

    /* synthetic */ void onCameraMoveStarted(int i5);

    /* synthetic */ void onCircleClick(C1311f c1311f);

    /* synthetic */ void onGroundOverlayClick(e3.k kVar);

    /* synthetic */ void onInfoWindowClick(o oVar);

    /* synthetic */ void onMapClick(LatLng latLng);

    /* synthetic */ void onMapLongClick(LatLng latLng);

    /* synthetic */ boolean onMarkerClick(o oVar);

    /* synthetic */ void onMarkerDrag(o oVar);

    /* synthetic */ void onMarkerDragEnd(o oVar);

    /* synthetic */ void onMarkerDragStart(o oVar);

    /* synthetic */ void onPolygonClick(t tVar);

    /* synthetic */ void onPolylineClick(v vVar);
}
