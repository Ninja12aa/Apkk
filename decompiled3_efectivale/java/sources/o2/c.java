package o2;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.maps.internal.IGoogleMapDelegate;
import com.google.android.gms.maps.internal.zzas;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class c extends j2.d implements zzas {
    public c() {
        super("com.google.android.gms.maps.internal.IOnMapReadyCallback");
    }

    @Override // j2.d
    protected final boolean O(int i6, Parcel parcel, Parcel parcel2, int i7) {
        IGoogleMapDelegate kVar;
        if (i6 == 1) {
            IBinder readStrongBinder = parcel.readStrongBinder();
            if (readStrongBinder == null) {
                kVar = null;
            } else {
                IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IGoogleMapDelegate");
                if (queryLocalInterface instanceof IGoogleMapDelegate) {
                    kVar = (IGoogleMapDelegate) queryLocalInterface;
                } else {
                    kVar = new k(readStrongBinder);
                }
            }
            j2.e.b(parcel);
            s(kVar);
            parcel2.writeNoException();
            return true;
        }
        return false;
    }
}
