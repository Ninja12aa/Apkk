package androidx.core.provider;

import android.os.Handler;
import android.os.Process;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes.dex */
abstract class h {

    private static class a implements ThreadFactory {

        /* renamed from: a, reason: collision with root package name */
        private String f2948a;

        /* renamed from: b, reason: collision with root package name */
        private int f2949b;

        /* renamed from: androidx.core.provider.h$a$a, reason: collision with other inner class name */
        private static class C0034a extends Thread {

            /* renamed from: a, reason: collision with root package name */
            private final int f2950a;

            C0034a(Runnable runnable, String str, int i10) {
                super(runnable, str);
                this.f2950a = i10;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(this.f2950a);
                super.run();
            }
        }

        a(String str, int i10) {
            this.f2948a = str;
            this.f2949b = i10;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new C0034a(runnable, this.f2948a, this.f2949b);
        }
    }

    private static class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private Callable f2951a;

        /* renamed from: b, reason: collision with root package name */
        private androidx.core.util.a f2952b;

        /* renamed from: c, reason: collision with root package name */
        private Handler f2953c;

        class a implements Runnable {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ androidx.core.util.a f2954a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ Object f2955b;

            a(androidx.core.util.a aVar, Object obj) {
                this.f2954a = aVar;
                this.f2955b = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f2954a.accept(this.f2955b);
            }
        }

        b(Handler handler, Callable callable, androidx.core.util.a aVar) {
            this.f2951a = callable;
            this.f2952b = aVar;
            this.f2953c = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            try {
                obj = this.f2951a.call();
            } catch (Exception unused) {
                obj = null;
            }
            this.f2953c.post(new a(this.f2952b, obj));
        }
    }

    static ThreadPoolExecutor a(String str, int i10, int i11) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, i11, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new a(str, i10));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    static void b(Executor executor, Callable callable, androidx.core.util.a aVar) {
        executor.execute(new b(androidx.core.provider.b.a(), callable, aVar));
    }

    static Object c(ExecutorService executorService, Callable callable, int i10) {
        try {
            return executorService.submit(callable).get(i10, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e10) {
            throw e10;
        } catch (ExecutionException e11) {
            throw new RuntimeException(e11);
        } catch (TimeoutException unused) {
            throw new InterruptedException("timeout");
        }
    }
}
