package b1;

import B2.v;
import L0.w;
import a1.C;
import a1.C0348A;
import a1.I;
import a1.m;
import a1.n;
import a1.p;
import a1.q;
import a1.r;
import a1.s;
import a1.u;
import java.io.EOFException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import org.apache.tika.pipes.PipesConfigBase;
import v0.AbstractC1341D;
import v0.C1342E;
import v0.C1371n;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* renamed from: b1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0421a implements q {

    /* renamed from: s, reason: collision with root package name */
    public static final int[] f9339s = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* renamed from: t, reason: collision with root package name */
    public static final int[] f9340t = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};

    /* renamed from: u, reason: collision with root package name */
    public static final byte[] f9341u;

    /* renamed from: v, reason: collision with root package name */
    public static final byte[] f9342v;

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f9343a;

    /* renamed from: b, reason: collision with root package name */
    public final int f9344b;

    /* renamed from: c, reason: collision with root package name */
    public final p f9345c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f9346d;

    /* renamed from: e, reason: collision with root package name */
    public long f9347e;

    /* renamed from: f, reason: collision with root package name */
    public int f9348f;

    /* renamed from: g, reason: collision with root package name */
    public int f9349g;

    /* renamed from: h, reason: collision with root package name */
    public long f9350h;

    /* renamed from: i, reason: collision with root package name */
    public int f9351i;

    /* renamed from: j, reason: collision with root package name */
    public int f9352j;

    /* renamed from: k, reason: collision with root package name */
    public long f9353k;
    public s l;
    public I m;

    /* renamed from: n, reason: collision with root package name */
    public I f9354n;

    /* renamed from: o, reason: collision with root package name */
    public C f9355o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f9356p;

    /* renamed from: q, reason: collision with root package name */
    public long f9357q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f9358r;

    static {
        String str = AbstractC1527v.f17731a;
        Charset charset = StandardCharsets.UTF_8;
        f9341u = "#!AMR\n".getBytes(charset);
        f9342v = "#!AMR-WB\n".getBytes(charset);
    }

    public C0421a(int i9) {
        this.f9344b = (i9 & 2) != 0 ? i9 | 1 : i9;
        this.f9343a = new byte[1];
        this.f9351i = -1;
        p pVar = new p();
        this.f9345c = pVar;
        this.f9354n = pVar;
    }

    @Override // a1.q
    public final void a(long j9, long j10) {
        this.f9347e = 0L;
        this.f9348f = 0;
        this.f9349g = 0;
        this.f9357q = j10;
        C c3 = this.f9355o;
        if (!(c3 instanceof C0348A)) {
            if (j9 == 0 || !(c3 instanceof m)) {
                this.f9353k = 0L;
                return;
            } else {
                this.f9353k = (Math.max(0L, j9 - ((m) c3).f8359b) * 8000000) / r7.f8362e;
                return;
            }
        }
        C0348A c0348a = (C0348A) c3;
        w wVar = c0348a.f8253b;
        long i9 = wVar.f4273a == 0 ? -9223372036854775807L : wVar.i(AbstractC1527v.b(c0348a.f8252a, j9));
        this.f9353k = i9;
        if (Math.abs(this.f9357q - i9) < 20000) {
            return;
        }
        this.f9356p = true;
        this.f9354n = this.f9345c;
    }

    public final int b(n nVar) {
        boolean z8;
        nVar.f8370f = 0;
        byte[] bArr = this.f9343a;
        nVar.t(bArr, 0, 1, false);
        byte b9 = bArr[0];
        if ((b9 & 131) > 0) {
            throw C1342E.a(null, "Invalid padding bits for frame header " + ((int) b9));
        }
        int i9 = (b9 >> 3) & 15;
        if (i9 >= 0 && i9 <= 15 && (((z8 = this.f9346d) && (i9 < 10 || i9 > 13)) || (!z8 && (i9 < 12 || i9 > 14)))) {
            return z8 ? f9340t[i9] : f9339s[i9];
        }
        StringBuilder sb = new StringBuilder("Illegal AMR ");
        sb.append(this.f9346d ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i9);
        throw C1342E.a(null, sb.toString());
    }

    public final boolean c(n nVar) {
        nVar.f8370f = 0;
        byte[] bArr = f9341u;
        byte[] bArr2 = new byte[bArr.length];
        nVar.t(bArr2, 0, bArr.length, false);
        if (Arrays.equals(bArr2, bArr)) {
            this.f9346d = false;
            nVar.k(bArr.length, false);
            return true;
        }
        nVar.f8370f = 0;
        byte[] bArr3 = f9342v;
        byte[] bArr4 = new byte[bArr3.length];
        nVar.t(bArr4, 0, bArr3.length, false);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.f9346d = true;
        nVar.k(bArr3.length, false);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0185  */
    @Override // a1.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int d(r rVar, u uVar) {
        long j9;
        int b9;
        C c3;
        int i9;
        int i10;
        int a2;
        AbstractC1506a.j(this.m);
        String str = AbstractC1527v.f17731a;
        if (((n) rVar).f8368d == 0 && !c((n) rVar)) {
            throw C1342E.a(null, "Could not find AMR header.");
        }
        if (!this.f9358r) {
            this.f9358r = true;
            boolean z8 = this.f9346d;
            String str2 = z8 ? "audio/amr-wb" : "audio/amr";
            String str3 = z8 ? "audio/amr-wb" : "audio/3gpp";
            int i11 = z8 ? 16000 : 8000;
            int i12 = z8 ? f9340t[8] : f9339s[7];
            I i13 = this.m;
            C1371n c1371n = new C1371n();
            c1371n.l = AbstractC1341D.n(str2);
            c1371n.m = AbstractC1341D.n(str3);
            c1371n.f16931n = i12;
            c1371n.f16910E = 1;
            c1371n.f16911F = i11;
            v.p(c1371n, i13);
        }
        if (this.f9349g == 0) {
            try {
                b9 = b((n) rVar);
                this.f9348f = b9;
                this.f9349g = b9;
                if (this.f9351i == -1) {
                    this.f9350h = ((n) rVar).f8368d;
                    this.f9351i = b9;
                }
                if (this.f9351i == b9) {
                    this.f9352j++;
                }
                c3 = this.f9355o;
            } catch (EOFException unused) {
                j9 = 0;
            }
            if (c3 instanceof C0348A) {
                C0348A c0348a = (C0348A) c3;
                long j10 = this.f9353k + this.f9347e + 20000;
                j9 = 0;
                long j11 = ((n) rVar).f8368d + b9;
                w wVar = c0348a.f8253b;
                int i14 = wVar.f4273a;
                if (i14 == 0 || j10 - wVar.i(i14 - 1) >= PipesConfigBase.DEFAULT_MAX_FOR_EMIT_BATCH) {
                    c0348a.a(j10, j11);
                }
                if (this.f9356p && Math.abs(this.f9357q - j10) < 20000) {
                    this.f9356p = false;
                    this.f9354n = this.m;
                }
                a2 = this.f9354n.a(rVar, this.f9349g, true);
                if (a2 != -1) {
                    int i15 = this.f9349g - a2;
                    this.f9349g = i15;
                    if (i15 <= 0) {
                        this.f9354n.b(this.f9353k + this.f9347e, 1, this.f9348f, 0, null);
                        this.f9347e += 20000;
                    }
                    i9 = 0;
                    n nVar = (n) rVar;
                    if (this.f9355o == null) {
                        int i16 = this.f9344b;
                        if ((i16 & 4) != 0) {
                            this.f9355o = new C0348A(new long[]{this.f9350h}, new long[]{j9}, -9223372036854775807L);
                        } else if ((i16 & 1) == 0 || !((i10 = this.f9351i) == -1 || i10 == this.f9348f)) {
                            this.f9355o = new a1.v(-9223372036854775807L);
                        } else if (this.f9352j >= 20 || i9 == -1) {
                            this.f9355o = new m(nVar.f8367c, this.f9350h, (int) ((i10 * 8000000) / 20000), i10, (i16 & 2) != 0);
                            this.m.getClass();
                        }
                        C c9 = this.f9355o;
                        if (c9 != null) {
                            this.l.h(c9);
                        }
                    }
                    if (i9 == -1) {
                        C c10 = this.f9355o;
                        if (c10 instanceof C0348A) {
                            ((C0348A) c10).f8254c = this.f9353k + this.f9347e;
                            this.l.h(c10);
                            this.m.getClass();
                        }
                    }
                    return i9;
                }
                i9 = -1;
                n nVar2 = (n) rVar;
                if (this.f9355o == null) {
                }
                if (i9 == -1) {
                }
                return i9;
            }
        }
        j9 = 0;
        a2 = this.f9354n.a(rVar, this.f9349g, true);
        if (a2 != -1) {
        }
        i9 = -1;
        n nVar22 = (n) rVar;
        if (this.f9355o == null) {
        }
        if (i9 == -1) {
        }
        return i9;
    }

    @Override // a1.q
    public final boolean i(r rVar) {
        return c((n) rVar);
    }

    @Override // a1.q
    public final void l(s sVar) {
        this.l = sVar;
        I w9 = sVar.w(0, 1);
        this.m = w9;
        this.f9354n = w9;
        sVar.j();
    }

    @Override // a1.q
    public final void release() {
    }
}
