package Y0;

import C0.C0023p;
import android.view.Surface;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;
import v0.C1371n;
import v0.C1372o;
import v0.a0;
import y0.AbstractC1506a;
import y0.C1522q;
import y0.C1523r;

/* renamed from: Y0.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0320c implements E {

    /* renamed from: a, reason: collision with root package name */
    public final u f7654a;

    /* renamed from: b, reason: collision with root package name */
    public final z f7655b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayDeque f7656c;

    /* renamed from: d, reason: collision with root package name */
    public Surface f7657d;

    /* renamed from: e, reason: collision with root package name */
    public C1372o f7658e;

    /* renamed from: f, reason: collision with root package name */
    public long f7659f;

    /* renamed from: g, reason: collision with root package name */
    public C f7660g;

    /* renamed from: h, reason: collision with root package name */
    public Executor f7661h;

    /* renamed from: i, reason: collision with root package name */
    public t f7662i;

    public C0320c(u uVar, C1523r c1523r) {
        this.f7654a = uVar;
        uVar.l = c1523r;
        this.f7655b = new z(new R2.C(this), uVar);
        this.f7656c = new ArrayDeque();
        this.f7658e = new C1372o(new C1371n());
        this.f7659f = -9223372036854775807L;
        this.f7660g = C.f7650a;
        this.f7661h = new L1.b(1);
        this.f7662i = new C0318a();
    }

    @Override // Y0.E
    public final void a() {
        this.f7657d = null;
        this.f7654a.h(null);
    }

    @Override // Y0.E
    public final boolean b() {
        z zVar = this.f7655b;
        long j9 = zVar.f7812i;
        return j9 != -9223372036854775807L && zVar.f7811h == j9;
    }

    @Override // Y0.E
    public final void c(long j9, long j10) {
        try {
            this.f7655b.a(j9, j10);
        } catch (C0023p e9) {
            throw new D(e9, this.f7658e);
        }
    }

    @Override // Y0.E
    public final Surface d() {
        Surface surface = this.f7657d;
        AbstractC1506a.j(surface);
        return surface;
    }

    @Override // Y0.E
    public final void e(boolean z8) {
        if (z8) {
            u uVar = this.f7654a;
            y yVar = uVar.f7766b;
            yVar.m = 0L;
            yVar.f7802p = -1L;
            yVar.f7800n = -1L;
            uVar.f7772h = -9223372036854775807L;
            uVar.f7770f = -9223372036854775807L;
            uVar.f7769e = Math.min(uVar.f7769e, 1);
            uVar.f7773i = -9223372036854775807L;
        }
        z zVar = this.f7655b;
        I1.e eVar = zVar.f7809f;
        eVar.f3229a = 0;
        eVar.f3230b = -1;
        eVar.f3231c = 0;
        zVar.f7810g = -9223372036854775807L;
        zVar.f7811h = -9223372036854775807L;
        zVar.f7812i = -9223372036854775807L;
        l4.m mVar = zVar.f7808e;
        if (mVar.f() > 0) {
            AbstractC1506a.c(mVar.f() > 0);
            while (mVar.f() > 1) {
                mVar.c();
            }
            Object c3 = mVar.c();
            c3.getClass();
            zVar.f7814k = ((Long) c3).longValue();
        }
        l4.m mVar2 = zVar.f7807d;
        if (mVar2.f() > 0) {
            AbstractC1506a.c(mVar2.f() > 0);
            while (mVar2.f() > 1) {
                mVar2.c();
            }
            Object c9 = mVar2.c();
            c9.getClass();
            mVar2.a((a0) c9, 0L);
        }
        this.f7656c.clear();
    }

    @Override // Y0.E
    public final void f(List list) {
        throw new UnsupportedOperationException();
    }

    @Override // Y0.E
    public final void g() {
        this.f7654a.e();
    }

    @Override // Y0.E
    public final void h(g gVar) {
        B4.a aVar = B4.a.f437a;
        this.f7660g = gVar;
        this.f7661h = aVar;
    }

    @Override // Y0.E
    public final boolean i(long j9, h hVar) {
        this.f7656c.add(hVar);
        z zVar = this.f7655b;
        I1.e eVar = zVar.f7809f;
        int i9 = eVar.f3231c;
        long[] jArr = (long[]) eVar.f3233e;
        if (i9 == jArr.length) {
            int length = jArr.length << 1;
            if (length < 0) {
                throw new IllegalStateException();
            }
            long[] jArr2 = new long[length];
            int length2 = jArr.length;
            int i10 = eVar.f3229a;
            int i11 = length2 - i10;
            System.arraycopy(jArr, i10, jArr2, 0, i11);
            System.arraycopy((long[]) eVar.f3233e, 0, jArr2, i11, i10);
            eVar.f3229a = 0;
            eVar.f3230b = eVar.f3231c - 1;
            eVar.f3233e = jArr2;
            eVar.f3232d = length - 1;
        }
        int i12 = (eVar.f3230b + 1) & eVar.f3232d;
        eVar.f3230b = i12;
        ((long[]) eVar.f3233e)[i12] = j9;
        eVar.f3231c++;
        zVar.f7810g = j9;
        zVar.f7812i = -9223372036854775807L;
        this.f7661h.execute(new A6.m(this, 24));
        return true;
    }

    @Override // Y0.E
    public final boolean j(C1372o c1372o) {
        return true;
    }

    @Override // Y0.E
    public final void k(Surface surface, C1522q c1522q) {
        this.f7657d = surface;
        this.f7654a.h(surface);
    }

    @Override // Y0.E
    public final void l(boolean z8) {
        this.f7654a.c(z8);
    }

    @Override // Y0.E
    public final boolean m(boolean z8) {
        return this.f7654a.b(z8);
    }

    @Override // Y0.E
    public final void n(t tVar) {
        this.f7662i = tVar;
    }

    @Override // Y0.E
    public final void o() {
        this.f7654a.d();
    }

    @Override // Y0.E
    public final void p() {
        throw new UnsupportedOperationException();
    }

    @Override // Y0.E
    public final void q(C1372o c1372o, long j9, int i9, List list) {
        AbstractC1506a.i(list.isEmpty());
        int i10 = c1372o.f16977u;
        C1372o c1372o2 = this.f7658e;
        int i11 = c1372o2.f16977u;
        z zVar = this.f7655b;
        int i12 = c1372o.f16978v;
        if (i10 != i11 || i12 != c1372o2.f16978v) {
            long j10 = zVar.f7810g;
            zVar.f7807d.a(new a0(i10, i12), j10 == -9223372036854775807L ? 0L : j10 + 1);
        }
        float f9 = this.f7658e.f16981y;
        float f10 = c1372o.f16981y;
        if (f10 != f9) {
            this.f7654a.g(f10);
        }
        this.f7658e = c1372o;
        if (j9 != this.f7659f) {
            if (zVar.f7809f.f3231c == 0) {
                zVar.f7805b.f(i9);
                zVar.f7814k = j9;
            } else {
                long j11 = zVar.f7810g;
                zVar.f7808e.a(Long.valueOf(j9), j11 == -9223372036854775807L ? -4611686018427387904L : j11 + 1);
            }
            this.f7659f = j9;
        }
    }

    @Override // Y0.E
    public final void r(long j9) {
        throw new UnsupportedOperationException();
    }

    @Override // Y0.E
    public final void s() {
        z zVar = this.f7655b;
        if (zVar.f7810g == -9223372036854775807L) {
            zVar.f7810g = Long.MIN_VALUE;
            zVar.f7811h = Long.MIN_VALUE;
        }
        zVar.f7812i = zVar.f7810g;
    }

    @Override // Y0.E
    public final boolean t() {
        return true;
    }

    @Override // Y0.E
    public final void u() {
        u uVar = this.f7654a;
        if (uVar.f7769e == 0) {
            uVar.f7769e = 1;
        }
    }

    @Override // Y0.E
    public final void v(int i9) {
        y yVar = this.f7654a.f7766b;
        if (yVar.f7798j == i9) {
            return;
        }
        yVar.f7798j = i9;
        yVar.d(true);
    }

    @Override // Y0.E
    public final void w(float f9) {
        this.f7654a.i(f9);
    }

    @Override // Y0.E
    public final void release() {
    }
}
