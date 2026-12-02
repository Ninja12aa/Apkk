package androidx.core.provider;

import android.os.Handler;
import android.os.Process;
import androidx.core.util.Consumer;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
abstract class g {

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class a implements ThreadFactory {

        /* renamed from: b, reason: collision with root package name */
        private String f2843b;

        /* renamed from: e, reason: collision with root package name */
        private int f2844e;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* renamed from: androidx.core.provider.g$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        private static class C0025a extends Thread {

            /* renamed from: b, reason: collision with root package name */
            private final int f2845b;

            C0025a(Runnable runnable, String str, int i6) {
                super(runnable, str);
                this.f2845b = i6;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(this.f2845b);
                super.run();
            }
        }

        a(String str, int i6) {
            this.f2843b = str;
            this.f2844e = i6;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new C0025a(runnable, this.f2843b, this.f2844e);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class b implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private Callable f2846b;

        /* renamed from: e, reason: collision with root package name */
        private Consumer f2847e;

        /* renamed from: f, reason: collision with root package name */
        private Handler f2848f;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        class a implements Runnable {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ Consumer f2849b;

            /* renamed from: e, reason: collision with root package name */
            final /* synthetic */ Object f2850e;

            a(Consumer consumer, Object obj) {
                this.f2849b = consumer;
                this.f2850e = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f2849b.accept(this.f2850e);
            }
        }

        b(Handler handler, Callable callable, Consumer consumer) {
            this.f2846b = callable;
            this.f2847e = consumer;
            this.f2848f = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object obj;
            try {
                obj = this.f2846b.call();
            } catch (Exception unused) {
                obj = null;
            }
            this.f2848f.post(new a(this.f2847e, obj));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static ThreadPoolExecutor a(String str, int i6, int i7) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, i7, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new a(str, i6));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void b(Executor executor, Callable callable, Consumer consumer) {
        executor.execute(new b(androidx.core.provider.b.a(), callable, consumer));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object c(ExecutorService executorService, Callable callable, int i6) {
        try {
            return executorService.submit(callable).get(i6, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e6) {
            throw e6;
        } catch (ExecutionException e7) {
            throw new RuntimeException(e7);
        } catch (TimeoutException unused) {
            throw new InterruptedException("timeout");
        }
    }
}
