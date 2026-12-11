package F2;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: F2.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0140p extends G2.a {
    public static final Parcelable.Creator<C0140p> CREATOR = new e3.H(12);

    /* renamed from: S, reason: collision with root package name */
    public final int f1597S;

    /* renamed from: T, reason: collision with root package name */
    public final boolean f1598T;

    /* renamed from: U, reason: collision with root package name */
    public final boolean f1599U;

    /* renamed from: V, reason: collision with root package name */
    public final int f1600V;

    /* renamed from: W, reason: collision with root package name */
    public final int f1601W;

    public C0140p(int i5, boolean z2, boolean z6, int i6, int i7) {
        this.f1597S = i5;
        this.f1598T = z2;
        this.f1599U = z6;
        this.f1600V = i6;
        this.f1601W = i7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.k(parcel, 1, 4);
        parcel.writeInt(this.f1597S);
        AbstractC0359z.k(parcel, 2, 4);
        parcel.writeInt(this.f1598T ? 1 : 0);
        AbstractC0359z.k(parcel, 3, 4);
        parcel.writeInt(this.f1599U ? 1 : 0);
        AbstractC0359z.k(parcel, 4, 4);
        parcel.writeInt(this.f1600V);
        AbstractC0359z.k(parcel, 5, 4);
        parcel.writeInt(this.f1601W);
        AbstractC0359z.m(parcel, l6);
    }
}
