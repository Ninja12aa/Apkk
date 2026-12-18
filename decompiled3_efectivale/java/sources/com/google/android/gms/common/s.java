package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class s implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = false;
        String str = null;
        IBinder iBinder = null;
        while (parcel.dataPosition() < M) {
            int C = u1.a.C(parcel);
            switch (u1.a.u(C)) {
                case 1:
                    str = u1.a.o(parcel, C);
                    break;
                case 2:
                    z6 = u1.a.v(parcel, C);
                    break;
                case 3:
                    z7 = u1.a.v(parcel, C);
                    break;
                case 4:
                    iBinder = u1.a.D(parcel, C);
                    break;
                case 5:
                    z8 = u1.a.v(parcel, C);
                    break;
                case 6:
                    z9 = u1.a.v(parcel, C);
                    break;
                default:
                    u1.a.L(parcel, C);
                    break;
            }
        }
        u1.a.t(parcel, M);
        return new zzo(str, z6, z7, iBinder, z8, z9);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new zzo[i6];
    }
}
