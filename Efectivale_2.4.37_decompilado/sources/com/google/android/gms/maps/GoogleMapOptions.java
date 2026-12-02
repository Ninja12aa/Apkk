package com.google.android.gms.maps;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public final class GoogleMapOptions extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<GoogleMapOptions> CREATOR = new e();

    /* renamed from: w, reason: collision with root package name */
    private static final Integer f7831w = Integer.valueOf(Color.argb(255, 236, 233, 225));

    /* renamed from: b, reason: collision with root package name */
    private Boolean f7832b;

    /* renamed from: e, reason: collision with root package name */
    private Boolean f7833e;

    /* renamed from: f, reason: collision with root package name */
    private int f7834f;

    /* renamed from: g, reason: collision with root package name */
    private CameraPosition f7835g;

    /* renamed from: h, reason: collision with root package name */
    private Boolean f7836h;

    /* renamed from: i, reason: collision with root package name */
    private Boolean f7837i;

    /* renamed from: j, reason: collision with root package name */
    private Boolean f7838j;

    /* renamed from: k, reason: collision with root package name */
    private Boolean f7839k;

    /* renamed from: l, reason: collision with root package name */
    private Boolean f7840l;

    /* renamed from: m, reason: collision with root package name */
    private Boolean f7841m;

    /* renamed from: n, reason: collision with root package name */
    private Boolean f7842n;

    /* renamed from: o, reason: collision with root package name */
    private Boolean f7843o;

    /* renamed from: p, reason: collision with root package name */
    private Boolean f7844p;

    /* renamed from: q, reason: collision with root package name */
    private Float f7845q;

    /* renamed from: r, reason: collision with root package name */
    private Float f7846r;

    /* renamed from: s, reason: collision with root package name */
    private LatLngBounds f7847s;

    /* renamed from: t, reason: collision with root package name */
    private Boolean f7848t;

    /* renamed from: u, reason: collision with root package name */
    private Integer f7849u;

    /* renamed from: v, reason: collision with root package name */
    private String f7850v;

    public GoogleMapOptions() {
        this.f7834f = -1;
        this.f7845q = null;
        this.f7846r = null;
        this.f7847s = null;
        this.f7849u = null;
        this.f7850v = null;
    }

    public static CameraPosition U0(Context context, AttributeSet attributeSet) {
        float f6;
        float f7;
        if (context != null && attributeSet != null) {
            TypedArray obtainAttributes = context.getResources().obtainAttributes(attributeSet, n2.c.f13899a);
            int i6 = n2.c.f13905g;
            if (obtainAttributes.hasValue(i6)) {
                f6 = obtainAttributes.getFloat(i6, 0.0f);
            } else {
                f6 = 0.0f;
            }
            int i7 = n2.c.f13906h;
            if (obtainAttributes.hasValue(i7)) {
                f7 = obtainAttributes.getFloat(i7, 0.0f);
            } else {
                f7 = 0.0f;
            }
            LatLng latLng = new LatLng(f6, f7);
            CameraPosition.a t02 = CameraPosition.t0();
            t02.c(latLng);
            int i8 = n2.c.f13908j;
            if (obtainAttributes.hasValue(i8)) {
                t02.e(obtainAttributes.getFloat(i8, 0.0f));
            }
            int i9 = n2.c.f13902d;
            if (obtainAttributes.hasValue(i9)) {
                t02.a(obtainAttributes.getFloat(i9, 0.0f));
            }
            int i10 = n2.c.f13907i;
            if (obtainAttributes.hasValue(i10)) {
                t02.d(obtainAttributes.getFloat(i10, 0.0f));
            }
            obtainAttributes.recycle();
            return t02.b();
        }
        return null;
    }

    public static LatLngBounds V0(Context context, AttributeSet attributeSet) {
        Float f6;
        Float f7;
        Float f8;
        Float f9;
        if (context == null || attributeSet == null) {
            return null;
        }
        TypedArray obtainAttributes = context.getResources().obtainAttributes(attributeSet, n2.c.f13899a);
        int i6 = n2.c.f13911m;
        if (obtainAttributes.hasValue(i6)) {
            f6 = Float.valueOf(obtainAttributes.getFloat(i6, 0.0f));
        } else {
            f6 = null;
        }
        int i7 = n2.c.f13912n;
        if (obtainAttributes.hasValue(i7)) {
            f7 = Float.valueOf(obtainAttributes.getFloat(i7, 0.0f));
        } else {
            f7 = null;
        }
        int i8 = n2.c.f13909k;
        if (obtainAttributes.hasValue(i8)) {
            f8 = Float.valueOf(obtainAttributes.getFloat(i8, 0.0f));
        } else {
            f8 = null;
        }
        int i9 = n2.c.f13910l;
        if (obtainAttributes.hasValue(i9)) {
            f9 = Float.valueOf(obtainAttributes.getFloat(i9, 0.0f));
        } else {
            f9 = null;
        }
        obtainAttributes.recycle();
        if (f6 == null || f7 == null || f8 == null || f9 == null) {
            return null;
        }
        return new LatLngBounds(new LatLng(f6.floatValue(), f7.floatValue()), new LatLng(f8.floatValue(), f9.floatValue()));
    }

    public static GoogleMapOptions x0(Context context, AttributeSet attributeSet) {
        String string;
        if (context != null && attributeSet != null) {
            TypedArray obtainAttributes = context.getResources().obtainAttributes(attributeSet, n2.c.f13899a);
            GoogleMapOptions googleMapOptions = new GoogleMapOptions();
            int i6 = n2.c.f13915q;
            if (obtainAttributes.hasValue(i6)) {
                googleMapOptions.J0(obtainAttributes.getInt(i6, -1));
            }
            int i7 = n2.c.A;
            if (obtainAttributes.hasValue(i7)) {
                googleMapOptions.R0(obtainAttributes.getBoolean(i7, false));
            }
            int i8 = n2.c.f13924z;
            if (obtainAttributes.hasValue(i8)) {
                googleMapOptions.Q0(obtainAttributes.getBoolean(i8, false));
            }
            int i9 = n2.c.f13916r;
            if (obtainAttributes.hasValue(i9)) {
                googleMapOptions.w0(obtainAttributes.getBoolean(i9, true));
            }
            int i10 = n2.c.f13918t;
            if (obtainAttributes.hasValue(i10)) {
                googleMapOptions.M0(obtainAttributes.getBoolean(i10, true));
            }
            int i11 = n2.c.f13920v;
            if (obtainAttributes.hasValue(i11)) {
                googleMapOptions.O0(obtainAttributes.getBoolean(i11, true));
            }
            int i12 = n2.c.f13919u;
            if (obtainAttributes.hasValue(i12)) {
                googleMapOptions.N0(obtainAttributes.getBoolean(i12, true));
            }
            int i13 = n2.c.f13921w;
            if (obtainAttributes.hasValue(i13)) {
                googleMapOptions.P0(obtainAttributes.getBoolean(i13, true));
            }
            int i14 = n2.c.f13923y;
            if (obtainAttributes.hasValue(i14)) {
                googleMapOptions.T0(obtainAttributes.getBoolean(i14, true));
            }
            int i15 = n2.c.f13922x;
            if (obtainAttributes.hasValue(i15)) {
                googleMapOptions.S0(obtainAttributes.getBoolean(i15, true));
            }
            int i16 = n2.c.f13913o;
            if (obtainAttributes.hasValue(i16)) {
                googleMapOptions.G0(obtainAttributes.getBoolean(i16, false));
            }
            int i17 = n2.c.f13917s;
            if (obtainAttributes.hasValue(i17)) {
                googleMapOptions.I0(obtainAttributes.getBoolean(i17, true));
            }
            int i18 = n2.c.f13900b;
            if (obtainAttributes.hasValue(i18)) {
                googleMapOptions.t0(obtainAttributes.getBoolean(i18, false));
            }
            int i19 = n2.c.f13904f;
            if (obtainAttributes.hasValue(i19)) {
                googleMapOptions.L0(obtainAttributes.getFloat(i19, Float.NEGATIVE_INFINITY));
            }
            if (obtainAttributes.hasValue(i19)) {
                googleMapOptions.K0(obtainAttributes.getFloat(n2.c.f13903e, Float.POSITIVE_INFINITY));
            }
            int i20 = n2.c.f13901c;
            if (obtainAttributes.hasValue(i20)) {
                googleMapOptions.u0(Integer.valueOf(obtainAttributes.getColor(i20, f7831w.intValue())));
            }
            int i21 = n2.c.f13914p;
            if (obtainAttributes.hasValue(i21) && (string = obtainAttributes.getString(i21)) != null && !string.isEmpty()) {
                googleMapOptions.H0(string);
            }
            googleMapOptions.F0(V0(context, attributeSet));
            googleMapOptions.v0(U0(context, attributeSet));
            obtainAttributes.recycle();
            return googleMapOptions;
        }
        return null;
    }

    public LatLngBounds A0() {
        return this.f7847s;
    }

    public String B0() {
        return this.f7850v;
    }

    public int C0() {
        return this.f7834f;
    }

    public Float D0() {
        return this.f7846r;
    }

    public Float E0() {
        return this.f7845q;
    }

    public GoogleMapOptions F0(LatLngBounds latLngBounds) {
        this.f7847s = latLngBounds;
        return this;
    }

    public GoogleMapOptions G0(boolean z6) {
        this.f7842n = Boolean.valueOf(z6);
        return this;
    }

    public GoogleMapOptions H0(String str) {
        this.f7850v = str;
        return this;
    }

    public GoogleMapOptions I0(boolean z6) {
        this.f7843o = Boolean.valueOf(z6);
        return this;
    }

    public GoogleMapOptions J0(int i6) {
        this.f7834f = i6;
        return this;
    }

    public GoogleMapOptions K0(float f6) {
        this.f7846r = Float.valueOf(f6);
        return this;
    }

    public GoogleMapOptions L0(float f6) {
        this.f7845q = Float.valueOf(f6);
        return this;
    }

    public GoogleMapOptions M0(boolean z6) {
        this.f7841m = Boolean.valueOf(z6);
        return this;
    }

    public GoogleMapOptions N0(boolean z6) {
        this.f7838j = Boolean.valueOf(z6);
        return this;
    }

    public GoogleMapOptions O0(boolean z6) {
        this.f7848t = Boolean.valueOf(z6);
        return this;
    }

    public GoogleMapOptions P0(boolean z6) {
        this.f7840l = Boolean.valueOf(z6);
        return this;
    }

    public GoogleMapOptions Q0(boolean z6) {
        this.f7833e = Boolean.valueOf(z6);
        return this;
    }

    public GoogleMapOptions R0(boolean z6) {
        this.f7832b = Boolean.valueOf(z6);
        return this;
    }

    public GoogleMapOptions S0(boolean z6) {
        this.f7836h = Boolean.valueOf(z6);
        return this;
    }

    public GoogleMapOptions T0(boolean z6) {
        this.f7839k = Boolean.valueOf(z6);
        return this;
    }

    public GoogleMapOptions t0(boolean z6) {
        this.f7844p = Boolean.valueOf(z6);
        return this;
    }

    public String toString() {
        return t1.d.c(this).a("MapType", Integer.valueOf(this.f7834f)).a("LiteMode", this.f7842n).a("Camera", this.f7835g).a("CompassEnabled", this.f7837i).a("ZoomControlsEnabled", this.f7836h).a("ScrollGesturesEnabled", this.f7838j).a("ZoomGesturesEnabled", this.f7839k).a("TiltGesturesEnabled", this.f7840l).a("RotateGesturesEnabled", this.f7841m).a("ScrollGesturesEnabledDuringRotateOrZoom", this.f7848t).a("MapToolbarEnabled", this.f7843o).a("AmbientEnabled", this.f7844p).a("MinZoomPreference", this.f7845q).a("MaxZoomPreference", this.f7846r).a("BackgroundColor", this.f7849u).a("LatLngBoundsForCameraTarget", this.f7847s).a("ZOrderOnTop", this.f7832b).a("UseViewLifecycleInFragment", this.f7833e).toString();
    }

    public GoogleMapOptions u0(Integer num) {
        this.f7849u = num;
        return this;
    }

    public GoogleMapOptions v0(CameraPosition cameraPosition) {
        this.f7835g = cameraPosition;
        return this;
    }

    public GoogleMapOptions w0(boolean z6) {
        this.f7837i = Boolean.valueOf(z6);
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.f(parcel, 2, o2.a.a(this.f7832b));
        u1.b.f(parcel, 3, o2.a.a(this.f7833e));
        u1.b.m(parcel, 4, C0());
        u1.b.t(parcel, 5, z0(), i6, false);
        u1.b.f(parcel, 6, o2.a.a(this.f7836h));
        u1.b.f(parcel, 7, o2.a.a(this.f7837i));
        u1.b.f(parcel, 8, o2.a.a(this.f7838j));
        u1.b.f(parcel, 9, o2.a.a(this.f7839k));
        u1.b.f(parcel, 10, o2.a.a(this.f7840l));
        u1.b.f(parcel, 11, o2.a.a(this.f7841m));
        u1.b.f(parcel, 12, o2.a.a(this.f7842n));
        u1.b.f(parcel, 14, o2.a.a(this.f7843o));
        u1.b.f(parcel, 15, o2.a.a(this.f7844p));
        u1.b.k(parcel, 16, E0(), false);
        u1.b.k(parcel, 17, D0(), false);
        u1.b.t(parcel, 18, A0(), i6, false);
        u1.b.f(parcel, 19, o2.a.a(this.f7848t));
        u1.b.o(parcel, 20, y0(), false);
        u1.b.v(parcel, 21, B0(), false);
        u1.b.b(parcel, a7);
    }

    public Integer y0() {
        return this.f7849u;
    }

    public CameraPosition z0() {
        return this.f7835g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public GoogleMapOptions(byte b7, byte b8, int i6, CameraPosition cameraPosition, byte b9, byte b10, byte b11, byte b12, byte b13, byte b14, byte b15, byte b16, byte b17, Float f6, Float f7, LatLngBounds latLngBounds, byte b18, Integer num, String str) {
        this.f7834f = -1;
        this.f7845q = null;
        this.f7846r = null;
        this.f7847s = null;
        this.f7849u = null;
        this.f7850v = null;
        this.f7832b = o2.a.b(b7);
        this.f7833e = o2.a.b(b8);
        this.f7834f = i6;
        this.f7835g = cameraPosition;
        this.f7836h = o2.a.b(b9);
        this.f7837i = o2.a.b(b10);
        this.f7838j = o2.a.b(b11);
        this.f7839k = o2.a.b(b12);
        this.f7840l = o2.a.b(b13);
        this.f7841m = o2.a.b(b14);
        this.f7842n = o2.a.b(b15);
        this.f7843o = o2.a.b(b16);
        this.f7844p = o2.a.b(b17);
        this.f7845q = f6;
        this.f7846r = f7;
        this.f7847s = latLngBounds;
        this.f7848t = o2.a.b(b18);
        this.f7849u = num;
        this.f7850v = str;
    }
}
