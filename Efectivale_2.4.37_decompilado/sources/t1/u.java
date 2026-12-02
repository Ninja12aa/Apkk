package t1;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.common.internal.IGmsCallbacks;
import com.google.android.gms.common.internal.zzk;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class u extends h2.b implements IGmsCallbacks {
    public u() {
        super("com.google.android.gms.common.internal.IGmsCallbacks");
    }

    @Override // h2.b
    protected final boolean O(int i6, Parcel parcel, Parcel parcel2, int i7) {
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    return false;
                }
                int readInt = parcel.readInt();
                IBinder readStrongBinder = parcel.readStrongBinder();
                zzk zzkVar = (zzk) h2.c.a(parcel, zzk.CREATOR);
                h2.c.b(parcel);
                v0(readInt, readStrongBinder, zzkVar);
            } else {
                int readInt2 = parcel.readInt();
                Bundle bundle = (Bundle) h2.c.a(parcel, Bundle.CREATOR);
                h2.c.b(parcel);
                E(readInt2, bundle);
            }
        } else {
            int readInt3 = parcel.readInt();
            IBinder readStrongBinder2 = parcel.readStrongBinder();
            Bundle bundle2 = (Bundle) h2.c.a(parcel, Bundle.CREATOR);
            h2.c.b(parcel);
            R(readInt3, readStrongBinder2, bundle2);
        }
        parcel2.writeNoException();
        return true;
    }
}
