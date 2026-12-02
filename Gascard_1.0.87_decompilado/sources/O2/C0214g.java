package O2;

import android.os.Parcel;
import android.os.Parcelable;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0214g extends AbstractC1868a {
    public static final Parcelable.Creator<C0214g> CREATOR = new C0154a(8);

    /* renamed from: H, reason: collision with root package name */
    public int f2920H;

    /* renamed from: L, reason: collision with root package name */
    public final int f2921L;

    /* renamed from: M, reason: collision with root package name */
    public final int f2922M;

    /* renamed from: Q, reason: collision with root package name */
    public final long f2923Q;

    /* renamed from: X, reason: collision with root package name */
    public final int f2924X;

    public C0214g(int i6, int i7, int i8, int i9, long j) {
        this.f2920H = i6;
        this.f2921L = i7;
        this.f2922M = i8;
        this.f2923Q = j;
        this.f2924X = i9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        int i7 = this.f2920H;
        AbstractC0332r8.k(parcel, 2, 4);
        parcel.writeInt(i7);
        AbstractC0332r8.k(parcel, 3, 4);
        parcel.writeInt(this.f2921L);
        AbstractC0332r8.k(parcel, 4, 4);
        parcel.writeInt(this.f2922M);
        AbstractC0332r8.k(parcel, 5, 8);
        parcel.writeLong(this.f2923Q);
        AbstractC0332r8.k(parcel, 6, 4);
        parcel.writeInt(this.f2924X);
        AbstractC0332r8.m(parcel, l4);
    }
}
