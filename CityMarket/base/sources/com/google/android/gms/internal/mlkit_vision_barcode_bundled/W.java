package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class W extends p291s5.a {
    public static final Parcelable.Creator<W> CREATOR = new X();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f19199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f19200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f19201c;

    public W(float[] fArr, int i10, boolean z10) {
        this.f19199a = fArr;
        this.f19200b = i10;
        this.f19201c = z10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        float[] fArr = this.f19199a;
        if (fArr != null) {
            int iP2 = p291s5.c.p(1, parcel);
            parcel.writeFloatArray(fArr);
            p291s5.c.q(iP2, parcel);
        }
        p291s5.c.o(parcel, 2, 4);
        parcel.writeInt(this.f19200b);
        p291s5.c.o(parcel, 3, 4);
        parcel.writeInt(this.f19201c ? 1 : 0);
        p291s5.c.q(iP, parcel);
    }
}
