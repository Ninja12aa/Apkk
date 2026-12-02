package O2;

import android.os.Parcel;
import android.os.Parcelable;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class M4 extends AbstractC1868a {
    public static final Parcelable.Creator<M4> CREATOR = new C0154a(1);

    /* renamed from: H, reason: collision with root package name */
    public double f2493H;

    /* renamed from: L, reason: collision with root package name */
    public double f2494L;

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        double d6 = this.f2493H;
        AbstractC0332r8.k(parcel, 2, 8);
        parcel.writeDouble(d6);
        double d7 = this.f2494L;
        AbstractC0332r8.k(parcel, 3, 8);
        parcel.writeDouble(d7);
        AbstractC0332r8.m(parcel, l4);
    }
}
