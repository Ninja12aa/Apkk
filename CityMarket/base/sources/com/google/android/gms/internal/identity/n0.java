package com.google.android.gms.internal.identity;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import p227o5.C3127d;
import p291s5.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@21.2.0 */
/* JADX INFO: loaded from: classes.dex */
public final class n0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iX = b.x(parcel);
        String strG = null;
        String strG2 = null;
        String strG3 = null;
        ArrayList arrayListK = null;
        ClientIdentity clientIdentity = null;
        int iS = 0;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            char c10 = (char) i10;
            if (c10 == 1) {
                iS = b.s(parcel, i10);
            } else if (c10 == 3) {
                strG = b.g(parcel, i10);
            } else if (c10 == 4) {
                strG2 = b.g(parcel, i10);
            } else if (c10 == 6) {
                strG3 = b.g(parcel, i10);
            } else if (c10 == 7) {
                clientIdentity = (ClientIdentity) b.f(parcel, i10, ClientIdentity.CREATOR);
            } else if (c10 != '\b') {
                b.w(parcel, i10);
            } else {
                arrayListK = b.k(parcel, i10, C3127d.CREATOR);
            }
        }
        b.l(parcel, iX);
        return new ClientIdentity(iS, strG, strG2, strG3, arrayListK, clientIdentity);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i10) {
        return new ClientIdentity[i10];
    }
}
