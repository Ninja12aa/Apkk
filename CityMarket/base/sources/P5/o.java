package P5;

import Q5.C1034w;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o extends I5.t implements IInterface {
    public o() {
        super("com.google.android.gms.maps.internal.IOnPolylineClickListener");
    }

    @Override // I5.t
    public final boolean l(int i10, Parcel parcel, Parcel parcel2) {
        I5.m kVar;
        if (i10 != 1) {
            return false;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        if (strongBinder == null) {
            kVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IPolylineDelegate");
            kVar = iInterfaceQueryLocalInterface instanceof I5.m ? (I5.m) iInterfaceQueryLocalInterface : new I5.k(strongBinder);
        }
        I5.u.b(parcel);
        ((O5.y) this).f5512e.onPolylineClick(new C1034w(kVar));
        parcel2.writeNoException();
        return true;
    }
}
