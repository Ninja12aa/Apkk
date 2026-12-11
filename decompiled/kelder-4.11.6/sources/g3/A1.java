package g3;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class A1 extends G2.a {
    public static final Parcelable.Creator<A1> CREATOR = new C1409v(1);

    /* renamed from: S, reason: collision with root package name */
    public final String f8978S;

    /* renamed from: T, reason: collision with root package name */
    public final long f8979T;

    /* renamed from: U, reason: collision with root package name */
    public final int f8980U;

    public A1(long j, String str, int i5) {
        this.f8978S = str;
        this.f8979T = j;
        this.f8980U = i5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.h(parcel, 1, this.f8978S);
        AbstractC0359z.k(parcel, 2, 8);
        parcel.writeLong(this.f8979T);
        AbstractC0359z.k(parcel, 3, 4);
        parcel.writeInt(this.f8980U);
        AbstractC0359z.m(parcel, l6);
    }
}
