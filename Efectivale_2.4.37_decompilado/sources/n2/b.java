package n2;

import android.os.RemoteException;
import com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate;
import com.google.android.gms.maps.model.LatLng;
import p2.d;
import t1.e;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private static ICameraUpdateFactoryDelegate f13898a;

    public static a a(LatLng latLng) {
        e.n(latLng, "latLng must not be null");
        try {
            return new a(d().A(latLng));
        } catch (RemoteException e6) {
            throw new d(e6);
        }
    }

    public static a b(float f6) {
        try {
            return new a(d().p0(f6));
        } catch (RemoteException e6) {
            throw new d(e6);
        }
    }

    public static void c(ICameraUpdateFactoryDelegate iCameraUpdateFactoryDelegate) {
        f13898a = (ICameraUpdateFactoryDelegate) e.m(iCameraUpdateFactoryDelegate);
    }

    private static ICameraUpdateFactoryDelegate d() {
        return (ICameraUpdateFactoryDelegate) e.n(f13898a, "CameraUpdateFactory is not initialized");
    }
}
