package O3;

import B0.RunnableC0042e;
import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O3.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractServiceC0419g extends Service {

    /* renamed from: H, reason: collision with root package name */
    public final ExecutorService f3225H;

    /* renamed from: L, reason: collision with root package name */
    public K f3226L;

    /* renamed from: M, reason: collision with root package name */
    public final Object f3227M;

    /* renamed from: Q, reason: collision with root package name */
    public int f3228Q;

    /* renamed from: X, reason: collision with root package name */
    public int f3229X;

    public AbstractServiceC0419g() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new D2.a("Firebase-Messaging-Intent-Handle"));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f3225H = Executors.unconfigurableExecutorService(threadPoolExecutor);
        this.f3227M = new Object();
        this.f3229X = 0;
    }

    public final void a(Intent intent) {
        if (intent != null) {
            J.b(intent);
        }
        synchronized (this.f3227M) {
            try {
                int i6 = this.f3229X - 1;
                this.f3229X = i6;
                if (i6 == 0) {
                    stopSelfResult(this.f3228Q);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void b(Intent intent);

    @Override // android.app.Service
    public final synchronized IBinder onBind(Intent intent) {
        try {
            if (Log.isLoggable("EnhancedIntentService", 3)) {
                Log.d("EnhancedIntentService", "Service received bind request");
            }
            if (this.f3226L == null) {
                this.f3226L = new K(new A.j(14, this));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f3226L;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        this.f3225H.shutdown();
        super.onDestroy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.util.concurrent.Executor, java.lang.Object] */
    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i6, int i7) {
        synchronized (this.f3227M) {
            this.f3228Q = i7;
            this.f3229X++;
        }
        Intent intent2 = (Intent) ((ArrayDeque) y.v().f3287Q).poll();
        if (intent2 == null) {
            a(intent);
            return 2;
        }
        b3.j jVar = new b3.j();
        this.f3225H.execute(new RunnableC0042e(this, intent2, jVar, 6));
        b3.o oVar = jVar.f6233a;
        if (oVar.f()) {
            a(intent);
            return 2;
        }
        oVar.i(new Object(), new A.h(this, 6, intent));
        return 3;
    }
}
