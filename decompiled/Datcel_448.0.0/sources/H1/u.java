package H1;

import org.apache.tika.fork.ForkServer;
import v0.AbstractC1341D;
import v0.C1371n;
import v0.C1372o;
import y0.AbstractC1506a;
import y0.C1521p;

/* loaded from: classes.dex */
public final class u implements InterfaceC0051i {

    /* renamed from: a, reason: collision with root package name */
    public final C1521p f2758a;

    /* renamed from: b, reason: collision with root package name */
    public final S6.d f2759b;

    /* renamed from: c, reason: collision with root package name */
    public final String f2760c;

    /* renamed from: d, reason: collision with root package name */
    public final int f2761d;

    /* renamed from: e, reason: collision with root package name */
    public final String f2762e;

    /* renamed from: f, reason: collision with root package name */
    public a1.I f2763f;

    /* renamed from: g, reason: collision with root package name */
    public String f2764g;

    /* renamed from: h, reason: collision with root package name */
    public int f2765h = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f2766i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f2767j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f2768k;
    public long l;
    public int m;

    /* renamed from: n, reason: collision with root package name */
    public long f2769n;

    public u(String str, int i9, String str2) {
        C1521p c1521p = new C1521p(4);
        this.f2758a = c1521p;
        c1521p.f17717a[0] = -1;
        this.f2759b = new S6.d();
        this.f2769n = -9223372036854775807L;
        this.f2760c = str;
        this.f2761d = i9;
        this.f2762e = str2;
    }

    @Override // H1.InterfaceC0051i
    public final void a() {
        this.f2765h = 0;
        this.f2766i = 0;
        this.f2768k = false;
        this.f2769n = -9223372036854775807L;
    }

    @Override // H1.InterfaceC0051i
    public final void c(C1521p c1521p) {
        AbstractC1506a.j(this.f2763f);
        while (c1521p.a() > 0) {
            int i9 = this.f2765h;
            C1521p c1521p2 = this.f2758a;
            if (i9 == 0) {
                byte[] bArr = c1521p.f17717a;
                int i10 = c1521p.f17718b;
                int i11 = c1521p.f17719c;
                while (true) {
                    if (i10 >= i11) {
                        c1521p.J(i11);
                        break;
                    }
                    byte b9 = bArr[i10];
                    boolean z8 = (b9 & ForkServer.ERROR) == 255;
                    boolean z9 = this.f2768k && (b9 & 224) == 224;
                    this.f2768k = z8;
                    if (z9) {
                        c1521p.J(i10 + 1);
                        this.f2768k = false;
                        c1521p2.f17717a[1] = bArr[i10];
                        this.f2766i = 2;
                        this.f2765h = 1;
                        break;
                    }
                    i10++;
                }
            } else if (i9 == 1) {
                int min = Math.min(c1521p.a(), 4 - this.f2766i);
                c1521p.i(c1521p2.f17717a, this.f2766i, min);
                int i12 = this.f2766i + min;
                this.f2766i = i12;
                if (i12 >= 4) {
                    c1521p2.J(0);
                    int k2 = c1521p2.k();
                    S6.d dVar = this.f2759b;
                    if (dVar.a(k2)) {
                        this.m = dVar.f6297c;
                        if (!this.f2767j) {
                            this.l = (dVar.f6301g * 1000000) / dVar.f6298d;
                            C1371n c1371n = new C1371n();
                            c1371n.f16920a = this.f2764g;
                            c1371n.l = AbstractC1341D.n(this.f2762e);
                            c1371n.m = AbstractC1341D.n(dVar.f6296b);
                            c1371n.f16931n = 4096;
                            c1371n.f16910E = dVar.f6299e;
                            c1371n.f16911F = dVar.f6298d;
                            c1371n.f16923d = this.f2760c;
                            c1371n.f16925f = this.f2761d;
                            this.f2763f.c(new C1372o(c1371n));
                            this.f2767j = true;
                        }
                        c1521p2.J(0);
                        this.f2763f.d(c1521p2, 4, 0);
                        this.f2765h = 2;
                    } else {
                        this.f2766i = 0;
                        this.f2765h = 1;
                    }
                }
            } else {
                if (i9 != 2) {
                    throw new IllegalStateException();
                }
                int min2 = Math.min(c1521p.a(), this.m - this.f2766i);
                this.f2763f.d(c1521p, min2, 0);
                int i13 = this.f2766i + min2;
                this.f2766i = i13;
                if (i13 >= this.m) {
                    AbstractC1506a.i(this.f2769n != -9223372036854775807L);
                    this.f2763f.b(this.f2769n, 1, this.m, 0, null);
                    this.f2769n += this.l;
                    this.f2766i = 0;
                    this.f2765h = 0;
                }
            }
        }
    }

    @Override // H1.InterfaceC0051i
    public final void d(a1.s sVar, H h9) {
        h9.a();
        h9.b();
        this.f2764g = h9.f2548e;
        h9.b();
        this.f2763f = sVar.w(h9.f2547d, 1);
    }

    @Override // H1.InterfaceC0051i
    public final void f(int i9, long j9) {
        this.f2769n = j9;
    }

    @Override // H1.InterfaceC0051i
    public final void e(boolean z8) {
    }
}
