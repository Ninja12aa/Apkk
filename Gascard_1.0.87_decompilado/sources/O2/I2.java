package O2;

import android.os.Parcel;
import android.os.Parcelable;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class I2 extends AbstractC1868a {
    public static final Parcelable.Creator<I2> CREATOR = new C0154a(12);

    /* renamed from: H, reason: collision with root package name */
    public String f2416H;

    /* renamed from: L, reason: collision with root package name */
    public String f2417L;

    /* renamed from: M, reason: collision with root package name */
    public String f2418M;

    /* renamed from: Q, reason: collision with root package name */
    public String f2419Q;

    /* renamed from: X, reason: collision with root package name */
    public String f2420X;

    /* renamed from: Y, reason: collision with root package name */
    public C0227h2 f2421Y;

    /* renamed from: Z, reason: collision with root package name */
    public C0227h2 f2422Z;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.g(parcel, 2, this.f2416H);
        AbstractC0332r8.g(parcel, 3, this.f2417L);
        AbstractC0332r8.g(parcel, 4, this.f2418M);
        AbstractC0332r8.g(parcel, 5, this.f2419Q);
        AbstractC0332r8.g(parcel, 6, this.f2420X);
        AbstractC0332r8.f(parcel, 7, this.f2421Y, i6);
        AbstractC0332r8.f(parcel, 8, this.f2422Z, i6);
        AbstractC0332r8.m(parcel, l4);
    }
}
