package H1;

import a1.AbstractC0350b;
import org.apache.tika.fork.ForkServer;
import y0.C1521p;

/* renamed from: H1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0043a implements a1.q {

    /* renamed from: a, reason: collision with root package name */
    public final C0044b f2549a = new C0044b("audio/ac3");

    /* renamed from: b, reason: collision with root package name */
    public final C1521p f2550b = new C1521p(2786);

    /* renamed from: c, reason: collision with root package name */
    public boolean f2551c;

    @Override // a1.q
    public final void a(long j9, long j10) {
        this.f2551c = false;
        this.f2549a.a();
    }

    @Override // a1.q
    public final int d(a1.r rVar, a1.u uVar) {
        C1521p c1521p = this.f2550b;
        int read = ((a1.n) rVar).read(c1521p.f17717a, 0, 2786);
        if (read == -1) {
            return -1;
        }
        c1521p.J(0);
        c1521p.I(read);
        boolean z8 = this.f2551c;
        C0044b c0044b = this.f2549a;
        if (!z8) {
            c0044b.f2564o = 0L;
            this.f2551c = true;
        }
        c0044b.c(c1521p);
        return 0;
    }

    @Override // a1.q
    public final boolean i(a1.r rVar) {
        a1.n nVar;
        int h9;
        C1521p c1521p = new C1521p(10);
        int i9 = 0;
        while (true) {
            nVar = (a1.n) rVar;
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
        int i10 = 0;
        int i11 = i9;
        while (true) {
            nVar.t(c1521p.f17717a, 0, 6, false);
            c1521p.J(0);
            if (c1521p.D() != 2935) {
                nVar.f8370f = 0;
                i11++;
                if (i11 - i9 >= 8192) {
                    break;
                }
                nVar.b(i11, false);
                i10 = 0;
            } else {
                i10++;
                if (i10 >= 4) {
                    return true;
                }
                byte[] bArr = c1521p.f17717a;
                if (bArr.length < 6) {
                    h9 = -1;
                } else if (((bArr[5] & 248) >> 3) > 10) {
                    h9 = ((((bArr[2] & 7) << 8) | (bArr[3] & ForkServer.ERROR)) + 1) * 2;
                } else {
                    byte b9 = bArr[4];
                    h9 = AbstractC0350b.h((b9 & 192) >> 6, b9 & 63);
                }
                if (h9 == -1) {
                    break;
                }
                nVar.b(h9 - 6, false);
            }
        }
        return false;
    }

    @Override // a1.q
    public final void l(a1.s sVar) {
        this.f2549a.d(sVar, new H(0, 1));
        sVar.j();
        sVar.h(new a1.v(-9223372036854775807L));
    }

    @Override // a1.q
    public final void release() {
    }
}
