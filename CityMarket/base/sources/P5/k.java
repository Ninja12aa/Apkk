package P5;

import Q5.C1029q;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k extends I5.t implements IInterface {
    public k() {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener");
    }

    @Override // I5.t
    public final boolean l(int i10, Parcel parcel, Parcel parcel2) {
        if (i10 != 1) {
            return false;
        }
        I5.g gVarM3 = I5.f.M3(parcel.readStrongBinder());
        I5.u.b(parcel);
        boolean zOnMarkerClick = ((O5.j) this).f5492e.onMarkerClick(new C1029q(gVarM3));
        parcel2.writeNoException();
        parcel2.writeInt(zOnMarkerClick ? 1 : 0);
        return true;
    }
}
