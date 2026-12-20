package y3;

import android.content.Intent;
import com.genexus.android.authentication.DeviceAuthenticationAPI;
import com.genexus.android.core.activities.LoginBiometricsActivity;
import com.genexus.android.core.externalobjects.ProgressIndicatorAPI;
import com.genexus.android.websockets.WebSocketClient;
import com.google.api.client.http.HttpStatusCodes;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public abstract class l {

    /* renamed from: a, reason: collision with root package name */
    private static com.genexus.android.core.externalapi.h f36287a;

    /* renamed from: b, reason: collision with root package name */
    private static List f36288b;

    /* renamed from: c, reason: collision with root package name */
    private static boolean f36289c;

    private static com.genexus.android.core.externalapi.h a(x2.h1 h1Var, String str) {
        return u3.g0.f34456a.t().h(str, new x2.m(h1Var, new e3.a(null), null, true));
    }

    public static com.genexus.android.core.externalapi.m b(x2.h1 h1Var, int i10) {
        String string = h1Var.getResources().getString(i2.w.f29166d, h1Var.getResources().getString(i2.w.f29196s));
        String string2 = h1Var.getResources().getString(i10 == 1 ? i2.w.f29164c : i2.w.f29162b);
        f36287a = a(h1Var, DeviceAuthenticationAPI.OBJECT_NAME);
        List<Object> asList = Arrays.asList(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED, string, string2, Integer.valueOf(i10));
        f36288b = asList;
        return f36287a.execute("Authenticate", asList);
    }

    public static com.genexus.android.core.externalapi.m c(int i10, int i11, Intent intent) {
        return f36287a.afterActivityResult(i10, i11, intent, "Authenticate", f36288b);
    }

    public static int d() {
        return u3.g0.f34456a.get().n().H0("IntegratedSecurityBiometricsReuseDuration", HttpStatusCodes.STATUS_CODE_MULTIPLE_CHOICES);
    }

    public static void e() {
        f36289c = true;
    }

    public static String f(String str) {
        return (String) f36287a.execute("Decrypt", Arrays.asList(str)).h();
    }

    public static String g(String str) {
        return (String) f36287a.execute("Encrypt", Arrays.asList(str)).h();
    }

    public static void h(x2.h1 h1Var) {
        a(h1Var, ProgressIndicatorAPI.OBJECT_NAME).execute("Hide", Collections.emptyList());
    }

    public static boolean i() {
        return u3.g0.f34456a.get().n().R("IntegratedSecurityEnableBiometrics");
    }

    public static boolean j() {
        return u3.g0.f34456a.get().n().R("IntegratedSecurityBlurOnBackground");
    }

    public static boolean k(x2.h1 h1Var) {
        return ((Boolean) a(h1Var, DeviceAuthenticationAPI.OBJECT_NAME).execute("IsAvailable", Arrays.asList(WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED)).h()).booleanValue();
    }

    public static void l(x2.h1 h1Var) {
        if (i()) {
            a(h1Var, DeviceAuthenticationAPI.OBJECT_NAME).execute("RegisterReuseObserver", Collections.emptyList());
        }
    }

    public static void m(x2.h1 h1Var) {
        if (f36289c) {
            f36289c = false;
            com.genexus.android.core.activities.k.m(h1Var);
        } else {
            h1Var.e().startActivityForResult(new Intent(h1Var, (Class<?>) LoginBiometricsActivity.class), 40);
        }
    }
}
