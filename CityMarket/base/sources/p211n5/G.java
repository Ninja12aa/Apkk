package p211n5;

import G5.p;
import W5.K;
import android.content.Context;
import android.util.Log;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import p386y5.b;

/* JADX INFO: compiled from: com.google.android.gms:play-services-cloud-messaging@@17.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class G {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static G f33605e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f33606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ScheduledExecutorService f33607b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public A f33608c = new A(this, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f33609d = 1;

    public G(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f33607b = scheduledExecutorService;
        this.f33606a = context.getApplicationContext();
    }

    public static synchronized G a(Context context) {
        try {
            if (f33605e == null) {
                int i10 = p.f2420a;
                f33605e = new G(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new b("MessengerIpcClient"))));
            }
        } catch (Throwable th) {
            throw th;
        }
        return f33605e;
    }

    public final synchronized K b(D d10) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Queueing ".concat(d10.toString()));
            }
            if (!this.f33608c.a(d10)) {
                A a10 = new A(this, null);
                this.f33608c = a10;
                a10.a(d10);
            }
        } catch (Throwable th) {
            throw th;
        }
        return d10.f33602b.f8920a;
    }
}
