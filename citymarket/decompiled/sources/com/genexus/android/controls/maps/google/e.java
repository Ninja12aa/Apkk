package com.genexus.android.controls.maps.google;

import android.graphics.Point;
import com.google.android.gms.maps.CameraUpdate;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.Projection;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import u3.g0;
import z5.j;
import z5.u;

/* loaded from: classes.dex */
class e extends u {

    /* renamed from: d, reason: collision with root package name */
    private final GoogleMap f6487d;

    /* renamed from: e, reason: collision with root package name */
    private final MapView f6488e;

    class a implements GoogleMap.CancelableCallback {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ j.d f6489a;

        a(j.d dVar) {
            this.f6489a = dVar;
        }

        @Override // com.google.android.gms.maps.GoogleMap.CancelableCallback
        public void onCancel() {
            j.d dVar = this.f6489a;
            if (dVar != null) {
                dVar.onCancel();
            }
        }

        @Override // com.google.android.gms.maps.GoogleMap.CancelableCallback
        public void onFinish() {
            j.d dVar = this.f6489a;
            if (dVar != null) {
                dVar.onFinish();
            }
        }
    }

    public e(GoogleMap googleMap, MapView mapView) {
        this.f6487d = googleMap;
        this.f6488e = mapView;
    }

    private GoogleMap.CancelableCallback i(j.d dVar) {
        return new a(dVar);
    }

    private CameraUpdate j(i4.m mVar, int i10) {
        LatLng latLng = new LatLng(mVar.b(), mVar.a());
        return i10 > 0 ? CameraUpdateFactory.newLatLngZoom(latLng, i10) : CameraUpdateFactory.newLatLng(latLng);
    }

    @Override // z5.u
    public void e(i4.m mVar, int i10) {
        h(j(mVar, i10), 0, null);
    }

    @Override // z5.u
    public void f(i4.m mVar, int i10, int i11, j.d dVar) {
        h(j(mVar, i10), i11, dVar);
    }

    @Override // z5.u
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public u.c b(i iVar) {
        GoogleMap googleMap = this.f6487d;
        if (googleMap == null) {
            return null;
        }
        Projection projection = googleMap.getProjection();
        CameraPosition cameraPosition = this.f6487d.getCameraPosition();
        i iVar2 = new i(0.0d, 0.0d);
        if (iVar != null) {
            Point screenLocation = projection.toScreenLocation(new LatLng(iVar.b(), iVar.a()));
            screenLocation.y -= (int) (this.f6488e.getHeight() * 0.1f);
            iVar2 = new i(projection.fromScreenLocation(screenLocation));
        }
        LatLng latLng = cameraPosition.target;
        return new u.c(new j(projection.getVisibleRegion().latLngBounds), new i(latLng.latitude, latLng.longitude), iVar2, (int) cameraPosition.zoom);
    }

    @Override // z5.u
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public void g(j jVar, int i10, int i11) {
        h(CameraUpdateFactory.newLatLngBounds(jVar.c(), i10), i11, null);
    }

    @Override // z5.u
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public void h(CameraUpdate cameraUpdate, int i10, j.d dVar) {
        GoogleMap googleMap = this.f6487d;
        if (googleMap != null) {
            try {
                if (i10 == 0) {
                    googleMap.animateCamera(cameraUpdate, i(dVar));
                } else {
                    googleMap.animateCamera(cameraUpdate, i10, i(dVar));
                }
                return;
            } catch (IllegalStateException e10) {
                g0.f34465j.w(e10);
            }
        }
        c(cameraUpdate);
    }
}
