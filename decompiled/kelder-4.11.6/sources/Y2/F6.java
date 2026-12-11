package Y2;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class F6 extends G2.a {
    public static final Parcelable.Creator<F6> CREATOR = new C0430h1(4);

    /* renamed from: S, reason: collision with root package name */
    public final M4[] f4479S;

    /* renamed from: T, reason: collision with root package name */
    public final G0 f4480T;

    /* renamed from: U, reason: collision with root package name */
    public final G0 f4481U;

    /* renamed from: V, reason: collision with root package name */
    public final String f4482V;

    /* renamed from: W, reason: collision with root package name */
    public final float f4483W;

    /* renamed from: X, reason: collision with root package name */
    public final String f4484X;

    /* renamed from: Y, reason: collision with root package name */
    public final boolean f4485Y;

    public F6(M4[] m4Arr, G0 g02, G0 g03, String str, float f6, String str2, boolean z2) {
        this.f4479S = m4Arr;
        this.f4480T = g02;
        this.f4481U = g03;
        this.f4482V = str;
        this.f4483W = f6;
        this.f4484X = str2;
        this.f4485Y = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.i(parcel, 2, this.f4479S, i5);
        AbstractC0359z.g(parcel, 3, this.f4480T, i5);
        AbstractC0359z.g(parcel, 4, this.f4481U, i5);
        AbstractC0359z.h(parcel, 5, this.f4482V);
        AbstractC0359z.k(parcel, 6, 4);
        parcel.writeFloat(this.f4483W);
        AbstractC0359z.h(parcel, 7, this.f4484X);
        AbstractC0359z.k(parcel, 8, 4);
        parcel.writeInt(this.f4485Y ? 1 : 0);
        AbstractC0359z.m(parcel, l6);
    }
}
