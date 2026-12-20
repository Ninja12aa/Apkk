package P5;

import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y extends I5.t implements IInterface {
    public y() {
        super("com.google.android.gms.maps.internal.IInfoWindowAdapter");
    }

    @Override // I5.t
    public final boolean l(int i10, Parcel parcel, Parcel parcel2) {
        if (i10 == 1) {
            I5.g gVarM3 = I5.f.M3(parcel.readStrongBinder());
            I5.u.b(parcel);
            A5.c cVarU3 = A5.c.U3(null);
            parcel2.writeNoException();
            I5.u.d(parcel2, cVarU3);
        } else {
            if (i10 != 2) {
                return false;
            }
            I5.g gVarM4 = I5.f.M3(parcel.readStrongBinder());
            I5.u.b(parcel);
            A5.c cVarU4 = A5.c.U3(null);
            parcel2.writeNoException();
            I5.u.d(parcel2, cVarU4);
        }
        return true;
    }
}
