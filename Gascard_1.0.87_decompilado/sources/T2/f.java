package T2;

import O2.AbstractC0332r8;
import W2.F;
import android.os.Parcel;
import android.os.Parcelable;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class f extends AbstractC1868a {
    public static final Parcelable.Creator<f> CREATOR = new F(22);

    /* renamed from: H, reason: collision with root package name */
    public final boolean f4246H;

    /* renamed from: L, reason: collision with root package name */
    public final boolean f4247L;

    /* renamed from: M, reason: collision with root package name */
    public final boolean f4248M;

    /* renamed from: Q, reason: collision with root package name */
    public final boolean f4249Q;

    /* renamed from: X, reason: collision with root package name */
    public final boolean f4250X;

    /* renamed from: Y, reason: collision with root package name */
    public final boolean f4251Y;

    public f(boolean z3, boolean z4, boolean z6, boolean z7, boolean z8, boolean z9) {
        this.f4246H = z3;
        this.f4247L = z4;
        this.f4248M = z6;
        this.f4249Q = z7;
        this.f4250X = z8;
        this.f4251Y = z9;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.k(parcel, 1, 4);
        parcel.writeInt(this.f4246H ? 1 : 0);
        AbstractC0332r8.k(parcel, 2, 4);
        parcel.writeInt(this.f4247L ? 1 : 0);
        AbstractC0332r8.k(parcel, 3, 4);
        parcel.writeInt(this.f4248M ? 1 : 0);
        AbstractC0332r8.k(parcel, 4, 4);
        parcel.writeInt(this.f4249Q ? 1 : 0);
        AbstractC0332r8.k(parcel, 5, 4);
        parcel.writeInt(this.f4250X ? 1 : 0);
        AbstractC0332r8.k(parcel, 6, 4);
        parcel.writeInt(this.f4251Y ? 1 : 0);
        AbstractC0332r8.m(parcel, l4);
    }
}
