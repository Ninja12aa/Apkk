package ab;

import fb.m;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import n9.u;
import o9.t;
import va.b0;
import va.d0;
import va.p;
import va.r;
import va.v;
import va.z;

/* loaded from: classes3.dex */
public final class e implements va.e {

    /* renamed from: a, reason: collision with root package name */
    private final h f583a;

    /* renamed from: b, reason: collision with root package name */
    private final r f584b;

    /* renamed from: c, reason: collision with root package name */
    private final c f585c;

    /* renamed from: d, reason: collision with root package name */
    private final AtomicBoolean f586d;

    /* renamed from: e, reason: collision with root package name */
    private Object f587e;

    /* renamed from: f, reason: collision with root package name */
    private d f588f;

    /* renamed from: g, reason: collision with root package name */
    private f f589g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f590h;

    /* renamed from: i, reason: collision with root package name */
    private ab.c f591i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f592j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f593k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f594l;

    /* renamed from: m, reason: collision with root package name */
    private volatile boolean f595m;

    /* renamed from: n, reason: collision with root package name */
    private volatile ab.c f596n;

    /* renamed from: o, reason: collision with root package name */
    private volatile f f597o;

    /* renamed from: p, reason: collision with root package name */
    private final z f598p;

    /* renamed from: q, reason: collision with root package name */
    private final b0 f599q;

    /* renamed from: r, reason: collision with root package name */
    private final boolean f600r;

    public final class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private volatile AtomicInteger f601a;

        /* renamed from: b, reason: collision with root package name */
        private final va.f f602b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ e f603c;

        public a(e eVar, va.f fVar) {
            aa.k.f(fVar, "responseCallback");
            this.f603c = eVar;
            this.f602b = fVar;
            this.f601a = new AtomicInteger(0);
        }

