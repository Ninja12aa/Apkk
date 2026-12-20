package com.google.firebase.messaging;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: RemoteMessageCreator.java */
/* JADX INFO: loaded from: classes.dex */
public class z implements Parcelable.Creator<y> {
    @Override // android.os.Parcelable.Creator
    public final y createFromParcel(Parcel parcel) {
        int iX = p291s5.b.x(parcel);
        Bundle bundleA = null;
        while (parcel.dataPosition() < iX) {
            int i10 = parcel.readInt();
            if (((char) i10) != 2) {
                p291s5.b.w(parcel, i10);
            } else {
                bundleA = p291s5.b.a(parcel, i10);
            }
        }
        p291s5.b.l(parcel, iX);
        return new y(bundleA);
    }

    @Override // android.os.Parcelable.Creator
    public final y[] newArray(int i10) {
        return new y[i10];
    }
}
