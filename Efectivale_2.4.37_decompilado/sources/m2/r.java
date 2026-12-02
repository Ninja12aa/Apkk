package m2;

import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.location.zzr;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class r extends com.google.android.gms.internal.location.i implements zzr {
    public static zzr D0(IBinder iBinder) {
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.ILocationCallback");
        if (queryLocalInterface instanceof zzr) {
            return (zzr) queryLocalInterface;
        }
        return new q(iBinder);
    }
}
