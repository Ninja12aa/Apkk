package e3;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: e3.B, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1305B extends G2.a {
    public static final Parcelable.Creator<C1305B> CREATOR = new b3.j(8);

    /* renamed from: S, reason: collision with root package name */
    public final int f8622S;

    /* renamed from: T, reason: collision with root package name */
    public final int f8623T;

    /* renamed from: U, reason: collision with root package name */
    public final byte[] f8624U;

    public C1305B(byte[] bArr, int i5, int i6) {
        this.f8622S = i5;
        this.f8623T = i6;
        this.f8624U = bArr;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.k(parcel, 2, 4);
        parcel.writeInt(this.f8622S);
        AbstractC0359z.k(parcel, 3, 4);
        parcel.writeInt(this.f8623T);
        AbstractC0359z.b(parcel, 4, this.f8624U);
        AbstractC0359z.m(parcel, l6);
    }
}
