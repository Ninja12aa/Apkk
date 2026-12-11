package g3;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: g3.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1356d extends G2.a {
    public static final Parcelable.Creator<C1356d> CREATOR = new b3.j(26);

    /* renamed from: S, reason: collision with root package name */
    public final long f9507S;

    /* renamed from: T, reason: collision with root package name */
    public final int f9508T;

    /* renamed from: U, reason: collision with root package name */
    public final long f9509U;

    public C1356d(int i5, long j, long j6) {
        this.f9507S = j;
        this.f9508T = i5;
        this.f9509U = j6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.k(parcel, 1, 8);
        parcel.writeLong(this.f9507S);
        AbstractC0359z.k(parcel, 2, 4);
        parcel.writeInt(this.f9508T);
        AbstractC0359z.k(parcel, 3, 8);
        parcel.writeLong(this.f9509U);
        AbstractC0359z.m(parcel, l6);
    }
}
