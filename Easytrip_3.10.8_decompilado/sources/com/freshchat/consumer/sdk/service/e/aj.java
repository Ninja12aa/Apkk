package com.freshchat.consumer.sdk.service.e;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes3.dex */
final class aj implements Parcelable.Creator<ai> {
    @Override // android.os.Parcelable.Creator
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public ai[] newArray(int i) {
        return new ai[i];
    }

    @Override // android.os.Parcelable.Creator
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public ai createFromParcel(Parcel parcel) {
        return new ai(parcel);
    }
}
