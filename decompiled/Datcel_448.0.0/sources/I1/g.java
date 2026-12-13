package I1;

import a1.n;
import u7.AbstractC1330t;
import v0.C1342E;
import y0.AbstractC1506a;
import y0.C1521p;

/* loaded from: classes.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f3236a = {0, 0, 0, 0, 16, 0, Byte.MIN_VALUE, 0, 0, -86, 0, 56, -101, 113};

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f3237b = {0, 0, 33, 7, -45, 17, -122, 68, -56, -63, -54, 0, 0, 0};

    public static boolean a(n nVar) {
        C1521p c1521p = new C1521p(8);
        int i9 = f.b(nVar, c1521p).f3234a;
        if (i9 != 1380533830 && i9 != 1380333108) {
            return false;
        }
        nVar.t(c1521p.f17717a, 0, 4, false);
        c1521p.J(0);
        int k2 = c1521p.k();
        if (k2 == 1463899717) {
            return true;
        }
        AbstractC1506a.m("WavHeaderReader", "Unsupported form type: " + k2);
        return false;
    }

    public static f b(int i9, n nVar, C1521p c1521p) {
        f b9 = f.b(nVar, c1521p);
        while (true) {
            int i10 = b9.f3234a;
            if (i10 == i9) {
                return b9;
            }
            AbstractC1330t.i("Ignoring unknown WAV chunk: ", i10, "WavHeaderReader");
            long j9 = b9.f3235b;
            long j10 = 8 + j9;
            if (j9 % 2 != 0) {
                j10 = 9 + j9;
            }
            if (j10 > 2147483647L) {
                throw C1342E.c("Chunk is too large (~2GB+) to skip; id: " + i10);
            }
            nVar.k((int) j10, false);
            b9 = f.b(nVar, c1521p);
        }
    }
}
