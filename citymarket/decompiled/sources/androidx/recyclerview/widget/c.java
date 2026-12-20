package androidx.recyclerview.widget;

import androidx.recyclerview.widget.h;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private final Executor f4266a;

    /* renamed from: b, reason: collision with root package name */
    private final Executor f4267b;

    /* renamed from: c, reason: collision with root package name */
    private final h.d f4268c;

    public static final class a {

        /* renamed from: d, reason: collision with root package name */
        private static final Object f4269d = new Object();

        /* renamed from: e, reason: collision with root package name */
        private static Executor f4270e;

        /* renamed from: a, reason: collision with root package name */
        private Executor f4271a;

        /* renamed from: b, reason: collision with root package name */
        private Executor f4272b;

        /* renamed from: c, reason: collision with root package name */
        private final h.d f4273c;

        public a(h.d dVar) {
            this.f4273c = dVar;
        }

        public c a() {
            if (this.f4272b == null) {
                synchronized (f4269d) {
                    try {
                        if (f4270e == null) {
                            f4270e = Executors.newFixedThreadPool(2);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                this.f4272b = f4270e;
            }
            return new c(this.f4271a, this.f4272b, this.f4273c);
        }
    }

    c(Executor executor, Executor executor2, h.d dVar) {
        this.f4266a = executor;
        this.f4267b = executor2;
        this.f4268c = dVar;
    }

    public Executor a() {
        return this.f4267b;
    }

    public h.d b() {
        return this.f4268c;
    }

    public Executor c() {
        return this.f4266a;
    }
}
