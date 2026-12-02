package o2;

import android.os.Parcel;
import com.google.android.gms.maps.internal.zzn;
import com.google.android.gms.maps.model.CameraPosition;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class m extends j2.d implements zzn {
    public m() {
        super("com.google.android.gms.maps.internal.IOnCameraChangeListener");
    }

    @Override // j2.d
    protected final boolean O(int i6, Parcel parcel, Parcel parcel2, int i7) {
        if (i6 == 1) {
            CameraPosition cameraPosition = (CameraPosition) j2.e.a(parcel, CameraPosition.CREATOR);
            j2.e.b(parcel);
            h0(cameraPosition);
            parcel2.writeNoException();
            return true;
        }
        return false;
    }
}
