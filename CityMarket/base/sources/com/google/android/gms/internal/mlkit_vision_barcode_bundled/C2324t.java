package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.t, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2324t extends p291s5.a {
    public static final Parcelable.Creator<C2324t> CREATOR = new N();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f19321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f19322b;

    public C2324t(double d10, double d11) {
        this.f19321a = d10;
        this.f19322b = d11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.o(parcel, 1, 8);
        parcel.writeDouble(this.f19321a);
        p291s5.c.o(parcel, 2, 8);
        parcel.writeDouble(this.f19322b);
        p291s5.c.q(iP, parcel);
    }
}
