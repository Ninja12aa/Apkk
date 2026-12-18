package m2;

import android.os.IBinder;
import android.os.IInterface;
import com.google.android.gms.location.zzr;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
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
