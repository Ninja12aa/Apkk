package o2;

import android.os.Parcel;
import com.google.android.gms.maps.internal.zzd;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class g extends j2.d implements zzd {
    public g() {
        super("com.google.android.gms.maps.internal.ICancelableCallback");
    }

    @Override // j2.d
    protected final boolean O(int i6, Parcel parcel, Parcel parcel2, int i7) {
        if (i6 != 1) {
            if (i6 != 2) {
                return false;
            }
            zzb();
        } else {
            zzc();
        }
        parcel2.writeNoException();
        return true;
    }
}
