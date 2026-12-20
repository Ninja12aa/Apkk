package w3;

import android.content.Context;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import java.io.File;
import u3.g0;
import u3.q;

/* loaded from: classes.dex */
public abstract class d {
    private static void a(Context context, int i10) {
        q qVar;
        String str;
        if (g0.f34456a.get() == null) {
            g0.f34465j.c("SynchronizationWhenConnected, current app null");
            return;
        }
        if (g0.f34456a.get().a0() && g0.f34456a.get().Q() && i10 != 0) {
            if (c.f35430a) {
                g0.f34465j.d("SynchronizationWhenConnected, other receiving working.");
                return;
            }
            if (a.f35414d) {
                g0.f34465j.d("SynchronizationWhenConnected, Send Or Receive running, cannot do a send.");
                return;
            }
            if (!new File(b2.a.f5233a.n()).exists()) {
                g0.f34465j.d("SynchronizationWhenConnected, Database File not exits.");
                return;
            }
            if (i10 == 1) {
                qVar = g0.f34465j;
                str = "Wifi connected";
            } else {
                if (i10 != 2) {
                    return;
                }
                qVar = g0.f34465j;
                str = "Mobile connected";
            }
            qVar.b(str);
            d();
        }
    }

    public static void b(Context context, NetworkCapabilities networkCapabilities) {
        int i10 = 0;
        if (networkCapabilities != null) {
            if (networkCapabilities.hasTransport(1)) {
                i10 = 1;
            } else if (networkCapabilities.hasTransport(0)) {
                i10 = 2;
            }
        }
        a(context, i10);
    }

    public static void c(Context context, NetworkInfo networkInfo) {
        int i10;
        if (networkInfo == null || !networkInfo.isConnected()) {
            i10 = 0;
        } else {
            i10 = 1;
            if (networkInfo.getType() != 1) {
                i10 = 2;
            }
        }
        a(context, i10);
    }

    private static void d() {
        g0.f34465j.b("sendPendingsToServerInBackground (Sync.Send) from NetworkReceiver onReceive ");
        g0.f34474s.k();
    }
}
