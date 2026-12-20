package P5;

import I5.C0629a;
import Q5.I;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class p extends C0629a implements InterfaceC1009d {
    public p(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.IProjectionDelegate");
    }

    @Override // P5.InterfaceC1009d
    public final A5.b P0(LatLng latLng) {
        Parcel parcelM3 = M3();
        I5.u.c(parcelM3, latLng);
        return p246p8.a.f(l(2, parcelM3));
    }

    @Override // P5.InterfaceC1009d
    public final I getVisibleRegion() {
        Parcel parcelL = l(3, M3());
        I i10 = (I) I5.u.a(parcelL, I.CREATOR);
        parcelL.recycle();
        return i10;
    }

    @Override // P5.InterfaceC1009d
    public final LatLng r2(A5.c cVar) {
        Parcel parcelM3 = M3();
        I5.u.d(parcelM3, cVar);
        Parcel parcelL = l(1, parcelM3);
        LatLng latLng = (LatLng) I5.u.a(parcelL, LatLng.CREATOR);
        parcelL.recycle();
        return latLng;
    }
}
