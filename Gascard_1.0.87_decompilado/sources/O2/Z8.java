package O2;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class Z8 extends AbstractC1868a {
    public static final Parcelable.Creator<Z8> CREATOR = new C0154a(15);

    /* renamed from: H, reason: collision with root package name */
    public final int f2724H;

    /* renamed from: L, reason: collision with root package name */
    public final String f2725L;

    /* renamed from: M, reason: collision with root package name */
    public final String f2726M;

    /* renamed from: Q, reason: collision with root package name */
    public final byte[] f2727Q;

    /* renamed from: X, reason: collision with root package name */
    public final Point[] f2728X;

    /* renamed from: Y, reason: collision with root package name */
    public final int f2729Y;

    /* renamed from: Z, reason: collision with root package name */
    public final S8 f2730Z;

    /* renamed from: a0, reason: collision with root package name */
    public final V8 f2731a0;

    /* renamed from: b0, reason: collision with root package name */
    public final W8 f2732b0;

    /* renamed from: c0, reason: collision with root package name */
    public final Y8 f2733c0;

    /* renamed from: d0, reason: collision with root package name */
    public final X8 f2734d0;

    /* renamed from: e0, reason: collision with root package name */
    public final T8 f2735e0;

    /* renamed from: f0, reason: collision with root package name */
    public final P8 f2736f0;

    /* renamed from: g0, reason: collision with root package name */
    public final Q8 f2737g0;
    public final R8 h0;

    public Z8(int i6, String str, String str2, byte[] bArr, Point[] pointArr, int i7, S8 s8, V8 v8, W8 w8, Y8 y8, X8 x8, T8 t8, P8 p8, Q8 q8, R8 r8) {
        this.f2724H = i6;
        this.f2725L = str;
        this.f2726M = str2;
        this.f2727Q = bArr;
        this.f2728X = pointArr;
        this.f2729Y = i7;
        this.f2730Z = s8;
        this.f2731a0 = v8;
        this.f2732b0 = w8;
        this.f2733c0 = y8;
        this.f2734d0 = x8;
        this.f2735e0 = t8;
        this.f2736f0 = p8;
        this.f2737g0 = q8;
        this.h0 = r8;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.k(parcel, 1, 4);
        parcel.writeInt(this.f2724H);
        AbstractC0332r8.g(parcel, 2, this.f2725L);
        AbstractC0332r8.g(parcel, 3, this.f2726M);
        AbstractC0332r8.b(parcel, 4, this.f2727Q);
        AbstractC0332r8.i(parcel, 5, this.f2728X, i6);
        AbstractC0332r8.k(parcel, 6, 4);
        parcel.writeInt(this.f2729Y);
        AbstractC0332r8.f(parcel, 7, this.f2730Z, i6);
        AbstractC0332r8.f(parcel, 8, this.f2731a0, i6);
        AbstractC0332r8.f(parcel, 9, this.f2732b0, i6);
        AbstractC0332r8.f(parcel, 10, this.f2733c0, i6);
        AbstractC0332r8.f(parcel, 11, this.f2734d0, i6);
        AbstractC0332r8.f(parcel, 12, this.f2735e0, i6);
        AbstractC0332r8.f(parcel, 13, this.f2736f0, i6);
        AbstractC0332r8.f(parcel, 14, this.f2737g0, i6);
        AbstractC0332r8.f(parcel, 15, this.h0, i6);
        AbstractC0332r8.m(parcel, l4);
    }
}
