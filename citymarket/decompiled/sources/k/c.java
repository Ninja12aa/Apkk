package k;

import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public class c extends e {

    /* renamed from: c, reason: collision with root package name */
    private static volatile c f29887c;

    /* renamed from: d, reason: collision with root package name */
    private static final Executor f29888d = new Executor() { // from class: k.a
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            c.h(runnable);
        }
    };

    /* renamed from: e, reason: collision with root package name */
    private static final Executor f29889e = new Executor() { // from class: k.b
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            c.i(runnable);
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private e f29890a;

    /* renamed from: b, reason: collision with root package name */
    private final e f29891b;

    private c() {
        d dVar = new d();
        this.f29891b = dVar;
        this.f29890a = dVar;
    }

    public static Executor f() {
        return f29889e;
    }

    public static c g() {
        if (f29887c != null) {
            return f29887c;
        }
        synchronized (c.class) {
            try {
                if (f29887c == null) {
                    f29887c = new c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f29887c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void h(Runnable runnable) {
        g().c(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void i(Runnable runnable) {
        g().a(runnable);
    }

    @Override // k.e
    public void a(Runnable runnable) {
        this.f29890a.a(runnable);
    }

    @Override // k.e
    public boolean b() {
        return this.f29890a.b();
    }

    @Override // k.e
    public void c(Runnable runnable) {
        this.f29890a.c(runnable);
    }
}
