package n5;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import n5.p;

/* loaded from: classes.dex */
public abstract class p {

    /* renamed from: a, reason: collision with root package name */
    private static final Handler f31581a = new Handler(Looper.getMainLooper());

    /* renamed from: b, reason: collision with root package name */
    private static final Executor f31582b = Executors.newCachedThreadPool();

    public static abstract class a {

        /* renamed from: a, reason: collision with root package name */
        private boolean f31583a;

        public void c() {
            this.f31583a = true;
        }

        public abstract Object d();

        public boolean e() {
            return this.f31583a;
        }

        public void f() {
        }

        public void g(Object obj) {
            f();
        }

        public void h(Object obj) {
        }

        public void i() {
        }
    }

    public static abstract class b extends a {
        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: l, reason: merged with bridge method [inline-methods] */
        public abstract void k(Object obj);

        protected void m(final Object obj) {
            p.h(new Runnable() { // from class: n5.q
                @Override // java.lang.Runnable
                public final void run() {
                    p.b.this.k(obj);
                }
            });
        }
    }

    public static void e(Runnable runnable) {
        f31582b.execute(runnable);
    }

    public static void f(a aVar) {
        g(f31582b, aVar);
    }

    public static void g(final Executor executor, final a aVar) {
        f31581a.post(new Runnable() { // from class: n5.l
            @Override // java.lang.Runnable
            public final void run() {
                p.l(p.a.this, executor);
            }
        });
    }

    public static void h(Runnable runnable) {
        f31581a.post(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void k(final a aVar) {
        Handler handler;
        Runnable runnable;
        final Object d10 = aVar.d();
        if (aVar.e()) {
            handler = f31581a;
            runnable = new Runnable() { // from class: n5.n
                @Override // java.lang.Runnable
                public final void run() {
                    p.a.this.g(d10);
                }
            };
        } else {
            handler = f31581a;
            runnable = new Runnable() { // from class: n5.o
                @Override // java.lang.Runnable
                public final void run() {
                    p.a.this.h(d10);
                }
            };
        }
        handler.post(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void l(final a aVar, Executor executor) {
        aVar.i();
        executor.execute(new Runnable() { // from class: n5.m
            @Override // java.lang.Runnable
            public final void run() {
                p.k(p.a.this);
            }
        });
    }
}
