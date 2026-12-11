package g3;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: g3.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1359e extends G2.a {
    public static final Parcelable.Creator<C1359e> CREATOR = new b3.j(27);

    /* renamed from: S, reason: collision with root package name */
    public String f9515S;

    /* renamed from: T, reason: collision with root package name */
    public String f9516T;

    /* renamed from: U, reason: collision with root package name */
    public Q1 f9517U;

    /* renamed from: V, reason: collision with root package name */
    public long f9518V;

    /* renamed from: W, reason: collision with root package name */
    public boolean f9519W;

    /* renamed from: X, reason: collision with root package name */
    public String f9520X;

    /* renamed from: Y, reason: collision with root package name */
    public final C1406u f9521Y;

    /* renamed from: Z, reason: collision with root package name */
    public long f9522Z;

    /* renamed from: a0, reason: collision with root package name */
    public C1406u f9523a0;

    /* renamed from: b0, reason: collision with root package name */
    public final long f9524b0;

    /* renamed from: c0, reason: collision with root package name */
    public final C1406u f9525c0;

    public C1359e(C1359e c1359e) {
        F2.C.h(c1359e);
        this.f9515S = c1359e.f9515S;
        this.f9516T = c1359e.f9516T;
        this.f9517U = c1359e.f9517U;
        this.f9518V = c1359e.f9518V;
        this.f9519W = c1359e.f9519W;
        this.f9520X = c1359e.f9520X;
        this.f9521Y = c1359e.f9521Y;
        this.f9522Z = c1359e.f9522Z;
        this.f9523a0 = c1359e.f9523a0;
        this.f9524b0 = c1359e.f9524b0;
        this.f9525c0 = c1359e.f9525c0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.h(parcel, 2, this.f9515S);
        AbstractC0359z.h(parcel, 3, this.f9516T);
        AbstractC0359z.g(parcel, 4, this.f9517U, i5);
        long j = this.f9518V;
        AbstractC0359z.k(parcel, 5, 8);
        parcel.writeLong(j);
        boolean z2 = this.f9519W;
        AbstractC0359z.k(parcel, 6, 4);
        parcel.writeInt(z2 ? 1 : 0);
        AbstractC0359z.h(parcel, 7, this.f9520X);
        AbstractC0359z.g(parcel, 8, this.f9521Y, i5);
        long j6 = this.f9522Z;
        AbstractC0359z.k(parcel, 9, 8);
        parcel.writeLong(j6);
        AbstractC0359z.g(parcel, 10, this.f9523a0, i5);
        AbstractC0359z.k(parcel, 11, 8);
        parcel.writeLong(this.f9524b0);
        AbstractC0359z.g(parcel, 12, this.f9525c0, i5);
        AbstractC0359z.m(parcel, l6);
    }

    public C1359e(String str, String str2, Q1 q12, long j, boolean z2, String str3, C1406u c1406u, long j6, C1406u c1406u2, long j7, C1406u c1406u3) {
        this.f9515S = str;
        this.f9516T = str2;
        this.f9517U = q12;
        this.f9518V = j;
        this.f9519W = z2;
        this.f9520X = str3;
        this.f9521Y = c1406u;
        this.f9522Z = j6;
        this.f9523a0 = c1406u2;
        this.f9524b0 = j7;
        this.f9525c0 = c1406u3;
    }
}
