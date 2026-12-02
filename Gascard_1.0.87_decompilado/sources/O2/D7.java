package O2;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class D7 extends AbstractC1868a {
    public static final Parcelable.Creator<D7> CREATOR = new C0154a(10);

    /* renamed from: H, reason: collision with root package name */
    public int f2353H;

    /* renamed from: L, reason: collision with root package name */
    public String f2354L;

    /* renamed from: M, reason: collision with root package name */
    public String f2355M;

    /* renamed from: Q, reason: collision with root package name */
    public int f2356Q;

    /* renamed from: X, reason: collision with root package name */
    public Point[] f2357X;

    /* renamed from: Y, reason: collision with root package name */
    public C0269l4 f2358Y;

    /* renamed from: Z, reason: collision with root package name */
    public N5 f2359Z;

    /* renamed from: a0, reason: collision with root package name */
    public C0231h6 f2360a0;

    /* renamed from: b0, reason: collision with root package name */
    public C0182c7 f2361b0;

    /* renamed from: c0, reason: collision with root package name */
    public C6 f2362c0;

    /* renamed from: d0, reason: collision with root package name */
    public M4 f2363d0;

    /* renamed from: e0, reason: collision with root package name */
    public I2 f2364e0;

    /* renamed from: f0, reason: collision with root package name */
    public C0248j3 f2365f0;

    /* renamed from: g0, reason: collision with root package name */
    public K3 f2366g0;
    public byte[] h0;

    /* renamed from: i0, reason: collision with root package name */
    public boolean f2367i0;

    /* renamed from: j0, reason: collision with root package name */
    public double f2368j0;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        int i7 = this.f2353H;
        AbstractC0332r8.k(parcel, 2, 4);
        parcel.writeInt(i7);
        AbstractC0332r8.g(parcel, 3, this.f2354L);
        AbstractC0332r8.g(parcel, 4, this.f2355M);
        int i8 = this.f2356Q;
        AbstractC0332r8.k(parcel, 5, 4);
        parcel.writeInt(i8);
        AbstractC0332r8.i(parcel, 6, this.f2357X, i6);
        AbstractC0332r8.f(parcel, 7, this.f2358Y, i6);
        AbstractC0332r8.f(parcel, 8, this.f2359Z, i6);
        AbstractC0332r8.f(parcel, 9, this.f2360a0, i6);
        AbstractC0332r8.f(parcel, 10, this.f2361b0, i6);
        AbstractC0332r8.f(parcel, 11, this.f2362c0, i6);
        AbstractC0332r8.f(parcel, 12, this.f2363d0, i6);
        AbstractC0332r8.f(parcel, 13, this.f2364e0, i6);
        AbstractC0332r8.f(parcel, 14, this.f2365f0, i6);
        AbstractC0332r8.f(parcel, 15, this.f2366g0, i6);
        AbstractC0332r8.b(parcel, 16, this.h0);
        boolean z3 = this.f2367i0;
        AbstractC0332r8.k(parcel, 17, 4);
        parcel.writeInt(z3 ? 1 : 0);
        double d6 = this.f2368j0;
        AbstractC0332r8.k(parcel, 18, 8);
        parcel.writeDouble(d6);
        AbstractC0332r8.m(parcel, l4);
    }
}
