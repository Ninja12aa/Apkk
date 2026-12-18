package o2;

import android.os.Parcel;
import com.google.android.gms.maps.internal.zzam;
import com.google.android.gms.maps.model.LatLng;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class b extends j2.d implements zzam {
    public b() {
        super("com.google.android.gms.maps.internal.IOnMapClickListener");
    }

    @Override // j2.d
    protected final boolean O(int i6, Parcel parcel, Parcel parcel2, int i7) {
        if (i6 == 1) {
            LatLng latLng = (LatLng) j2.e.a(parcel, LatLng.CREATOR);
            j2.e.b(parcel);
            c0(latLng);
            parcel2.writeNoException();
            return true;
        }
        return false;
    }
}
