package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.mlkit:barcode-scanning@@17.3.0 */
/* JADX INFO: loaded from: classes.dex */
public final class Y extends p291s5.a {
    public static final Parcelable.Creator<Y> CREATOR = new Z();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f19211a;

    public Y(float[] fArr) {
        this.f19211a = fArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        int iP = p291s5.c.p(20293, parcel);
        float[] fArr = this.f19211a;
        if (fArr != null) {
            int iP2 = p291s5.c.p(1, parcel);
            parcel.writeFloatArray(fArr);
            p291s5.c.q(iP2, parcel);
        }
        p291s5.c.q(iP, parcel);
    }
}
