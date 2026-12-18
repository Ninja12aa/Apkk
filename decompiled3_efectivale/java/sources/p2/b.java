package p2;

import android.os.RemoteException;
import com.google.android.gms.internal.maps.zzi;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private static zzi f14333a;

    public static a a(int i6) {
        try {
            return new a(c().j0(i6));
        } catch (RemoteException e6) {
            throw new d(e6);
        }
    }

    public static void b(zzi zziVar) {
        if (f14333a != null) {
            return;
        }
        f14333a = (zzi) t1.e.n(zziVar, "delegate must not be null");
    }

    private static zzi c() {
        return (zzi) t1.e.n(f14333a, "IBitmapDescriptorFactory is not initialized");
    }
}
