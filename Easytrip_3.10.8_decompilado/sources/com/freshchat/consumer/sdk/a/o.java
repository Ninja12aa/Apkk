package com.freshchat.consumer.sdk.a;

import android.os.Parcel;
import android.os.Parcelable;
import com.freshchat.consumer.sdk.a.l;

/* loaded from: classes3.dex */
final class o implements Parcelable.Creator<l.c> {
    @Override // android.os.Parcelable.Creator
    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public l.c[] newArray(int i) {
        return new l.c[i];
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public l.c createFromParcel(Parcel parcel) {
        return new l.c(parcel);
    }
}
