package P5;

import Q5.C1029q;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l extends I5.t implements IInterface {
    public l() {
        super("com.google.android.gms.maps.internal.IOnMarkerDragListener");
    }

    @Override // I5.t
    public final boolean l(int i10, Parcel parcel, Parcel parcel2) {
        if (i10 == 1) {
            I5.g gVarM3 = I5.f.M3(parcel.readStrongBinder());
            I5.u.b(parcel);
            ((O5.r) this).f5505e.onMarkerDragStart(new C1029q(gVarM3));
        } else if (i10 == 2) {
            I5.g gVarM4 = I5.f.M3(parcel.readStrongBinder());
            I5.u.b(parcel);
            ((O5.r) this).f5505e.onMarkerDrag(new C1029q(gVarM4));
        } else {
            if (i10 != 3) {
                return false;
            }
            I5.g gVarM5 = I5.f.M3(parcel.readStrongBinder());
            I5.u.b(parcel);
            ((O5.r) this).f5505e.onMarkerDragEnd(new C1029q(gVarM5));
        }
        parcel2.writeNoException();
        return true;
    }
}
