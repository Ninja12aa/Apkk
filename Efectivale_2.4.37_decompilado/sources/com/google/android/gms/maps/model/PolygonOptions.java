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
public final class PolygonOptions extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<PolygonOptions> CREATOR = new g();

    /* renamed from: b, reason: collision with root package name */
    private final List f7943b;

    /* renamed from: e, reason: collision with root package name */
    private final List f7944e;

    /* renamed from: f, reason: collision with root package name */
    private float f7945f;

    /* renamed from: g, reason: collision with root package name */
    private int f7946g;

    /* renamed from: h, reason: collision with root package name */
    private int f7947h;

    /* renamed from: i, reason: collision with root package name */
    private float f7948i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f7949j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f7950k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f7951l;

    /* renamed from: m, reason: collision with root package name */
    private int f7952m;

    /* renamed from: n, reason: collision with root package name */
    private List f7953n;

    /* JADX INFO: Access modifiers changed from: package-private */
    public PolygonOptions(List list, List list2, float f6, int i6, int i7, float f7, boolean z6, boolean z7, boolean z8, int i8, List list3) {
        this.f7943b = list;
        this.f7944e = list2;
        this.f7945f = f6;
        this.f7946g = i6;
        this.f7947h = i7;
        this.f7948i = f7;
        this.f7949j = z6;
        this.f7950k = z7;
        this.f7951l = z8;
        this.f7952m = i8;
        this.f7953n = list3;
    }

    public boolean A0() {
        return this.f7951l;
    }

    public boolean B0() {
        return this.f7950k;
    }

    public boolean C0() {
        return this.f7949j;
    }

    public int t0() {
        return this.f7947h;
    }

    public List u0() {
        return this.f7943b;
    }

    public int v0() {
        return this.f7946g;
    }

    public int w0() {
        return this.f7952m;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i6) {
        int a7 = u1.b.a(parcel);
        u1.b.z(parcel, 2, u0(), false);
        u1.b.p(parcel, 3, this.f7944e, false);
        u1.b.j(parcel, 4, y0());
        u1.b.m(parcel, 5, v0());
        u1.b.m(parcel, 6, t0());
        u1.b.j(parcel, 7, z0());
        u1.b.c(parcel, 8, C0());
        u1.b.c(parcel, 9, B0());
        u1.b.c(parcel, 10, A0());
        u1.b.m(parcel, 11, w0());
        u1.b.z(parcel, 12, x0(), false);
        u1.b.b(parcel, a7);
    }

    public List x0() {
        return this.f7953n;
    }

    public float y0() {
        return this.f7945f;
    }

    public float z0() {
        return this.f7948i;
    }
}
