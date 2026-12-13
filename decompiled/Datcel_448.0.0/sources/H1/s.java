package H1;

import C0.S;
import java.util.Collections;
import v0.AbstractC1341D;
import v0.C1364g;
import v0.C1371n;
import v0.C1372o;
import y0.AbstractC1506a;
import y0.AbstractC1508c;
import y0.AbstractC1527v;
import y0.C1521p;

/* loaded from: classes.dex */
public final class s implements InterfaceC0051i {

    /* renamed from: a, reason: collision with root package name */
    public final p2.b f2726a;

    /* renamed from: b, reason: collision with root package name */
    public String f2727b;

    /* renamed from: c, reason: collision with root package name */
    public a1.I f2728c;

    /* renamed from: d, reason: collision with root package name */
    public r f2729d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f2730e;
    public long l;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f2731f = new boolean[3];

    /* renamed from: g, reason: collision with root package name */
    public final S f2732g = new S(32);

    /* renamed from: h, reason: collision with root package name */
    public final S f2733h = new S(33);

    /* renamed from: i, reason: collision with root package name */
    public final S f2734i = new S(34);

    /* renamed from: j, reason: collision with root package name */
    public final S f2735j = new S(39);

    /* renamed from: k, reason: collision with root package name */
    public final S f2736k = new S(40);
    public long m = -9223372036854775807L;

    /* renamed from: n, reason: collision with root package name */
    public final C1521p f2737n = new C1521p();

    public s(p2.b bVar) {
        this.f2726a = bVar;
    }

    @Override // H1.InterfaceC0051i
    public final void a() {
        this.l = 0L;
        this.m = -9223372036854775807L;
        z0.o.a(this.f2731f);
        this.f2732g.g();
        this.f2733h.g();
        this.f2734i.g();
        this.f2735j.g();
        this.f2736k.g();
        ((D2.n) this.f2726a.f14914d).c(0);
        r rVar = this.f2729d;
        if (rVar != null) {
            rVar.f2720f = false;
            rVar.f2721g = false;
            rVar.f2722h = false;
            rVar.f2723i = false;
            rVar.f2724j = false;
        }
    }

    public final void b(int i9, int i10, long j9, long j10) {
        r rVar = this.f2729d;
        boolean z8 = this.f2730e;
        if (rVar.f2724j && rVar.f2721g) {
            rVar.m = rVar.f2717c;
            rVar.f2724j = false;
        } else if (rVar.f2722h || rVar.f2721g) {
            if (z8 && rVar.f2723i) {
                rVar.a(i9 + ((int) (j9 - rVar.f2716b)));
            }
            rVar.f2725k = rVar.f2716b;
            rVar.l = rVar.f2719e;
            rVar.m = rVar.f2717c;
            rVar.f2723i = true;
        }
        boolean z9 = this.f2730e;
        D2.n nVar = (D2.n) this.f2726a.f14914d;
        if (!z9) {
            S s5 = this.f2732g;
            s5.e(i10);
            S s9 = this.f2733h;
            s9.e(i10);
            S s10 = this.f2734i;
            s10.e(i10);
            if (s5.f712d && s9.f712d && s10.f712d) {
                String str = this.f2727b;
                int i11 = s5.f713e;
                byte[] bArr = new byte[s9.f713e + i11 + s10.f713e];
                System.arraycopy((byte[]) s5.f714f, 0, bArr, 0, i11);
                System.arraycopy((byte[]) s9.f714f, 0, bArr, s5.f713e, s9.f713e);
                System.arraycopy((byte[]) s10.f714f, 0, bArr, s5.f713e + s9.f713e, s10.f713e);
                String str2 = null;
                z0.k h9 = z0.o.h((byte[]) s9.f714f, 3, s9.f713e, null);
                z0.h hVar = h9.f17930b;
                if (hVar != null) {
                    str2 = AbstractC1508c.b(hVar.f17916a, hVar.f17917b, hVar.f17918c, hVar.f17919d, hVar.f17920e, hVar.f17921f);
                }
                C1371n c1371n = new C1371n();
                c1371n.f16920a = str;
                c1371n.l = AbstractC1341D.n("video/mp2t");
                c1371n.m = AbstractC1341D.n("video/hevc");
                c1371n.f16929j = str2;
                c1371n.f16937t = h9.f17933e;
                c1371n.f16938u = h9.f17934f;
                c1371n.f16939v = h9.f17935g;
                c1371n.f16940w = h9.f17936h;
                c1371n.f16908C = new C1364g(h9.f17939k, h9.l, h9.m, null, h9.f17931c + 8, h9.f17932d + 8);
                c1371n.f16943z = h9.f17937i;
                c1371n.f16932o = h9.f17938j;
                c1371n.f16909D = h9.f17929a + 1;
                c1371n.f16933p = Collections.singletonList(bArr);
                C1372o c1372o = new C1372o(c1371n);
                this.f2728c.c(c1372o);
                int i12 = c1372o.f16972p;
                if (i12 == -1) {
                    throw new IllegalStateException();
                }
                nVar.k(i12);
                this.f2730e = true;
            }
        }
        S s11 = this.f2735j;
        boolean e9 = s11.e(i10);
        C1521p c1521p = this.f2737n;
        if (e9) {
            c1521p.H((byte[]) s11.f714f, z0.o.m((byte[]) s11.f714f, s11.f713e));
            c1521p.K(5);
            nVar.a(j10, c1521p);
        }
        S s12 = this.f2736k;
        if (s12.e(i10)) {
            c1521p.H((byte[]) s12.f714f, z0.o.m((byte[]) s12.f714f, s12.f713e));
            c1521p.K(5);
            nVar.a(j10, c1521p);
        }
    }

