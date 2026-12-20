package androidx.loader.content;

import android.os.Binder;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.util.Log;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
abstract class c {

    /* renamed from: f, reason: collision with root package name */
    private static final ThreadFactory f3978f;

    /* renamed from: g, reason: collision with root package name */
    private static final BlockingQueue f3979g;

    /* renamed from: h, reason: collision with root package name */
    public static final Executor f3980h;

    /* renamed from: i, reason: collision with root package name */
    private static f f3981i;

    /* renamed from: j, reason: collision with root package name */
    private static volatile Executor f3982j;

    /* renamed from: a, reason: collision with root package name */
    private final h f3983a;

    /* renamed from: b, reason: collision with root package name */
    private final FutureTask f3984b;

    /* renamed from: c, reason: collision with root package name */
    private volatile g f3985c = g.PENDING;

    /* renamed from: d, reason: collision with root package name */
    final AtomicBoolean f3986d = new AtomicBoolean();

    /* renamed from: e, reason: collision with root package name */
    final AtomicBoolean f3987e = new AtomicBoolean();

    static class a implements ThreadFactory {

        /* renamed from: a, reason: collision with root package name */
        private final AtomicInteger f3988a = new AtomicInteger(1);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "ModernAsyncTask #" + this.f3988a.getAndIncrement());
        }
    }

    class b extends h {
        b() {
        }

        @Override // java.util.concurrent.Callable
        public Object call() {
            c.this.f3987e.set(true);
            Object obj = null;
            try {
                Process.setThreadPriority(10);
                obj = c.this.b(this.f3998a);
                Binder.flushPendingCommands();
                return obj;
            } finally {
            }
        }
    }

    /* renamed from: androidx.loader.content.c$c, reason: collision with other inner class name */
    class C0067c extends FutureTask {
        C0067c(Callable callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        protected void done() {
            try {
                c.this.l(get());
            } catch (InterruptedException e10) {
                Log.w("AsyncTask", e10);
            } catch (CancellationException unused) {
                c.this.l(null);
            } catch (ExecutionException e11) {
                throw new RuntimeException("An error occurred while executing doInBackground()", e11.getCause());
            } catch (Throwable th) {
                throw new RuntimeException("An error occurred while executing doInBackground()", th);
            }
        }
    }

    static /* synthetic */ class d {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f3991a;

        static {
            int[] iArr = new int[g.values().length];
            f3991a = iArr;
            try {
                iArr[g.RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3991a[g.FINISHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private static class e {

        /* renamed from: a, reason: collision with root package name */
        final c f3992a;

        /* renamed from: b, reason: collision with root package name */
        final Object[] f3993b;

        e(c cVar, Object... objArr) {
            this.f3992a = cVar;
            this.f3993b = objArr;
        }
    }

    private static class f extends Handler {
        f() {
            super(Looper.getMainLooper());
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            e eVar = (e) message.obj;
            int i10 = message.what;
            if (i10 == 1) {
                eVar.f3992a.d(eVar.f3993b[0]);
            } else {
                if (i10 != 2) {
                    return;
                }
                eVar.f3992a.j(eVar.f3993b);
            }
        }
    }

    public enum g {
        PENDING,
        RUNNING,
        FINISHED
    }

    private static abstract class h implements Callable {

        /* renamed from: a, reason: collision with root package name */
        Object[] f3998a;

        h() {
        }
    }

    static {
        a aVar = new a();
        f3978f = aVar;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue(10);
        f3979g = linkedBlockingQueue;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, 128, 1L, TimeUnit.SECONDS, linkedBlockingQueue, aVar);
        f3980h = threadPoolExecutor;
        f3982j = threadPoolExecutor;
    }

    c() {
        b bVar = new b();
        this.f3983a = bVar;
        this.f3984b = new C0067c(bVar);
    }

    private static Handler e() {
        f fVar;
        synchronized (c.class) {
            try {
                if (f3981i == null) {
                    f3981i = new f();
                }
                fVar = f3981i;
            } catch (Throwable th) {
                throw th;
            }
        }
        return fVar;
    }

    public final boolean a(boolean z10) {
        this.f3986d.set(true);
        return this.f3984b.cancel(z10);
    }

    protected abstract Object b(Object... objArr);

    public final c c(Executor executor, Object... objArr) {
        if (this.f3985c == g.PENDING) {
            this.f3985c = g.RUNNING;
            i();
            this.f3983a.f3998a = objArr;
            executor.execute(this.f3984b);
            return this;
        }
        int i10 = d.f3991a[this.f3985c.ordinal()];
        if (i10 == 1) {
            throw new IllegalStateException("Cannot execute task: the task is already running.");
        }
        if (i10 != 2) {
            throw new IllegalStateException("We should never reach this state");
        }
        throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
    }

    void d(Object obj) {
        if (f()) {
            g(obj);
        } else {
            h(obj);
        }
        this.f3985c = g.FINISHED;
    }

    public final boolean f() {
        return this.f3986d.get();
    }

    protected abstract void g(Object obj);

    protected abstract void h(Object obj);

    protected void i() {
    }

    protected void j(Object... objArr) {
    }

    Object k(Object obj) {
        e().obtainMessage(1, new e(this, obj)).sendToTarget();
        return obj;
    }

    void l(Object obj) {
        if (this.f3987e.get()) {
            return;
        }
        k(obj);
    }
}
