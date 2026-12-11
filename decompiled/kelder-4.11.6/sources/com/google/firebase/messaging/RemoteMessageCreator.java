package com.google.firebase.messaging;

import X2.AbstractC0353y;
import X2.AbstractC0359z;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public class RemoteMessageCreator implements Parcelable.Creator<RemoteMessage> {
    public static final int CONTENT_DESCRIPTION = 0;

    public static void writeToParcel(RemoteMessage remoteMessage, Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.a(parcel, 2, remoteMessage.bundle);
        AbstractC0359z.m(parcel, l6);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public RemoteMessage createFromParcel(Parcel parcel) {
        int s6 = AbstractC0353y.s(parcel);
        Bundle bundle = null;
        while (parcel.dataPosition() < s6) {
            int readInt = parcel.readInt();
            if (((char) readInt) != 2) {
                AbstractC0353y.r(parcel, readInt);
            } else {
                bundle = AbstractC0353y.a(parcel, readInt);
            }
        }
        AbstractC0353y.i(parcel, s6);
        return new RemoteMessage(bundle);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // android.os.Parcelable.Creator
    public RemoteMessage[] newArray(int i5) {
        return new RemoteMessage[i5];
    }
}
