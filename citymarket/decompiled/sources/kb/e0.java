package kb;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public class e0 {

    /* renamed from: a, reason: collision with root package name */
    private boolean f30229a;

    /* renamed from: b, reason: collision with root package name */
    private long f30230b;

    /* renamed from: c, reason: collision with root package name */
    private long f30231c;

    /* renamed from: e, reason: collision with root package name */
    public static final b f30228e = new b(null);

    /* renamed from: d, reason: collision with root package name */
    public static final e0 f30227d = new a();

    public static final class a extends e0 {
        a() {
        }

        @Override // kb.e0
        public e0 d(long j10) {
            return this;
        }

        @Override // kb.e0
        public void f() {
        }

        @Override // kb.e0
        public e0 g(long j10, TimeUnit timeUnit) {
            aa.k.f(timeUnit, "unit");
            return this;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(aa.g gVar) {
            this();
        }
    }

    public e0 a() {
        this.f30229a = false;
        return this;
    }

    public e0 b() {
        this.f30231c = 0L;
        return this;
    }

    public long c() {
        if (this.f30229a) {
            return this.f30230b;
        }
        throw new IllegalStateException("No deadline".toString());
    }

    public e0 d(long j10) {
        this.f30229a = true;
        this.f30230b = j10;
        return this;
    }

    public boolean e() {
        return this.f30229a;
    }

    public void f() {
        if (Thread.interrupted()) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
        if (this.f30229a && this.f30230b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public e0 g(long j10, TimeUnit timeUnit) {
        aa.k.f(timeUnit, "unit");
        if (j10 >= 0) {
            this.f30231c = timeUnit.toNanos(j10);
            return this;
        }
        throw new IllegalArgumentException(("timeout < 0: " + j10).toString());
    }

    public long h() {
        return this.f30231c;
    }
}
