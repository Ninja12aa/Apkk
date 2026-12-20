package com.genexus.android.controls.maps.google;

import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;

/* loaded from: classes.dex */
public final class p extends z5.n {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(Marker marker) {
        super(marker);
        aa.k.f(marker, "marker");
    }

    @Override // z5.n
    public i4.m n() {
        return new i(((Marker) m()).getPosition().latitude, ((Marker) m()).getPosition().longitude);
    }

    @Override // z5.n
    public void p(float f10, float f11) {
        ((Marker) m()).setAnchor(f10, f11);
    }

    @Override // z5.n
    public void q(double d10, double d11) {
        ((Marker) m()).setPosition(new LatLng(d10, d11));
    }

    @Override // z5.n
    public void r(float f10) {
        ((Marker) m()).setRotation(f10);
    }

    @Override // z5.n
    public void s(boolean z10) {
        ((Marker) m()).setVisible(z10);
    }
}
