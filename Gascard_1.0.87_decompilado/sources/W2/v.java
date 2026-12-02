package W2;

import O2.AbstractC0332r8;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import w2.AbstractC1868a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class v extends AbstractC1868a {
    public static final Parcelable.Creator<v> CREATOR = new E(10);

    /* renamed from: H, reason: collision with root package name */
    public final C0643b f4911H;

    public v(IBinder iBinder) {
        this.f4911H = new C0643b(F2.b.r(iBinder));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i6) {
        int l4 = AbstractC0332r8.l(parcel, 20293);
        AbstractC0332r8.d(parcel, 2, this.f4911H.f4829a.asBinder());
        AbstractC0332r8.m(parcel, l4);
    }
}
