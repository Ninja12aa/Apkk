package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2334v extends p291s5.a {
    public static final Parcelable.Creator<C2334v> CREATOR = new C2236b0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19340b;

    public C2334v(int i10, String str) {
        this.f19339a = i10;
        this.f19340b = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.o(parcel, 1, 4);
        parcel.writeInt(this.f19339a);
        p291s5.c.j(parcel, 2, this.f19340b);
        p291s5.c.q(iP, parcel);
    }
}
