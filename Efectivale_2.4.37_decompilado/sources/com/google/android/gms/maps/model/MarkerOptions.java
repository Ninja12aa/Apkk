package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.dynamic.IObjectWrapper;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public final class MarkerOptions extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<MarkerOptions> CREATOR = new f();

    /* renamed from: b, reason: collision with root package name */
    private LatLng f7924b;

    /* renamed from: e, reason: collision with root package name */
    private String f7925e;

    /* renamed from: f, reason: collision with root package name */
    private String f7926f;

    /* renamed from: g, reason: collision with root package name */
    private p2.a f7927g;

    /* renamed from: h, reason: collision with root package name */
    private float f7928h;

    /* renamed from: i, reason: collision with root package name */
    private float f7929i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f7930j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f7931k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f7932l;

    /* renamed from: m, reason: collision with root package name */
    private float f7933m;

    /* renamed from: n, reason: collision with root package name */
    private float f7934n;

    /* renamed from: o, reason: collision with root package name */
    private float f7935o;

    /* renamed from: p, reason: collision with root package name */
    private float f7936p;

    /* renamed from: q, reason: collision with root package name */
    private float f7937q;

    public MarkerOptions() {
        this.f7928h = 0.5f;
        this.f7929i = 1.0f;
        this.f7931k = true;
        this.f7932l = false;
        this.f7933m = 0.0f;
        this.f7934n = 0.5f;
        this.f7935o = 0.0f;
        this.f7936p = 1.0f;
    }

    public String A0() {
        return this.f7926f;
    }

    public String B0() {
        return this.f7925e;
    }

    public float C0() {
        return this.f7937q;
    }

    public boolean D0() {
        return this.f7930j;
    }

    public boolean E0() {
        return this.f7932l;
    }

    public boolean F0() {
        return this.f7931k;
    }

    public MarkerOptions G0(LatLng latLng) {
        if (latLng != null) {
            this.f7924b = latLng;
            return this;
        }
        throw new IllegalArgumentException("latlng cannot be null - a position is required.");
    }

    public MarkerOptions H0(String str) {
        this.f7925e = str;
        return this;
    }

    public float t0() {
        return this.f7936p;
    }

    public float u0() {
        return this.f7928h;
    }

    public float v0() {
        return this.f7929i;
    }

    public float w0() {
        return this.f7934n;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        IBinder asBinder;
        int a7 = u1.b.a(parcel);
        u1.b.t(parcel, 2, y0(), i6, false);
        u1.b.v(parcel, 3, B0(), false);
        u1.b.v(parcel, 4, A0(), false);
        p2.a aVar = this.f7927g;
        if (aVar == null) {
            asBinder = null;
        } else {
            asBinder = aVar.a().asBinder();
        }
        u1.b.l(parcel, 5, asBinder, false);
        u1.b.j(parcel, 6, u0());
        u1.b.j(parcel, 7, v0());
        u1.b.c(parcel, 8, D0());
        u1.b.c(parcel, 9, F0());
        u1.b.c(parcel, 10, E0());
        u1.b.j(parcel, 11, z0());
        u1.b.j(parcel, 12, w0());
        u1.b.j(parcel, 13, x0());
        u1.b.j(parcel, 14, t0());
        u1.b.j(parcel, 15, C0());
        u1.b.b(parcel, a7);
    }

    public float x0() {
        return this.f7935o;
    }

    public LatLng y0() {
        return this.f7924b;
    }

    public float z0() {
        return this.f7933m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MarkerOptions(LatLng latLng, String str, String str2, IBinder iBinder, float f6, float f7, boolean z6, boolean z7, boolean z8, float f8, float f9, float f10, float f11, float f12) {
        this.f7928h = 0.5f;
        this.f7929i = 1.0f;
        this.f7931k = true;
        this.f7932l = false;
        this.f7933m = 0.0f;
        this.f7934n = 0.5f;
        this.f7935o = 0.0f;
        this.f7936p = 1.0f;
        this.f7924b = latLng;
        this.f7925e = str;
        this.f7926f = str2;
        if (iBinder == null) {
            this.f7927g = null;
        } else {
            this.f7927g = new p2.a(IObjectWrapper.a.D0(iBinder));
        }
        this.f7928h = f6;
        this.f7929i = f7;
        this.f7930j = z6;
        this.f7931k = z7;
        this.f7932l = z8;
        this.f7933m = f8;
        this.f7934n = f9;
        this.f7935o = f10;
        this.f7936p = f11;
        this.f7937q = f12;
    }
}
