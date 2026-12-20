package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes2.dex */
final class zzat extends zzs {
    public static final Parcelable.Creator<zzat> CREATOR = new zzas();

    zzat(Place place, double d10) {
        super(place, d10);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i10) {
        parcel.writeParcelable(getPlace(), i10);
        parcel.writeDouble(getLikelihood());
    }
}
