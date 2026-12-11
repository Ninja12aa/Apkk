package F2;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: F2.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0138n extends G2.a {
    public static final Parcelable.Creator<C0138n> CREATOR = new e3.H(9);

    /* renamed from: S, reason: collision with root package name */
    public final int f1585S;

    /* renamed from: T, reason: collision with root package name */
    public final int f1586T;

    /* renamed from: U, reason: collision with root package name */
    public final int f1587U;

    /* renamed from: V, reason: collision with root package name */
    public final long f1588V;

    /* renamed from: W, reason: collision with root package name */
    public final long f1589W;

    /* renamed from: X, reason: collision with root package name */
    public final String f1590X;

    /* renamed from: Y, reason: collision with root package name */
    public final String f1591Y;

    /* renamed from: Z, reason: collision with root package name */
    public final int f1592Z;

    /* renamed from: a0, reason: collision with root package name */
    public final int f1593a0;

    public C0138n(int i5, int i6, int i7, long j, long j6, String str, String str2, int i8, int i9) {
        this.f1585S = i5;
        this.f1586T = i6;
        this.f1587U = i7;
        this.f1588V = j;
        this.f1589W = j6;
        this.f1590X = str;
        this.f1591Y = str2;
        this.f1592Z = i8;
        this.f1593a0 = i9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.k(parcel, 1, 4);
        parcel.writeInt(this.f1585S);
        AbstractC0359z.k(parcel, 2, 4);
        parcel.writeInt(this.f1586T);
        AbstractC0359z.k(parcel, 3, 4);
        parcel.writeInt(this.f1587U);
        AbstractC0359z.k(parcel, 4, 8);
        parcel.writeLong(this.f1588V);
        AbstractC0359z.k(parcel, 5, 8);
        parcel.writeLong(this.f1589W);
        AbstractC0359z.h(parcel, 6, this.f1590X);
        AbstractC0359z.h(parcel, 7, this.f1591Y);
        AbstractC0359z.k(parcel, 8, 4);
        parcel.writeInt(this.f1592Z);
        AbstractC0359z.k(parcel, 9, 4);
        parcel.writeInt(this.f1593a0);
        AbstractC0359z.m(parcel, l6);
    }
}
