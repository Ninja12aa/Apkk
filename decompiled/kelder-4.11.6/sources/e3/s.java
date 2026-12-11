package e3;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class s extends G2.a {
    public static final Parcelable.Creator<s> CREATOR = new b3.j(20);

    /* renamed from: S, reason: collision with root package name */
    public final int f8702S;

    /* renamed from: T, reason: collision with root package name */
    public final int f8703T;

    /* renamed from: U, reason: collision with root package name */
    public final r f8704U;

    public s(int i5, int i6, r rVar) {
        this.f8702S = i5;
        this.f8703T = i6;
        this.f8704U = rVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.k(parcel, 2, 4);
        parcel.writeInt(this.f8702S);
        AbstractC0359z.k(parcel, 3, 4);
        parcel.writeInt(this.f8703T);
        AbstractC0359z.g(parcel, 4, this.f8704U, i5);
        AbstractC0359z.m(parcel, l6);
    }
}
