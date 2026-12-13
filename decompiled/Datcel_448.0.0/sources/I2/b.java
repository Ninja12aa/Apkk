package I2;

import J2.C0094v;
import J2.C0097y;
import J2.J;
import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import java.util.HashMap;
import kotlin.jvm.internal.k;
import q2.s;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f3245a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f3246b = new HashMap();

    public static final void a(String str) {
        if (O2.a.b(b.class)) {
            return;
        }
        try {
            b bVar = f3245a;
            if (O2.a.b(bVar)) {
                return;
            }
            HashMap hashMap = f3246b;
            try {
                NsdManager.RegistrationListener registrationListener = (NsdManager.RegistrationListener) hashMap.get(str);
                if (registrationListener != null) {
                    Object systemService = s.a().getSystemService("servicediscovery");
                    k.d(systemService, "null cannot be cast to non-null type android.net.nsd.NsdManager");
                    try {
                        ((NsdManager) systemService).unregisterService(registrationListener);
                    } catch (IllegalArgumentException unused) {
                        s sVar = s.f15565a;
                    }
                    hashMap.remove(str);
                }
            } catch (Throwable th) {
                O2.a.a(th, bVar);
            }
        } catch (Throwable th2) {
            O2.a.a(th2, b.class);
        }
    }

    public static final boolean b() {
        if (O2.a.b(b.class)) {
            return false;
        }
        try {
            C0094v b9 = C0097y.b(s.b());
            if (b9 != null) {
                if (b9.f3628c.contains(J.f3497c)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            O2.a.a(th, b.class);
            return false;
        }
    }

    public final boolean c(String str) {
        if (O2.a.b(this)) {
            return false;
        }
        try {
            HashMap hashMap = f3246b;
            if (hashMap.containsKey(str)) {
                return true;
            }
            s sVar = s.f15565a;
            String replace = "18.1.3".replace('.', '|');
            k.e(replace, "replace(...)");
            String str2 = "fbsdk_" + "android-".concat(replace) + '_' + str;
            NsdServiceInfo nsdServiceInfo = new NsdServiceInfo();
            nsdServiceInfo.setServiceType("_fb._tcp.");
            nsdServiceInfo.setServiceName(str2);
            nsdServiceInfo.setPort(80);
            Object systemService = s.a().getSystemService("servicediscovery");
            k.d(systemService, "null cannot be cast to non-null type android.net.nsd.NsdManager");
            a aVar = new a(str2, str);
            hashMap.put(str, aVar);
            ((NsdManager) systemService).registerService(nsdServiceInfo, 1, aVar);
            return true;
        } catch (Throwable th) {
            O2.a.a(th, this);
            return false;
        }
    }
}
