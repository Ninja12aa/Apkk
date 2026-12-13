package S0;

import android.net.Uri;
import java.io.InterruptedIOException;
import java.util.Collections;
import java.util.Map;
import n1.C1004b;
import t1.C1263d;
import y0.AbstractC1506a;
import y0.C1510e;

/* loaded from: classes.dex */
public final class X implements W0.k {

    /* renamed from: a, reason: collision with root package name */
    public final Uri f5944a;

    /* renamed from: b, reason: collision with root package name */
    public final A0.A f5945b;

    /* renamed from: c, reason: collision with root package name */
    public final s3.k f5946c;

    /* renamed from: d, reason: collision with root package name */
    public final a0 f5947d;

    /* renamed from: e, reason: collision with root package name */
    public final C1510e f5948e;

    /* renamed from: t, reason: collision with root package name */
    public volatile boolean f5950t;

    /* renamed from: v, reason: collision with root package name */
    public long f5952v;

    /* renamed from: w, reason: collision with root package name */
    public A0.k f5953w;

    /* renamed from: x, reason: collision with root package name */
    public a1.I f5954x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f5955y;

    /* renamed from: z, reason: collision with root package name */
    public final /* synthetic */ a0 f5956z;

    /* renamed from: f, reason: collision with root package name */
    public final a1.u f5949f = new a1.u();

    /* renamed from: u, reason: collision with root package name */
    public boolean f5951u = true;

    public X(a0 a0Var, Uri uri, A0.h hVar, s3.k kVar, a0 a0Var2, C1510e c1510e) {
        this.f5956z = a0Var;
        this.f5944a = uri;
        this.f5945b = new A0.A(hVar);
        this.f5946c = kVar;
        this.f5947d = a0Var2;
        this.f5948e = c1510e;
        B.f5877b.getAndIncrement();
        this.f5953w = c(0L);
    }

    @Override // W0.k
    public final void a() {
        A0.h hVar;
        a1.q qVar;
        int i9;
        int i10 = 0;
        while (i10 == 0 && !this.f5950t) {
            try {
                long j9 = this.f5949f.f8384a;
                A0.k c3 = c(j9);
                this.f5953w = c3;
                long z8 = this.f5945b.z(c3);
                if (this.f5950t) {
                    if (i10 != 1 && this.f5946c.D() != -1) {
                        this.f5949f.f8384a = this.f5946c.D();
                    }
                    D2.e.g(this.f5945b);
                    return;
                }
                if (z8 != -1) {
                    z8 += j9;
                    a0 a0Var = this.f5956z;
                    a0Var.f5972D.post(new V(a0Var, 0));
                }
                long j10 = z8;
                this.f5956z.f5974F = C1004b.d(this.f5945b.f1a.l());
                A0.A a2 = this.f5945b;
                C1004b c1004b = this.f5956z.f5974F;
                if (c1004b == null || (i9 = c1004b.f14341f) == -1) {
                    hVar = a2;
                } else {
                    hVar = new A(a2, i9, this);
                    a0 a0Var2 = this.f5956z;
                    a0Var2.getClass();
                    a1.I D8 = a0Var2.D(new Z(0, true));
                    this.f5954x = D8;
                    D8.c(a0.d0);
                }
                this.f5946c.M(hVar, this.f5944a, this.f5945b.f1a.l(), j9, j10, this.f5947d);
                if (this.f5956z.f5974F != null && (qVar = (a1.q) this.f5946c.f16022c) != null && (qVar instanceof C1263d)) {
                    ((C1263d) qVar).f16160s = true;
                }
                if (this.f5951u) {
                    s3.k kVar = this.f5946c;
                    long j11 = this.f5952v;
                    a1.q qVar2 = (a1.q) kVar.f16022c;
                    qVar2.getClass();
                    qVar2.a(j9, j11);
                    this.f5951u = false;
                }
                while (i10 == 0 && !this.f5950t) {
                    try {
                        C1510e c1510e = this.f5948e;
                        synchronized (c1510e) {
                            while (!c1510e.f17683b) {
                                c1510e.f17682a.getClass();
                                c1510e.wait();
                            }
                        }
                        s3.k kVar2 = this.f5946c;
                        a1.u uVar = this.f5949f;
                        a1.q qVar3 = (a1.q) kVar2.f16022c;
                        qVar3.getClass();
                        a1.n nVar = (a1.n) kVar2.f16023d;
                        nVar.getClass();
                        i10 = qVar3.d(nVar, uVar);
                        long D9 = this.f5946c.D();
                        if (D9 > this.f5956z.f6004v + j9) {
                            C1510e c1510e2 = this.f5948e;
                            synchronized (c1510e2) {
                                c1510e2.f17683b = false;
                            }
                            a0 a0Var3 = this.f5956z;
                            a0Var3.f5972D.post(a0Var3.f5971C);
                            j9 = D9;
                        }
                    } catch (InterruptedException unused) {
                        throw new InterruptedIOException();
                    }
                }
                if (i10 == 1) {
                    i10 = 0;
                } else if (this.f5946c.D() != -1) {
                    this.f5949f.f8384a = this.f5946c.D();
                }
                D2.e.g(this.f5945b);
            } catch (Throwable th) {
                if (i10 != 1 && this.f5946c.D() != -1) {
                    this.f5949f.f8384a = this.f5946c.D();
                }
                D2.e.g(this.f5945b);
                throw th;
            }
        }
    }

    @Override // W0.k
    public final void b() {
        this.f5950t = true;
    }

    public final A0.k c(long j9) {
        Map map = Collections.EMPTY_MAP;
        this.f5956z.getClass();
        Map map2 = a0.f5968c0;
        Uri uri = this.f5944a;
        AbstractC1506a.k(uri, "The uri must be set.");
        return new A0.k(uri, 1, null, map2, j9, -1L, null, 6);
    }
}
