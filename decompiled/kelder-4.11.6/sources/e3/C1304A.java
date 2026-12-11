package e3;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;

/* renamed from: e3.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1304A extends G2.a {
    public static final Parcelable.Creator<C1304A> CREATOR = new b3.j(7);

    /* renamed from: S, reason: collision with root package name */
    public final z f8620S;

    /* renamed from: T, reason: collision with root package name */
    public final double f8621T;

    public C1304A(z zVar, double d4) {
        if (d4 <= 0.0d) {
            throw new IllegalArgumentException("A style must be applied to some segments on a polyline.");
        }
        this.f8620S = zVar;
        this.f8621T = d4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.g(parcel, 2, this.f8620S, i5);
        AbstractC0359z.k(parcel, 3, 8);
        parcel.writeDouble(this.f8621T);
        AbstractC0359z.m(parcel, l6);
    }
}
