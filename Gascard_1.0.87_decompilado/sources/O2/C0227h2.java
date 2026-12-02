package O2;

import android.os.Parcel;
import android.os.Parcelable;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.h2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0227h2 extends AbstractC1868a {
    public static final Parcelable.Creator<C0227h2> CREATOR = new C0154a(11);

    /* renamed from: H, reason: collision with root package name */
    public int f2933H;

    /* renamed from: L, reason: collision with root package name */
    public int f2934L;

    /* renamed from: M, reason: collision with root package name */
    public int f2935M;

    /* renamed from: Q, reason: collision with root package name */
    public int f2936Q;

    /* renamed from: X, reason: collision with root package name */
    public int f2937X;

    /* renamed from: Y, reason: collision with root package name */
    public int f2938Y;

    /* renamed from: Z, reason: collision with root package name */
    public boolean f2939Z;

    /* renamed from: a0, reason: collision with root package name */
    public String f2940a0;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        int i7 = this.f2933H;
        AbstractC0332r8.k(parcel, 2, 4);
        parcel.writeInt(i7);
        int i8 = this.f2934L;
        AbstractC0332r8.k(parcel, 3, 4);
        parcel.writeInt(i8);
        int i9 = this.f2935M;
        AbstractC0332r8.k(parcel, 4, 4);
        parcel.writeInt(i9);
        int i10 = this.f2936Q;
        AbstractC0332r8.k(parcel, 5, 4);
        parcel.writeInt(i10);
        int i11 = this.f2937X;
        AbstractC0332r8.k(parcel, 6, 4);
        parcel.writeInt(i11);
        int i12 = this.f2938Y;
        AbstractC0332r8.k(parcel, 7, 4);
        parcel.writeInt(i12);
        boolean z3 = this.f2939Z;
        AbstractC0332r8.k(parcel, 8, 4);
        parcel.writeInt(z3 ? 1 : 0);
        AbstractC0332r8.g(parcel, 9, this.f2940a0);
        AbstractC0332r8.m(parcel, l4);
    }
}
