package e3;

import X2.AbstractC0359z;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes.dex */
public final class y extends G2.a {
    public static final Parcelable.Creator<y> CREATOR = new b3.j(22);

    /* renamed from: S, reason: collision with root package name */
    public final C1308c f8730S;

    public y(IBinder iBinder) {
        this.f8730S = new C1308c(O2.b.M(iBinder));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i5) {
        int l6 = AbstractC0359z.l(parcel, 20293);
        AbstractC0359z.e(parcel, 2, this.f8730S.f8640a.asBinder());
        AbstractC0359z.m(parcel, l6);
    }
}
