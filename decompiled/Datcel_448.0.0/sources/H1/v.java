package H1;

import a1.K;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.pipes.PipesServer;
import org.apache.tika.utils.XMLReaderUtils;
import v0.AbstractC1341D;
import v0.C1342E;
import v0.C1371n;
import v0.C1372o;
import x4.AbstractC1451L;
import x4.i0;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1521p;

/* loaded from: classes.dex */
public final class v implements InterfaceC0051i {

    /* renamed from: e, reason: collision with root package name */
    public String f2774e;

    /* renamed from: f, reason: collision with root package name */
    public a1.I f2775f;

    /* renamed from: i, reason: collision with root package name */
    public boolean f2778i;

    /* renamed from: k, reason: collision with root package name */
    public int f2780k;
    public int l;

    /* renamed from: n, reason: collision with root package name */
    public int f2781n;

    /* renamed from: o, reason: collision with root package name */
    public int f2782o;

    /* renamed from: s, reason: collision with root package name */
    public int f2786s;

    /* renamed from: u, reason: collision with root package name */
    public boolean f2788u;

    /* renamed from: d, reason: collision with root package name */
    public int f2773d = 0;

    /* renamed from: a, reason: collision with root package name */
    public final C1521p f2770a = new C1521p(new byte[15], 2);

    /* renamed from: b, reason: collision with root package name */
    public final K f2771b = new K();

    /* renamed from: c, reason: collision with root package name */
    public final C1521p f2772c = new C1521p();

    /* renamed from: p, reason: collision with root package name */
    public final w f2783p = new w();

    /* renamed from: q, reason: collision with root package name */
    public int f2784q = -2147483647;

    /* renamed from: r, reason: collision with root package name */
    public int f2785r = -1;

    /* renamed from: t, reason: collision with root package name */
    public long f2787t = -1;

    /* renamed from: j, reason: collision with root package name */
    public boolean f2779j = true;
    public boolean m = true;

    /* renamed from: g, reason: collision with root package name */
    public double f2776g = -9.223372036854776E18d;

    /* renamed from: h, reason: collision with root package name */
    public double f2777h = -9.223372036854776E18d;

