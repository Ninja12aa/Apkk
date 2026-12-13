package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class u extends AbstractC1390a {
    public static final Parcelable.Creator<u> CREATOR = new X4.I(20);

    /* renamed from: a, reason: collision with root package name */
    public final int f10200a;

    /* renamed from: b, reason: collision with root package name */
    public List f10201b;

    public u(int i9, List list) {
        this.f10200a = i9;
        this.f10201b = list;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.Q(parcel, 1, 4);
        parcel.writeInt(this.f10200a);
        p8.a.O(parcel, 2, this.f10201b, false);
        p8.a.S(R8, parcel);
    }
}
