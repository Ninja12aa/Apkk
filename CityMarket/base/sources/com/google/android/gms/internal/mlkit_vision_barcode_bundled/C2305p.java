package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2305p extends p291s5.a {
    public static final Parcelable.Creator<C2305p> CREATOR = new J();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19277b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f19278c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f19279d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f19280e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C2300o f19281f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C2300o f19282g;

    public C2305p(String str, String str2, String str3, String str4, String str5, C2300o c2300o, C2300o c2300o2) {
        this.f19276a = str;
        this.f19277b = str2;
        this.f19278c = str3;
        this.f19279d = str4;
        this.f19280e = str5;
        this.f19281f = c2300o;
        this.f19282g = c2300o2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.j(parcel, 1, this.f19276a);
        p291s5.c.j(parcel, 2, this.f19277b);
        p291s5.c.j(parcel, 3, this.f19278c);
        p291s5.c.j(parcel, 4, this.f19279d);
        p291s5.c.j(parcel, 5, this.f19280e);
        p291s5.c.i(parcel, 6, this.f19281f, i10);
        p291s5.c.i(parcel, 7, this.f19282g, i10);
        p291s5.c.q(iP, parcel);
    }
}
