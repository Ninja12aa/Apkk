package com.genexus.android.controls.maps.google;

import android.app.Activity;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.MapView;
import i4.x;
import z5.u;

/* loaded from: classes.dex */
public final class h implements i4.l {
    @Override // i4.l
    public i4.p a(i4.j jVar, Activity activity) {
        aa.k.f(activity, "activity");
        return new t2.p(jVar, activity);
    }

    @Override // i4.l
    public x b(h4.b bVar) {
        aa.k.f(bVar, "definition");
        return new k(bVar);
    }

    @Override // i4.l
    public i4.g d(i4.f fVar) {
        aa.k.f(fVar, "geographiesManager");
        return new t2.b((a) fVar);
    }

    @Override // i4.l
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public i4.f c(GoogleMap googleMap, MapView mapView, h4.b bVar) {
        aa.k.f(googleMap, "map");
        aa.k.f(mapView, "mapView");
        aa.k.f(bVar, "definition");
        return bVar.w() ? new u2.b(googleMap, mapView, bVar) : new a(googleMap, mapView, bVar);
    }

    @Override // i4.l
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public u e(GoogleMap googleMap, MapView mapView) {
        aa.k.f(googleMap, "map");
        aa.k.f(mapView, "mapView");
        return new e(googleMap, mapView);
    }
}
