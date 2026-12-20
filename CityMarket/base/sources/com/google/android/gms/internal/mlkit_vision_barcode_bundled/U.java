package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class U extends p291s5.a {
    public static final Parcelable.Creator<U> CREATOR = new V();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f19187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f19188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f19189c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f19190d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f19191e;

    public U(boolean z10, byte[] bArr, boolean z11, float f10, boolean z12) {
        this.f19187a = z10;
        this.f19188b = bArr;
        this.f19189c = z11;
        this.f19190d = f10;
        this.f19191e = z12;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.o(parcel, 1, 4);
        parcel.writeInt(this.f19187a ? 1 : 0);
        p291s5.c.b(parcel, 2, this.f19188b);
        p291s5.c.o(parcel, 3, 4);
        parcel.writeInt(this.f19189c ? 1 : 0);
        p291s5.c.o(parcel, 4, 4);
        parcel.writeFloat(this.f19190d);
        p291s5.c.o(parcel, 5, 4);
        parcel.writeInt(this.f19191e ? 1 : 0);
        p291s5.c.q(iP, parcel);
    }
}
