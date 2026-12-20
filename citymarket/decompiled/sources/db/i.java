package db;

import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import kb.b0;
import kb.d0;
import kb.e0;
import va.u;

/* loaded from: classes3.dex */
public final class i {

    /* renamed from: o, reason: collision with root package name */
    public static final a f26382o = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private long f26383a;

    /* renamed from: b, reason: collision with root package name */
    private long f26384b;

    /* renamed from: c, reason: collision with root package name */
    private long f26385c;

    /* renamed from: d, reason: collision with root package name */
    private long f26386d;

    /* renamed from: e, reason: collision with root package name */
    private final ArrayDeque f26387e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f26388f;

    /* renamed from: g, reason: collision with root package name */
    private final c f26389g;

    /* renamed from: h, reason: collision with root package name */
    private final b f26390h;

    /* renamed from: i, reason: collision with root package name */
    private final d f26391i;

    /* renamed from: j, reason: collision with root package name */
    private final d f26392j;

    /* renamed from: k, reason: collision with root package name */
    private db.b f26393k;

    /* renamed from: l, reason: collision with root package name */
    private IOException f26394l;

    /* renamed from: m, reason: collision with root package name */
    private final int f26395m;

    /* renamed from: n, reason: collision with root package name */
    private final f f26396n;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(aa.g gVar) {
            this();
        }
    }

    public final class b implements b0 {

        /* renamed from: a, reason: collision with root package name */
        private final kb.f f26397a = new kb.f();

        /* renamed from: b, reason: collision with root package name */
        private u f26398b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f26399c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f26400d;

        public b(boolean z10) {
            this.f26400d = z10;
        }

        private final void a(boolean z10) {
            long min;
            boolean z11;
            synchronized (i.this) {
                try {
                    i.this.s().r();
                    while (i.this.r() >= i.this.q() && !this.f26400d && !this.f26399c && i.this.h() == null) {
                        try {
                            i.this.D();
                        } finally {
                        }
                    }
                    i.this.s().y();
                    i.this.c();
                    min = Math.min(i.this.q() - i.this.r(), this.f26397a.N());
                    i iVar = i.this;
                    iVar.B(iVar.r() + min);
                    z11 = z10 && min == this.f26397a.N() && i.this.h() == null;
                    n9.u uVar = n9.u.f31761a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            i.this.s().r();
            try {
                i.this.g().W0(i.this.j(), z11, this.f26397a, min);
            } finally {
            }
        }

        public final boolean b() {
            return this.f26399c;
        }

        public final boolean c() {
            return this.f26400d;
        }

        @Override // kb.b0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            i iVar = i.this;
            if (wa.c.f35467h && Thread.holdsLock(iVar)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Thread ");
                Thread currentThread = Thread.currentThread();
                aa.k.e(currentThread, "Thread.currentThread()");
                sb2.append(currentThread.getName());
                sb2.append(" MUST NOT hold lock on ");
                sb2.append(iVar);
                throw new AssertionError(sb2.toString());
            }
            synchronized (i.this) {
                if (this.f26399c) {
                    return;
                }
                boolean z10 = i.this.h() == null;
                n9.u uVar = n9.u.f31761a;
                if (!i.this.o().f26400d) {
                    boolean z11 = this.f26397a.N() > 0;
                    if (this.f26398b != null) {
                        while (this.f26397a.N() > 0) {
                            a(false);
                        }
                        f g10 = i.this.g();
                        int j10 = i.this.j();
                        u uVar2 = this.f26398b;
                        aa.k.c(uVar2);
                        g10.X0(j10, z10, wa.c.K(uVar2));
                    } else if (z11) {
                        while (this.f26397a.N() > 0) {
                            a(true);
                        }
                    } else if (z10) {
                        i.this.g().W0(i.this.j(), true, null, 0L);
                    }
                }
                synchronized (i.this) {
                    this.f26399c = true;
                    n9.u uVar3 = n9.u.f31761a;
                }
                i.this.g().flush();
                i.this.b();
            }
        }

        @Override // kb.b0, java.io.Flushable
        public void flush() {
            i iVar = i.this;
            if (wa.c.f35467h && Thread.holdsLock(iVar)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Thread ");
                Thread currentThread = Thread.currentThread();
                aa.k.e(currentThread, "Thread.currentThread()");
                sb2.append(currentThread.getName());
                sb2.append(" MUST NOT hold lock on ");
                sb2.append(iVar);
                throw new AssertionError(sb2.toString());
            }
            synchronized (i.this) {
                i.this.c();
                n9.u uVar = n9.u.f31761a;
            }
            while (this.f26397a.N() > 0) {
                a(false);
                i.this.g().flush();
            }
        }

        @Override // kb.b0
        public e0 m() {
            return i.this.s();
        }

        @Override // kb.b0
        public void s0(kb.f fVar, long j10) {
            aa.k.f(fVar, "source");
            i iVar = i.this;
            if (!wa.c.f35467h || !Thread.holdsLock(iVar)) {
                this.f26397a.s0(fVar, j10);
                while (this.f26397a.N() >= 16384) {
                    a(false);
                }
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Thread ");
            Thread currentThread = Thread.currentThread();
            aa.k.e(currentThread, "Thread.currentThread()");
            sb2.append(currentThread.getName());
            sb2.append(" MUST NOT hold lock on ");
            sb2.append(iVar);
            throw new AssertionError(sb2.toString());
        }
    }

    public final class c implements d0 {

        /* renamed from: a, reason: collision with root package name */
        private final kb.f f26402a = new kb.f();

        /* renamed from: b, reason: collision with root package name */
        private final kb.f f26403b = new kb.f();

        /* renamed from: c, reason: collision with root package name */
        private u f26404c;

        /* renamed from: d, reason: collision with root package name */
        private boolean f26405d;

        /* renamed from: e, reason: collision with root package name */
        private final long f26406e;

        /* renamed from: f, reason: collision with root package name */
        private boolean f26407f;

        public c(long j10, boolean z10) {
            this.f26406e = j10;
            this.f26407f = z10;
        }

        private final void f(long j10) {
            i iVar = i.this;
            if (!wa.c.f35467h || !Thread.holdsLock(iVar)) {
                i.this.g().U0(j10);
                return;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Thread ");
            Thread currentThread = Thread.currentThread();
            aa.k.e(currentThread, "Thread.currentThread()");
            sb2.append(currentThread.getName());
            sb2.append(" MUST NOT hold lock on ");
            sb2.append(iVar);
            throw new AssertionError(sb2.toString());
        }

        /* JADX WARN: Finally extract failed */
        @Override // kb.d0
        public long G0(kb.f fVar, long j10) {
            IOException iOException;
            long j11;
            boolean z10;
            aa.k.f(fVar, "sink");
            if (!(j10 >= 0)) {
                throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
            }
            do {
                synchronized (i.this) {
                    i.this.m().r();
                    try {
                        if (i.this.h() != null) {
                            iOException = i.this.i();
                            if (iOException == null) {
                                db.b h10 = i.this.h();
                                aa.k.c(h10);
                                iOException = new n(h10);
                            }
                        } else {
                            iOException = null;
                        }
                        if (this.f26405d) {
                            throw new IOException("stream closed");
                        }
                        if (this.f26403b.N() > 0) {
                            kb.f fVar2 = this.f26403b;
                            j11 = fVar2.G0(fVar, Math.min(j10, fVar2.N()));
                            i iVar = i.this;
                            iVar.A(iVar.l() + j11);
                            long l10 = i.this.l() - i.this.k();
                            if (iOException == null && l10 >= i.this.g().V().c() / 2) {
                                i.this.g().b1(i.this.j(), l10);
                                i iVar2 = i.this;
                                iVar2.z(iVar2.l());
                            }
                        } else if (this.f26407f || iOException != null) {
                            j11 = -1;
                        } else {
                            i.this.D();
                            j11 = -1;
                            z10 = true;
                            i.this.m().y();
                            n9.u uVar = n9.u.f31761a;
                        }
                        z10 = false;
                        i.this.m().y();
                        n9.u uVar2 = n9.u.f31761a;
                    } catch (Throwable th) {
                        i.this.m().y();
                        throw th;
                    }
                }
            } while (z10);
            if (j11 != -1) {
                f(j11);
                return j11;
            }
            if (iOException == null) {
                return -1L;
            }
            aa.k.c(iOException);
            throw iOException;
        }

        public final boolean a() {
            return this.f26405d;
        }

        public final boolean b() {
            return this.f26407f;
        }

        public final void c(kb.h hVar, long j10) {
            boolean z10;
            boolean z11;
            long j11;
            aa.k.f(hVar, "source");
            i iVar = i.this;
            if (wa.c.f35467h && Thread.holdsLock(iVar)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Thread ");
                Thread currentThread = Thread.currentThread();
                aa.k.e(currentThread, "Thread.currentThread()");
                sb2.append(currentThread.getName());
                sb2.append(" MUST NOT hold lock on ");
                sb2.append(iVar);
                throw new AssertionError(sb2.toString());
            }
            while (j10 > 0) {
                synchronized (i.this) {
                    z10 = this.f26407f;
                    z11 = this.f26403b.N() + j10 > this.f26406e;
                    n9.u uVar = n9.u.f31761a;
                }
                if (z11) {
                    hVar.skip(j10);
                    i.this.f(db.b.FLOW_CONTROL_ERROR);
                    return;
                }
                if (z10) {
                    hVar.skip(j10);
                    return;
                }
                long G0 = hVar.G0(this.f26402a, j10);
                if (G0 == -1) {
                    throw new EOFException();
                }
                j10 -= G0;
                synchronized (i.this) {
                    try {
                        if (this.f26405d) {
                            j11 = this.f26402a.N();
                            this.f26402a.a();
                        } else {
                            boolean z12 = this.f26403b.N() == 0;
                            this.f26403b.S0(this.f26402a);
                            if (z12) {
                                i iVar2 = i.this;
                                if (iVar2 == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                                }
                                iVar2.notifyAll();
                            }
                            j11 = 0;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (j11 > 0) {
                    f(j11);
                }
            }
        }

        @Override // kb.d0, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            long N;
            synchronized (i.this) {
                this.f26405d = true;
                N = this.f26403b.N();
                this.f26403b.a();
                i iVar = i.this;
                if (iVar == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.Object");
                }
                iVar.notifyAll();
                n9.u uVar = n9.u.f31761a;
            }
            if (N > 0) {
                f(N);
            }
            i.this.b();
        }

        public final void d(boolean z10) {
            this.f26407f = z10;
        }

        public final void e(u uVar) {
            this.f26404c = uVar;
        }

        @Override // kb.d0
        public e0 m() {
            return i.this.m();
        }
    }

    public final class d extends kb.d {
        public d() {
        }

        @Override // kb.d
        protected IOException t(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        @Override // kb.d
        protected void x() {
            i.this.f(db.b.CANCEL);
            i.this.g().F0();
        }

        public final void y() {
            if (s()) {
                throw t(null);
            }
        }
    }

    public i(int i10, f fVar, boolean z10, boolean z11, u uVar) {
        aa.k.f(fVar, "connection");
        this.f26395m = i10;
        this.f26396n = fVar;
        this.f26386d = fVar.X().c();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f26387e = arrayDeque;
        this.f26389g = new c(fVar.V().c(), z11);
        this.f26390h = new b(z10);
        this.f26391i = new d();
        this.f26392j = new d();
        if (uVar == null) {
            if (!t()) {
                throw new IllegalStateException("remotely-initiated streams should have headers".toString());
            }
        } else {
            if (!(!t())) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet".toString());
            }
            arrayDeque.add(uVar);
        }
    }

    private final boolean e(db.b bVar, IOException iOException) {
        if (wa.c.f35467h && Thread.holdsLock(this)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Thread ");
            Thread currentThread = Thread.currentThread();
            aa.k.e(currentThread, "Thread.currentThread()");
            sb2.append(currentThread.getName());
            sb2.append(" MUST NOT hold lock on ");
            sb2.append(this);
            throw new AssertionError(sb2.toString());
        }
        synchronized (this) {
            if (this.f26393k != null) {
                return false;
            }
            if (this.f26389g.b() && this.f26390h.c()) {
                return false;
            }
            this.f26393k = bVar;
            this.f26394l = iOException;
            notifyAll();
            n9.u uVar = n9.u.f31761a;
            this.f26396n.E0(this.f26395m);
            return true;
        }
    }

    public final void A(long j10) {
        this.f26383a = j10;
    }

    public final void B(long j10) {
        this.f26385c = j10;
    }

    public final synchronized u C() {
        Object removeFirst;
        this.f26391i.r();
        while (this.f26387e.isEmpty() && this.f26393k == null) {
            try {
                D();
            } catch (Throwable th) {
                this.f26391i.y();
                throw th;
            }
        }
        this.f26391i.y();
        if (!(!this.f26387e.isEmpty())) {
            IOException iOException = this.f26394l;
            if (iOException != null) {
                throw iOException;
            }
            db.b bVar = this.f26393k;
            aa.k.c(bVar);
            throw new n(bVar);
        }
        removeFirst = this.f26387e.removeFirst();
        aa.k.e(removeFirst, "headersQueue.removeFirst()");
        return (u) removeFirst;
    }

    public final void D() {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    public final e0 E() {
        return this.f26392j;
    }

    public final void a(long j10) {
        this.f26386d += j10;
        if (j10 > 0) {
            notifyAll();
        }
    }

    public final void b() {
        boolean z10;
        boolean u10;
        if (wa.c.f35467h && Thread.holdsLock(this)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Thread ");
            Thread currentThread = Thread.currentThread();
            aa.k.e(currentThread, "Thread.currentThread()");
            sb2.append(currentThread.getName());
            sb2.append(" MUST NOT hold lock on ");
            sb2.append(this);
            throw new AssertionError(sb2.toString());
        }
        synchronized (this) {
            try {
                if (this.f26389g.b() || !this.f26389g.a() || (!this.f26390h.c() && !this.f26390h.b())) {
                    z10 = false;
                    u10 = u();
                    n9.u uVar = n9.u.f31761a;
                }
                z10 = true;
                u10 = u();
                n9.u uVar2 = n9.u.f31761a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            d(db.b.CANCEL, null);
        } else {
            if (u10) {
                return;
            }
            this.f26396n.E0(this.f26395m);
        }
    }

    public final void c() {
        if (this.f26390h.b()) {
            throw new IOException("stream closed");
        }
        if (this.f26390h.c()) {
            throw new IOException("stream finished");
        }
        if (this.f26393k != null) {
            IOException iOException = this.f26394l;
            if (iOException != null) {
                throw iOException;
            }
            db.b bVar = this.f26393k;
            aa.k.c(bVar);
            throw new n(bVar);
        }
    }

    public final void d(db.b bVar, IOException iOException) {
        aa.k.f(bVar, "rstStatusCode");
        if (e(bVar, iOException)) {
            this.f26396n.Z0(this.f26395m, bVar);
        }
    }

    public final void f(db.b bVar) {
        aa.k.f(bVar, "errorCode");
        if (e(bVar, null)) {
            this.f26396n.a1(this.f26395m, bVar);
        }
    }

    public final f g() {
        return this.f26396n;
    }

    public final synchronized db.b h() {
        return this.f26393k;
    }

    public final IOException i() {
        return this.f26394l;
    }

    public final int j() {
        return this.f26395m;
    }

    public final long k() {
        return this.f26384b;
    }

    public final long l() {
        return this.f26383a;
    }

    public final d m() {
        return this.f26391i;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0013 A[Catch: all -> 0x000e, TRY_LEAVE, TryCatch #0 {all -> 0x000e, blocks: (B:3:0x0001, B:5:0x0005, B:10:0x0013, B:15:0x0019, B:16:0x0024), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0019 A[Catch: all -> 0x000e, TRY_ENTER, TryCatch #0 {all -> 0x000e, blocks: (B:3:0x0001, B:5:0x0005, B:10:0x0013, B:15:0x0019, B:16:0x0024), top: B:2:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final b0 n() {
        boolean z10;
        synchronized (this) {
            try {
                if (!this.f26388f && !t()) {
                    z10 = false;
                    if (z10) {
                        throw new IllegalStateException("reply before requesting the sink".toString());
                    }
                    n9.u uVar = n9.u.f31761a;
                }
                z10 = true;
                if (z10) {
                }
            } finally {
            }
        }
        return this.f26390h;
    }

    public final b o() {
        return this.f26390h;
    }

    public final c p() {
        return this.f26389g;
    }

    public final long q() {
        return this.f26386d;
    }

    public final long r() {
        return this.f26385c;
    }

    public final d s() {
        return this.f26392j;
    }

    public final boolean t() {
        return this.f26396n.J() == ((this.f26395m & 1) == 1);
    }

    public final synchronized boolean u() {
        try {
            if (this.f26393k != null) {
                return false;
            }
            if (!this.f26389g.b()) {
                if (this.f26389g.a()) {
                }
                return true;
            }
            if (this.f26390h.c() || this.f26390h.b()) {
                if (this.f26388f) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final e0 v() {
        return this.f26391i;
    }

    public final void w(kb.h hVar, int i10) {
        aa.k.f(hVar, "source");
        if (!wa.c.f35467h || !Thread.holdsLock(this)) {
            this.f26389g.c(hVar, i10);
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Thread ");
        Thread currentThread = Thread.currentThread();
        aa.k.e(currentThread, "Thread.currentThread()");
        sb2.append(currentThread.getName());
        sb2.append(" MUST NOT hold lock on ");
        sb2.append(this);
        throw new AssertionError(sb2.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0056 A[Catch: all -> 0x004b, TryCatch #0 {all -> 0x004b, blocks: (B:10:0x003d, B:14:0x0045, B:16:0x0056, B:17:0x005b, B:24:0x004d), top: B:9:0x003d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x(u uVar, boolean z10) {
        boolean u10;
        aa.k.f(uVar, "headers");
        if (wa.c.f35467h && Thread.holdsLock(this)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Thread ");
            Thread currentThread = Thread.currentThread();
            aa.k.e(currentThread, "Thread.currentThread()");
            sb2.append(currentThread.getName());
            sb2.append(" MUST NOT hold lock on ");
            sb2.append(this);
            throw new AssertionError(sb2.toString());
        }
        synchronized (this) {
            try {
                if (this.f26388f && z10) {
                    this.f26389g.e(uVar);
                    if (z10) {
                        this.f26389g.d(true);
                    }
                    u10 = u();
                    notifyAll();
                    n9.u uVar2 = n9.u.f31761a;
                }
                this.f26388f = true;
                this.f26387e.add(uVar);
                if (z10) {
                }
                u10 = u();
                notifyAll();
                n9.u uVar22 = n9.u.f31761a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (u10) {
            return;
        }
        this.f26396n.E0(this.f26395m);
    }

    public final synchronized void y(db.b bVar) {
        aa.k.f(bVar, "errorCode");
        if (this.f26393k == null) {
            this.f26393k = bVar;
            notifyAll();
        }
    }

    public final void z(long j10) {
        this.f26384b = j10;
    }
}
