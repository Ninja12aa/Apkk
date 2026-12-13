package S0;

import android.util.Pair;
import v0.AbstractC1352O;
import v0.C1350M;
import v0.C1351N;
import v0.C1381x;
import y0.AbstractC1506a;

/* loaded from: classes.dex */
public final class F extends u0 {

    /* renamed from: A, reason: collision with root package name */
    public final C1350M f5890A;

    /* renamed from: B, reason: collision with root package name */
    public D f5891B;

    /* renamed from: C, reason: collision with root package name */
    public C f5892C;

    /* renamed from: D, reason: collision with root package name */
    public boolean f5893D;

    /* renamed from: E, reason: collision with root package name */
    public boolean f5894E;

    /* renamed from: F, reason: collision with root package name */
    public boolean f5895F;

    /* renamed from: y, reason: collision with root package name */
    public final boolean f5896y;

    /* renamed from: z, reason: collision with root package name */
    public final C1351N f5897z;

    public F(AbstractC0251a abstractC0251a, boolean z8) {
        super(abstractC0251a);
        this.f5896y = z8 && abstractC0251a.k();
        this.f5897z = new C1351N();
        this.f5890A = new C1350M();
        AbstractC1352O h9 = abstractC0251a.h();
        if (h9 == null) {
            this.f5891B = new D(new E(abstractC0251a.j()), C1351N.f16787q, D.f5886e);
        } else {
            this.f5891B = new D(h9, null, null);
            this.f5895F = true;
        }
    }

    @Override // S0.u0
    public final J C(J j9) {
        Object obj = j9.f5898a;
        Object obj2 = this.f5891B.f5888d;
        if (obj2 != null && obj2.equals(obj)) {
            obj = D.f5886e;
        }
        return j9.a(obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00cc  */
    @Override // S0.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D(AbstractC1352O abstractC1352O) {
        long j9;
        D d4;
        C c3;
        Object obj;
        Object obj2;
        J a2;
        D d7;
        if (this.f5894E) {
            D d9 = this.f5891B;
            this.f5891B = new D(abstractC1352O, d9.f5887c, d9.f5888d);
            C c9 = this.f5892C;
            if (c9 != null) {
                G(c9.f5885t);
            }
        } else if (abstractC1352O.p()) {
            if (this.f5895F) {
                D d10 = this.f5891B;
                d7 = new D(abstractC1352O, d10.f5887c, d10.f5888d);
            } else {
                d7 = new D(abstractC1352O, C1351N.f16787q, D.f5886e);
            }
            this.f5891B = d7;
        } else {
            C1351N c1351n = this.f5897z;
            abstractC1352O.n(0, c1351n);
            long j10 = c1351n.l;
            Object obj3 = c1351n.f16789a;
            C c10 = this.f5892C;
            if (c10 != null) {
                D d11 = this.f5891B;
                Object obj4 = c10.f5879a.f5898a;
                C1350M c1350m = this.f5890A;
                d11.g(obj4, c1350m);
                long j11 = c1350m.f16784e + c10.f5880b;
                this.f5891B.m(0, c1351n, 0L);
                if (j11 != c1351n.l) {
                    j9 = j11;
                    Pair i9 = abstractC1352O.i(this.f5897z, this.f5890A, 0, j9);
                    Object obj5 = i9.first;
                    long longValue = ((Long) i9.second).longValue();
                    if (this.f5895F) {
                        d4 = new D(abstractC1352O, obj3, obj5);
                    } else {
                        D d12 = this.f5891B;
                        d4 = new D(abstractC1352O, d12.f5887c, d12.f5888d);
                    }
                    this.f5891B = d4;
                    c3 = this.f5892C;
                    if (c3 != null && G(longValue)) {
                        J j12 = c3.f5879a;
                        obj = this.f5891B.f5888d;
                        obj2 = j12.f5898a;
                        if (obj != null && obj2.equals(D.f5886e)) {
                            obj2 = this.f5891B.f5888d;
                        }
                        a2 = j12.a(obj2);
                        this.f5895F = true;
                        this.f5894E = true;
                        o(this.f5891B);
                        if (a2 != null) {
                            C c11 = this.f5892C;
                            c11.getClass();
                            c11.a(a2);
                            return;
                        }
                        return;
                    }
                }
            }
            j9 = j10;
            Pair i92 = abstractC1352O.i(this.f5897z, this.f5890A, 0, j9);
            Object obj52 = i92.first;
            long longValue2 = ((Long) i92.second).longValue();
            if (this.f5895F) {
            }
            this.f5891B = d4;
            c3 = this.f5892C;
            if (c3 != null) {
                J j122 = c3.f5879a;
                obj = this.f5891B.f5888d;
                obj2 = j122.f5898a;
                if (obj != null) {
                    obj2 = this.f5891B.f5888d;
                }
                a2 = j122.a(obj2);
                this.f5895F = true;
                this.f5894E = true;
                o(this.f5891B);
                if (a2 != null) {
                }
            }
        }
        a2 = null;
        this.f5895F = true;
        this.f5894E = true;
        o(this.f5891B);
        if (a2 != null) {
        }
    }

    @Override // S0.u0
    public final void E() {
        if (this.f5896y) {
            return;
        }
        this.f5893D = true;
        B(null, this.f6181x);
    }

    @Override // S0.AbstractC0251a
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public final C b(J j9, W0.e eVar, long j10) {
        C c3 = new C(j9, eVar, j10);
        AbstractC1506a.i(c3.f5882d == null);
        AbstractC0251a abstractC0251a = this.f6181x;
        c3.f5882d = abstractC0251a;
        if (!this.f5894E) {
            this.f5892C = c3;
            if (!this.f5893D) {
                this.f5893D = true;
                B(null, abstractC0251a);
            }
            return c3;
        }
        Object obj = this.f5891B.f5888d;
        Object obj2 = j9.f5898a;
        if (obj != null && obj2.equals(D.f5886e)) {
            obj2 = this.f5891B.f5888d;
        }
        c3.a(j9.a(obj2));
        return c3;
    }

    public final boolean G(long j9) {
        C c3 = this.f5892C;
        int b9 = this.f5891B.b(c3.f5879a.f5898a);
        if (b9 == -1) {
            return false;
        }
        D d4 = this.f5891B;
        C1350M c1350m = this.f5890A;
        d4.f(b9, c1350m, false);
        long j10 = c1350m.f16783d;
        if (j10 != -9223372036854775807L && j9 >= j10) {
            j9 = Math.max(0L, j10 - 1);
        }
        c3.f5885t = j9;
        return true;
    }

    @Override // S0.AbstractC0251a
    public final void q(H h9) {
        C c3 = (C) h9;
        if (c3.f5883e != null) {
            AbstractC0251a abstractC0251a = c3.f5882d;
            abstractC0251a.getClass();
            abstractC0251a.q(c3.f5883e);
        }
        if (h9 == this.f5892C) {
            this.f5892C = null;
        }
    }

    @Override // S0.AbstractC0262l, S0.AbstractC0251a
    public final void t() {
        this.f5894E = false;
        this.f5893D = false;
        super.t();
    }

    @Override // S0.u0, S0.AbstractC0251a
    public final void w(C1381x c1381x) {
        if (this.f5895F) {
            D d4 = this.f5891B;
            this.f5891B = new D(new C0.r0(this.f5891B.f6200b, c1381x), d4.f5887c, d4.f5888d);
        } else {
            this.f5891B = new D(new E(c1381x), C1351N.f16787q, D.f5886e);
        }
        this.f6181x.w(c1381x);
    }
}
