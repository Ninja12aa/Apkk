package E1;

import android.app.Activity;
import android.content.Context;
import android.location.LocationManager;
import com.google.firebase.analytics.FirebaseAnalytics;

/* loaded from: classes.dex */
public interface h {
    static boolean b(Context context) {
        LocationManager locationManager = (LocationManager) context.getSystemService(FirebaseAnalytics.Param.LOCATION);
        return locationManager.isProviderEnabled("gps") || locationManager.isProviderEnabled("network");
    }

    boolean a(int i5, int i6);

    void c(b bVar);

    void d(C1.g gVar, C1.g gVar2);

    void e();

    void f(Activity activity, o oVar, D1.a aVar);
}
