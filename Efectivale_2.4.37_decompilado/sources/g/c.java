package g;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class c extends e {

    /* renamed from: c, reason: collision with root package name */
    private static volatile c f11797c;

    /* renamed from: d, reason: collision with root package name */
    private static final Executor f11798d = new Executor() { // from class: g.a
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            c.g().c(runnable);
        }
    };

    /* renamed from: e, reason: collision with root package name */
    private static final Executor f11799e = new Executor() { // from class: g.b
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            c.g().a(runnable);
        }
    };

    /* renamed from: a, reason: collision with root package name */
    private e f11800a;

    /* renamed from: b, reason: collision with root package name */
    private final e f11801b;

    private c() {
        d dVar = new d();
        this.f11801b = dVar;
        this.f11800a = dVar;
    }

    public static Executor f() {
        return f11799e;
    }

    public static c g() {
        if (f11797c != null) {
            return f11797c;
        }
        synchronized (c.class) {
            try {
                if (f11797c == null) {
                    f11797c = new c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f11797c;
    }

    @Override // g.e
    public void a(Runnable runnable) {
        this.f11800a.a(runnable);
    }

    @Override // g.e
    public boolean b() {
        return this.f11800a.b();
    }

    @Override // g.e
    public void c(Runnable runnable) {
        this.f11800a.c(runnable);
    }
}
