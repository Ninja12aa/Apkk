package O2;

import android.os.Parcel;
import android.os.Parcelable;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class T8 extends AbstractC1868a {
    public static final Parcelable.Creator<T8> CREATOR = new C0154a(21);

    /* renamed from: H, reason: collision with root package name */
    public final double f2645H;

    /* renamed from: L, reason: collision with root package name */
    public final double f2646L;

    public T8(double d6, double d7) {
        this.f2645H = d6;
        this.f2646L = d7;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.k(parcel, 1, 8);
        parcel.writeDouble(this.f2645H);
        AbstractC0332r8.k(parcel, 2, 8);
        parcel.writeDouble(this.f2646L);
        AbstractC0332r8.m(parcel, l4);
    }
}
