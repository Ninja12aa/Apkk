package P5;

import android.graphics.Bitmap;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-maps@@20.0.0 */
/* JADX INFO: loaded from: classes.dex */
public abstract class q extends I5.t implements IInterface {
    public q() {
        super("com.google.android.gms.maps.internal.ISnapshotReadyCallback");
    }

    @Override // I5.t
    public final boolean l(int i10, Parcel parcel, Parcel parcel2) {
        if (i10 == 1) {
            Bitmap bitmap = (Bitmap) I5.u.a(parcel, Bitmap.CREATOR);
            I5.u.b(parcel);
            ((io.flutter.plugins.googlemaps.f) ((O5.z) this).f5513e).a(bitmap);
        } else {
            if (i10 != 2) {
                return false;
            }
            A5.b bVarM3 = A5.b.a.M3(parcel.readStrongBinder());
            I5.u.b(parcel);
            ((io.flutter.plugins.googlemaps.f) ((O5.z) this).f5513e).a((Bitmap) A5.c.T3(bVarM3));
        }
        parcel2.writeNoException();
        return true;
    }
}
