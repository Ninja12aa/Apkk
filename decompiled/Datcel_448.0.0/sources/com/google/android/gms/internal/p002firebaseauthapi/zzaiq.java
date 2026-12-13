package com.google.android.gms.internal.p002firebaseauthapi;

import android.os.Parcel;
import android.os.Parcelable;
import o4.AbstractC1032b;

/* loaded from: classes.dex */
public final class zzaiq implements Parcelable.Creator<zzair> {
    @Override // android.os.Parcelable.Creator
    public final zzair createFromParcel(Parcel parcel) {
        int Y3 = AbstractC1032b.Y(parcel);
        while (parcel.dataPosition() < Y3) {
            AbstractC1032b.W(parcel.readInt(), parcel);
        }
        AbstractC1032b.p(Y3, parcel);
        return new zzair();
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ zzair[] newArray(int i9) {
        return new zzair[i9];
    }
}
