package p2;

import android.os.RemoteException;
import com.google.android.gms.internal.maps.zzi;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private static zzi f14336a;

    public static a a(int i6) {
        try {
            return new a(c().j0(i6));
        } catch (RemoteException e6) {
            throw new d(e6);
        }
    }

    public static void b(zzi zziVar) {
        if (f14336a != null) {
            return;
        }
        f14336a = (zzi) t1.e.n(zziVar, "delegate must not be null");
    }

    private static zzi c() {
        return (zzi) t1.e.n(f14336a, "IBitmapDescriptorFactory is not initialized");
    }
}
