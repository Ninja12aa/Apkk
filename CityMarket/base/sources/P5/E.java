package P5;

import Q5.C1025m;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class E extends I5.t implements IInterface {
    public E() {
        super("com.google.android.gms.maps.internal.IOnGroundOverlayClickListener");
    }

    @Override // I5.t
    public final boolean l(int i10, Parcel parcel, Parcel parcel2) {
        I5.D b10;
        if (i10 != 1) {
            return false;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        if (strongBinder == null) {
            b10 = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IGroundOverlayDelegate");
            b10 = iInterfaceQueryLocalInterface instanceof I5.D ? (I5.D) iInterfaceQueryLocalInterface : new I5.B(strongBinder);
        }
        I5.u.b(parcel);
        ((O5.v) this).f5509e.onGroundOverlayClick(new C1025m(b10));
        parcel2.writeNoException();
        return true;
    }
}
