package r2;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import android.util.SparseIntArray;
import c0.WindowOnFrameMetricsAvailableListenerC0755d;
import java.util.ArrayList;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class o {

    /* renamed from: e, reason: collision with root package name */
    public static o f12528e;

    /* renamed from: f, reason: collision with root package name */
    public static HandlerThread f12529f;

    /* renamed from: g, reason: collision with root package name */
    public static Handler f12530g;

    /* renamed from: a, reason: collision with root package name */
    public int f12531a;

    /* renamed from: b, reason: collision with root package name */
    public Object f12532b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f12533c;

    /* renamed from: d, reason: collision with root package name */
    public Object f12534d;

    public o(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f12534d = new l(this);
        this.f12531a = 1;
        this.f12533c = scheduledExecutorService;
        this.f12532b = context.getApplicationContext();
    }

    public static void a(SparseIntArray sparseIntArray, long j) {
        if (sparseIntArray != null) {
            int i6 = (int) ((500000 + j) / 1000000);
            if (j >= 0) {
                sparseIntArray.put(i6, sparseIntArray.get(i6) + 1);
            }
        }
    }

    public static synchronized o b(Context context) {
        o oVar;
        synchronized (o.class) {
            try {
                if (f12528e == null) {
                    f12528e = new o(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new D2.a("MessengerIpcClient"))));
                }
                oVar = f12528e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return oVar;
    }

    public synchronized b3.o c(m mVar) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                Log.d("MessengerIpcClient", "Queueing ".concat(mVar.toString()));
            }
            if (!((l) this.f12534d).d(mVar)) {
                l lVar = new l(this);
                this.f12534d = lVar;
                lVar.d(mVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return mVar.f12524b.f6233a;
    }

    public o(int i6) {
        this.f12532b = new SparseIntArray[9];
        this.f12533c = new ArrayList();
        this.f12534d = new WindowOnFrameMetricsAvailableListenerC0755d(this);
        this.f12531a = i6;
    }
}
