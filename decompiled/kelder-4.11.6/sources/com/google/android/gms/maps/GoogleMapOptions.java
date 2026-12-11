package com.google.android.gms.maps;

import B.C0009c0;
import G2.a;
import X2.AbstractC0245f4;
import X2.AbstractC0359z;
import android.graphics.Color;
import android.os.Parcel;
import android.os.Parcelable;
import b3.j;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.firebase.perf.util.Constants;

/* loaded from: classes.dex */
public final class GoogleMapOptions extends a implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleMapOptions> CREATOR = new j(3);

    /* renamed from: S, reason: collision with root package name */
    public Boolean f7989S;

    /* renamed from: T, reason: collision with root package name */
    public Boolean f7990T;

    /* renamed from: V, reason: collision with root package name */
    public CameraPosition f7992V;

    /* renamed from: W, reason: collision with root package name */
    public Boolean f7993W;

    /* renamed from: X, reason: collision with root package name */
    public Boolean f7994X;

    /* renamed from: Y, reason: collision with root package name */
    public Boolean f7995Y;

    /* renamed from: Z, reason: collision with root package name */
    public Boolean f7996Z;

    /* renamed from: a0, reason: collision with root package name */
    public Boolean f7997a0;

    /* renamed from: b0, reason: collision with root package name */
    public Boolean f7998b0;

    /* renamed from: c0, reason: collision with root package name */
    public Boolean f7999c0;

    /* renamed from: d0, reason: collision with root package name */
    public Boolean f8000d0;

    /* renamed from: e0, reason: collision with root package name */
    public Boolean f8001e0;

    /* renamed from: i0, reason: collision with root package name */
    public Boolean f8005i0;

    /* renamed from: l0, reason: collision with root package name */
    public int f8008l0;

    /* renamed from: U, reason: collision with root package name */
    public int f7991U = -1;

    /* renamed from: f0, reason: collision with root package name */
    public Float f8002f0 = null;

    /* renamed from: g0, reason: collision with root package name */
    public Float f8003g0 = null;

    /* renamed from: h0, reason: collision with root package name */
    public LatLngBounds f8004h0 = null;

    /* renamed from: j0, reason: collision with root package name */
    public Integer f8006j0 = null;

    /* renamed from: k0, reason: collision with root package name */
    public String f8007k0 = null;

    static {
        Color.argb(Constants.MAX_HOST_LENGTH, 236, 233, 225);
    }

    public final String toString() {
        C0009c0 c0009c0 = new C0009c0(this);
        c0009c0.l(Integer.valueOf(this.f7991U), "MapType");
        c0009c0.l(this.f7999c0, "LiteMode");
        c0009c0.l(this.f7992V, "Camera");
        c0009c0.l(this.f7994X, "CompassEnabled");
        c0009c0.l(this.f7993W, "ZoomControlsEnabled");
        c0009c0.l(this.f7995Y, "ScrollGesturesEnabled");
        c0009c0.l(this.f7996Z, "ZoomGesturesEnabled");
        c0009c0.l(this.f7997a0, "TiltGesturesEnabled");
        c0009c0.l(this.f7998b0, "RotateGesturesEnabled");
        c0009c0.l(this.f8005i0, "ScrollGesturesEnabledDuringRotateOrZoom");
        c0009c0.l(this.f8000d0, "MapToolbarEnabled");
        c0009c0.l(this.f8001e0, "AmbientEnabled");
        c0009c0.l(this.f8002f0, "MinZoomPreference");
        c0009c0.l(this.f8003g0, "MaxZoomPreference");
        c0009c0.l(this.f8006j0, "BackgroundColor");
        c0009c0.l(this.f8004h0, "LatLngBoundsForCameraTarget");
        c0009c0.l(this.f7989S, "ZOrderOnTop");
        c0009c0.l(this.f7990T, "UseViewLifecycleInFragment");
        c0009c0.l(Integer.valueOf(this.f8008l0), "mapColorScheme");
        return c0009c0.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        byte a3 = AbstractC0245f4.a(this.f7989S);
        AbstractC0359z.k(parcel, 2, 4);
        parcel.writeInt(a3);
        byte a6 = AbstractC0245f4.a(this.f7990T);
        AbstractC0359z.k(parcel, 3, 4);
        parcel.writeInt(a6);
        int i6 = this.f7991U;
        AbstractC0359z.k(parcel, 4, 4);
        parcel.writeInt(i6);
        AbstractC0359z.g(parcel, 5, this.f7992V, i5);
        byte a7 = AbstractC0245f4.a(this.f7993W);
        AbstractC0359z.k(parcel, 6, 4);
        parcel.writeInt(a7);
        byte a8 = AbstractC0245f4.a(this.f7994X);
        AbstractC0359z.k(parcel, 7, 4);
        parcel.writeInt(a8);
        byte a9 = AbstractC0245f4.a(this.f7995Y);
        AbstractC0359z.k(parcel, 8, 4);
        parcel.writeInt(a9);
        byte a10 = AbstractC0245f4.a(this.f7996Z);
        AbstractC0359z.k(parcel, 9, 4);
        parcel.writeInt(a10);
        byte a11 = AbstractC0245f4.a(this.f7997a0);
        AbstractC0359z.k(parcel, 10, 4);
        parcel.writeInt(a11);
        byte a12 = AbstractC0245f4.a(this.f7998b0);
        AbstractC0359z.k(parcel, 11, 4);
        parcel.writeInt(a12);
        byte a13 = AbstractC0245f4.a(this.f7999c0);
        AbstractC0359z.k(parcel, 12, 4);
        parcel.writeInt(a13);
        byte a14 = AbstractC0245f4.a(this.f8000d0);
        AbstractC0359z.k(parcel, 14, 4);
        parcel.writeInt(a14);
        byte a15 = AbstractC0245f4.a(this.f8001e0);
        AbstractC0359z.k(parcel, 15, 4);
        parcel.writeInt(a15);
        AbstractC0359z.d(parcel, 16, this.f8002f0);
        AbstractC0359z.d(parcel, 17, this.f8003g0);
        AbstractC0359z.g(parcel, 18, this.f8004h0, i5);
        byte a16 = AbstractC0245f4.a(this.f8005i0);
        AbstractC0359z.k(parcel, 19, 4);
        parcel.writeInt(a16);
        Integer num = this.f8006j0;
        if (num != null) {
            AbstractC0359z.k(parcel, 20, 4);
            parcel.writeInt(num.intValue());
        }
        AbstractC0359z.h(parcel, 21, this.f8007k0);
        AbstractC0359z.k(parcel, 23, 4);
        parcel.writeInt(this.f8008l0);
        AbstractC0359z.m(parcel, l6);
    }
}
