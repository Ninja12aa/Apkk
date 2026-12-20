package P5;

import Q5.C1032u;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class n extends I5.t implements IInterface {
    public n() {
        super("com.google.android.gms.maps.internal.IOnPolygonClickListener");
    }

    @Override // I5.t
    public final boolean l(int i10, Parcel parcel, Parcel parcel2) {
        I5.j hVar;
        if (i10 != 1) {
            return false;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        if (strongBinder == null) {
            hVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IPolygonDelegate");
            hVar = iInterfaceQueryLocalInterface instanceof I5.j ? (I5.j) iInterfaceQueryLocalInterface : new I5.h(strongBinder);
        }
        I5.u.b(parcel);
        ((O5.x) this).f5511e.onPolygonClick(new C1032u(hVar));
        parcel2.writeNoException();
        return true;
    }
}
