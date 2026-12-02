package com.freshchat.consumer.sdk.service.e;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes3.dex */
final class ao implements Parcelable.Creator<an> {
    @Override // android.os.Parcelable.Creator
    /* renamed from: Z, reason: merged with bridge method [inline-methods] */
    public an[] newArray(int i) {
        return new an[i];
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public an createFromParcel(Parcel parcel) {
        return new an(parcel);
    }
}
