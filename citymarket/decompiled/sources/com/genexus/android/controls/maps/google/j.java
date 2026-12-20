package com.genexus.android.controls.maps.google;

import com.google.android.gms.maps.model.LatLngBounds;

/* loaded from: classes.dex */
class j implements i4.n {

    /* renamed from: a, reason: collision with root package name */
    private final LatLngBounds f6492a;

    public j(LatLngBounds latLngBounds) {
        this.f6492a = latLngBounds;
    }

    LatLngBounds c() {
        return this.f6492a;
    }

    @Override // i4.n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public i a() {
        return new i(this.f6492a.northeast);
    }

    @Override // i4.n
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public i b() {
        return new i(this.f6492a.southwest);
    }
}
