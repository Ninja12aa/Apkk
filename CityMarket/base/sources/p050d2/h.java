package p050d2;

import B.q;
import android.app.Activity;
import android.content.Context;
import android.location.LocationManager;
import p018b2.e;
import p034c2.a;

/* JADX INFO: compiled from: LocationClient.java */
/* JADX INFO: loaded from: classes.dex */
public interface h {
    static boolean a(Context context) {
        LocationManager locationManager = (LocationManager) context.getSystemService("location");
        return locationManager.isProviderEnabled("gps") || locationManager.isProviderEnabled("network");
    }

    void b(q qVar, e eVar);

    boolean c(int i10, int i11);

    void d(c cVar);

    void e();

    void f(Activity activity, o oVar, a aVar);
}
