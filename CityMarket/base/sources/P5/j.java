package P5;

import O5.C0977c;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j extends I5.t implements IInterface {
    public j() {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback");
    }

    @Override // I5.t
    public final boolean l(int i10, Parcel parcel, Parcel parcel2) {
        InterfaceC1007b xVar;
        if (i10 != 1) {
            return false;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        if (strongBinder == null) {
            xVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IGoogleMapDelegate");
            xVar = iInterfaceQueryLocalInterface instanceof InterfaceC1007b ? (InterfaceC1007b) iInterfaceQueryLocalInterface : new x(strongBinder);
        }
        I5.u.b(parcel);
        ((O5.n) this).f5494e.onMapReady(new C0977c(xVar));
        parcel2.writeNoException();
        return true;
    }
}
