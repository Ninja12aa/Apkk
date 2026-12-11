package F2;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: F2.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0142s extends G2.a {
    public static final Parcelable.Creator<C0142s> CREATOR = new e3.H(8);

    /* renamed from: S, reason: collision with root package name */
    public final int f1606S;

    /* renamed from: T, reason: collision with root package name */
    public final String f1607T;

    /* renamed from: U, reason: collision with root package name */
    public final long f1608U;

    /* renamed from: V, reason: collision with root package name */
    public final int f1609V;

    /* renamed from: W, reason: collision with root package name */
    public final boolean f1610W;

    public C0142s(int i5, int i6, long j, String str, boolean z2) {
        this.f1606S = i5;
        this.f1607T = str;
        this.f1608U = j;
        this.f1609V = i6;
        this.f1610W = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.k(parcel, 1, 4);
        parcel.writeInt(this.f1606S);
        AbstractC0359z.h(parcel, 2, this.f1607T);
        AbstractC0359z.k(parcel, 3, 8);
        parcel.writeLong(this.f1608U);
        AbstractC0359z.k(parcel, 4, 4);
        parcel.writeInt(this.f1609V);
        AbstractC0359z.k(parcel, 5, 4);
        parcel.writeInt(this.f1610W ? 1 : 0);
        AbstractC0359z.m(parcel, l6);
    }
}
