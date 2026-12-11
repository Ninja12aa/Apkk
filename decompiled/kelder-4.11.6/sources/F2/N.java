package F2;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import java.util.Objects;

/* loaded from: classes.dex */
public final class N implements Handler.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O f1518a;

    public /* synthetic */ N(O o6) {
        Objects.requireNonNull(o6);
        this.f1518a = o6;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i5 = message.what;
        if (i5 == 0) {
            O o6 = this.f1518a;
            synchronized (o6.f1522a) {
                try {
                    L l6 = (L) message.obj;
                    M m6 = (M) o6.f1522a.get(l6);
                    if (m6 != null && m6.f1511a.isEmpty()) {
                        if (m6.f1513c) {
                            L l7 = m6.f1515e;
                            O o7 = m6.f1517g;
                            o7.f1524c.removeMessages(1, l7);
                            o7.f1525d.c(o7.f1523b, m6);
                            m6.f1513c = false;
                            m6.f1512b = 2;
                        }
                        o6.f1522a.remove(l6);
                    }
                } finally {
                }
            }
            return true;
        }
        if (i5 != 1) {
            return false;
        }
        O o8 = this.f1518a;
        synchronized (o8.f1522a) {
            try {
                L l8 = (L) message.obj;
                M m7 = (M) o8.f1522a.get(l8);
                if (m7 != null && m7.f1512b == 3) {
                    String valueOf = String.valueOf(l8);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 47);
                    sb.append("Timeout waiting for ServiceConnection callback ");
                    sb.append(valueOf);
                    Log.e("GmsClientSupervisor", sb.toString(), new Exception());
                    ComponentName componentName = m7.f1516f;
                    if (componentName == null) {
                        l8.getClass();
                        componentName = null;
                    }
                    if (componentName == null) {
                        String str = l8.f1509b;
                        C.h(str);
                        componentName = new ComponentName(str, "unknown");
                    }
                    m7.onServiceDisconnected(componentName);
                }
            } finally {
            }
        }
        return true;
    }
}
