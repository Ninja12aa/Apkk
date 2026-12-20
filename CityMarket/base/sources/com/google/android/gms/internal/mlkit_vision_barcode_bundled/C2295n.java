package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2295n extends p291s5.a {
    public static final Parcelable.Creator<C2295n> CREATOR = new C2290m();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19264a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String[] f19265b;

    public C2295n(int i10, String[] strArr) {
        this.f19264a = i10;
        this.f19265b = strArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.o(parcel, 1, 4);
        parcel.writeInt(this.f19264a);
        p291s5.c.k(parcel, 2, this.f19265b);
        p291s5.c.q(iP, parcel);
    }
}
