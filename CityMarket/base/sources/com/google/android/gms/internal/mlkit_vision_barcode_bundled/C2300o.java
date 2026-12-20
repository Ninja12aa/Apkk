package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2300o extends p291s5.a {
    public static final Parcelable.Creator<C2300o> CREATOR = new I();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f19268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f19269c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f19270d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f19271e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f19272f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f19273g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f19274h;

    public C2300o(int i10, int i11, int i12, int i13, int i14, int i15, boolean z10, String str) {
        this.f19267a = i10;
        this.f19268b = i11;
        this.f19269c = i12;
        this.f19270d = i13;
        this.f19271e = i14;
        this.f19272f = i15;
        this.f19273g = z10;
        this.f19274h = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.o(parcel, 1, 4);
        parcel.writeInt(this.f19267a);
        p291s5.c.o(parcel, 2, 4);
        parcel.writeInt(this.f19268b);
        p291s5.c.o(parcel, 3, 4);
        parcel.writeInt(this.f19269c);
        p291s5.c.o(parcel, 4, 4);
        parcel.writeInt(this.f19270d);
        p291s5.c.o(parcel, 5, 4);
        parcel.writeInt(this.f19271e);
        p291s5.c.o(parcel, 6, 4);
        parcel.writeInt(this.f19272f);
        p291s5.c.o(parcel, 7, 4);
        parcel.writeInt(this.f19273g ? 1 : 0);
        p291s5.c.j(parcel, 8, this.f19274h);
        p291s5.c.q(iP, parcel);
    }
}
