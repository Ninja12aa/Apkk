package W2;

import O2.AbstractC0332r8;
import android.os.Parcel;
import android.os.Parcelable;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class x extends AbstractC1868a {
    public static final Parcelable.Creator<x> CREATOR = new F(27);

    /* renamed from: H, reason: collision with root package name */
    public final w f4917H;

    /* renamed from: L, reason: collision with root package name */
    public final double f4918L;

    public x(w wVar, double d6) {
        if (d6 > 0.0d) {
            this.f4917H = wVar;
            this.f4918L = d6;
            return;
        }
        throw new IllegalArgumentException("A style must be applied to some segments on a polyline.");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.f(parcel, 2, this.f4917H, i6);
        AbstractC0332r8.k(parcel, 3, 8);
        parcel.writeDouble(this.f4918L);
        AbstractC0332r8.m(parcel, l4);
    }
}
