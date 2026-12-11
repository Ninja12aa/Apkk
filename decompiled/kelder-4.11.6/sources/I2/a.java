package I2;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;
import e3.H;

/* loaded from: classes.dex */
public final class a extends G2.a {
    public static final Parcelable.Creator<a> CREATOR = new H(23);

    /* renamed from: S, reason: collision with root package name */
    public final boolean f2104S;

    /* renamed from: T, reason: collision with root package name */
    public final int f2105T;

    public a(int i5, boolean z2) {
        this.f2104S = z2;
        this.f2105T = i5;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.k(parcel, 1, 4);
        parcel.writeInt(this.f2104S ? 1 : 0);
        AbstractC0359z.k(parcel, 2, 4);
        parcel.writeInt(this.f2105T);
        AbstractC0359z.m(parcel, l6);
    }
}
