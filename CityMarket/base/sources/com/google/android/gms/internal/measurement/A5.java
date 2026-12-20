package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class A5 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        Bundle bundleA = null;
        String strG = null;
        boolean zM = false;
        long jT = 0;
        long jT2 = 0;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                jT = p291s5.b.t(parcel, i10);
            } else if (c10 == 2) {
                jT2 = p291s5.b.t(parcel, i10);
            } else if (c10 == 3) {
                zM = p291s5.b.m(parcel, i10);
            } else if (c10 == 7) {
                bundleA = p291s5.b.a(parcel, i10);
            } else if (c10 != '\b') {
                p291s5.b.w(parcel, i10);
            } else {
                strG = p291s5.b.g(parcel, i10);
            }
        }
        p291s5.b.l(parcel, iX);
        return new C1978z5(jT, jT2, zM, bundleA, strG);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new C1978z5[i10];
    }
}
