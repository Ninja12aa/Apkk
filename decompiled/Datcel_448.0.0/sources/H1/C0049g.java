package H1;

import a1.AbstractC0350b;
import a1.C0349a;
import a1.K;
import java.math.RoundingMode;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.tika.fork.ForkServer;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import v0.AbstractC1341D;
import v0.C1342E;
import v0.C1371n;
import v0.C1372o;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1521p;

/* renamed from: H1.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0049g implements InterfaceC0051i {

    /* renamed from: a, reason: collision with root package name */
    public final C1521p f2603a;

    /* renamed from: c, reason: collision with root package name */
    public final String f2605c;

    /* renamed from: d, reason: collision with root package name */
    public final int f2606d;

    /* renamed from: f, reason: collision with root package name */
    public String f2608f;

    /* renamed from: g, reason: collision with root package name */
    public a1.I f2609g;

    /* renamed from: i, reason: collision with root package name */
    public int f2611i;

    /* renamed from: j, reason: collision with root package name */
    public int f2612j;

    /* renamed from: k, reason: collision with root package name */
    public long f2613k;
    public C1372o l;
    public int m;

    /* renamed from: n, reason: collision with root package name */
    public int f2614n;

    /* renamed from: h, reason: collision with root package name */
    public int f2610h = 0;

    /* renamed from: q, reason: collision with root package name */
    public long f2617q = -9223372036854775807L;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicInteger f2604b = new AtomicInteger();

    /* renamed from: o, reason: collision with root package name */
    public int f2615o = -1;

    /* renamed from: p, reason: collision with root package name */
    public int f2616p = -1;

    /* renamed from: e, reason: collision with root package name */
    public final String f2607e = "video/mp2t";

    public C0049g(String str, int i9, int i10) {
        this.f2603a = new C1521p(new byte[i10]);
        this.f2605c = str;
        this.f2606d = i9;
    }

    @Override // H1.InterfaceC0051i
    public final void a() {
        this.f2610h = 0;
        this.f2611i = 0;
        this.f2612j = 0;
        this.f2617q = -9223372036854775807L;
        this.f2604b.set(0);
    }

    public final boolean b(C1521p c1521p, byte[] bArr, int i9) {
        int min = Math.min(c1521p.a(), i9 - this.f2611i);
        c1521p.i(bArr, this.f2611i, min);
        int i10 = this.f2611i + min;
        this.f2611i = i10;
        return i10 == i9;
    }

    @Override // H1.InterfaceC0051i
    public final void c(C1521p c1521p) {
        int i9;
        boolean z8;
        int i10;
        byte b9;
        int i11;
        byte b10;
        int i12;
        byte b11;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        long j9;
        int i19;
        int i20;
        long j10;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25 = 4;
        AbstractC1506a.j(this.f2609g);
        while (c1521p.a() > 0) {
            int i26 = this.f2610h;
            int i27 = 8;
            C1521p c1521p2 = this.f2603a;
            switch (i26) {
                case 0:
                    while (c1521p.a() > 0) {
                        int i28 = this.f2612j << 8;
                        this.f2612j = i28;
                        int x8 = i28 | c1521p.x();
                        this.f2612j = x8;
                        int i29 = (x8 == 2147385345 || x8 == -25230976 || x8 == 536864768 || x8 == -14745368) ? 1 : (x8 == 1683496997 || x8 == 622876772) ? 2 : (x8 == 1078008818 || x8 == -233094848) ? 3 : (x8 == 1908687592 || x8 == -398277519) ? 4 : 0;
                        this.f2614n = i29;
                        if (i29 != 0) {
                            byte[] bArr = c1521p2.f17717a;
                            bArr[0] = (byte) ((x8 >> 24) & 255);
                            bArr[1] = (byte) ((x8 >> 16) & 255);
                            bArr[2] = (byte) ((x8 >> 8) & 255);
                            bArr[3] = (byte) (x8 & 255);
                            this.f2611i = 4;
                            this.f2612j = 0;
                            if (i29 == 3 || i29 == 4) {
                                this.f2610h = 4;
                            } else if (i29 == 1) {
                                this.f2610h = 1;
                            } else {
                                this.f2610h = 2;
                            }
                            i25 = 4;
                        }
                    }
                    i25 = 4;
                    break;
                case 1:
                    if (b(c1521p, c1521p2.f17717a, 18)) {
                        byte[] bArr2 = c1521p2.f17717a;
                        if (this.l == null) {
                            String str = this.f2608f;
                            K l = AbstractC0350b.l(bArr2);
                            l.t(60);
                            int i30 = AbstractC0350b.f8295j[l.i(6)];
                            int i31 = AbstractC0350b.f8296k[l.i(4)];
                            int i32 = l.i(5);
                            int i33 = i32 >= 29 ? -1 : (AbstractC0350b.l[i32] * PipesIterator.DEFAULT_QUEUE_SIZE) / 2;
                            l.t(10);
                            int i34 = i30 + (l.i(2) > 0 ? 1 : 0);
                            C1371n c1371n = new C1371n();
                            c1371n.f16920a = str;
                            c1371n.l = AbstractC1341D.n(this.f2607e);
                            c1371n.m = AbstractC1341D.n("audio/vnd.dts");
                            c1371n.f16927h = i33;
                            c1371n.f16910E = i34;
                            c1371n.f16911F = i31;
                            c1371n.f16934q = null;
                            c1371n.f16923d = this.f2605c;
                            c1371n.f16925f = this.f2606d;
                            C1372o c1372o = new C1372o(c1371n);
                            this.l = c1372o;
                            this.f2609g.c(c1372o);
                        }
                        byte b12 = bArr2[0];
                        if (b12 != -2) {
                            if (b12 == -1) {
                                i12 = ((bArr2[7] & 3) << 12) | ((bArr2[6] & ForkServer.ERROR) << 4);
                                b11 = bArr2[9];
                            } else if (b12 != 31) {
                                i9 = (((bArr2[5] & 3) << 12) | ((bArr2[6] & ForkServer.ERROR) << 4) | ((bArr2[7] & 240) >> 4)) + 1;
                                z8 = false;
                            } else {
                                i12 = ((bArr2[6] & 3) << 12) | ((bArr2[7] & ForkServer.ERROR) << 4);
                                b11 = bArr2[8];
                            }
                            i9 = (i12 | ((b11 & 60) >> 2)) + 1;
                            z8 = true;
                        } else {
                            i9 = (((bArr2[4] & 3) << 12) | ((bArr2[7] & ForkServer.ERROR) << 4) | ((bArr2[6] & 240) >> 4)) + 1;
                            z8 = false;
                        }
                        if (z8) {
                            i9 = (i9 * 16) / 14;
                        }
                        this.m = i9;
                        if (b12 != -2) {
                            if (b12 == -1) {
                                i10 = (bArr2[4] & 7) << 4;
                                b10 = bArr2[7];
                            } else if (b12 != 31) {
                                i10 = (bArr2[4] & 1) << 6;
                                b9 = bArr2[5];
                            } else {
                                i10 = (bArr2[5] & 7) << 4;
                                b10 = bArr2[6];
                            }
                            i11 = b10 & 60;
                            this.f2613k = D3.c.l(AbstractC1527v.S(this.l.f16950G, (((i11 >> 2) | i10) + 1) * 32));
                            c1521p2.J(0);
                            this.f2609g.d(c1521p2, 18, 0);
                            this.f2610h = 6;
                        } else {
                            i10 = (bArr2[5] & 1) << 6;
                            b9 = bArr2[4];
                        }
                        i11 = b9 & 252;
                        this.f2613k = D3.c.l(AbstractC1527v.S(this.l.f16950G, (((i11 >> 2) | i10) + 1) * 32));
                        c1521p2.J(0);
                        this.f2609g.d(c1521p2, 18, 0);
                        this.f2610h = 6;
                    }
                    i25 = 4;
                case 2:
                    if (b(c1521p, c1521p2.f17717a, 7)) {
                        K l8 = AbstractC0350b.l(c1521p2.f17717a);
                        l8.t(42);
                        this.f2615o = l8.i(l8.h() ? 12 : 8) + 1;
                        this.f2610h = 3;
                    }
                    i25 = 4;
                case 3:
                    int i35 = i25;
                    if (b(c1521p, c1521p2.f17717a, this.f2615o)) {
                        K l9 = AbstractC0350b.l(c1521p2.f17717a);
                        l9.t(40);
                        int i36 = l9.i(2);
                        if (l9.h()) {
                            i13 = 20;
                            i14 = 12;
                        } else {
                            i13 = 16;
                            i14 = 8;
                        }
                        l9.t(i14);
                        int i37 = l9.i(i13) + 1;
                        boolean h9 = l9.h();
                        if (h9) {
                            i15 = l9.i(2);
                            i16 = (l9.i(3) + 1) * 512;
                            if (l9.h()) {
                                l9.t(36);
                            }
                            int i38 = l9.i(3) + 1;
                            int i39 = l9.i(3) + 1;
                            if (i38 != 1 || i39 != 1) {
                                throw C1342E.c("Multiple audio presentations or assets not supported");
                            }
                            int i40 = i36 + 1;
                            int i41 = l9.i(i40);
                            int i42 = 0;
                            while (i42 < i40) {
                                if (((i41 >> i42) & 1) == 1) {
                                    l9.t(i27);
                                }
                                i42++;
                                i27 = 8;
                            }
                            if (l9.h()) {
                                l9.t(2);
                                int i43 = (l9.i(2) + 1) << 2;
                                int i44 = l9.i(2) + 1;
                                for (int i45 = 0; i45 < i44; i45++) {
                                    l9.t(i43);
                                }
                            }
                        } else {
                            i15 = -1;
                            i16 = 0;
                        }
                        l9.t(i13);
                        l9.t(12);
                        if (h9) {
                            if (l9.h()) {
                                l9.t(i35);
                            }
                            if (l9.h()) {
                                l9.t(24);
                            }
                            if (l9.h()) {
                                l9.u(l9.i(10) + 1);
                            }
                            l9.t(5);
                            int i46 = AbstractC0350b.m[l9.i(4)];
                            i17 = l9.i(8) + 1;
                            i18 = i46;
                        } else {
                            i17 = -1;
                            i18 = -2147483647;
                        }
                        if (h9) {
                            if (i15 == 0) {
                                i19 = 32000;
                            } else if (i15 == 1) {
                                i19 = 44100;
                            } else {
                                if (i15 != 2) {
                                    throw C1342E.a(null, "Unsupported reference clock code in DTS HD header: " + i15);
                                }
                                i19 = 48000;
                            }
                            String str2 = AbstractC1527v.f17731a;
                            j9 = AbstractC1527v.U(i16, 1000000L, i19, RoundingMode.DOWN);
                        } else {
                            j9 = -9223372036854775807L;
                        }
                        g(new C0349a("audio/vnd.dts.hd;profile=lbr", i17, i18, i37, j9));
                        this.m = i37;
                        this.f2613k = j9 == -9223372036854775807L ? 0L : j9;
                        c1521p2.J(0);
                        this.f2609g.d(c1521p2, this.f2615o, 0);
                        this.f2610h = 6;
                    }
                    i25 = 4;
                    break;
                case 4:
                    i20 = i25;
                    if (b(c1521p, c1521p2.f17717a, 6)) {
                        K l10 = AbstractC0350b.l(c1521p2.f17717a);
                        l10.t(32);
                        int u6 = AbstractC0350b.u(l10, AbstractC0350b.f8301r) + 1;
                        this.f2616p = u6;
                        int i47 = this.f2611i;
                        if (i47 > u6) {
                            int i48 = i47 - u6;
                            this.f2611i = i47 - i48;
                            c1521p.J(c1521p.f17718b - i48);
                        }
                        this.f2610h = 5;
                    }
                    i25 = i20;
                case 5:
                    if (b(c1521p, c1521p2.f17717a, this.f2616p)) {
                        byte[] bArr3 = c1521p2.f17717a;
                        AtomicInteger atomicInteger = this.f2604b;
                        i20 = i25;
                        K l11 = AbstractC0350b.l(bArr3);
                        int i49 = l11.i(32) == 1078008818 ? 1 : 0;
                        int u9 = AbstractC0350b.u(l11, AbstractC0350b.f8297n);
                        int i50 = u9 + 1;
                        if (i49 == 0) {
                            j10 = -9223372036854775807L;
                            i21 = -2147483647;
                        } else {
                            if (!l11.h()) {
                                throw C1342E.c("Only supports full channel mask-based audio presentation");
                            }
                            int i51 = u9 - 1;
                            int i52 = ((bArr3[i51] << 8) & 65535) | (bArr3[u9] & ForkServer.ERROR);
                            String str3 = AbstractC1527v.f17731a;
                            int i53 = 65535;
                            for (int i54 = 0; i54 < i51; i54++) {
                                byte b13 = bArr3[i54];
                                int i55 = (((b13 & ForkServer.ERROR) >> 4) ^ ((i53 >> 12) & 255)) & 255;
                                int[] iArr = AbstractC1527v.f17741k;
                                int i56 = (iArr[i55] ^ ((i53 << 4) & 65535)) & 65535;
                                i53 = (((i56 << 4) & 65535) ^ iArr[((b13 & 15) ^ ((i56 >> 12) & 255)) & 255]) & 65535;
                            }
                            if (i52 != i53) {
                                throw C1342E.a(null, "CRC check failed");
                            }
                            int i57 = l11.i(2);
                            if (i57 != 0) {
                                if (i57 == 1) {
                                    i23 = 480;
                                } else {
                                    if (i57 != 2) {
                                        throw C1342E.a(null, "Unsupported base duration index in DTS UHD header: " + i57);
                                    }
                                    i23 = 384;
                                }
                                i22 = 3;
                            } else {
                                i22 = 3;
                                i23 = 512;
                            }
                            int i58 = (l11.i(i22) + 1) * i23;
                            int i59 = l11.i(2);
                            if (i59 == 0) {
                                i24 = 32000;
                            } else if (i59 == 1) {
                                i24 = 44100;
                            } else {
                                if (i59 != 2) {
                                    throw C1342E.a(null, "Unsupported clock rate index in DTS UHD header: " + i59);
                                }
                                i24 = 48000;
                            }
                            if (l11.h()) {
                                l11.t(36);
                            }
                            i21 = i24 * (1 << l11.i(2));
                            j10 = AbstractC1527v.U(i58, 1000000L, i24, RoundingMode.DOWN);
                        }
                        int i60 = 0;
                        for (int i61 = 0; i61 < i49; i61++) {
                            i60 += AbstractC0350b.u(l11, AbstractC0350b.f8298o);
                        }
                        if (i49 != 0) {
                            atomicInteger.set(AbstractC0350b.u(l11, AbstractC0350b.f8299p));
                        }
                        int u10 = i60 + (atomicInteger.get() != 0 ? AbstractC0350b.u(l11, AbstractC0350b.f8300q) : 0) + i50;
                        C0349a c0349a = new C0349a("audio/vnd.dts.uhd;profile=p2", 2, i21, u10, j10);
                        if (this.f2614n == 3) {
                            g(c0349a);
                        }
                        this.m = u10;
                        this.f2613k = j10 == -9223372036854775807L ? 0L : j10;
                        c1521p2.J(0);
                        this.f2609g.d(c1521p2, this.f2616p, 0);
                        this.f2610h = 6;
                        i25 = i20;
                    } else {
                        continue;
                    }
                case 6:
                    int min = Math.min(c1521p.a(), this.m - this.f2611i);
                    this.f2609g.d(c1521p, min, 0);
                    int i62 = this.f2611i + min;
                    this.f2611i = i62;
                    if (i62 == this.m) {
                        AbstractC1506a.i(this.f2617q != -9223372036854775807L);
                        this.f2609g.b(this.f2617q, this.f2614n == i25 ? 0 : 1, this.m, 0, null);
                        this.f2617q += this.f2613k;
                        this.f2610h = 0;
                    }
                default:
                    throw new IllegalStateException();
            }
        }
    }

    @Override // H1.InterfaceC0051i
    public final void d(a1.s sVar, H h9) {
        h9.a();
        h9.b();
        this.f2608f = h9.f2548e;
        h9.b();
        this.f2609g = sVar.w(h9.f2547d, 1);
    }

    @Override // H1.InterfaceC0051i
    public final void f(int i9, long j9) {
        this.f2617q = j9;
    }

    public final void g(C0349a c0349a) {
        int i9;
        int i10 = c0349a.f8284b;
        if (i10 == -2147483647 || (i9 = c0349a.f8285c) == -1) {
            return;
        }
        C1372o c1372o = this.l;
        String str = c0349a.f8283a;
        if (c1372o != null && i9 == c1372o.f16949F && i10 == c1372o.f16950G && str.equals(c1372o.f16970n)) {
            return;
        }
        C1372o c1372o2 = this.l;
        C1371n c1371n = c1372o2 == null ? new C1371n() : c1372o2.a();
        c1371n.f16920a = this.f2608f;
        c1371n.l = AbstractC1341D.n(this.f2607e);
        c1371n.m = AbstractC1341D.n(str);
        c1371n.f16910E = i9;
        c1371n.f16911F = i10;
        c1371n.f16923d = this.f2605c;
        c1371n.f16925f = this.f2606d;
        C1372o c1372o3 = new C1372o(c1371n);
        this.l = c1372o3;
        this.f2609g.c(c1372o3);
    }

    @Override // H1.InterfaceC0051i
    public final void e(boolean z8) {
    }
}
