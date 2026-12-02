package v2;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import n2.C1483f;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class l extends AbstractC1868a {
    public static final Parcelable.Creator<l> CREATOR = new C1483f(20);

    /* renamed from: H, reason: collision with root package name */
    public final int f13796H;

    /* renamed from: L, reason: collision with root package name */
    public final boolean f13797L;

    /* renamed from: M, reason: collision with root package name */
    public final boolean f13798M;

    /* renamed from: Q, reason: collision with root package name */
    public final int f13799Q;

    /* renamed from: X, reason: collision with root package name */
    public final int f13800X;

    public l(int i6, boolean z3, boolean z4, int i7, int i8) {
        this.f13796H = i6;
        this.f13797L = z3;
        this.f13798M = z4;
        this.f13799Q = i7;
        this.f13800X = i8;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.k(parcel, 1, 4);
        parcel.writeInt(this.f13796H);
        AbstractC0332r8.k(parcel, 2, 4);
        parcel.writeInt(this.f13797L ? 1 : 0);
        AbstractC0332r8.k(parcel, 3, 4);
        parcel.writeInt(this.f13798M ? 1 : 0);
        AbstractC0332r8.k(parcel, 4, 4);
        parcel.writeInt(this.f13799Q);
        AbstractC0332r8.k(parcel, 5, 4);
        parcel.writeInt(this.f13800X);
        AbstractC0332r8.m(parcel, l4);
    }
}
