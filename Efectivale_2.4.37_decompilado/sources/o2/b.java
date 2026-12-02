package o2;

import android.os.Parcel;
import com.google.android.gms.maps.internal.zzam;
import com.google.android.gms.maps.model.LatLng;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
