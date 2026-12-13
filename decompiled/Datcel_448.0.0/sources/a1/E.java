package a1;

import v0.AbstractC1341D;
import v0.C1371n;
import y0.AbstractC1506a;
import y0.C1521p;

/* loaded from: classes.dex */
public final class E implements q {

    /* renamed from: a, reason: collision with root package name */
    public final int f8260a;

    /* renamed from: b, reason: collision with root package name */
    public final int f8261b;

    /* renamed from: c, reason: collision with root package name */
    public final String f8262c;

    /* renamed from: d, reason: collision with root package name */
    public int f8263d;

    /* renamed from: e, reason: collision with root package name */
    public int f8264e;

    /* renamed from: f, reason: collision with root package name */
    public s f8265f;

    /* renamed from: g, reason: collision with root package name */
    public I f8266g;

    public E(int i9, int i10, String str) {
        this.f8260a = i9;
        this.f8261b = i10;
        this.f8262c = str;
    }

    @Override // a1.q
    public final void a(long j9, long j10) {
        if (j9 == 0 || this.f8264e == 1) {
            this.f8264e = 1;
            this.f8263d = 0;
        }
    }

    @Override // a1.q
    public final int d(r rVar, u uVar) {
        int i9 = this.f8264e;
        if (i9 != 1) {
            if (i9 == 2) {
                return -1;
            }
            throw new IllegalStateException();
        }
        I i10 = this.f8266g;
        i10.getClass();
        int a2 = i10.a(rVar, 1024, true);
        if (a2 != -1) {
            this.f8263d += a2;
            return 0;
        }
        this.f8264e = 2;
        this.f8266g.b(0L, 1, this.f8263d, 0, null);
        this.f8263d = 0;
        return 0;
    }

    @Override // a1.q
    public final boolean i(r rVar) {
        int i9 = this.f8261b;
        int i10 = this.f8260a;
        AbstractC1506a.i((i10 == -1 || i9 == -1) ? false : true);
        C1521p c1521p = new C1521p(i9);
        ((n) rVar).t(c1521p.f17717a, 0, i9, false);
        return c1521p.D() == i10;
    }

    @Override // a1.q
    public final void l(s sVar) {
        this.f8265f = sVar;
        I w9 = sVar.w(1024, 4);
        this.f8266g = w9;
        C1371n c1371n = new C1371n();
        String str = this.f8262c;
        c1371n.l = AbstractC1341D.n(str);
        c1371n.m = AbstractC1341D.n(str);
        B2.v.p(c1371n, w9);
        this.f8265f.j();
        this.f8265f.h(new F());
        this.f8264e = 1;
    }

    @Override // a1.q
    public final void release() {
    }
}
