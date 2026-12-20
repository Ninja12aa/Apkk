package d6;

import c3.c;
import com.genexus.android.device.ClientInformation;
import com.genexus.android.websockets.WebSocketClient;
import e3.d0;
import e3.o0;
import e3.z;
import r3.k;
import u3.g0;
import u3.q;

/* loaded from: classes.dex */
public abstract class b {
    protected static s3.b a(d0 d0Var) {
        return d0Var.h0() != f3.b.Inherit ? g0.f34456a.s(d0Var.h0()) : g0.f34456a.s(f3.b.Online);
    }

    public static boolean b(z zVar, String str) {
        q qVar;
        String str2;
        if (g0.f34456a.n()) {
            qVar = g0.f34465j;
            str2 = "Not registering with server because there is an active MiniApp";
        } else {
            String r10 = zVar.r();
            g0.f34465j.b("Register in Notification HandlerHandler " + r10);
            o0 u10 = g0.f34456a.getDefinition().u(r10);
            if (u10 != null) {
                c a10 = a(u10).a(r10);
                k kVar = new k();
                kVar.b("DeviceType", WebSocketClient.PROPERTY_STATUS_VALUE_CONNECTED);
                kVar.b("DeviceId", ClientInformation.id());
                kVar.b("DeviceToken", str);
                kVar.b("DeviceName", ClientInformation.osName() + " " + ClientInformation.osVersion());
                g0.f34465j.b("Register with server " + kVar.z0().toString());
                if (!a10.b(kVar).f()) {
                    return false;
                }
                g0.f34465j.b("Call to NotificationRegistrationHandler ok ");
                return true;
            }
            qVar = g0.f34465j;
            str2 = "Notification registration handler Procedure not found";
        }
        qVar.d(str2);
        return false;
    }
}
