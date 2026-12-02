package m2;

import android.location.Location;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.google.android.gms.location.zzu;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class t extends com.google.android.gms.internal.location.i implements zzu {
    public t() {
        super("com.google.android.gms.location.ILocationListener");
    }

    public static zzu D0(IBinder iBinder) {
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.ILocationListener");
        if (queryLocalInterface instanceof zzu) {
            return (zzu) queryLocalInterface;
        }
        return new s(iBinder);
    }

    @Override // com.google.android.gms.internal.location.i
    protected final boolean O(int i6, Parcel parcel, Parcel parcel2, int i7) {
        if (i6 != 1) {
            if (i6 != 2) {
                return false;
            }
            zze();
        } else {
            Location location = (Location) com.google.android.gms.internal.location.m.a(parcel, Location.CREATOR);
            com.google.android.gms.internal.location.m.b(parcel);
            d(location);
        }
        return true;
    }
}
