package H1;

import C0.S;
import android.util.Pair;
import java.util.Arrays;
import java.util.Collections;
import org.apache.tika.fork.ForkServer;
import v0.AbstractC1341D;
import v0.C1371n;
import v0.C1372o;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1521p;

/* loaded from: classes.dex */
public final class k implements InterfaceC0051i {

    /* renamed from: r, reason: collision with root package name */
    public static final double[] f2630r = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* renamed from: a, reason: collision with root package name */
    public String f2631a;

    /* renamed from: b, reason: collision with root package name */
    public a1.I f2632b;

    /* renamed from: c, reason: collision with root package name */
    public final s3.k f2633c;

    /* renamed from: d, reason: collision with root package name */
    public final String f2634d;

    /* renamed from: e, reason: collision with root package name */
    public final C1521p f2635e;

    /* renamed from: f, reason: collision with root package name */
    public final S f2636f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean[] f2637g = new boolean[4];

    /* renamed from: h, reason: collision with root package name */
    public final j f2638h;

    /* renamed from: i, reason: collision with root package name */
    public long f2639i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f2640j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f2641k;
    public long l;
    public long m;

    /* renamed from: n, reason: collision with root package name */
    public long f2642n;

    /* renamed from: o, reason: collision with root package name */
    public long f2643o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f2644p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f2645q;

    public k(s3.k kVar, String str) {
        this.f2633c = kVar;
        this.f2634d = str;
        j jVar = new j();
        jVar.f2629d = new byte[128];
        this.f2638h = jVar;
        if (kVar != null) {
            this.f2636f = new S(178);
            this.f2635e = new C1521p();
        } else {
            this.f2636f = null;
            this.f2635e = null;
        }
        this.m = -9223372036854775807L;
        this.f2643o = -9223372036854775807L;
    }

