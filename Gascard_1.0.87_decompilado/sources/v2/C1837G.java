package v2;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: v2.G, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1837G implements Handler.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1838H f13724a;

    public /* synthetic */ C1837G(C1838H c1838h) {
        this.f13724a = c1838h;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i6 = message.what;
        if (i6 != 0) {
            if (i6 != 1) {
                return false;
            }
            C1838H c1838h = this.f13724a;
            synchronized (c1838h.f13728a) {
                try {
                    C1835E c1835e = (C1835E) message.obj;
                    ServiceConnectionC1836F serviceConnectionC1836F = (ServiceConnectionC1836F) c1838h.f13728a.get(c1835e);
                    if (serviceConnectionC1836F != null && serviceConnectionC1836F.f13718b == 3) {
                        String valueOf = String.valueOf(c1835e);
                        StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                        sb.append("Timeout waiting for ServiceConnection callback ");
                        sb.append(valueOf);
                        Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                        ComponentName componentName = serviceConnectionC1836F.f13722f;
                        if (componentName == null) {
                            componentName = c1835e.f13715c;
                        }
                        if (componentName == null) {
                            String str = c1835e.f13714b;
                            v.g(str);
                            componentName = new ComponentName(str, "unknown");
                        }
                        serviceConnectionC1836F.onServiceDisconnected(componentName);
                    }
                } finally {
                }
            }
            return true;
        }
        C1838H c1838h2 = this.f13724a;
        synchronized (c1838h2.f13728a) {
            try {
                C1835E c1835e2 = (C1835E) message.obj;
                ServiceConnectionC1836F serviceConnectionC1836F2 = (ServiceConnectionC1836F) c1838h2.f13728a.get(c1835e2);
                if (serviceConnectionC1836F2 != null && serviceConnectionC1836F2.f13717a.isEmpty()) {
                    if (serviceConnectionC1836F2.f13719c) {
                        C1835E c1835e3 = serviceConnectionC1836F2.f13721e;
                        C1838H c1838h3 = serviceConnectionC1836F2.f13723g;
                        c1838h3.f13730c.removeMessages(1, c1835e3);
                        c1838h3.f13731d.b(c1838h3.f13729b, serviceConnectionC1836F2);
                        serviceConnectionC1836F2.f13719c = false;
                        serviceConnectionC1836F2.f13718b = 2;
                    }
                    c1838h2.f13728a.remove(c1835e2);
                }
            } finally {
            }
        }
        return true;
    }
}
