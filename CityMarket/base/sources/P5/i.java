package P5;

import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class i extends I5.t implements IInterface {
    public i() {
        super("com.google.android.gms.maps.internal.IOnMapLongClickListener");
    }

    @Override // I5.t
    public final boolean l(int i10, Parcel parcel, Parcel parcel2) {
        if (i10 != 1) {
            return false;
        }
        LatLng latLng = (LatLng) I5.u.a(parcel, LatLng.CREATOR);
        I5.u.b(parcel);
        ((O5.k) this).f5493e.onMapLongClick(latLng);
        parcel2.writeNoException();
        return true;
    }
}
