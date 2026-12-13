package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import u3.C1285d;
import v3.AbstractC1390a;

/* loaded from: classes.dex */
public final class L extends AbstractC1390a {
    public static final Parcelable.Creator<L> CREATOR = new X4.I(25);

    /* renamed from: a, reason: collision with root package name */
    public Bundle f10119a;

    /* renamed from: b, reason: collision with root package name */
    public C1285d[] f10120b;

    /* renamed from: c, reason: collision with root package name */
    public int f10121c;

    /* renamed from: d, reason: collision with root package name */
    public C0574i f10122d;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i9) {
        int R8 = p8.a.R(20293, parcel);
        p8.a.E(parcel, 1, this.f10119a, false);
        p8.a.N(parcel, 2, this.f10120b, i9);
        p8.a.Q(parcel, 3, 4);
        parcel.writeInt(this.f10121c);
        p8.a.K(parcel, 4, this.f10122d, i9, false);
        p8.a.S(R8, parcel);
    }
}
