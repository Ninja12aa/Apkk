package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class C extends p291s5.a {
    public static final Parcelable.Creator<C> CREATOR = new D();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f19131b;

    public C(int i10, boolean z10) {
        this.f19130a = i10;
        this.f19131b = z10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        p291s5.c.o(parcel, 1, 4);
        parcel.writeInt(this.f19130a);
        p291s5.c.o(parcel, 2, 4);
        parcel.writeInt(this.f19131b ? 1 : 0);
        p291s5.c.q(iP, parcel);
    }
}
