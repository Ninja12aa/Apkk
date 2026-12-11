package Y2;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class j8 extends G2.a {
    public static final Parcelable.Creator<j8> CREATOR = new C0430h1(9);

    /* renamed from: S, reason: collision with root package name */
    public final String f4757S;

    /* renamed from: T, reason: collision with root package name */
    public final String f4758T;

    /* renamed from: U, reason: collision with root package name */
    public final String f4759U;

    /* renamed from: V, reason: collision with root package name */
    public final boolean f4760V;

    /* renamed from: W, reason: collision with root package name */
    public final int f4761W;

    /* renamed from: X, reason: collision with root package name */
    public final String f4762X;

    /* renamed from: Y, reason: collision with root package name */
    public final boolean f4763Y;

    public j8(String str, String str2, String str3, boolean z2, int i5, String str4, boolean z6) {
        this.f4757S = str;
        this.f4758T = str2;
        this.f4759U = str3;
        this.f4762X = str4;
        this.f4761W = i5;
        this.f4760V = z2;
        this.f4763Y = z6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.h(parcel, 1, this.f4757S);
        AbstractC0359z.h(parcel, 2, this.f4758T);
        AbstractC0359z.h(parcel, 3, this.f4759U);
        AbstractC0359z.k(parcel, 4, 4);
        parcel.writeInt(this.f4760V ? 1 : 0);
        AbstractC0359z.k(parcel, 5, 4);
        parcel.writeInt(this.f4761W);
        AbstractC0359z.h(parcel, 6, this.f4762X);
        AbstractC0359z.k(parcel, 7, 4);
        parcel.writeInt(this.f4763Y ? 1 : 0);
        AbstractC0359z.m(parcel, l6);
    }
}
