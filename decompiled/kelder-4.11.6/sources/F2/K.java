package F2;

import X2.AbstractC0359z;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class K extends G2.a {
    public static final Parcelable.Creator<K> CREATOR = new e3.H(13);

    /* renamed from: S, reason: collision with root package name */
    public Bundle f1504S;

    /* renamed from: T, reason: collision with root package name */
    public C2.d[] f1505T;

    /* renamed from: U, reason: collision with root package name */
    public int f1506U;

    /* renamed from: V, reason: collision with root package name */
    public C0131g f1507V;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.a(parcel, 1, this.f1504S);
        AbstractC0359z.i(parcel, 2, this.f1505T, i5);
        AbstractC0359z.k(parcel, 3, 4);
        parcel.writeInt(this.f1506U);
        AbstractC0359z.g(parcel, 4, this.f1507V, i5);
        AbstractC0359z.m(parcel, l6);
    }
}
