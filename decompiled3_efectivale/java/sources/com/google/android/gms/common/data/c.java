package com.google.android.gms.common.data;

import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int M = u1.a.M(parcel);
        String[] strArr = null;
        CursorWindow[] cursorWindowArr = null;
        Bundle bundle = null;
        int i6 = 0;
        int i7 = 0;
        while (parcel.dataPosition() < M) {
            int C = u1.a.C(parcel);
            int u6 = u1.a.u(C);
            if (u6 != 1) {
                if (u6 != 2) {
                    if (u6 != 3) {
                        if (u6 != 4) {
                            if (u6 != 1000) {
                                u1.a.L(parcel, C);
                            } else {
                                i6 = u1.a.E(parcel, C);
                            }
                        } else {
                            bundle = u1.a.f(parcel, C);
                        }
                    } else {
                        i7 = u1.a.E(parcel, C);
                    }
                } else {
                    cursorWindowArr = (CursorWindow[]) u1.a.r(parcel, C, CursorWindow.CREATOR);
                }
            } else {
                strArr = u1.a.p(parcel, C);
            }
        }
        u1.a.t(parcel, M);
        DataHolder dataHolder = new DataHolder(i6, strArr, cursorWindowArr, i7, bundle);
        dataHolder.v0();
        return dataHolder;
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new DataHolder[i6];
    }
}
