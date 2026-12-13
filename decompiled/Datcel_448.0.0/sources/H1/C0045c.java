package H1;

import org.apache.tika.fork.ForkServer;
import y0.C1521p;

/* renamed from: H1.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0045c implements a1.q {

    /* renamed from: a, reason: collision with root package name */
    public final C0044b f2565a = new C0044b(null, 0, 1, "audio/ac4");

    /* renamed from: b, reason: collision with root package name */
    public final C1521p f2566b = new C1521p(16384);

    /* renamed from: c, reason: collision with root package name */
    public boolean f2567c;

    @Override // a1.q
    public final void a(long j9, long j10) {
        this.f2567c = false;
        this.f2565a.a();
    }

    @Override // a1.q
    public final int d(a1.r rVar, a1.u uVar) {
        C1521p c1521p = this.f2566b;
        int read = ((a1.n) rVar).read(c1521p.f17717a, 0, 16384);
        if (read == -1) {
            return -1;
        }
        c1521p.J(0);
        c1521p.I(read);
        boolean z8 = this.f2567c;
        C0044b c0044b = this.f2565a;
        if (!z8) {
            c0044b.f2564o = 0L;
            this.f2567c = true;
        }
        c0044b.c(c1521p);
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0089, code lost:
    
        return false;
     */
    @Override // a1.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(a1.r rVar) {
        a1.n nVar;
        int i9;
        C1521p c1521p = new C1521p(10);
        int i10 = 0;
        while (true) {
            nVar = (a1.n) rVar;
            nVar.t(c1521p.f17717a, 0, 10, false);
            c1521p.J(0);
            if (c1521p.A() != 4801587) {
                break;
            }
            c1521p.K(3);
            int w9 = c1521p.w();
            i10 += w9 + 10;
            nVar.b(w9, false);
        }
        nVar.f8370f = 0;
        nVar.b(i10, false);
        int i11 = 0;
        int i12 = i10;
        while (true) {
            int i13 = 7;
            nVar.t(c1521p.f17717a, 0, 7, false);
            c1521p.J(0);
            int D8 = c1521p.D();
            if (D8 == 44096 || D8 == 44097) {
                i11++;
                if (i11 >= 4) {
                    return true;
                }
                byte[] bArr = c1521p.f17717a;
                if (bArr.length < 7) {
                    i9 = -1;
                } else {
                    int i14 = ((bArr[2] & ForkServer.ERROR) << 8) | (bArr[3] & ForkServer.ERROR);
                    if (i14 == 65535) {
                        i14 = ((bArr[4] & ForkServer.ERROR) << 16) | ((bArr[5] & ForkServer.ERROR) << 8) | (bArr[6] & ForkServer.ERROR);
                    } else {
                        i13 = 4;
                    }
                    if (D8 == 44097) {
                        i13 += 2;
                    }
                    i9 = i14 + i13;
                }
                if (i9 == -1) {
                    break;
                }
                nVar.b(i9 - 7, false);
            } else {
                nVar.f8370f = 0;
                i12++;
                if (i12 - i10 >= 8192) {
                    break;
                }
                nVar.b(i12, false);
                i11 = 0;
            }
        }
    }

    @Override // a1.q
    public final void l(a1.s sVar) {
        this.f2565a.d(sVar, new H(0, 1));
        sVar.j();
        sVar.h(new a1.v(-9223372036854775807L));
    }

    @Override // a1.q
    public final void release() {
    }
}
