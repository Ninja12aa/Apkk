package F2;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: F2.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0131g extends G2.a {
    public static final Parcelable.Creator<C0131g> CREATOR = new e3.H(14);

    /* renamed from: S, reason: collision with root package name */
    public final C0140p f1558S;

    /* renamed from: T, reason: collision with root package name */
    public final boolean f1559T;

    /* renamed from: U, reason: collision with root package name */
    public final boolean f1560U;

    /* renamed from: V, reason: collision with root package name */
    public final int[] f1561V;

    /* renamed from: W, reason: collision with root package name */
    public final int f1562W;

    /* renamed from: X, reason: collision with root package name */
    public final int[] f1563X;

    public C0131g(C0140p c0140p, boolean z2, boolean z6, int[] iArr, int i5, int[] iArr2) {
        this.f1558S = c0140p;
        this.f1559T = z2;
        this.f1560U = z6;
        this.f1561V = iArr;
        this.f1562W = i5;
        this.f1563X = iArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.g(parcel, 1, this.f1558S, i5);
        AbstractC0359z.k(parcel, 2, 4);
        parcel.writeInt(this.f1559T ? 1 : 0);
        AbstractC0359z.k(parcel, 3, 4);
        parcel.writeInt(this.f1560U ? 1 : 0);
        AbstractC0359z.f(parcel, 4, this.f1561V);
        AbstractC0359z.k(parcel, 5, 4);
        parcel.writeInt(this.f1562W);
        AbstractC0359z.f(parcel, 6, this.f1563X);
        AbstractC0359z.m(parcel, l6);
    }
}
