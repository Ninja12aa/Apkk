package M1;

import H1.w;
import N1.C0178t;
import N1.G;
import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import java.util.HashMap;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f2469a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f2470b = new HashMap();

    public static final void a(String str) {
        if (S1.a.b(b.class)) {
            return;
        }
        try {
            b bVar = f2469a;
            if (S1.a.b(bVar)) {
                return;
            }
            HashMap hashMap = f2470b;
            try {
                NsdManager.RegistrationListener registrationListener = (NsdManager.RegistrationListener) hashMap.get(str);
                if (registrationListener != null) {
                    Object systemService = w.a().getSystemService("servicediscovery");
                    l.d(systemService, "null cannot be cast to non-null type android.net.nsd.NsdManager");
                    try {
                        ((NsdManager) systemService).unregisterService(registrationListener);
                    } catch (IllegalArgumentException unused) {
                        w wVar = w.f1987a;
                    }
                    hashMap.remove(str);
                }
            } catch (Throwable th) {
                S1.a.a(bVar, th);
            }
        } catch (Throwable th2) {
            S1.a.a(b.class, th2);
        }
    }

    public static final boolean b() {
        if (S1.a.b(b.class)) {
            return false;
        }
        try {
            C0178t b2 = N1.w.b(w.b());
            if (b2 != null) {
                if (b2.f2713c.contains(G.Enabled)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            S1.a.a(b.class, th);
            return false;
        }
    }

    public final boolean c(String str) {
        if (S1.a.b(this)) {
            return false;
        }
        try {
            HashMap hashMap = f2470b;
            if (hashMap.containsKey(str)) {
                return true;
            }
            w wVar = w.f1987a;
            String replace = "18.3.0".replace('.', '|');
            l.e(replace, "replace(...)");
            String str2 = "fbsdk_" + "android-".concat(replace) + '_' + str;
            NsdServiceInfo nsdServiceInfo = new NsdServiceInfo();
            nsdServiceInfo.setServiceType("_fb._tcp.");
            nsdServiceInfo.setServiceName(str2);
            nsdServiceInfo.setPort(80);
            Object systemService = w.a().getSystemService("servicediscovery");
            l.d(systemService, "null cannot be cast to non-null type android.net.nsd.NsdManager");
            a aVar = new a(str2, str);
            hashMap.put(str, aVar);
            ((NsdManager) systemService).registerService(nsdServiceInfo, 1, aVar);
            return true;
        } catch (Throwable th) {
            S1.a.a(this, th);
            return false;
        }
    }
}
