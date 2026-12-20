package P5;

import I5.C0629a;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class z extends C0629a implements InterfaceC1008c {
    public z(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.maps.internal.IMapViewDelegate");
    }

    @Override // P5.InterfaceC1008c
    public final void B2() {
        T3(13, M3());
    }

    @Override // P5.InterfaceC1008c
    public final void I3() {
        T3(12, M3());
    }

    @Override // P5.InterfaceC1008c
    public final void K1(O5.n nVar) {
        Parcel parcelM3 = M3();
        I5.u.d(parcelM3, nVar);
        T3(9, parcelM3);
    }

    @Override // P5.InterfaceC1008c
    public final void K3(Bundle bundle) {
        Parcel parcelM3 = M3();
        I5.u.c(parcelM3, bundle);
        T3(2, parcelM3);
    }

    @Override // P5.InterfaceC1008c
    public final void L1() {
        T3(5, M3());
    }

    @Override // P5.InterfaceC1008c
    public final A5.b getView() {
        return p246p8.a.f(l(8, M3()));
    }

    @Override // P5.InterfaceC1008c
    public final void onResume() {
        T3(3, M3());
    }

    @Override // P5.InterfaceC1008c
    public final void onSaveInstanceState(Bundle bundle) {
        Parcel parcelM3 = M3();
        I5.u.c(parcelM3, bundle);
        Parcel parcelL = l(7, parcelM3);
        if (parcelL.readInt() != 0) {
            bundle.readFromParcel(parcelL);
        }
        parcelL.recycle();
    }

    @Override // P5.InterfaceC1008c
    public final void t1() {
        T3(4, M3());
    }
}
