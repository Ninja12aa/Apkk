package v2;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import n2.C1483f;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: v2.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1842d extends AbstractC1868a {
    public static final Parcelable.Creator<C1842d> CREATOR = new C1483f(22);

    /* renamed from: H, reason: collision with root package name */
    public final l f13737H;

    /* renamed from: L, reason: collision with root package name */
    public final boolean f13738L;

    /* renamed from: M, reason: collision with root package name */
    public final boolean f13739M;

    /* renamed from: Q, reason: collision with root package name */
    public final int[] f13740Q;

    /* renamed from: X, reason: collision with root package name */
    public final int f13741X;

    /* renamed from: Y, reason: collision with root package name */
    public final int[] f13742Y;

    public C1842d(l lVar, boolean z3, boolean z4, int[] iArr, int i6, int[] iArr2) {
        this.f13737H = lVar;
        this.f13738L = z3;
        this.f13739M = z4;
        this.f13740Q = iArr;
        this.f13741X = i6;
        this.f13742Y = iArr2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.f(parcel, 1, this.f13737H, i6);
        AbstractC0332r8.k(parcel, 2, 4);
        parcel.writeInt(this.f13738L ? 1 : 0);
        AbstractC0332r8.k(parcel, 3, 4);
        parcel.writeInt(this.f13739M ? 1 : 0);
        AbstractC0332r8.e(parcel, 4, this.f13740Q);
        AbstractC0332r8.k(parcel, 5, 4);
        parcel.writeInt(this.f13741X);
        AbstractC0332r8.e(parcel, 6, this.f13742Y);
        AbstractC0332r8.m(parcel, l4);
    }
}
