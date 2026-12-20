package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2354z extends p291s5.a {
    public static final Parcelable.Creator<C2354z> CREATOR = new A();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f19362c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f19363d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Point[] f19364e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f19365f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C2319s f19366g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C2334v f19367h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C2339w f19368i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C2349y f19369j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C2344x f19370k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C2324t f19371l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C2305p f19372m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C2310q f19373n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final r f19374o;

    public C2354z(int i10, String str, String str2, byte[] bArr, Point[] pointArr, int i11, C2319s c2319s, C2334v c2334v, C2339w c2339w, C2349y c2349y, C2344x c2344x, C2324t c2324t, C2305p c2305p, C2310q c2310q, r rVar) {
        this.f19360a = i10;
        this.f19361b = str;
        this.f19362c = str2;
        this.f19363d = bArr;
        this.f19364e = pointArr;
        this.f19365f = i11;
        this.f19366g = c2319s;
        this.f19367h = c2334v;
        this.f19368i = c2339w;
        this.f19369j = c2349y;
        this.f19370k = c2344x;
        this.f19371l = c2324t;
        this.f19372m = c2305p;
        this.f19373n = c2310q;
        this.f19374o = rVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.o(parcel, 1, 4);
        parcel.writeInt(this.f19360a);
        p291s5.c.j(parcel, 2, this.f19361b);
        p291s5.c.j(parcel, 3, this.f19362c);
        p291s5.c.b(parcel, 4, this.f19363d);
        p291s5.c.m(parcel, 5, this.f19364e, i10);
        p291s5.c.o(parcel, 6, 4);
        parcel.writeInt(this.f19365f);
        p291s5.c.i(parcel, 7, this.f19366g, i10);
        p291s5.c.i(parcel, 8, this.f19367h, i10);
        p291s5.c.i(parcel, 9, this.f19368i, i10);
        p291s5.c.i(parcel, 10, this.f19369j, i10);
        p291s5.c.i(parcel, 11, this.f19370k, i10);
        p291s5.c.i(parcel, 12, this.f19371l, i10);
        p291s5.c.i(parcel, 13, this.f19372m, i10);
        p291s5.c.i(parcel, 14, this.f19373n, i10);
        p291s5.c.i(parcel, 15, this.f19374o, i10);
        p291s5.c.q(iP, parcel);
    }
}
