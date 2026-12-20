package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2310q extends p291s5.a {
    public static final Parcelable.Creator<C2310q> CREATOR = new K();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2329u f19292a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19293b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f19294c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C2334v[] f19295d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C2319s[] f19296e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String[] f19297f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C2295n[] f19298g;

    public C2310q(C2329u c2329u, String str, String str2, C2334v[] c2334vArr, C2319s[] c2319sArr, String[] strArr, C2295n[] c2295nArr) {
        this.f19292a = c2329u;
        this.f19293b = str;
        this.f19294c = str2;
        this.f19295d = c2334vArr;
        this.f19296e = c2319sArr;
        this.f19297f = strArr;
        this.f19298g = c2295nArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.i(parcel, 1, this.f19292a, i10);
        p291s5.c.j(parcel, 2, this.f19293b);
        p291s5.c.j(parcel, 3, this.f19294c);
        p291s5.c.m(parcel, 4, this.f19295d, i10);
        p291s5.c.m(parcel, 5, this.f19296e, i10);
        p291s5.c.k(parcel, 6, this.f19297f);
        p291s5.c.m(parcel, 7, this.f19298g, i10);
        p291s5.c.q(iP, parcel);
    }
}
