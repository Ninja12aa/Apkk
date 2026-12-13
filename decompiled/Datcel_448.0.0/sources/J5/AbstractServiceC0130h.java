package J5;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayDeque;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: J5.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractServiceC0130h extends Service {

    /* renamed from: a, reason: collision with root package name */
    public final ExecutorService f3916a;

    /* renamed from: b, reason: collision with root package name */
    public O f3917b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f3918c;

    /* renamed from: d, reason: collision with root package name */
    public int f3919d;

    /* renamed from: e, reason: collision with root package name */
    public int f3920e;

    public AbstractServiceC0130h() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new C3.a("Firebase-Messaging-Intent-Handle"));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f3916a = Executors.unconfigurableExecutorService(threadPoolExecutor);
        this.f3918c = new Object();
        this.f3920e = 0;
    }

    public final void a(Intent intent) {
        if (intent != null) {
            N.b(intent);
        }
        synchronized (this.f3918c) {
            try {
                int i9 = this.f3920e - 1;
                this.f3920e = i9;
                if (i9 == 0) {
                    stopSelfResult(this.f3919d);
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
            if (this.f3917b == null) {
                this.f3917b = new O(new D0.n(this, 8));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f3917b;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        this.f3916a.shutdown();
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i9, int i10) {
        synchronized (this.f3918c) {
            this.f3919d = i10;
            this.f3920e++;
        }
        Intent intent2 = (Intent) ((ArrayDeque) B.q().f3833e).poll();
        if (intent2 == null) {
            a(intent);
            return 2;
        }
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.f3916a.execute(new B2.j(this, intent2, taskCompletionSource, 3));
        Task task = taskCompletionSource.getTask();
        if (task.isComplete()) {
            a(intent);
            return 2;
        }
        task.addOnCompleteListener(new L1.b(0), new C0129g(0, this, intent));
        return 3;
    }
}
