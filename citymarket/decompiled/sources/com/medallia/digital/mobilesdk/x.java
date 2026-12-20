package com.medallia.digital.mobilesdk;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes3.dex */
abstract class x implements Parcelable {
    x() {
    }

    abstract void a();

    abstract void a(c3 c3Var);

    abstract void a(h4 h4Var);

    abstract void b(c3 c3Var);

    abstract void c(c3 c3Var);

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
    }
}
