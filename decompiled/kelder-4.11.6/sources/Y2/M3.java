package Y2;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class M3 extends G2.a {
    public static final Parcelable.Creator<M3> CREATOR = new C0430h1(1);

    /* renamed from: S, reason: collision with root package name */
    public final F6[] f4535S;

    /* renamed from: T, reason: collision with root package name */
    public final G0 f4536T;

    /* renamed from: U, reason: collision with root package name */
    public final G0 f4537U;

    /* renamed from: V, reason: collision with root package name */
    public final G0 f4538V;

    /* renamed from: W, reason: collision with root package name */
    public final String f4539W;

    /* renamed from: X, reason: collision with root package name */
    public final float f4540X;

    /* renamed from: Y, reason: collision with root package name */
    public final String f4541Y;

    /* renamed from: Z, reason: collision with root package name */
    public final int f4542Z;

    /* renamed from: a0, reason: collision with root package name */
    public final boolean f4543a0;

    /* renamed from: b0, reason: collision with root package name */
    public final int f4544b0;

    /* renamed from: c0, reason: collision with root package name */
    public final int f4545c0;

    public M3(F6[] f6Arr, G0 g02, G0 g03, G0 g04, String str, float f6, String str2, int i5, boolean z2, int i6, int i7) {
        this.f4535S = f6Arr;
        this.f4536T = g02;
        this.f4537U = g03;
        this.f4538V = g04;
        this.f4539W = str;
        this.f4540X = f6;
        this.f4541Y = str2;
        this.f4542Z = i5;
        this.f4543a0 = z2;
        this.f4544b0 = i6;
        this.f4545c0 = i7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.i(parcel, 2, this.f4535S, i5);
        AbstractC0359z.g(parcel, 3, this.f4536T, i5);
        AbstractC0359z.g(parcel, 4, this.f4537U, i5);
        AbstractC0359z.g(parcel, 5, this.f4538V, i5);
        AbstractC0359z.h(parcel, 6, this.f4539W);
        AbstractC0359z.k(parcel, 7, 4);
        parcel.writeFloat(this.f4540X);
        AbstractC0359z.h(parcel, 8, this.f4541Y);
        AbstractC0359z.k(parcel, 9, 4);
        parcel.writeInt(this.f4542Z);
        AbstractC0359z.k(parcel, 10, 4);
        parcel.writeInt(this.f4543a0 ? 1 : 0);
        AbstractC0359z.k(parcel, 11, 4);
        parcel.writeInt(this.f4544b0);
        AbstractC0359z.k(parcel, 12, 4);
        parcel.writeInt(this.f4545c0);
        AbstractC0359z.m(parcel, l6);
    }
}
