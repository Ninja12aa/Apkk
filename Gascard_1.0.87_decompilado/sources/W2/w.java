package W2;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class w extends AbstractC1868a {
    public static final Parcelable.Creator<w> CREATOR = new F(26);

    /* renamed from: H, reason: collision with root package name */
    public final float f4912H;

    /* renamed from: L, reason: collision with root package name */
    public final int f4913L;

    /* renamed from: M, reason: collision with root package name */
    public final int f4914M;

    /* renamed from: Q, reason: collision with root package name */
    public final boolean f4915Q;

    /* renamed from: X, reason: collision with root package name */
    public final v f4916X;

    public w(float f2, int i6, int i7, boolean z3, v vVar) {
        this.f4912H = f2;
        this.f4913L = i6;
        this.f4914M = i7;
        this.f4915Q = z3;
        this.f4916X = vVar;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.k(parcel, 2, 4);
        parcel.writeFloat(this.f4912H);
        AbstractC0332r8.k(parcel, 3, 4);
        parcel.writeInt(this.f4913L);
        AbstractC0332r8.k(parcel, 4, 4);
        parcel.writeInt(this.f4914M);
        AbstractC0332r8.k(parcel, 5, 4);
        parcel.writeInt(this.f4915Q ? 1 : 0);
        AbstractC0332r8.f(parcel, 6, this.f4916X, i6);
        AbstractC0332r8.m(parcel, l4);
    }
}
