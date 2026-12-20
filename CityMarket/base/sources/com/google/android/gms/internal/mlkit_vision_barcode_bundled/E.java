package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class E extends p291s5.a {
    public static final Parcelable.Creator<E> CREATOR = new F();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W f19136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Y f19137b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f19138c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f19139d;

    public E(W w10, Y y10, boolean z10, boolean z11) {
        this.f19136a = w10;
        this.f19137b = y10;
        this.f19139d = z11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.i(parcel, 1, this.f19136a, i10);
        p291s5.c.i(parcel, 2, this.f19137b, i10);
        p291s5.c.o(parcel, 3, 4);
        parcel.writeInt(this.f19138c ? 1 : 0);
        p291s5.c.o(parcel, 4, 4);
        parcel.writeInt(this.f19139d ? 1 : 0);
        p291s5.c.q(iP, parcel);
    }
}
