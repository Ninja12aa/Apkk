package P0;

import O0.C0198i;
import O0.l;
import a1.I;
import a1.K;
import a1.s;
import v0.C1342E;
import x4.AbstractC1456Q;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1521p;

/* loaded from: classes.dex */
public final class f implements i {

    /* renamed from: a, reason: collision with root package name */
    public final l f5255a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5256b;

    /* renamed from: c, reason: collision with root package name */
    public I f5257c;

    /* renamed from: d, reason: collision with root package name */
    public long f5258d;

    /* renamed from: e, reason: collision with root package name */
    public int f5259e;

    /* renamed from: f, reason: collision with root package name */
    public int f5260f;

    /* renamed from: g, reason: collision with root package name */
    public long f5261g;

    /* renamed from: h, reason: collision with root package name */
    public long f5262h;

    public f(l lVar) {
        this.f5255a = lVar;
        try {
            this.f5256b = e(lVar.f4886d);
            this.f5258d = -9223372036854775807L;
            this.f5259e = -1;
            this.f5260f = 0;
            this.f5261g = 0L;
            this.f5262h = -9223372036854775807L;
        } catch (C1342E e9) {
            throw new IllegalArgumentException(e9);
        }
    }

    public static int e(AbstractC1456Q abstractC1456Q) {
        String str = (String) abstractC1456Q.get("config");
        int i9 = 0;
        i9 = 0;
        if (str != null && str.length() % 2 == 0) {
            byte[] s5 = AbstractC1527v.s(str);
            K k2 = new K(s5, s5.length);
            int i10 = k2.i(1);
            if (i10 != 0) {
                throw new C1342E(h.e.i(i10, "unsupported audio mux version: "), null, true, 0);
            }
            AbstractC1506a.b("Only supports allStreamsSameTimeFraming.", k2.i(1) == 1);
            int i11 = k2.i(6);
            AbstractC1506a.b("Only suppors one program.", k2.i(4) == 0);
            AbstractC1506a.b("Only suppors one layer.", k2.i(3) == 0);
            i9 = i11;
        }
        return i9 + 1;
    }

    @Override // P0.i
    public final void a(long j9, long j10) {
        this.f5258d = j9;
        this.f5260f = 0;
        this.f5261g = j10;
    }

    @Override // P0.i
    public final void b(long j9) {
        AbstractC1506a.i(this.f5258d == -9223372036854775807L);
        this.f5258d = j9;
    }

    @Override // P0.i
    public final void c(C1521p c1521p, long j9, int i9, boolean z8) {
        AbstractC1506a.j(this.f5257c);
        int a2 = C0198i.a(this.f5259e);
        if (this.f5260f > 0 && a2 < i9) {
            I i10 = this.f5257c;
            i10.getClass();
            i10.b(this.f5262h, 1, this.f5260f, 0, null);
            this.f5260f = 0;
            this.f5262h = -9223372036854775807L;
        }
        for (int i11 = 0; i11 < this.f5256b; i11++) {
            int i12 = 0;
            while (c1521p.f17718b < c1521p.f17719c) {
                int x8 = c1521p.x();
                i12 += x8;
                if (x8 != 255) {
                    break;
                }
            }
            this.f5257c.d(c1521p, i12, 0);
            this.f5260f += i12;
        }
        this.f5262h = E2.e.L(this.f5261g, j9, this.f5258d, this.f5255a.f4884b);
        if (z8) {
            I i13 = this.f5257c;
            i13.getClass();
            i13.b(this.f5262h, 1, this.f5260f, 0, null);
            this.f5260f = 0;
            this.f5262h = -9223372036854775807L;
        }
        this.f5259e = i9;
    }

    @Override // P0.i
    public final void d(s sVar, int i9) {
        I w9 = sVar.w(i9, 2);
        this.f5257c = w9;
        String str = AbstractC1527v.f17731a;
        w9.c(this.f5255a.f4885c);
    }
}
