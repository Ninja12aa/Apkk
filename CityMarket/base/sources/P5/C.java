package P5;

import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class C extends I5.t implements IInterface {
    public C() {
        super("com.google.android.gms.maps.internal.IOnCameraMoveStartedListener");
    }

    @Override // I5.t
    public final boolean l(int i10, Parcel parcel, Parcel parcel2) {
        if (i10 != 1) {
            return false;
        }
        int i11 = parcel.readInt();
        I5.u.b(parcel);
        ((O5.A) this).f5478e.onCameraMoveStarted(i11);
        parcel2.writeNoException();
        return true;
    }
}
