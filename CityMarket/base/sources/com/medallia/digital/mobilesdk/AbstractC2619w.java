package com.medallia.digital.mobilesdk;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC2619w implements Parcelable {
    public abstract void a();

    public abstract void a(DialogInterfaceOnCancelListenerC2501b2 dialogInterfaceOnCancelListenerC2501b2);

    public abstract void a(C2566m1 c2566m1);

    public abstract void b(C2566m1 c2566m1);

    public abstract void c(C2566m1 c2566m1);

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
    }
}
