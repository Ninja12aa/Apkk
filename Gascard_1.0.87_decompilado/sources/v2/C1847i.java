package v2;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import n2.C1483f;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: v2.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1847i extends AbstractC1868a {
    public static final Parcelable.Creator<C1847i> CREATOR = new C1483f(17);

    /* renamed from: H, reason: collision with root package name */
    public final int f13784H;

    /* renamed from: L, reason: collision with root package name */
    public final int f13785L;

    /* renamed from: M, reason: collision with root package name */
    public final int f13786M;

    /* renamed from: Q, reason: collision with root package name */
    public final long f13787Q;

    /* renamed from: X, reason: collision with root package name */
    public final long f13788X;

    /* renamed from: Y, reason: collision with root package name */
    public final String f13789Y;

    /* renamed from: Z, reason: collision with root package name */
    public final String f13790Z;

    /* renamed from: a0, reason: collision with root package name */
    public final int f13791a0;

    /* renamed from: b0, reason: collision with root package name */
    public final int f13792b0;

    public C1847i(int i6, int i7, int i8, long j, long j6, String str, String str2, int i9, int i10) {
        this.f13784H = i6;
        this.f13785L = i7;
        this.f13786M = i8;
        this.f13787Q = j;
        this.f13788X = j6;
        this.f13789Y = str;
        this.f13790Z = str2;
        this.f13791a0 = i9;
        this.f13792b0 = i10;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.k(parcel, 1, 4);
        parcel.writeInt(this.f13784H);
        AbstractC0332r8.k(parcel, 2, 4);
        parcel.writeInt(this.f13785L);
        AbstractC0332r8.k(parcel, 3, 4);
        parcel.writeInt(this.f13786M);
        AbstractC0332r8.k(parcel, 4, 8);
        parcel.writeLong(this.f13787Q);
        AbstractC0332r8.k(parcel, 5, 8);
        parcel.writeLong(this.f13788X);
        AbstractC0332r8.g(parcel, 6, this.f13789Y);
        AbstractC0332r8.g(parcel, 7, this.f13790Z);
        AbstractC0332r8.k(parcel, 8, 4);
        parcel.writeInt(this.f13791a0);
        AbstractC0332r8.k(parcel, 9, 4);
        parcel.writeInt(this.f13792b0);
        AbstractC0332r8.m(parcel, l4);
    }
}
