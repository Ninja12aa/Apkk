package kb;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import org.locationtech.spatial4j.io.PolyshapeWriter;

/* loaded from: classes3.dex */
public class d extends e0 {

    /* renamed from: i, reason: collision with root package name */
    private static final long f30216i;

    /* renamed from: j, reason: collision with root package name */
    private static final long f30217j;

    /* renamed from: k, reason: collision with root package name */
    private static d f30218k;

    /* renamed from: l, reason: collision with root package name */
    public static final a f30219l = new a(null);

    /* renamed from: f, reason: collision with root package name */
    private boolean f30220f;

    /* renamed from: g, reason: collision with root package name */
    private d f30221g;

    /* renamed from: h, reason: collision with root package name */
    private long f30222h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean d(d dVar) {
            synchronized (d.class) {
                for (d dVar2 = d.f30218k; dVar2 != null; dVar2 = dVar2.f30221g) {
                    if (dVar2.f30221g == dVar) {
                        dVar2.f30221g = dVar.f30221g;
                        dVar.f30221g = null;
                        return false;
                    }
                }
                return true;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0053 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:4:0x0003, B:6:0x0009, B:7:0x001c, B:10:0x0028, B:11:0x0031, B:12:0x0042, B:13:0x004a, B:15:0x0053, B:17:0x0063, B:20:0x0068, B:22:0x0078, B:23:0x007d, B:31:0x003b, B:32:0x0081, B:33:0x0086), top: B:3:0x0003 }] */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0078 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:4:0x0003, B:6:0x0009, B:7:0x001c, B:10:0x0028, B:11:0x0031, B:12:0x0042, B:13:0x004a, B:15:0x0053, B:17:0x0063, B:20:0x0068, B:22:0x0078, B:23:0x007d, B:31:0x003b, B:32:0x0081, B:33:0x0086), top: B:3:0x0003 }] */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0068 A[EDGE_INSN: B:27:0x0068->B:20:0x0068 BREAK  A[LOOP:0: B:13:0x004a->B:17:0x0063], SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void e(d dVar, long j10, boolean z10) {
            d dVar2;
            synchronized (d.class) {
                try {
                    if (d.f30218k == null) {
                        d.f30218k = new d();
                        new b().start();
                    }
                    long nanoTime = System.nanoTime();
                    if (j10 != 0 && z10) {
                        j10 = Math.min(j10, dVar.c() - nanoTime);
                    } else if (j10 == 0) {
                        if (!z10) {
                            throw new AssertionError();
                        }
                        dVar.f30222h = dVar.c();
                        long u10 = dVar.u(nanoTime);
                        dVar2 = d.f30218k;
                        while (true) {
                            aa.k.c(dVar2);
                            if (dVar2.f30221g != null) {
                                break;
                            }
                            d dVar3 = dVar2.f30221g;
                            aa.k.c(dVar3);
                            if (u10 < dVar3.u(nanoTime)) {
                                break;
                            } else {
                                dVar2 = dVar2.f30221g;
                            }
                        }
                        dVar.f30221g = dVar2.f30221g;
                        dVar2.f30221g = dVar;
                        if (dVar2 == d.f30218k) {
                            d.class.notify();
                        }
                        n9.u uVar = n9.u.f31761a;
                    }
                    dVar.f30222h = j10 + nanoTime;
                    long u102 = dVar.u(nanoTime);
                    dVar2 = d.f30218k;
                    while (true) {
                        aa.k.c(dVar2);
                        if (dVar2.f30221g != null) {
                        }
                        dVar2 = dVar2.f30221g;
                    }
                    dVar.f30221g = dVar2.f30221g;
                    dVar2.f30221g = dVar;
                    if (dVar2 == d.f30218k) {
                    }
                    n9.u uVar2 = n9.u.f31761a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final d c() {
            d dVar = d.f30218k;
            aa.k.c(dVar);
            d dVar2 = dVar.f30221g;
            long nanoTime = System.nanoTime();
            if (dVar2 == null) {
                d.class.wait(d.f30216i);
                d dVar3 = d.f30218k;
                aa.k.c(dVar3);
                if (dVar3.f30221g != null || System.nanoTime() - nanoTime < d.f30217j) {
                    return null;
                }
                return d.f30218k;
            }
            long u10 = dVar2.u(nanoTime);
            if (u10 > 0) {
                long j10 = u10 / 1000000;
                d.class.wait(j10, (int) (u10 - (1000000 * j10)));
                return null;
            }
            d dVar4 = d.f30218k;
            aa.k.c(dVar4);
            dVar4.f30221g = dVar2.f30221g;
            dVar2.f30221g = null;
            return dVar2;
        }
    }

    private static final class b extends Thread {
        public b() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            d c10;
            while (true) {
                try {
                    synchronized (d.class) {
                        c10 = d.f30219l.c();
                        if (c10 == d.f30218k) {
                            d.f30218k = null;
                            return;
                        }
                        n9.u uVar = n9.u.f31761a;
                    }
                    if (c10 != null) {
                        c10.x();
                    }
                } catch (InterruptedException unused) {
                    continue;
                }
            }
        }
    }

    public static final class c implements b0 {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ b0 f30224b;

        c(b0 b0Var) {
            this.f30224b = b0Var;
        }

        @Override // kb.b0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public d m() {
            return d.this;
        }

        @Override // kb.b0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            d dVar = d.this;
            dVar.r();
            try {
                this.f30224b.close();
                n9.u uVar = n9.u.f31761a;
                if (dVar.s()) {
                    throw dVar.m(null);
                }
            } catch (IOException e10) {
                if (!dVar.s()) {
                    throw e10;
                }
                throw dVar.m(e10);
            } finally {
                dVar.s();
            }
        }

        @Override // kb.b0, java.io.Flushable
        public void flush() {
            d dVar = d.this;
            dVar.r();
            try {
                this.f30224b.flush();
                n9.u uVar = n9.u.f31761a;
                if (dVar.s()) {
                    throw dVar.m(null);
                }
            } catch (IOException e10) {
                if (!dVar.s()) {
                    throw e10;
                }
                throw dVar.m(e10);
            } finally {
                dVar.s();
            }
        }

        @Override // kb.b0
        public void s0(f fVar, long j10) {
            aa.k.f(fVar, "source");
            kb.c.b(fVar.N(), 0L, j10);
            while (true) {
                long j11 = 0;
                if (j10 <= 0) {
                    return;
                }
                y yVar = fVar.f30232a;
                while (true) {
                    aa.k.c(yVar);
                    if (j11 >= 65536) {
                        break;
                    }
                    j11 += yVar.f30288c - yVar.f30287b;
                    if (j11 >= j10) {
                        j11 = j10;
                        break;
                    }
                    yVar = yVar.f30291f;
                }
                d dVar = d.this;
                dVar.r();
                try {
                    this.f30224b.s0(fVar, j11);
                    n9.u uVar = n9.u.f31761a;
                    if (dVar.s()) {
                        throw dVar.m(null);
                    }
                    j10 -= j11;
                } catch (IOException e10) {
                    if (!dVar.s()) {
                        throw e10;
                    }
                    throw dVar.m(e10);
                } finally {
                    dVar.s();
                }
            }
        }

        public String toString() {
            return "AsyncTimeout.sink(" + this.f30224b + PolyshapeWriter.KEY_ARG_END;
        }
    }

    /* renamed from: kb.d$d, reason: collision with other inner class name */
    public static final class C0247d implements d0 {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ d0 f30226b;

        C0247d(d0 d0Var) {
            this.f30226b = d0Var;
        }

        @Override // kb.d0
        public long G0(f fVar, long j10) {
            aa.k.f(fVar, "sink");
            d dVar = d.this;
            dVar.r();
            try {
                long G0 = this.f30226b.G0(fVar, j10);
                if (dVar.s()) {
                    throw dVar.m(null);
                }
                return G0;
            } catch (IOException e10) {
                if (dVar.s()) {
                    throw dVar.m(e10);
                }
                throw e10;
            } finally {
                dVar.s();
            }
        }

        @Override // kb.d0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public d m() {
            return d.this;
        }

        @Override // kb.d0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            d dVar = d.this;
            dVar.r();
            try {
                this.f30226b.close();
                n9.u uVar = n9.u.f31761a;
                if (dVar.s()) {
                    throw dVar.m(null);
                }
            } catch (IOException e10) {
                if (!dVar.s()) {
                    throw e10;
                }
                throw dVar.m(e10);
            } finally {
                dVar.s();
            }
        }

        public String toString() {
            return "AsyncTimeout.source(" + this.f30226b + PolyshapeWriter.KEY_ARG_END;
        }
    }

    static {
        long millis = TimeUnit.SECONDS.toMillis(60L);
        f30216i = millis;
        f30217j = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long u(long j10) {
        return this.f30222h - j10;
    }

    public final IOException m(IOException iOException) {
        return t(iOException);
    }

    public final void r() {
        if (!(!this.f30220f)) {
            throw new IllegalStateException("Unbalanced enter/exit".toString());
        }
        long h10 = h();
        boolean e10 = e();
        if (h10 != 0 || e10) {
            this.f30220f = true;
            f30219l.e(this, h10, e10);
        }
    }

    public final boolean s() {
        if (!this.f30220f) {
            return false;
        }
        this.f30220f = false;
        return f30219l.d(this);
    }

    protected IOException t(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public final b0 v(b0 b0Var) {
        aa.k.f(b0Var, "sink");
        return new c(b0Var);
    }

    public final d0 w(d0 d0Var) {
        aa.k.f(d0Var, "source");
        return new C0247d(d0Var);
    }

    protected void x() {
    }
}
