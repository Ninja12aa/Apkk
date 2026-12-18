package n2;

import android.os.RemoteException;
import com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate;
import com.google.android.gms.maps.model.LatLng;
import p2.d;
import t1.e;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private static ICameraUpdateFactoryDelegate f13895a;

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
        f13895a = (ICameraUpdateFactoryDelegate) e.m(iCameraUpdateFactoryDelegate);
    }

    private static ICameraUpdateFactoryDelegate d() {
        return (ICameraUpdateFactoryDelegate) e.n(f13895a, "CameraUpdateFactory is not initialized");
    }
}
