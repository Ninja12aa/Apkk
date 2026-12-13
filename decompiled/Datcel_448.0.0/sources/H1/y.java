package H1;

import a1.C0354f;
import a1.C0356h;
import a1.C0358j;
import a1.InterfaceC0357i;
import a1.InterfaceC0359k;
import org.apache.tika.fork.ForkServer;
import y0.AbstractC1506a;

/* loaded from: classes.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public final C0354f f2803a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0359k f2804b;

    /* renamed from: c, reason: collision with root package name */
    public C0356h f2805c;

    /* renamed from: d, reason: collision with root package name */
    public final int f2806d;

    public y(InterfaceC0357i interfaceC0357i, InterfaceC0359k interfaceC0359k, long j9, long j10, long j11, long j12, long j13, int i9) {
        this.f2804b = interfaceC0359k;
        this.f2806d = i9;
        this.f2803a = new C0354f(interfaceC0357i, j9, j10, j11, j12, j13);
    }

    public static int a(byte[] bArr, int i9) {
        return (bArr[i9 + 3] & ForkServer.ERROR) | ((bArr[i9] & ForkServer.ERROR) << 24) | ((bArr[i9 + 1] & ForkServer.ERROR) << 16) | ((bArr[i9 + 2] & ForkServer.ERROR) << 8);
    }

    public static int c(a1.n nVar, long j9, a1.u uVar) {
        if (j9 == nVar.f8368d) {
            return 0;
        }
        uVar.f8384a = j9;
        return 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ca, code lost:
    
        return c(r30, r8, r31);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(a1.n nVar, a1.u uVar) {
        while (true) {
            C0356h c0356h = this.f2805c;
            AbstractC1506a.j(c0356h);
            long j9 = c0356h.f8345f;
            long j10 = c0356h.f8346g;
            long j11 = c0356h.f8347h;
            long j12 = j10 - j9;
            long j13 = this.f2806d;
            InterfaceC0359k interfaceC0359k = this.f2804b;
            if (j12 <= j13) {
                this.f2805c = null;
                interfaceC0359k.E();
                return c(nVar, j9, uVar);
            }
            long j14 = j11 - nVar.f8368d;
            if (j14 < 0 || j14 > 262144) {
                break;
            }
            nVar.k((int) j14, false);
            nVar.f8370f = 0;
            C0358j u6 = interfaceC0359k.u(nVar, c0356h.f8341b);
            int i9 = u6.f8349a;
            if (i9 == -3) {
                this.f2805c = null;
                interfaceC0359k.E();
                return c(nVar, j11, uVar);
            }
            long j15 = u6.f8350b;
            long j16 = u6.f8351c;
            if (i9 == -2) {
                c0356h.f8343d = j15;
                c0356h.f8345f = j16;
                c0356h.f8347h = C0356h.a(c0356h.f8341b, j15, c0356h.f8344e, j16, c0356h.f8346g, c0356h.f8342c);
            } else {
                if (i9 != -1) {
                    if (i9 != 0) {
                        throw new IllegalStateException("Invalid case");
                    }
                    long j17 = j16 - nVar.f8368d;
                    if (j17 >= 0 && j17 <= 262144) {
                        nVar.k((int) j17, false);
                    }
                    this.f2805c = null;
                    interfaceC0359k.E();
                    return c(nVar, j16, uVar);
                }
                c0356h.f8344e = j15;
                c0356h.f8346g = j16;
                c0356h.f8347h = C0356h.a(c0356h.f8341b, c0356h.f8343d, j15, c0356h.f8345f, j16, c0356h.f8342c);
            }
        }
    }

    public final void d(long j9) {
        C0356h c0356h = this.f2805c;
        if (c0356h == null || c0356h.f8340a != j9) {
            C0354f c0354f = this.f2803a;
            this.f2805c = new C0356h(j9, c0354f.f8333a.a(j9), c0354f.f8335c, c0354f.f8336d, c0354f.f8337e, c0354f.f8338f);
        }
    }
}
