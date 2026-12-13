package v1;

import a1.n;
import java.io.EOFException;
import v0.C1342E;
import y0.AbstractC1506a;
import y0.C1521p;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public int f17059a;

    /* renamed from: b, reason: collision with root package name */
    public long f17060b;

    /* renamed from: c, reason: collision with root package name */
    public int f17061c;

    /* renamed from: d, reason: collision with root package name */
    public int f17062d;

    /* renamed from: e, reason: collision with root package name */
    public int f17063e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f17064f = new int[255];

    /* renamed from: g, reason: collision with root package name */
    public final C1521p f17065g = new C1521p(255);

    public final boolean a(n nVar, boolean z8) {
        boolean z9;
        boolean z10;
        this.f17059a = 0;
        this.f17060b = 0L;
        this.f17061c = 0;
        this.f17062d = 0;
        this.f17063e = 0;
        C1521p c1521p = this.f17065g;
        c1521p.G(27);
        try {
            z9 = nVar.t(c1521p.f17717a, 0, 27, z8);
        } catch (EOFException e9) {
            if (!z8) {
                throw e9;
            }
            z9 = false;
        }
        if (z9 && c1521p.z() == 1332176723) {
            if (c1521p.x() == 0) {
                this.f17059a = c1521p.x();
                this.f17060b = c1521p.n();
                c1521p.o();
                c1521p.o();
                c1521p.o();
                int x8 = c1521p.x();
                this.f17061c = x8;
                this.f17062d = x8 + 27;
                c1521p.G(x8);
                try {
                    z10 = nVar.t(c1521p.f17717a, 0, this.f17061c, z8);
                } catch (EOFException e10) {
                    if (!z8) {
                        throw e10;
                    }
                    z10 = false;
                }
                if (z10) {
                    for (int i9 = 0; i9 < this.f17061c; i9++) {
                        int x9 = c1521p.x();
                        this.f17064f[i9] = x9;
                        this.f17063e += x9;
                    }
                    return true;
                }
            } else if (!z8) {
                throw C1342E.c("unsupported bit stream revision");
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0046, code lost:
    
        if (r11 == (-1)) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004c, code lost:
    
        if (r10.f8368d >= r11) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0056, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
    
        if (r10.j(1) == (-1)) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(n nVar, long j9) {
        boolean z8;
        AbstractC1506a.c(nVar.f8368d == nVar.u());
        C1521p c1521p = this.f17065g;
        c1521p.G(4);
        while (true) {
            if (j9 != -1 && nVar.f8368d + 4 >= j9) {
                break;
            }
            try {
                z8 = nVar.t(c1521p.f17717a, 0, 4, true);
            } catch (EOFException unused) {
                z8 = false;
            }
            if (!z8) {
                break;
            }
            c1521p.J(0);
            if (c1521p.z() == 1332176723) {
                nVar.f8370f = 0;
                return true;
            }
            nVar.k(1, false);
        }
    }
}
