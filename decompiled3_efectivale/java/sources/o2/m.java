package o2;

import android.os.Parcel;
import com.google.android.gms.maps.internal.zzn;
import com.google.android.gms.maps.model.CameraPosition;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
