package H1;

import a1.K;
import java.io.EOFException;
import v0.C1342E;
import y0.AbstractC1506a;
import y0.C1521p;

/* renamed from: H1.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0046d implements a1.q {

    /* renamed from: a, reason: collision with root package name */
    public final int f2568a;

    /* renamed from: b, reason: collision with root package name */
    public final C0047e f2569b;

    /* renamed from: c, reason: collision with root package name */
    public final C1521p f2570c;

    /* renamed from: d, reason: collision with root package name */
    public final C1521p f2571d;

    /* renamed from: e, reason: collision with root package name */
    public final K f2572e;

    /* renamed from: f, reason: collision with root package name */
    public a1.s f2573f;

    /* renamed from: g, reason: collision with root package name */
    public long f2574g;

    /* renamed from: h, reason: collision with root package name */
    public long f2575h;

    /* renamed from: i, reason: collision with root package name */
    public int f2576i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f2577j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f2578k;
    public boolean l;

    public C0046d(int i9) {
        this.f2568a = (i9 & 2) != 0 ? i9 | 1 : i9;
        this.f2569b = new C0047e(true, null, 0, "audio/mp4a-latm");
        this.f2570c = new C1521p(2048);
        this.f2576i = -1;
        this.f2575h = -1L;
        C1521p c1521p = new C1521p(10);
        this.f2571d = c1521p;
        byte[] bArr = c1521p.f17717a;
        this.f2572e = new K(bArr, bArr.length);
    }

    @Override // a1.q
    public final void a(long j9, long j10) {
        this.f2578k = false;
        this.f2569b.a();
        this.f2574g = j10;
    }

    public final int b(a1.n nVar) {
        int i9 = 0;
        while (true) {
            C1521p c1521p = this.f2571d;
            nVar.t(c1521p.f17717a, 0, 10, false);
            c1521p.J(0);
            if (c1521p.A() != 4801587) {
                break;
            }
            c1521p.K(3);
            int w9 = c1521p.w();
            i9 += w9 + 10;
            nVar.b(w9, false);
        }
        nVar.f8370f = 0;
        nVar.b(i9, false);
        if (this.f2575h == -1) {
            this.f2575h = i9;
        }
        return i9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0124 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c6  */
    @Override // a1.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(a1.r rVar, a1.u uVar) {
        a1.n nVar;
        long j9;
        int i9;
        boolean z8;
        AbstractC1506a.j(this.f2573f);
        long j10 = ((a1.n) rVar).f8367c;
        int i10 = this.f2568a;
        int i11 = i10 & 2;
        int i12 = 0;
        boolean z9 = 1;
        if (i11 != 0 || ((i10 & 1) != 0 && j10 != -1)) {
            K k2 = this.f2572e;
            C1521p c1521p = this.f2571d;
            if (!this.f2577j) {
                this.f2576i = -1;
                nVar = (a1.n) rVar;
                nVar.f8370f = 0;
                j9 = 0;
                if (nVar.f8368d == 0) {
                    b(nVar);
                }
                i9 = 0;
                while (true) {
                    try {
                        a1.n nVar2 = (a1.n) rVar;
                        if (!nVar2.t(c1521p.f17717a, i12, 2, z9)) {
                            break;
                        }
                        c1521p.J(i12);
                        if (((c1521p.D() & 65526) == 65520 ? z9 : i12) == 0) {
                            i9 = i12;
                            break;
                        }
                        if (!nVar2.t(c1521p.f17717a, i12, 4, z9)) {
                            break;
                        }
                        k2.q(14);
                        int i13 = k2.i(13);
                        if (i13 <= 6) {
                            this.f2577j = z9;
                            throw C1342E.a(null, "Malformed ADTS stream");
                        }
                        j9 += i13;
                        i9++;
                        if (i9 != 1000 && nVar2.b(i13 - 6, true)) {
                            z9 = 1;
                            i12 = 0;
                        }
                    } catch (EOFException unused) {
                    }
                }
            }
        }
        int i14 = -1;
        C1521p c1521p2 = this.f2570c;
        int read = ((a1.n) rVar).read(c1521p2.f17717a, 0, 2048);
        boolean z10 = read != i14;
        boolean z11 = this.l;
        C0047e c0047e = this.f2569b;
        if (!z11) {
            boolean z12 = (i10 & 1) != 0 && this.f2576i > 0;
            if (!z12 || c0047e.f2596s != -9223372036854775807L || z10) {
                if (z12) {
                    long j11 = c0047e.f2596s;
                    if (j11 != -9223372036854775807L) {
                        a1.s sVar = this.f2573f;
                        boolean z13 = i11 != 0;
                        int i15 = this.f2576i;
                        z8 = z10;
                        sVar.h(new a1.m(j10, this.f2575h, (int) ((i15 * 8000000) / j11), i15, z13));
                        this.l = true;
                        if (!z8) {
                            return -1;
                        }
                        c1521p2.J(0);
                        c1521p2.I(read);
                        if (!this.f2578k) {
                            c0047e.f2598u = this.f2574g;
                            this.f2578k = true;
                        }
                        c0047e.c(c1521p2);
                        return 0;
                    }
                }
                z8 = z10;
                this.f2573f.h(new a1.v(-9223372036854775807L));
                this.l = true;
                if (!z8) {
                }
            }
        }
        z8 = z10;
        if (!z8) {
        }
        nVar.f8370f = 0;
        if (i9 > 0) {
            this.f2576i = (int) (j9 / i9);
            i14 = -1;
        } else {
            i14 = -1;
            this.f2576i = -1;
        }
        this.f2577j = true;
        C1521p c1521p22 = this.f2570c;
        int read2 = ((a1.n) rVar).read(c1521p22.f17717a, 0, 2048);
        if (read2 != i14) {
        }
        boolean z112 = this.l;
        C0047e c0047e2 = this.f2569b;
        if (!z112) {
        }
        z8 = z10;
        if (!z8) {
        }
    }

    @Override // a1.q
    public final boolean i(a1.r rVar) {
        a1.n nVar = (a1.n) rVar;
        int b9 = b(nVar);
        int i9 = b9;
        int i10 = 0;
        int i11 = 0;
        do {
            C1521p c1521p = this.f2571d;
            nVar.t(c1521p.f17717a, 0, 2, false);
            c1521p.J(0);
            if ((c1521p.D() & 65526) == 65520) {
                i10++;
                if (i10 >= 4 && i11 > 188) {
                    return true;
                }
                nVar.t(c1521p.f17717a, 0, 4, false);
                K k2 = this.f2572e;
                k2.q(14);
                int i12 = k2.i(13);
                if (i12 <= 6) {
                    i9++;
                    nVar.f8370f = 0;
                    nVar.b(i9, false);
                } else {
                    nVar.b(i12 - 6, false);
                    i11 += i12;
                }
            } else {
                i9++;
                nVar.f8370f = 0;
                nVar.b(i9, false);
            }
            i10 = 0;
            i11 = 0;
        } while (i9 - b9 < 8192);
        return false;
    }

    @Override // a1.q
    public final void l(a1.s sVar) {
        this.f2573f = sVar;
        this.f2569b.d(sVar, new H(0, 1));
        sVar.j();
    }

    @Override // a1.q
    public final void release() {
    }
}
