package P5;

import Q5.C1019g;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class D extends I5.t implements IInterface {
    public D() {
        super("com.google.android.gms.maps.internal.IOnCircleClickListener");
    }

    @Override // I5.t
    public final boolean l(int i10, Parcel parcel, Parcel parcel2) {
        I5.A yVar;
        if (i10 != 1) {
            return false;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        if (strongBinder == null) {
            yVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.ICircleDelegate");
            yVar = iInterfaceQueryLocalInterface instanceof I5.A ? (I5.A) iInterfaceQueryLocalInterface : new I5.y(strongBinder);
        }
        I5.u.b(parcel);
        ((O5.w) this).f5510e.onCircleClick(new C1019g(yVar));
        parcel2.writeNoException();
        return true;
    }
}
