package O2;

import android.os.Parcel;
import android.os.Parcelable;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.j3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0248j3 extends AbstractC1868a {
    public static final Parcelable.Creator<C0248j3> CREATOR = new C0154a(14);

    /* renamed from: H, reason: collision with root package name */
    public C0280m5 f2955H;

    /* renamed from: L, reason: collision with root package name */
    public String f2956L;

    /* renamed from: M, reason: collision with root package name */
    public String f2957M;

    /* renamed from: Q, reason: collision with root package name */
    public N5[] f2958Q;

    /* renamed from: X, reason: collision with root package name */
    public C0269l4[] f2959X;

    /* renamed from: Y, reason: collision with root package name */
    public String[] f2960Y;

    /* renamed from: Z, reason: collision with root package name */
    public G1[] f2961Z;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.f(parcel, 2, this.f2955H, i6);
        AbstractC0332r8.g(parcel, 3, this.f2956L);
        AbstractC0332r8.g(parcel, 4, this.f2957M);
        AbstractC0332r8.i(parcel, 5, this.f2958Q, i6);
        AbstractC0332r8.i(parcel, 6, this.f2959X, i6);
        AbstractC0332r8.h(parcel, 7, this.f2960Y);
        AbstractC0332r8.i(parcel, 8, this.f2961Z, i6);
        AbstractC0332r8.m(parcel, l4);
    }
}
