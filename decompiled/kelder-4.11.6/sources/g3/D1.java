package g3;

import X2.AbstractC0359z;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class D1 extends G2.a {
    public static final Parcelable.Creator<D1> CREATOR = new C1409v(2);

    /* renamed from: S, reason: collision with root package name */
    public final long f9045S;

    /* renamed from: T, reason: collision with root package name */
    public byte[] f9046T;

    /* renamed from: U, reason: collision with root package name */
    public final String f9047U;

    /* renamed from: V, reason: collision with root package name */
    public final Bundle f9048V;

    /* renamed from: W, reason: collision with root package name */
    public final int f9049W;

    /* renamed from: X, reason: collision with root package name */
    public final long f9050X;

    /* renamed from: Y, reason: collision with root package name */
    public String f9051Y;

    public D1(long j, byte[] bArr, String str, Bundle bundle, int i5, long j6, String str2) {
        this.f9045S = j;
        this.f9046T = bArr;
        this.f9047U = str;
        this.f9048V = bundle;
        this.f9049W = i5;
        this.f9050X = j6;
        this.f9051Y = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.k(parcel, 1, 8);
        parcel.writeLong(this.f9045S);
        AbstractC0359z.b(parcel, 2, this.f9046T);
        AbstractC0359z.h(parcel, 3, this.f9047U);
        AbstractC0359z.a(parcel, 4, this.f9048V);
        AbstractC0359z.k(parcel, 5, 4);
        parcel.writeInt(this.f9049W);
        AbstractC0359z.k(parcel, 6, 8);
        parcel.writeLong(this.f9050X);
        AbstractC0359z.h(parcel, 7, this.f9051Y);
        AbstractC0359z.m(parcel, l6);
    }
}
