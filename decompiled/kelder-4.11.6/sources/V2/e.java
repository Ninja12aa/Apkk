package V2;

import android.os.IBinder;
import android.os.IInterface;

/* loaded from: classes.dex */
public abstract class e extends R2.b implements f {
    public static f M(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
        return queryLocalInterface instanceof f ? (f) queryLocalInterface : new d(iBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", 3);
    }
}
