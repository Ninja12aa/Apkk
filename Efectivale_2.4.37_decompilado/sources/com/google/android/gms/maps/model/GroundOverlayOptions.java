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
public final class GroundOverlayOptions extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<GroundOverlayOptions> CREATOR = new e();

    /* renamed from: b, reason: collision with root package name */
    private p2.a f7907b;

    /* renamed from: e, reason: collision with root package name */
    private LatLng f7908e;

    /* renamed from: f, reason: collision with root package name */
    private float f7909f;

    /* renamed from: g, reason: collision with root package name */
    private float f7910g;

    /* renamed from: h, reason: collision with root package name */
    private LatLngBounds f7911h;

    /* renamed from: i, reason: collision with root package name */
    private float f7912i;

    /* renamed from: j, reason: collision with root package name */
    private float f7913j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f7914k;

    /* renamed from: l, reason: collision with root package name */
    private float f7915l;

    /* renamed from: m, reason: collision with root package name */
    private float f7916m;

    /* renamed from: n, reason: collision with root package name */
    private float f7917n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f7918o;

    /* JADX INFO: Access modifiers changed from: package-private */
    public GroundOverlayOptions(IBinder iBinder, LatLng latLng, float f6, float f7, LatLngBounds latLngBounds, float f8, float f9, boolean z6, float f10, float f11, float f12, boolean z7) {
        this.f7914k = true;
        this.f7915l = 0.0f;
        this.f7916m = 0.5f;
        this.f7917n = 0.5f;
        this.f7918o = false;
        this.f7907b = new p2.a(IObjectWrapper.a.D0(iBinder));
        this.f7908e = latLng;
        this.f7909f = f6;
        this.f7910g = f7;
        this.f7911h = latLngBounds;
        this.f7912i = f8;
        this.f7913j = f9;
        this.f7914k = z6;
        this.f7915l = f10;
        this.f7916m = f11;
        this.f7917n = f12;
        this.f7918o = z7;
    }

    public float A0() {
        return this.f7909f;
    }

    public float B0() {
        return this.f7913j;
    }

    public boolean C0() {
        return this.f7918o;
    }

    public boolean D0() {
        return this.f7914k;
    }

    public float t0() {
        return this.f7916m;
    }

    public float u0() {
        return this.f7917n;
    }

    public float v0() {
        return this.f7912i;
    }

    public LatLngBounds w0() {
        return this.f7911h;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.l(parcel, 2, this.f7907b.a().asBinder(), false);
        u1.b.t(parcel, 3, y0(), i6, false);
        u1.b.j(parcel, 4, A0());
        u1.b.j(parcel, 5, x0());
        u1.b.t(parcel, 6, w0(), i6, false);
        u1.b.j(parcel, 7, v0());
        u1.b.j(parcel, 8, B0());
        u1.b.c(parcel, 9, D0());
        u1.b.j(parcel, 10, z0());
        u1.b.j(parcel, 11, t0());
        u1.b.j(parcel, 12, u0());
        u1.b.c(parcel, 13, C0());
        u1.b.b(parcel, a7);
    }

    public float x0() {
        return this.f7910g;
    }

    public LatLng y0() {
        return this.f7908e;
    }

    public float z0() {
        return this.f7915l;
    }
}
