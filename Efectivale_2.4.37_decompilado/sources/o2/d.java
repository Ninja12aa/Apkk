package o2;

import android.os.Parcel;
import com.google.android.gms.internal.maps.zzaa;
import com.google.android.gms.maps.internal.zzau;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class d extends j2.d implements zzau {
    public d() {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener");
    }

    @Override // j2.d
    protected final boolean O(int i6, Parcel parcel, Parcel parcel2, int i7) {
        if (i6 == 1) {
            zzaa D0 = j2.i.D0(parcel.readStrongBinder());
            j2.e.b(parcel);
            boolean n02 = n0(D0);
            parcel2.writeNoException();
            j2.e.c(parcel2, n02);
            return true;
        }
        return false;
    }
}
