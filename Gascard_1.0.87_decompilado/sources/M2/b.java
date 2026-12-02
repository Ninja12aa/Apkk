package M2;

import android.os.IBinder;
import android.os.IInterface;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class b extends H2.c implements c {
    /* JADX WARN: Type inference failed for: r1v1, types: [M2.c, H2.a] */
    public static c r(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.model.internal.IMarkerDelegate");
        if (queryLocalInterface instanceof c) {
            return (c) queryLocalInterface;
        }
        return new H2.a(iBinder, "com.google.android.gms.maps.model.internal.IMarkerDelegate", 4);
    }
}