    @Override // H1.InterfaceC0051i
    public final void a() {
        z0.o.a(this.f2637g);
        j jVar = this.f2638h;
        jVar.f2626a = false;
        jVar.f2627b = 0;
        jVar.f2628c = 0;
        S s5 = this.f2636f;
        if (s5 != null) {
            s5.g();
        }
        this.f2639i = 0L;
        this.f2640j = false;
        this.m = -9223372036854775807L;
        this.f2643o = -9223372036854775807L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0200  */
    @Override // H1.InterfaceC0051i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(C1521p c1521p) {
        j jVar;
        S s5;
        boolean z8;
        long j9;
        long j10;
        boolean z9;
        boolean z10;
        long j11;
        int i9;
        float f9;
        long j12;
        float f10;
        int i10;
        char c3 = 3;
        AbstractC1506a.j(this.f2632b);
        int i11 = c1521p.f17718b;
        int i12 = c1521p.f17719c;
        byte[] bArr = c1521p.f17717a;
        this.f2639i += c1521p.a();
        boolean z11 = 0;
        this.f2632b.d(c1521p, c1521p.a(), 0);
        while (true) {
            int b9 = z0.o.b(bArr, i11, i12, this.f2637g);
            jVar = this.f2638h;
            s5 = this.f2636f;
            if (b9 == i12) {
                break;
            }
            int i13 = b9 + 3;
            int i14 = c1521p.f17717a[i13] & ForkServer.ERROR;
            int i15 = b9 - i11;
            if (!this.f2641k) {
                if (i15 > 0) {
                    jVar.a(bArr, i11, b9);
                }
                int i16 = i15 < 0 ? -i15 : z11;
                if (jVar.f2626a) {
                    int i17 = jVar.f2627b - i16;
                    jVar.f2627b = i17;
                    if (jVar.f2628c == 0 && i14 == 181) {
                        jVar.f2628c = i17;
                    } else {
                        jVar.f2626a = z11;
                        String str = this.f2631a;
                        str.getClass();
                        byte[] copyOf = Arrays.copyOf(jVar.f2629d, jVar.f2627b);
                        int i18 = copyOf[4] & ForkServer.ERROR;
                        byte b10 = copyOf[5];
                        int i19 = (i18 << 4) | ((b10 & ForkServer.ERROR) >> 4);
                        int i20 = ((b10 & 15) << 8) | (copyOf[6] & ForkServer.ERROR);
                        int i21 = (copyOf[7] & 240) >> 4;
                        if (i21 != 2) {
                            if (i21 == 3) {
                                f10 = i20 * 16;
                                i10 = i19 * 9;
                            } else if (i21 != 4) {
                                f9 = 1.0f;
                            } else {
                                f10 = i20 * 121;
                                i10 = i19 * 100;
                            }
                            f9 = f10 / i10;
                        } else {
                            f9 = (i20 * 4) / (i19 * 3);
                        }
                        C1371n c1371n = new C1371n();
                        c1371n.f16920a = str;
                        c1371n.l = AbstractC1341D.n(this.f2634d);
                        c1371n.m = AbstractC1341D.n("video/mpeg2");
                        c1371n.f16937t = i19;
                        c1371n.f16938u = i20;
                        c1371n.f16943z = f9;
                        c1371n.f16933p = Collections.singletonList(copyOf);
                        C1372o c1372o = new C1372o(c1371n);
                        int i22 = (copyOf[7] & 15) - 1;
                        if (i22 < 0 || i22 >= 8) {
                            j12 = 0;
                        } else {
                            double d4 = f2630r[i22];
                            byte b11 = copyOf[jVar.f2628c + 9];
                            int i23 = (b11 & 96) >> 5;
                            if (i23 != (b11 & 31)) {
                                d4 = ((i23 + 1.0d) / (r5 + 1)) * d4;
                            }
                            j12 = (long) (1000000.0d / d4);
                        }
                        Pair create = Pair.create(c1372o, Long.valueOf(j12));
                        this.f2632b.c((C1372o) create.first);
                        this.l = ((Long) create.second).longValue();
                        this.f2641k = true;
                    }
                } else if (i14 == 179) {
                    jVar.f2626a = true;
                }
                jVar.a(j.f2625e, 0, 3);
            }
            if (s5 != null) {
                if (i15 > 0) {
                    s5.a(bArr, i11, b9);
                    i9 = 0;
                } else {
                    i9 = -i15;
                }
                if (s5.e(i9)) {
                    int m = z0.o.m((byte[]) s5.f714f, s5.f713e);
                    String str2 = AbstractC1527v.f17731a;
                    byte[] bArr2 = (byte[]) s5.f714f;
                    C1521p c1521p2 = this.f2635e;
                    c1521p2.H(bArr2, m);
                    this.f2633c.r(this.f2643o, c1521p2);
                }
                if (i14 == 178) {
                    z8 = true;
                    if (c1521p.f17717a[b9 + 2] == 1) {
                        s5.h(i14);
                    }
                    if (i14 != 0 || i14 == 179) {
                        int i24 = i12 - b9;
                        if (this.f2645q && this.f2641k) {
                            j11 = this.f2643o;
                            if (j11 != -9223372036854775807L) {
                                j9 = -9223372036854775807L;
                                this.f2632b.b(j11, this.f2644p ? 1 : 0, ((int) (this.f2639i - this.f2642n)) - i24, i24, null);
                                if (this.f2640j || this.f2645q) {
                                    this.f2642n = this.f2639i - i24;
                                    j10 = this.m;
                                    if (j10 == j9) {
                                        long j13 = this.f2643o;
                                        j10 = j13 != j9 ? j13 + this.l : j9;
                                    }
                                    this.f2643o = j10;
                                    z9 = false;
                                    this.f2644p = false;
                                    this.m = j9;
                                    z10 = true;
                                    this.f2640j = true;
                                } else {
                                    z10 = true;
                                    z9 = false;
                                }
                                this.f2645q = i14 == 0 ? z10 : z9;
                            }
                        }
                        j9 = -9223372036854775807L;
                        if (this.f2640j) {
                        }
                        this.f2642n = this.f2639i - i24;
                        j10 = this.m;
                        if (j10 == j9) {
                        }
                        this.f2643o = j10;
                        z9 = false;
                        this.f2644p = false;
                        this.m = j9;
                        z10 = true;
                        this.f2640j = true;
                        this.f2645q = i14 == 0 ? z10 : z9;
                    } else {
                        if (i14 == 184) {
                            this.f2644p = z8;
                        }
                        z9 = false;
                    }
                    z11 = z9;
                    i11 = i13;
                    c3 = 3;
                }
            }
            z8 = true;
            if (i14 != 0) {
            }
            int i242 = i12 - b9;
            if (this.f2645q) {
                j11 = this.f2643o;
                if (j11 != -9223372036854775807L) {
                }
            }
            j9 = -9223372036854775807L;
            if (this.f2640j) {
            }
            this.f2642n = this.f2639i - i242;
            j10 = this.m;
            if (j10 == j9) {
            }
            this.f2643o = j10;
            z9 = false;
            this.f2644p = false;
            this.m = j9;
            z10 = true;
            this.f2640j = true;
            this.f2645q = i14 == 0 ? z10 : z9;
            z11 = z9;
            i11 = i13;
            c3 = 3;
        }
        if (!this.f2641k) {
            jVar.a(bArr, i11, i12);
        }
        if (s5 != null) {
            s5.a(bArr, i11, i12);
        }
    }

    @Override // H1.InterfaceC0051i
    public final void d(a1.s sVar, H h9) {
        h9.a();
        h9.b();
        this.f2631a = h9.f2548e;
        h9.b();
        this.f2632b = sVar.w(h9.f2547d, 2);
        s3.k kVar = this.f2633c;
        if (kVar != null) {
            kVar.s(sVar, h9);
        }
    }

    @Override // H1.InterfaceC0051i
    public final void e(boolean z8) {
        AbstractC1506a.j(this.f2632b);
        if (z8) {
            boolean z9 = this.f2644p;
            this.f2632b.b(this.f2643o, z9 ? 1 : 0, (int) (this.f2639i - this.f2642n), 0, null);
        }
    }

    @Override // H1.InterfaceC0051i
    public final void f(int i9, long j9) {
        this.m = j9;
    }
}