        public final void a(ExecutorService executorService) {
            aa.k.f(executorService, "executorService");
            p n10 = this.f603c.j().n();
            if (wa.c.f35467h && Thread.holdsLock(n10)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Thread ");
                Thread currentThread = Thread.currentThread();
                aa.k.e(currentThread, "Thread.currentThread()");
                sb2.append(currentThread.getName());
                sb2.append(" MUST NOT hold lock on ");
                sb2.append(n10);
                throw new AssertionError(sb2.toString());
            }
            try {
                try {
                    executorService.execute(this);
                } catch (RejectedExecutionException e10) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e10);
                    this.f603c.t(interruptedIOException);
                    this.f602b.a(this.f603c, interruptedIOException);
                    this.f603c.j().n().f(this);
                }
            } catch (Throwable th) {
                this.f603c.j().n().f(this);
                throw th;
            }
        }

        public final e b() {
            return this.f603c;
        }

        public final AtomicInteger c() {
            return this.f601a;
        }

        public final String d() {
            return this.f603c.o().j().h();
        }

        public final void e(a aVar) {
            aa.k.f(aVar, "other");
            this.f601a = aVar.f601a;
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th;
            boolean z10;
            IOException e10;
            p n10;
            String str = "OkHttp " + this.f603c.u();
            Thread currentThread = Thread.currentThread();
            aa.k.e(currentThread, "currentThread");
            String name = currentThread.getName();
            currentThread.setName(str);
            try {
                this.f603c.f585c.r();
                try {
                    try {
                        z10 = true;
                    } catch (Throwable th2) {
                        this.f603c.j().n().f(this);
                        throw th2;
                    }
                } catch (IOException e11) {
                    e10 = e11;
                    z10 = false;
                } catch (Throwable th3) {
                    th = th3;
                    z10 = false;
                }
                try {
                    this.f602b.b(this.f603c, this.f603c.p());
                    n10 = this.f603c.j().n();
                } catch (IOException e12) {
                    e10 = e12;
                    if (z10) {
                        m.f27882c.g().k("Callback failure for " + this.f603c.A(), 4, e10);
                    } else {
                        this.f602b.a(this.f603c, e10);
                    }
                    n10 = this.f603c.j().n();
                    n10.f(this);
                } catch (Throwable th4) {
                    th = th4;
                    this.f603c.cancel();
                    if (!z10) {
                        IOException iOException = new IOException("canceled due to " + th);
                        n9.b.a(iOException, th);
                        this.f602b.a(this.f603c, iOException);
                    }
                    throw th;
                }
                n10.f(this);
            } finally {
                currentThread.setName(name);
            }
        }
    }

    public static final class b extends WeakReference {

        /* renamed from: a, reason: collision with root package name */
        private final Object f604a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(e eVar, Object obj) {
            super(eVar);
            aa.k.f(eVar, "referent");
            this.f604a = obj;
        }

        public final Object a() {
            return this.f604a;
        }
    }

    public static final class c extends kb.d {
        c() {
        }

        @Override // kb.d
        protected void x() {
            e.this.cancel();
        }
    }

    public e(z zVar, b0 b0Var, boolean z10) {
        aa.k.f(zVar, "client");
        aa.k.f(b0Var, "originalRequest");
        this.f598p = zVar;
        this.f599q = b0Var;
        this.f600r = z10;
        this.f583a = zVar.k().a();
        this.f584b = zVar.p().a(this);
        c cVar = new c();
        cVar.g(zVar.g(), TimeUnit.MILLISECONDS);
        u uVar = u.f31761a;
        this.f585c = cVar;
        this.f586d = new AtomicBoolean();
        this.f594l = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String A() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(r() ? "canceled " : "");
        sb2.append(this.f600r ? "web socket" : "call");
        sb2.append(" to ");
        sb2.append(u());
        return sb2.toString();
    }

    private final IOException d(IOException iOException) {
        Socket v10;
        boolean z10 = wa.c.f35467h;
        if (z10 && Thread.holdsLock(this)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Thread ");
            Thread currentThread = Thread.currentThread();
            aa.k.e(currentThread, "Thread.currentThread()");
            sb2.append(currentThread.getName());
            sb2.append(" MUST NOT hold lock on ");
            sb2.append(this);
            throw new AssertionError(sb2.toString());
        }
        f fVar = this.f589g;
        if (fVar != null) {
            if (z10 && Thread.holdsLock(fVar)) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("Thread ");
                Thread currentThread2 = Thread.currentThread();
                aa.k.e(currentThread2, "Thread.currentThread()");
                sb3.append(currentThread2.getName());
                sb3.append(" MUST NOT hold lock on ");
                sb3.append(fVar);
                throw new AssertionError(sb3.toString());
            }
            synchronized (fVar) {
                v10 = v();
            }
            if (this.f589g == null) {
                if (v10 != null) {
                    wa.c.k(v10);
                }
                this.f584b.l(this, fVar);
            } else {
                if (!(v10 == null)) {
                    throw new IllegalStateException("Check failed.".toString());
                }
            }
        }
        IOException z11 = z(iOException);
        if (iOException != null) {
            r rVar = this.f584b;
            aa.k.c(z11);
            rVar.e(this, z11);
        } else {
            this.f584b.d(this);
        }
        return z11;
    }

    private final void e() {
        this.f587e = m.f27882c.g().i("response.body().close()");
        this.f584b.f(this);
    }

    private final va.a g(v vVar) {
        SSLSocketFactory sSLSocketFactory;
        HostnameVerifier hostnameVerifier;
        va.g gVar;
        if (vVar.i()) {
            sSLSocketFactory = this.f598p.H();
            hostnameVerifier = this.f598p.t();
            gVar = this.f598p.i();
        } else {
            sSLSocketFactory = null;
            hostnameVerifier = null;
            gVar = null;
        }
        return new va.a(vVar.h(), vVar.m(), this.f598p.o(), this.f598p.G(), sSLSocketFactory, hostnameVerifier, gVar, this.f598p.C(), this.f598p.B(), this.f598p.A(), this.f598p.l(), this.f598p.D());
    }

    private final IOException z(IOException iOException) {
        if (this.f590h || !this.f585c.s()) {
            return iOException;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    @Override // va.e
    public void V(va.f fVar) {
        aa.k.f(fVar, "responseCallback");
        if (!this.f586d.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed".toString());
        }
        e();
        this.f598p.n().a(new a(this, fVar));
    }

    public final void c(f fVar) {
        aa.k.f(fVar, "connection");
        if (!wa.c.f35467h || Thread.holdsLock(fVar)) {
            if (!(this.f589g == null)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            this.f589g = fVar;
            fVar.n().add(new b(this, this.f587e));
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Thread ");
        Thread currentThread = Thread.currentThread();
        aa.k.e(currentThread, "Thread.currentThread()");
        sb2.append(currentThread.getName());
        sb2.append(" MUST hold lock on ");
        sb2.append(fVar);
        throw new AssertionError(sb2.toString());
    }

    @Override // va.e
    public void cancel() {
        if (this.f595m) {
            return;
        }
        this.f595m = true;
        ab.c cVar = this.f596n;
        if (cVar != null) {
            cVar.b();
        }
        f fVar = this.f597o;
        if (fVar != null) {
            fVar.d();
        }
        this.f584b.g(this);
    }

    @Override // va.e
    public d0 execute() {
        if (!this.f586d.compareAndSet(false, true)) {
            throw new IllegalStateException("Already Executed".toString());
        }
        this.f585c.r();
        e();
        try {
            this.f598p.n().b(this);
            return p();
        } finally {
            this.f598p.n().g(this);
        }
    }

    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public e clone() {
        return new e(this.f598p, this.f599q, this.f600r);
    }

    public final void h(b0 b0Var, boolean z10) {
        aa.k.f(b0Var, "request");
        if (!(this.f591i == null)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        synchronized (this) {
            if (!(!this.f593k)) {
                throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()".toString());
            }
            if (!(!this.f592j)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            u uVar = u.f31761a;
        }
        if (z10) {
            this.f588f = new d(this.f583a, g(b0Var.j()), this, this.f584b);
        }
    }

    public final void i(boolean z10) {
        ab.c cVar;
        synchronized (this) {
            if (!this.f594l) {
                throw new IllegalStateException("released".toString());
            }
            u uVar = u.f31761a;
        }
        if (z10 && (cVar = this.f596n) != null) {
            cVar.d();
        }
        this.f591i = null;
    }

    public final z j() {
        return this.f598p;
    }

    public final f k() {
        return this.f589g;
    }

    public final r l() {
        return this.f584b;
    }

    public final boolean m() {
        return this.f600r;
    }

    public final ab.c n() {
        return this.f591i;
    }

    public final b0 o() {
        return this.f599q;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final d0 p() {
        ArrayList arrayList = new ArrayList();
        t.s(arrayList, this.f598p.u());
        arrayList.add(new bb.j(this.f598p));
        arrayList.add(new bb.a(this.f598p.m()));
        arrayList.add(new ya.a(this.f598p.f()));
        arrayList.add(ab.a.f551a);
        if (!this.f600r) {
            t.s(arrayList, this.f598p.w());
        }
        arrayList.add(new bb.b(this.f600r));
        boolean z10 = false;
        try {
            d0 b10 = new bb.g(this, arrayList, 0, null, this.f599q, this.f598p.j(), this.f598p.E(), this.f598p.J()).b(this.f599q);
            if (r()) {
                wa.c.j(b10);
                throw new IOException("Canceled");
            }
            t(null);
            return b10;
        } catch (IOException e10) {
            try {
                IOException t10 = t(e10);
                if (t10 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Throwable");
                }
                throw t10;
            } catch (Throwable th) {
                th = th;
                z10 = true;
                if (!z10) {
                    t(null);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            if (!z10) {
            }
            throw th;
        }
    }

    public final ab.c q(bb.g gVar) {
        aa.k.f(gVar, "chain");
        synchronized (this) {
            if (!this.f594l) {
                throw new IllegalStateException("released".toString());
            }
            if (!(!this.f593k)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            if (!(!this.f592j)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            u uVar = u.f31761a;
        }
        d dVar = this.f588f;
        aa.k.c(dVar);
        ab.c cVar = new ab.c(this, this.f584b, dVar, dVar.a(this.f598p, gVar));
        this.f591i = cVar;
        this.f596n = cVar;
        synchronized (this) {
            this.f592j = true;
            this.f593k = true;
        }
        if (this.f595m) {
            throw new IOException("Canceled");
        }
        return cVar;
    }

    public boolean r() {
        return this.f595m;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0023 A[Catch: all -> 0x0019, TryCatch #0 {all -> 0x0019, blocks: (B:45:0x0014, B:12:0x0023, B:14:0x0027, B:15:0x0029, B:17:0x002d, B:21:0x0036, B:23:0x003a, B:27:0x0043, B:9:0x001d), top: B:44:0x0014 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0027 A[Catch: all -> 0x0019, TryCatch #0 {all -> 0x0019, blocks: (B:45:0x0014, B:12:0x0023, B:14:0x0027, B:15:0x0029, B:17:0x002d, B:21:0x0036, B:23:0x003a, B:27:0x0043, B:9:0x001d), top: B:44:0x0014 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final IOException s(ab.c cVar, boolean z10, boolean z11, IOException iOException) {
        boolean z12;
        boolean z13;
        aa.k.f(cVar, "exchange");
        boolean z14 = true;
        if (!aa.k.a(cVar, this.f596n)) {
            return iOException;
        }
        synchronized (this) {
            z12 = false;
            if (z10) {
                try {
                    if (!this.f592j) {
                    }
                    if (z10) {
                        this.f592j = false;
                    }
                    if (z11) {
                        this.f593k = false;
                    }
                    z13 = this.f592j;
                    boolean z15 = z13 && !this.f593k;
                    if (!z13 || this.f593k || this.f594l) {
                        z14 = false;
                    }
                    z12 = z15;
                    u uVar = u.f31761a;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!z11 || !this.f593k) {
                z14 = false;
                u uVar2 = u.f31761a;
            }
            if (z10) {
            }
            if (z11) {
            }
            z13 = this.f592j;
            if (z13) {
            }
            if (!z13) {
            }
            z14 = false;
            z12 = z15;
            u uVar22 = u.f31761a;
        }
        if (z12) {
            this.f596n = null;
            f fVar = this.f589g;
            if (fVar != null) {
                fVar.s();
            }
        }
        return z14 ? d(iOException) : iOException;
    }

    public final IOException t(IOException iOException) {
        boolean z10;
        synchronized (this) {
            try {
                z10 = false;
                if (this.f594l) {
                    this.f594l = false;
                    if (!this.f592j && !this.f593k) {
                        z10 = true;
                    }
                }
                u uVar = u.f31761a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10 ? d(iOException) : iOException;
    }

    public final String u() {
        return this.f599q.j().o();
    }

    public final Socket v() {
        f fVar = this.f589g;
        aa.k.c(fVar);
        if (wa.c.f35467h && !Thread.holdsLock(fVar)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Thread ");
            Thread currentThread = Thread.currentThread();
            aa.k.e(currentThread, "Thread.currentThread()");
            sb2.append(currentThread.getName());
            sb2.append(" MUST hold lock on ");
            sb2.append(fVar);
            throw new AssertionError(sb2.toString());
        }
        List n10 = fVar.n();
        Iterator it = n10.iterator();
        int i10 = 0;
        while (true) {
            if (!it.hasNext()) {
                i10 = -1;
                break;
            }
            if (aa.k.a((e) ((Reference) it.next()).get(), this)) {
                break;
            }
            i10++;
        }
        if (!(i10 != -1)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        n10.remove(i10);
        this.f589g = null;
        if (n10.isEmpty()) {
            fVar.C(System.nanoTime());
            if (this.f583a.c(fVar)) {
                return fVar.E();
            }
        }
        return null;
    }

    public final boolean w() {
        d dVar = this.f588f;
        aa.k.c(dVar);
        return dVar.e();
    }

    public final void x(f fVar) {
        this.f597o = fVar;
    }

    public final void y() {
        if (!(!this.f590h)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        this.f590h = true;
        this.f585c.s();
    }
}
