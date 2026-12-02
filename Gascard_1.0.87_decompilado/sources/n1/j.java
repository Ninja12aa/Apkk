package n1;

import android.app.Activity;
import android.content.Context;
import android.location.LocationManager;
import f5.w;
import m1.InterfaceC1395a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public interface j {
    static boolean c(Context context) {
        LocationManager locationManager = (LocationManager) context.getSystemService("location");
        boolean isProviderEnabled = locationManager.isProviderEnabled("gps");
        boolean isProviderEnabled2 = locationManager.isProviderEnabled("network");
        if (!isProviderEnabled && !isProviderEnabled2) {
            return false;
        }
        return true;
    }

    boolean a(int i6, int i7);

    void b(b bVar);

    void d(Activity activity, q qVar, InterfaceC1395a interfaceC1395a);

    void e();

    void f(w wVar, w wVar2);
}
