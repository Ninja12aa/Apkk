package p275r5;

import H5.p;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.Looper;
import java.util.HashMap;
import java.util.concurrent.Executor;
import p227o5.C3125b;
import p355w5.a;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class m0 extends AbstractC3240i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f35616d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f35617e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile p f35618f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f35619g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f35620h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f35621i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile Executor f35622j;

    public m0(Context context, Looper looper, Executor executor) {
        l0 l0Var = new l0(this, null);
        this.f35617e = context.getApplicationContext();
        this.f35618f = new p(looper, l0Var);
        this.f35619g = a.b();
        this.f35620h = 5000L;
        this.f35621i = 300000L;
        this.f35622j = executor;
    }

    @Override // p275r5.AbstractC3240i
    public final C3125b b(j0 j0Var, c0 c0Var, String str, Executor executor) {
        C3125b c3125bA;
        HashMap map = this.f35616d;
        synchronized (map) {
            try {
                k0 k0Var = (k0) map.get(j0Var);
                if (executor == null) {
                    executor = this.f35622j;
                }
                if (k0Var == null) {
                    k0Var = new k0(this, j0Var);
                    k0Var.f35605a.put(c0Var, c0Var);
                    c3125bA = k0Var.a(str, executor);
                    map.put(j0Var, k0Var);
                } else {
                    this.f35618f.removeMessages(0, j0Var);
                    if (k0Var.f35605a.containsKey(c0Var)) {
                        String string = j0Var.toString();
                        StringBuilder sb2 = new StringBuilder(string.length() + 81);
                        sb2.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                        sb2.append(string);
                        throw new IllegalStateException(sb2.toString());
                    }
                    k0Var.f35605a.put(c0Var, c0Var);
                    int i10 = k0Var.f35606b;
                    if (i10 == 1) {
                        c0Var.onServiceConnected(k0Var.f35610f, k0Var.f35608d);
                    } else if (i10 == 2) {
                        c3125bA = k0Var.a(str, executor);
                    }
                    c3125bA = null;
                }
                if (k0Var.f35607c) {
                    return C3125b.f33886f;
                }
                if (c3125bA == null) {
                    c3125bA = new C3125b(-1);
                }
                return c3125bA;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p275r5.AbstractC3240i
    public final void c(j0 j0Var, ServiceConnection serviceConnection) {
        C3247p.i(serviceConnection, "ServiceConnection must not be null");
        HashMap map = this.f35616d;
        synchronized (map) {
            try {
                k0 k0Var = (k0) map.get(j0Var);
                if (k0Var == null) {
                    String string = j0Var.toString();
                    StringBuilder sb2 = new StringBuilder(string.length() + 50);
                    sb2.append("Nonexistent connection status for service config: ");
                    sb2.append(string);
                    throw new IllegalStateException(sb2.toString());
                }
                if (!k0Var.f35605a.containsKey(serviceConnection)) {
                    String string2 = j0Var.toString();
                    StringBuilder sb3 = new StringBuilder(string2.length() + 76);
                    sb3.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb3.append(string2);
                    throw new IllegalStateException(sb3.toString());
                }
                k0Var.f35605a.remove(serviceConnection);
                if (k0Var.f35605a.isEmpty()) {
                    this.f35618f.sendMessageDelayed(this.f35618f.obtainMessage(0, j0Var), this.f35620h);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
