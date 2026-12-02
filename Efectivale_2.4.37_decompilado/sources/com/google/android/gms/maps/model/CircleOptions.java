package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes.dex */
public final class CircleOptions extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<CircleOptions> CREATOR = new d();

    /* renamed from: b, reason: collision with root package name */
    private LatLng f7894b;

    /* renamed from: e, reason: collision with root package name */
    private double f7895e;

    /* renamed from: f, reason: collision with root package name */
    private float f7896f;

    /* renamed from: g, reason: collision with root package name */
    private int f7897g;

    /* renamed from: h, reason: collision with root package name */
    private int f7898h;

    /* renamed from: i, reason: collision with root package name */
    private float f7899i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f7900j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f7901k;

    /* renamed from: l, reason: collision with root package name */
    private List f7902l;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CircleOptions(LatLng latLng, double d6, float f6, int i6, int i7, float f7, boolean z6, boolean z7, List list) {
        this.f7894b = latLng;
        this.f7895e = d6;
        this.f7896f = f6;
        this.f7897g = i6;
        this.f7898h = i7;
        this.f7899i = f7;
        this.f7900j = z6;
        this.f7901k = z7;
        this.f7902l = list;
    }

    public boolean A0() {
        return this.f7901k;
    }

    public boolean B0() {
        return this.f7900j;
    }

    public LatLng t0() {
        return this.f7894b;
    }

    public int u0() {
        return this.f7898h;
    }

    public double v0() {
        return this.f7895e;
    }

    public int w0() {
        return this.f7897g;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.t(parcel, 2, t0(), i6, false);
        u1.b.h(parcel, 3, v0());
        u1.b.j(parcel, 4, y0());
        u1.b.m(parcel, 5, w0());
        u1.b.m(parcel, 6, u0());
        u1.b.j(parcel, 7, z0());
        u1.b.c(parcel, 8, B0());
        u1.b.c(parcel, 9, A0());
        u1.b.z(parcel, 10, x0(), false);
        u1.b.b(parcel, a7);
    }

    public List x0() {
        return this.f7902l;
    }

    public float y0() {
        return this.f7896f;
    }

    public float z0() {
        return this.f7899i;
    }
}
