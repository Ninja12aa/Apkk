package B0;

import java.util.ArrayDeque;
import y0.AbstractC1506a;

/* loaded from: classes.dex */
public abstract class j implements d {

    /* renamed from: a, reason: collision with root package name */
    public final i f261a;

    /* renamed from: e, reason: collision with root package name */
    public final g[] f265e;

    /* renamed from: f, reason: collision with root package name */
    public final h[] f266f;

    /* renamed from: g, reason: collision with root package name */
    public int f267g;

    /* renamed from: h, reason: collision with root package name */
    public int f268h;

    /* renamed from: i, reason: collision with root package name */
    public g f269i;

    /* renamed from: j, reason: collision with root package name */
    public e f270j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f271k;
    public boolean l;

    /* renamed from: b, reason: collision with root package name */
    public final Object f262b = new Object();
    public long m = -9223372036854775807L;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayDeque f263c = new ArrayDeque();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayDeque f264d = new ArrayDeque();

    public j(g[] gVarArr, h[] hVarArr) {
        this.f265e = gVarArr;
        this.f267g = gVarArr.length;
        for (int i9 = 0; i9 < this.f267g; i9++) {
            this.f265e[i9] = f();
        }
        this.f266f = hVarArr;
        this.f268h = hVarArr.length;
        for (int i10 = 0; i10 < this.f268h; i10++) {
            this.f266f[i10] = g();
        }
        i iVar = new i(this);
        this.f261a = iVar;
        iVar.start();
    }

    @Override // B0.d
    public final void b(long j9) {
        boolean z8;
        synchronized (this.f262b) {
            try {
                if (this.f267g != this.f265e.length && !this.f271k) {
                    z8 = false;
                    AbstractC1506a.i(z8);
                    this.m = j9;
                }
                z8 = true;
                AbstractC1506a.i(z8);
                this.m = j9;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // B0.d
    public final Object e() {
        g gVar;
        synchronized (this.f262b) {
            try {
                e eVar = this.f270j;
                if (eVar != null) {
                    throw eVar;
                }
                AbstractC1506a.i(this.f269i == null);
                int i9 = this.f267g;
                if (i9 == 0) {
                    gVar = null;
                } else {
                    g[] gVarArr = this.f265e;
                    int i10 = i9 - 1;
                    this.f267g = i10;
                    gVar = gVarArr[i10];
                }
                this.f269i = gVar;
            } catch (Throwable th) {
                throw th;
            }
        }
        return gVar;
    }

    public abstract g f();

    @Override // B0.d
    public final void flush() {
        synchronized (this.f262b) {
            try {
                this.f271k = true;
                g gVar = this.f269i;
                if (gVar != null) {
                    gVar.A();
                    int i9 = this.f267g;
                    this.f267g = i9 + 1;
                    this.f265e[i9] = gVar;
                    this.f269i = null;
                }
                while (!this.f263c.isEmpty()) {
                    g gVar2 = (g) this.f263c.removeFirst();
                    gVar2.A();
                    int i10 = this.f267g;
                    this.f267g = i10 + 1;
                    this.f265e[i10] = gVar2;
                }
                while (!this.f264d.isEmpty()) {
                    ((h) this.f264d.removeFirst()).B();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract h g();

    public abstract e h(Throwable th);

    public abstract e i(g gVar, h hVar, boolean z8);

    public final boolean j() {
        boolean z8;
        e h9;
        synchronized (this.f262b) {
            while (!this.l) {
                try {
                    if (!this.f263c.isEmpty() && this.f268h > 0) {
                        break;
                    }
                    this.f262b.wait();
                } finally {
                }
            }
            if (this.l) {
                return false;
            }
            g gVar = (g) this.f263c.removeFirst();
            h[] hVarArr = this.f266f;
            int i9 = this.f268h - 1;
            this.f268h = i9;
            h hVar = hVarArr[i9];
            boolean z9 = this.f271k;
            this.f271k = false;
            if (gVar.p(4)) {
                hVar.i(4);
            } else {
                hVar.f258c = gVar.f255t;
                if (gVar.p(134217728)) {
                    hVar.i(134217728);
                }
                long j9 = gVar.f255t;
                synchronized (this.f262b) {
                    long j10 = this.m;
                    if (j10 != -9223372036854775807L && j9 < j10) {
                        z8 = false;
                    }
                    z8 = true;
                }
                if (!z8) {
                    hVar.f259d = true;
                }
                try {
                    h9 = i(gVar, hVar, z9);
                } catch (OutOfMemoryError e9) {
                    h9 = h(e9);
                } catch (RuntimeException e10) {
                    h9 = h(e10);
                }
                if (h9 != null) {
                    synchronized (this.f262b) {
                        this.f270j = h9;
                    }
                    return false;
                }
            }
            synchronized (this.f262b) {
                try {
                    if (this.f271k) {
                        hVar.B();
                    } else if (hVar.f259d) {
                        hVar.B();
                    } else {
                        this.f264d.addLast(hVar);
                    }
                    gVar.A();
                    int i10 = this.f267g;
                    this.f267g = i10 + 1;
                    this.f265e[i10] = gVar;
                } finally {
                }
            }
            return true;
        }
    }

    @Override // B0.d
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public final h d() {
        synchronized (this.f262b) {
            try {
                e eVar = this.f270j;
                if (eVar != null) {
                    throw eVar;
                }
                if (this.f264d.isEmpty()) {
                    return null;
                }
                return (h) this.f264d.removeFirst();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // B0.d
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public final void a(g gVar) {
        synchronized (this.f262b) {
            try {
                e eVar = this.f270j;
                if (eVar != null) {
                    throw eVar;
                }
                AbstractC1506a.c(gVar == this.f269i);
                this.f263c.addLast(gVar);
                if (!this.f263c.isEmpty() && this.f268h > 0) {
                    this.f262b.notify();
                }
                this.f269i = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void m(h hVar) {
        synchronized (this.f262b) {
            hVar.A();
            int i9 = this.f268h;
            this.f268h = i9 + 1;
            this.f266f[i9] = hVar;
            if (!this.f263c.isEmpty() && this.f268h > 0) {
                this.f262b.notify();
            }
        }
    }

    @Override // B0.d
    public final void release() {
        synchronized (this.f262b) {
            this.l = true;
            this.f262b.notify();
        }
        try {
            this.f261a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }
}