    @Override // H1.InterfaceC0051i
    public final void a() {
        this.f2773d = 0;
        this.l = 0;
        this.f2770a.G(2);
        this.f2781n = 0;
        this.f2782o = 0;
        this.f2784q = -2147483647;
        this.f2785r = -1;
        this.f2786s = 0;
        this.f2787t = -1L;
        this.f2788u = false;
        this.f2778i = false;
        this.m = true;
        this.f2779j = true;
        this.f2776g = -9.223372036854776E18d;
        this.f2777h = -9.223372036854776E18d;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0485 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x046c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0469  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x041d  */
    @Override // H1.InterfaceC0051i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(C1521p c1521p) {
        int i9;
        int i10;
        int i11;
        int i12;
        char c3;
        byte[] bArr;
        long j9;
        long j10;
        char c9;
        int i13;
        long k2;
        long j11;
        boolean z8;
        int i14;
        AbstractC1506a.j(this.f2775f);
        while (c1521p.a() > 0) {
            int i15 = this.f2773d;
            int i16 = 8;
            int i17 = 1;
            if (i15 != 0) {
                w wVar = this.f2783p;
                C1521p c1521p2 = this.f2772c;
                if (i15 == 1) {
                    int a2 = c1521p.a();
                    C1521p c1521p3 = this.f2770a;
                    int min = Math.min(a2, c1521p3.a());
                    c1521p.i(c1521p3.f17717a, c1521p3.f17718b, min);
                    c1521p3.K(min);
                    if (c1521p3.a() == 0) {
                        int i18 = c1521p3.f17719c;
                        byte[] bArr2 = c1521p3.f17717a;
                        K k8 = this.f2771b;
                        k8.p(bArr2, i18);
                        k8.f();
                        int T2 = D3.c.T(k8, 3, 8, 8);
                        wVar.f2789a = T2;
                        if (T2 != -1) {
                            AbstractC1506a.c(Math.max(Math.max(2, 8), 32) <= 63);
                            D2.e.f(D2.e.f(3L, 255L), 4294967296L);
                            if (k8.b() < 2) {
                                k2 = -1;
                            } else {
                                k2 = k8.k(2);
                                if (k2 == 3) {
                                    j11 = -1;
                                    if (k8.b() >= 8) {
                                        long k9 = k8.k(8);
                                        k2 += k9;
                                        if (k9 == 255) {
                                            if (k8.b() >= 32) {
                                                k2 += k8.k(32);
                                            }
                                        }
                                        wVar.f2790b = k2;
                                        if (k2 != j11) {
                                            if (k2 > 16) {
                                                throw C1342E.c("Contains sub-stream with an invalid packet label " + wVar.f2790b);
                                            }
                                            if (k2 == 0) {
                                                int i19 = wVar.f2789a;
                                                if (i19 == 1) {
                                                    throw C1342E.a(null, "Mpegh3daConfig packet with invalid packet label 0");
                                                }
                                                if (i19 == 2) {
                                                    throw C1342E.a(null, "Mpegh3daFrame packet with invalid packet label 0");
                                                }
                                                if (i19 == 17) {
                                                    throw C1342E.a(null, "AudioTruncation packet with invalid packet label 0");
                                                }
                                            }
                                            int T4 = D3.c.T(k8, 11, 24, 24);
                                            wVar.f2791c = T4;
                                            if (T4 != -1) {
                                                z8 = true;
                                                if (z8) {
                                                    i14 = 0;
                                                } else {
                                                    i14 = 0;
                                                    this.f2781n = 0;
                                                    this.f2782o = wVar.f2791c + i18 + this.f2782o;
                                                }
                                                if (z8) {
                                                    int i20 = c1521p3.f17719c;
                                                    if (i20 < 15) {
                                                        c1521p3.I(i20 + 1);
                                                        this.m = false;
                                                    }
                                                } else {
                                                    c1521p3.J(i14);
                                                    this.f2775f.d(c1521p3, c1521p3.f17719c, i14);
                                                    c1521p3.G(2);
                                                    c1521p2.G(wVar.f2791c);
                                                    this.m = true;
                                                    this.f2773d = 2;
                                                }
                                            }
                                        }
                                    }
                                    k2 = -1;
                                    wVar.f2790b = k2;
                                    if (k2 != j11) {
                                    }
                                }
                            }
                            j11 = -1;
                            wVar.f2790b = k2;
                            if (k2 != j11) {
                            }
                        }
                        z8 = false;
                        if (z8) {
                        }
                        if (z8) {
                        }
                    } else {
                        this.m = false;
                    }
                } else {
                    if (i15 != 2) {
                        throw new IllegalStateException();
                    }
                    int i21 = wVar.f2789a;
                    if (i21 == 1 || i21 == 17) {
                        int i22 = c1521p.f17718b;
                        int min2 = Math.min(c1521p.a(), c1521p2.a());
                        c1521p.i(c1521p2.f17717a, c1521p2.f17718b, min2);
                        c1521p2.K(min2);
                        c1521p.J(i22);
                    }
                    int min3 = Math.min(c1521p.a(), wVar.f2791c - this.f2781n);
                    this.f2775f.d(c1521p, min3, 0);
                    int i23 = this.f2781n + min3;
                    this.f2781n = i23;
                    if (i23 != wVar.f2791c) {
                        continue;
                    } else {
                        int i24 = wVar.f2789a;
                        if (i24 == 1) {
                            byte[] bArr3 = c1521p2.f17717a;
                            K k10 = new K(bArr3, bArr3.length);
                            int i25 = k10.i(8);
                            char c10 = 5;
                            int i26 = k10.i(5);
                            if (i26 != 31) {
                                switch (i26) {
                                    case 0:
                                        i11 = 96000;
                                        break;
                                    case 1:
                                        i11 = 88200;
                                        break;
                                    case 2:
                                        i11 = 64000;
                                        break;
                                    case 3:
                                        i11 = 48000;
                                        break;
                                    case 4:
                                        i11 = 44100;
                                        break;
                                    case 5:
                                        i11 = 32000;
                                        break;
                                    case 6:
                                        i11 = 24000;
                                        break;
                                    case 7:
                                        i11 = 22050;
                                        break;
                                    case 8:
                                        i11 = 16000;
                                        break;
                                    case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                                        i11 = 12000;
                                        break;
                                    case 10:
                                        i11 = 11025;
                                        break;
                                    case ModuleDescriptor.MODULE_VERSION /* 11 */:
                                        i11 = 8000;
                                        break;
                                    case 12:
                                        i11 = 7350;
                                        break;
                                    case 13:
                                    case 14:
                                    default:
                                        throw C1342E.c("Unsupported sampling rate index " + i26);
                                    case 15:
                                        i11 = 57600;
                                        break;
                                    case 16:
                                        i11 = 51200;
                                        break;
                                    case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                                        i11 = 40000;
                                        break;
                                    case 18:
                                        i11 = 38400;
                                        break;
                                    case 19:
                                        i11 = 34150;
                                        break;
                                    case XMLReaderUtils.DEFAULT_MAX_ENTITY_EXPANSIONS /* 20 */:
                                        i11 = 28800;
                                        break;
                                    case 21:
                                        i11 = 25600;
                                        break;
                                    case 22:
                                        i11 = 20000;
                                        break;
                                    case 23:
                                        i11 = 19200;
                                        break;
                                    case 24:
                                        i11 = 17075;
                                        break;
                                    case 25:
                                        i11 = 14400;
                                        break;
                                    case 26:
                                        i11 = 12800;
                                        break;
                                    case 27:
                                        i11 = 9600;
                                        break;
                                }
                            } else {
                                i11 = k10.i(24);
                            }
                            int i27 = k10.i(3);
                            if (i27 == 0) {
                                i12 = 768;
                            } else if (i27 == 1) {
                                i12 = 1024;
                            } else if (i27 == 2 || i27 == 3) {
                                i12 = 2048;
                            } else {
                                if (i27 != 4) {
                                    throw C1342E.c("Unsupported coreSbrFrameLengthIndex " + i27);
                                }
                                i12 = 4096;
                            }
                            int i28 = i12;
                            if (i27 == 0 || i27 == 1) {
                                c3 = 0;
                            } else if (i27 == 2) {
                                c3 = 2;
                            } else if (i27 == 3) {
                                c3 = 3;
                            } else {
                                if (i27 != 4) {
                                    throw C1342E.c("Unsupported coreSbrFrameLengthIndex " + i27);
                                }
                                c3 = 1;
                            }
                            k10.t(2);
                            D3.c.Y(k10);
                            int i29 = k10.i(5);
                            int i30 = 0;
                            int i31 = 0;
                            while (true) {
                                int i32 = i17;
                                int i33 = 16;
                                if (i30 < i29 + 1) {
                                    int i34 = k10.i(3);
                                    i31 = D3.c.T(k10, 5, 8, 16) + 1 + i31;
                                    if ((i34 == 0 || i34 == 2) && k10.h()) {
                                        D3.c.Y(k10);
                                    }
                                    i30++;
                                    i17 = i32;
                                } else {
                                    int T8 = D3.c.T(k10, 4, 8, 16) + 1;
                                    k10.s();
                                    int i35 = 0;
                                    while (true) {
                                        double d4 = 2.0d;
                                        if (i35 < T8) {
                                            int i36 = k10.i(2);
                                            if (i36 == 0) {
                                                c9 = c10;
                                                k10.t(3);
                                                if (k10.h()) {
                                                    k10.t(13);
                                                }
                                                if (c3 > 0) {
                                                    D3.c.X(k10);
                                                }
                                            } else if (i36 != i32) {
                                                if (i36 == 3) {
                                                    D3.c.T(k10, 4, i16, i33);
                                                    int T9 = D3.c.T(k10, 4, i16, i33);
                                                    if (k10.h()) {
                                                        D3.c.T(k10, i16, i33, 0);
                                                    }
                                                    k10.s();
                                                    if (T9 > 0) {
                                                        k10.t(T9 * 8);
                                                    }
                                                }
                                                c9 = 5;
                                            } else {
                                                k10.t(3);
                                                boolean h9 = k10.h();
                                                if (h9) {
                                                    k10.t(13);
                                                }
                                                if (h9) {
                                                    k10.s();
                                                }
                                                if (c3 > 0) {
                                                    D3.c.X(k10);
                                                    i13 = k10.i(2);
                                                } else {
                                                    i13 = 0;
                                                }
                                                if (i13 > 0) {
                                                    k10.t(6);
                                                    int i37 = k10.i(2);
                                                    k10.t(4);
                                                    c9 = 5;
                                                    if (k10.h()) {
                                                        k10.t(5);
                                                    }
                                                    if (i13 == 2 || i13 == 3) {
                                                        k10.t(6);
                                                    }
                                                    if (i37 == 2) {
                                                        k10.s();
                                                    }
                                                } else {
                                                    c9 = 5;
                                                }
                                                int floor = ((int) Math.floor(Math.log(i31 - 1) / Math.log(2.0d))) + 1;
                                                int i38 = k10.i(2);
                                                if (i38 > 0 && k10.h()) {
                                                    k10.t(floor);
                                                }
                                                if (k10.h()) {
                                                    k10.t(floor);
                                                }
                                                if (c3 == 0 && i38 == 0) {
                                                    k10.s();
                                                }
                                            }
                                            i35++;
                                            c10 = c9;
                                            i16 = 8;
                                            i33 = 16;
                                            i32 = 1;
                                        } else {
                                            if (k10.h()) {
                                                int i39 = 8;
                                                int T10 = D3.c.T(k10, 2, 4, 8) + 1;
                                                int i40 = 0;
                                                bArr = null;
                                                while (i40 < T10) {
                                                    int T11 = D3.c.T(k10, 4, i39, 16);
                                                    int T12 = D3.c.T(k10, 4, i39, 16);
                                                    if (T11 == 7) {
                                                        int i41 = k10.i(4) + 1;
                                                        k10.t(4);
                                                        byte[] bArr4 = new byte[i41];
                                                        for (int i42 = 0; i42 < i41; i42++) {
                                                            bArr4[i42] = (byte) k10.i(i39);
                                                        }
                                                        bArr = bArr4;
                                                    } else {
                                                        k10.t(T12 * i39);
                                                    }
                                                    i40++;
                                                    i39 = 8;
                                                }
                                            } else {
                                                bArr = null;
                                            }
                                            switch (i11) {
                                                case 14700:
                                                case 16000:
                                                    d4 = 3.0d;
                                                    this.f2784q = (int) (i11 * d4);
                                                    this.f2785r = (int) (i28 * d4);
                                                    j9 = this.f2787t;
                                                    j10 = wVar.f2790b;
                                                    if (j9 != j10) {
                                                        this.f2787t = j10;
                                                        String concat = i25 != -1 ? "mhm1".concat(String.format(".%02X", Integer.valueOf(i25))) : "mhm1";
                                                        i0 I8 = (bArr == null || bArr.length <= 0) ? null : AbstractC1451L.I(AbstractC1527v.f17732b, bArr);
                                                        C1371n c1371n = new C1371n();
                                                        c1371n.f16920a = this.f2774e;
                                                        c1371n.l = AbstractC1341D.n("video/mp2t");
                                                        c1371n.m = AbstractC1341D.n("audio/mhm1");
                                                        c1371n.f16911F = this.f2784q;
                                                        c1371n.f16929j = concat;
                                                        c1371n.f16933p = I8;
                                                        this.f2775f.c(new C1372o(c1371n));
                                                    }
                                                    this.f2788u = true;
                                                    break;
                                                case 22050:
                                                case 24000:
                                                    this.f2784q = (int) (i11 * d4);
                                                    this.f2785r = (int) (i28 * d4);
                                                    j9 = this.f2787t;
                                                    j10 = wVar.f2790b;
                                                    if (j9 != j10) {
                                                    }
                                                    this.f2788u = true;
                                                    break;
                                                case 29400:
                                                case 32000:
                                                case 58800:
                                                case 64000:
                                                    d4 = 1.5d;
                                                    this.f2784q = (int) (i11 * d4);
                                                    this.f2785r = (int) (i28 * d4);
                                                    j9 = this.f2787t;
                                                    j10 = wVar.f2790b;
                                                    if (j9 != j10) {
                                                    }
                                                    this.f2788u = true;
                                                    break;
                                                case 44100:
                                                case 48000:
                                                case 88200:
                                                case 96000:
                                                    d4 = 1.0d;
                                                    this.f2784q = (int) (i11 * d4);
                                                    this.f2785r = (int) (i28 * d4);
                                                    j9 = this.f2787t;
                                                    j10 = wVar.f2790b;
                                                    if (j9 != j10) {
                                                    }
                                                    this.f2788u = true;
                                                    break;
                                                default:
                                                    throw C1342E.c("Unsupported sampling rate " + i11);
                                            }
                                        }
                                    }
                                }
                            }
                        } else if (i24 == 17) {
                            byte[] bArr5 = c1521p2.f17717a;
                            K k11 = new K(bArr5, bArr5.length);
                            if (k11.h()) {
                                k11.t(2);
                                i10 = k11.i(13);
                            } else {
                                i10 = 0;
                            }
                            this.f2786s = i10;
                        } else if (i24 == 2) {
                            if (this.f2788u) {
                                this.f2779j = false;
                                i9 = 1;
                            } else {
                                i9 = 0;
                            }
                            double d7 = ((this.f2785r - this.f2786s) * 1000000.0d) / this.f2784q;
                            long round = Math.round(this.f2776g);
                            if (this.f2778i) {
                                this.f2778i = false;
                                this.f2776g = this.f2777h;
                            } else {
                                this.f2776g += d7;
                            }
                            this.f2775f.b(round, i9, this.f2782o, 0, null);
                            this.f2788u = false;
                            this.f2786s = 0;
                            this.f2782o = 0;
                        }
                        this.f2773d = 1;
                    }
                }
            } else {
                int i43 = this.f2780k;
                if ((i43 & 2) == 0) {
                    c1521p.J(c1521p.f17719c);
                } else {
                    if ((i43 & 4) == 0) {
                        while (c1521p.a() > 0) {
                            int i44 = this.l << 8;
                            this.l = i44;
                            int x8 = i44 | c1521p.x();
                            this.l = x8;
                            if ((x8 & 16777215) == 12583333) {
                                c1521p.J(c1521p.f17718b - 3);
                                this.l = 0;
                            }
                        }
                    }
                    this.f2773d = 1;
                }
            }
        }
    }

    @Override // H1.InterfaceC0051i
    public final void d(a1.s sVar, H h9) {
        h9.a();
        h9.b();
        this.f2774e = h9.f2548e;
        h9.b();
        this.f2775f = sVar.w(h9.f2547d, 1);
    }

    @Override // H1.InterfaceC0051i
    public final void f(int i9, long j9) {
        this.f2780k = i9;
        if (!this.f2779j && (this.f2782o != 0 || !this.m)) {
            this.f2778i = true;
        }
        if (j9 != -9223372036854775807L) {
            if (this.f2778i) {
                this.f2777h = j9;
            } else {
                this.f2776g = j9;
            }
        }
    }

    @Override // H1.InterfaceC0051i
    public final void e(boolean z8) {
    }
}
