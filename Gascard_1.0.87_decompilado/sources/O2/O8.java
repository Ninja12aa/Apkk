package O2;

import android.os.Parcel;
import android.os.Parcelable;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class O8 extends AbstractC1868a {
    public static final Parcelable.Creator<O8> CREATOR = new C0154a(16);

    /* renamed from: H, reason: collision with root package name */
    public final int f2534H;

    /* renamed from: L, reason: collision with root package name */
    public final int f2535L;

    /* renamed from: M, reason: collision with root package name */
    public final int f2536M;

    /* renamed from: Q, reason: collision with root package name */
    public final int f2537Q;

    /* renamed from: X, reason: collision with root package name */
    public final int f2538X;

    /* renamed from: Y, reason: collision with root package name */
    public final int f2539Y;

    /* renamed from: Z, reason: collision with root package name */
    public final boolean f2540Z;

    /* renamed from: a0, reason: collision with root package name */
    public final String f2541a0;

    public O8(int i6, int i7, int i8, int i9, int i10, int i11, boolean z3, String str) {
        this.f2534H = i6;
        this.f2535L = i7;
        this.f2536M = i8;
        this.f2537Q = i9;
        this.f2538X = i10;
        this.f2539Y = i11;
        this.f2540Z = z3;
        this.f2541a0 = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.k(parcel, 1, 4);
        parcel.writeInt(this.f2534H);
        AbstractC0332r8.k(parcel, 2, 4);
        parcel.writeInt(this.f2535L);
        AbstractC0332r8.k(parcel, 3, 4);
        parcel.writeInt(this.f2536M);
        AbstractC0332r8.k(parcel, 4, 4);
        parcel.writeInt(this.f2537Q);
        AbstractC0332r8.k(parcel, 5, 4);
        parcel.writeInt(this.f2538X);
        AbstractC0332r8.k(parcel, 6, 4);
        parcel.writeInt(this.f2539Y);
        AbstractC0332r8.k(parcel, 7, 4);
        parcel.writeInt(this.f2540Z ? 1 : 0);
        AbstractC0332r8.g(parcel, 8, this.f2541a0);
        AbstractC0332r8.m(parcel, l4);
    }
}
