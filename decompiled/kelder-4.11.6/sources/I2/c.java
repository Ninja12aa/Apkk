package I2;

import X2.AbstractC0359z;
import android.os.Parcel;
import android.os.Parcelable;
import e3.H;

/* loaded from: classes.dex */
public final class c extends G2.a {
    public static final Parcelable.Creator<c> CREATOR = new H(25);

    /* renamed from: S, reason: collision with root package name */
    public final int f2107S;

    /* renamed from: T, reason: collision with root package name */
    public final boolean f2108T;

    public c(int i5, boolean z2) {
        this.f2107S = i5;
        this.f2108T = z2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.k(parcel, 1, 4);
        parcel.writeInt(this.f2107S);
        AbstractC0359z.k(parcel, 2, 4);
        parcel.writeInt(this.f2108T ? 1 : 0);
        AbstractC0359z.m(parcel, l6);
    }
}
