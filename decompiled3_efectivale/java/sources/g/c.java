package g;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public class c extends e {

    /* renamed from: c, reason: collision with root package name */
    private static volatile c f11794c;

    /* renamed from: d, reason: collision with root package name */
    private static final Executor f11795d = new Executor() { // from class: g.a
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            c.g().c(runnable);
        }
    };

    /* renamed from: e, reason: collision with root package name */
    private static final Executor f11796e = new Executor() { // from class: g.b
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            c.g().a(runnable);
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private e f11797a;

    /* renamed from: b, reason: collision with root package name */
    private final e f11798b;

    private c() {
        d dVar = new d();
        this.f11798b = dVar;
        this.f11797a = dVar;
    }

    public static Executor f() {
        return f11796e;
    }

    public static c g() {
        if (f11794c != null) {
            return f11794c;
        }
        synchronized (c.class) {
            try {
                if (f11794c == null) {
                    f11794c = new c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f11794c;
    }

    @Override // g.e
    public void a(Runnable runnable) {
        this.f11797a.a(runnable);
    }

    @Override // g.e
    public boolean b() {
        return this.f11797a.b();
    }

    @Override // g.e
    public void c(Runnable runnable) {
        this.f11797a.c(runnable);
    }
}