    @Override // H1.InterfaceC0051i
    public final void c(C1521p c1521p) {
        int i9;
        AbstractC1506a.j(this.f2728c);
        String str = AbstractC1527v.f17731a;
        while (c1521p.a() > 0) {
            int i10 = c1521p.f17718b;
            int i11 = c1521p.f17719c;
            byte[] bArr = c1521p.f17717a;
            this.l += c1521p.a();
            this.f2728c.d(c1521p, c1521p.a(), 0);
            while (i10 < i11) {
                int b9 = z0.o.b(bArr, i10, i11, this.f2731f);
                if (b9 == i11) {
                    g(bArr, i10, i11);
                    return;
                }
                int i12 = (bArr[b9 + 3] & 126) >> 1;
                if (b9 <= 0 || bArr[b9 - 1] != 0) {
                    i9 = 3;
                } else {
                    b9--;
                    i9 = 4;
                }
                int i13 = b9;
                int i14 = i13 - i10;
                if (i14 > 0) {
                    g(bArr, i10, i13);
                }
                int i15 = i11 - i13;
                long j9 = this.l - i15;
                b(i15, i14 < 0 ? -i14 : 0, j9, this.m);
                h(i15, i12, j9, this.m);
                i10 = i13 + i9;
            }
        }
    }

    @Override // H1.InterfaceC0051i
    public final void d(a1.s sVar, H h9) {
        h9.a();
        h9.b();
        this.f2727b = h9.f2548e;
        h9.b();
        a1.I w9 = sVar.w(h9.f2547d, 2);
        this.f2728c = w9;
        this.f2729d = new r(w9);
        this.f2726a.k(sVar, h9);
    }

    @Override // H1.InterfaceC0051i
    public final void e(boolean z8) {
        AbstractC1506a.j(this.f2728c);
        String str = AbstractC1527v.f17731a;
        if (z8) {
            ((D2.n) this.f2726a.f14914d).c(0);
            b(0, 0, this.l, this.m);
            h(0, 48, this.l, this.m);
        }
    }

    @Override // H1.InterfaceC0051i
    public final void f(int i9, long j9) {
        this.m = j9;
    }

    public final void g(byte[] bArr, int i9, int i10) {
        r rVar = this.f2729d;
        if (rVar.f2720f) {
            int i11 = rVar.f2718d;
            int i12 = (i9 + 2) - i11;
            if (i12 < i10) {
                rVar.f2721g = (bArr[i12] & 128) != 0;
                rVar.f2720f = false;
            } else {
                rVar.f2718d = (i10 - i9) + i11;
            }
        }
        if (!this.f2730e) {
            this.f2732g.a(bArr, i9, i10);
            this.f2733h.a(bArr, i9, i10);
            this.f2734i.a(bArr, i9, i10);
        }
        this.f2735j.a(bArr, i9, i10);
        this.f2736k.a(bArr, i9, i10);
    }

    public final void h(int i9, int i10, long j9, long j10) {
        r rVar = this.f2729d;
        boolean z8 = this.f2730e;
        rVar.f2721g = false;
        rVar.f2722h = false;
        rVar.f2719e = j10;
        rVar.f2718d = 0;
        rVar.f2716b = j9;
        if (i10 >= 32 && i10 != 40) {
            if (rVar.f2723i && !rVar.f2724j) {
                if (z8) {
                    rVar.a(i9);
                }
                rVar.f2723i = false;
            }
            if ((32 <= i10 && i10 <= 35) || i10 == 39) {
                rVar.f2722h = !rVar.f2724j;
                rVar.f2724j = true;
            }
        }
        boolean z9 = i10 >= 16 && i10 <= 21;
        rVar.f2717c = z9;
        rVar.f2720f = z9 || i10 <= 9;
        if (!this.f2730e) {
            this.f2732g.h(i10);
            this.f2733h.h(i10);
            this.f2734i.h(i10);
        }
        this.f2735j.h(i10);
        this.f2736k.h(i10);
    }
}
