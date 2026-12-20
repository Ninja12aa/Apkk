package I5;

import Q5.E;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class q extends C0629a implements s {
    public q(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.model.internal.ITileProviderDelegate");
    }

    @Override // I5.s
    public final E z2(int i10, int i11, int i12) {
        Parcel parcelM3 = M3();
        parcelM3.writeInt(i10);
        parcelM3.writeInt(i11);
        parcelM3.writeInt(i12);
        Parcel parcelL = l(1, parcelM3);
        E e10 = (E) u.a(parcelL, E.CREATOR);
        parcelL.recycle();
        return e10;
    }
}
