package com.google.android.gms.maps;

import O2.AbstractC0332r8;
import O2.K5;
import W2.F;
import android.graphics.Color;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLngBounds;
import io.sentry.util.q;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class GoogleMapOptions extends AbstractC1868a implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleMapOptions> CREATOR = new F(24);

    /* renamed from: H, reason: collision with root package name */
    public Boolean f6938H;

    /* renamed from: L, reason: collision with root package name */
    public Boolean f6939L;

    /* renamed from: Q, reason: collision with root package name */
    public CameraPosition f6941Q;

    /* renamed from: X, reason: collision with root package name */
    public Boolean f6942X;

    /* renamed from: Y, reason: collision with root package name */
    public Boolean f6943Y;

    /* renamed from: Z, reason: collision with root package name */
    public Boolean f6944Z;

    /* renamed from: a0, reason: collision with root package name */
    public Boolean f6945a0;

    /* renamed from: b0, reason: collision with root package name */
    public Boolean f6946b0;

    /* renamed from: c0, reason: collision with root package name */
    public Boolean f6947c0;

    /* renamed from: d0, reason: collision with root package name */
    public Boolean f6948d0;

    /* renamed from: e0, reason: collision with root package name */
    public Boolean f6949e0;

    /* renamed from: f0, reason: collision with root package name */
    public Boolean f6950f0;

    /* renamed from: j0, reason: collision with root package name */
    public Boolean f6953j0;

    /* renamed from: m0, reason: collision with root package name */
    public int f6956m0;

    /* renamed from: M, reason: collision with root package name */
    public int f6940M = -1;

    /* renamed from: g0, reason: collision with root package name */
    public Float f6951g0 = null;
    public Float h0 = null;

    /* renamed from: i0, reason: collision with root package name */
    public LatLngBounds f6952i0 = null;

    /* renamed from: k0, reason: collision with root package name */
    public Integer f6954k0 = null;

    /* renamed from: l0, reason: collision with root package name */
    public String f6955l0 = null;

    static {
        Color.argb(255, 236, 233, 225);
    }

    public final String toString() {
        q qVar = new q(this);
        qVar.n("MapType", Integer.valueOf(this.f6940M));
        qVar.n("LiteMode", this.f6948d0);
        qVar.n("Camera", this.f6941Q);
        qVar.n("CompassEnabled", this.f6943Y);
        qVar.n("ZoomControlsEnabled", this.f6942X);
        qVar.n("ScrollGesturesEnabled", this.f6944Z);
        qVar.n("ZoomGesturesEnabled", this.f6945a0);
        qVar.n("TiltGesturesEnabled", this.f6946b0);
        qVar.n("RotateGesturesEnabled", this.f6947c0);
        qVar.n("ScrollGesturesEnabledDuringRotateOrZoom", this.f6953j0);
        qVar.n("MapToolbarEnabled", this.f6949e0);
        qVar.n("AmbientEnabled", this.f6950f0);
        qVar.n("MinZoomPreference", this.f6951g0);
        qVar.n("MaxZoomPreference", this.h0);
        qVar.n("BackgroundColor", this.f6954k0);
        qVar.n("LatLngBoundsForCameraTarget", this.f6952i0);
        qVar.n("ZOrderOnTop", this.f6938H);
        qVar.n("UseViewLifecycleInFragment", this.f6939L);
        qVar.n("mapColorScheme", Integer.valueOf(this.f6956m0));
        return qVar.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        byte a6 = K5.a(this.f6938H);
        AbstractC0332r8.k(parcel, 2, 4);
        parcel.writeInt(a6);
        byte a7 = K5.a(this.f6939L);
        AbstractC0332r8.k(parcel, 3, 4);
        parcel.writeInt(a7);
        int i7 = this.f6940M;
        AbstractC0332r8.k(parcel, 4, 4);
        parcel.writeInt(i7);
        AbstractC0332r8.f(parcel, 5, this.f6941Q, i6);
        byte a8 = K5.a(this.f6942X);
        AbstractC0332r8.k(parcel, 6, 4);
        parcel.writeInt(a8);
        byte a9 = K5.a(this.f6943Y);
        AbstractC0332r8.k(parcel, 7, 4);
        parcel.writeInt(a9);
        byte a10 = K5.a(this.f6944Z);
        AbstractC0332r8.k(parcel, 8, 4);
        parcel.writeInt(a10);
        byte a11 = K5.a(this.f6945a0);
        AbstractC0332r8.k(parcel, 9, 4);
        parcel.writeInt(a11);
        byte a12 = K5.a(this.f6946b0);
        AbstractC0332r8.k(parcel, 10, 4);
        parcel.writeInt(a12);
        byte a13 = K5.a(this.f6947c0);
        AbstractC0332r8.k(parcel, 11, 4);
        parcel.writeInt(a13);
        byte a14 = K5.a(this.f6948d0);
        AbstractC0332r8.k(parcel, 12, 4);
        parcel.writeInt(a14);
        byte a15 = K5.a(this.f6949e0);
        AbstractC0332r8.k(parcel, 14, 4);
        parcel.writeInt(a15);
        byte a16 = K5.a(this.f6950f0);
        AbstractC0332r8.k(parcel, 15, 4);
        parcel.writeInt(a16);
        AbstractC0332r8.c(parcel, 16, this.f6951g0);
        AbstractC0332r8.c(parcel, 17, this.h0);
        AbstractC0332r8.f(parcel, 18, this.f6952i0, i6);
        byte a17 = K5.a(this.f6953j0);
        AbstractC0332r8.k(parcel, 19, 4);
        parcel.writeInt(a17);
        Integer num = this.f6954k0;
        if (num != null) {
            AbstractC0332r8.k(parcel, 20, 4);
            parcel.writeInt(num.intValue());
        }
        AbstractC0332r8.g(parcel, 21, this.f6955l0);
        int i8 = this.f6956m0;
        AbstractC0332r8.k(parcel, 23, 4);
        parcel.writeInt(i8);
        AbstractC0332r8.m(parcel, l4);
    }
}
