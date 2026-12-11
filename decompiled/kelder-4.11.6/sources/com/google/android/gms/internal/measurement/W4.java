package com.google.android.gms.internal.measurement;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class W4 extends G2.a {
    public static final Parcelable.Creator<W4> CREATOR = new C0856i3(4);

    /* renamed from: S, reason: collision with root package name */
    public final byte[] f7175S;

    public W4(byte[] bArr) {
        this.f7175S = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.b(parcel, 2, this.f7175S);
        AbstractC0359z.m(parcel, l6);
    }
}
