package com.google.android.gms.internal.auth;

import O2.AbstractC0323q8;
import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: com.google.android.gms.internal.auth.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0788c implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int t6 = AbstractC0323q8.t(parcel);
        String str = null;
        int i6 = 0;
        while (parcel.dataPosition() < t6) {
            int readInt = parcel.readInt();
            char c6 = (char) readInt;
            if (c6 != 1) {
                if (c6 != 2) {
                    AbstractC0323q8.s(parcel, readInt);
                } else {
                    str = AbstractC0323q8.e(parcel, readInt);
                }
            } else {
                i6 = AbstractC0323q8.p(parcel, readInt);
            }
        }
        AbstractC0323q8.i(parcel, t6);
        return new C0786b(i6, str);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i6) {
        return new C0786b[i6];
    }
}
