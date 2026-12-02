package L1;

import G5.i;
import M1.A;
import M1.D;
import M1.O;
import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import java.util.HashMap;
import t1.s;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f1869a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f1870b = new HashMap();

    public static final void a(String str) {
        if (!R1.a.b(b.class)) {
            try {
                b bVar = f1869a;
                HashMap hashMap = f1870b;
                if (!R1.a.b(bVar)) {
                    try {
                        NsdManager.RegistrationListener registrationListener = (NsdManager.RegistrationListener) hashMap.get(str);
                        if (registrationListener != null) {
                            Object systemService = s.a().getSystemService("servicediscovery");
                            i.d("null cannot be cast to non-null type android.net.nsd.NsdManager", systemService);
                            try {
                                ((NsdManager) systemService).unregisterService(registrationListener);
                            } catch (IllegalArgumentException unused) {
                                s sVar = s.f12996a;
                            }
                            hashMap.remove(str);
                        }
                    } catch (Throwable th) {
                        R1.a.a(th, bVar);
                    }
                }
            } catch (Throwable th2) {
                R1.a.a(th2, b.class);
            }
        }
    }

    public static final boolean b() {
        if (R1.a.b(b.class)) {
            return false;
        }
        try {
            A b6 = D.b(s.b());
            if (b6 != null) {
                if (b6.f1967c.contains(O.Enabled)) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            R1.a.a(th, b.class);
            return false;
        }
    }

    public final boolean c(String str) {
        if (R1.a.b(this)) {
            return false;
        }
        try {
            HashMap hashMap = f1870b;
            if (hashMap.containsKey(str)) {
                return true;
            }
            s sVar = s.f12996a;
            String replace = "18.1.3".replace('.', '|');
            i.e("replace(...)", replace);
            String str2 = "fbsdk_" + "android-".concat(replace) + '_' + str;
            NsdServiceInfo nsdServiceInfo = new NsdServiceInfo();
            nsdServiceInfo.setServiceType("_fb._tcp.");
            nsdServiceInfo.setServiceName(str2);
            nsdServiceInfo.setPort(80);
            Object systemService = s.a().getSystemService("servicediscovery");
            i.d("null cannot be cast to non-null type android.net.nsd.NsdManager", systemService);
            a aVar = new a(str2, str);
            hashMap.put(str, aVar);
            ((NsdManager) systemService).registerService(nsdServiceInfo, 1, aVar);
            return true;
        } catch (Throwable th) {
            R1.a.a(th, this);
            return false;
        }
    }
}
