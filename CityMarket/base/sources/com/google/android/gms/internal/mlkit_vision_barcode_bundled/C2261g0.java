package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.internal.mlkit_vision_barcode_bundled.g0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2261g0 extends p291s5.a {
    public static final Parcelable.Creator<C2261g0> CREATOR = new C2266h0();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f19240b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f19241c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f19242d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f19243e;

    public C2261g0(int i10, int i11, int i12, int i13, long j10) {
        this.f19239a = i10;
        this.f19240b = i11;
        this.f19241c = i12;
        this.f19242d = i13;
        this.f19243e = j10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.o(parcel, 1, 4);
        parcel.writeInt(this.f19239a);
        p291s5.c.o(parcel, 2, 4);
        parcel.writeInt(this.f19240b);
        p291s5.c.o(parcel, 3, 4);
        parcel.writeInt(this.f19241c);
        p291s5.c.o(parcel, 4, 4);
        parcel.writeInt(this.f19242d);
        p291s5.c.o(parcel, 5, 8);
        parcel.writeLong(this.f19243e);
        p291s5.c.q(iP, parcel);
    }
}
