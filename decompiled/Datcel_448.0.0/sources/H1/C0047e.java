package H1;

import a1.AbstractC0350b;
import a1.C0349a;
import a1.K;
import java.util.Arrays;
import java.util.Collections;
import org.apache.tika.fork.ForkServer;
import v0.AbstractC1341D;
import v0.C1371n;
import v0.C1372o;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1521p;

/* renamed from: H1.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0047e implements InterfaceC0051i {

    /* renamed from: x, reason: collision with root package name */
    public static final byte[] f2579x = {73, 68, 51};

    /* renamed from: a, reason: collision with root package name */
    public final boolean f2580a;

    /* renamed from: d, reason: collision with root package name */
    public final String f2583d;

    /* renamed from: e, reason: collision with root package name */
    public final int f2584e;

    /* renamed from: f, reason: collision with root package name */
    public final String f2585f;

    /* renamed from: g, reason: collision with root package name */
    public String f2586g;

    /* renamed from: h, reason: collision with root package name */
    public a1.I f2587h;

    /* renamed from: i, reason: collision with root package name */
    public a1.I f2588i;
    public boolean m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f2591n;

    /* renamed from: q, reason: collision with root package name */
    public int f2594q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f2595r;

    /* renamed from: t, reason: collision with root package name */
    public int f2597t;

    /* renamed from: v, reason: collision with root package name */
    public a1.I f2599v;

    /* renamed from: w, reason: collision with root package name */
    public long f2600w;

    /* renamed from: b, reason: collision with root package name */
    public final K f2581b = new K(new byte[7], 7);

    /* renamed from: c, reason: collision with root package name */
    public final C1521p f2582c = new C1521p(Arrays.copyOf(f2579x, 10));

    /* renamed from: o, reason: collision with root package name */
    public int f2592o = -1;

    /* renamed from: p, reason: collision with root package name */
    public int f2593p = -1;

    /* renamed from: s, reason: collision with root package name */
    public long f2596s = -9223372036854775807L;

    /* renamed from: u, reason: collision with root package name */
    public long f2598u = -9223372036854775807L;

    /* renamed from: j, reason: collision with root package name */
    public int f2589j = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f2590k = 0;
    public int l = 256;

    public C0047e(boolean z8, String str, int i9, String str2) {
        this.f2580a = z8;
        this.f2583d = str;
        this.f2584e = i9;
        this.f2585f = str2;
    }

    @Override // H1.InterfaceC0051i
    public final void a() {
        this.f2598u = -9223372036854775807L;
        this.f2591n = false;
        this.f2589j = 0;
        this.f2590k = 0;
        this.l = 256;
    }

    /* JADX WARN: Code restructure failed: missing block: B:94:0x0225, code lost:
    
        r11 = -1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // H1.InterfaceC0051i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(C1521p c1521p) {
        int i9;
        int i10;
        int i11;
        int i12;
        byte b9;
        int i13;
        int i14;
        char c3;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19 = 2;
        int i20 = -1;
        boolean z8 = 1;
        this.f2587h.getClass();
        String str = AbstractC1527v.f17731a;
        while (c1521p.a() > 0) {
            int i21 = this.f2589j;
            K k2 = this.f2581b;
            int i22 = 4;
            int i23 = 3;
            int i24 = 0;
            C1521p c1521p2 = this.f2582c;
            if (i21 == 0) {
                int i25 = 7;
                byte[] bArr = c1521p.f17717a;
                int i26 = c1521p.f17718b;
                int i27 = c1521p.f17719c;
                int i28 = z8;
                while (true) {
                    if (i26 >= i27) {
                        i9 = i20;
                        i10 = i19;
                        i11 = i28;
                        c1521p.J(i26);
                        break;
                    }
                    i12 = i26 + 1;
                    b9 = bArr[i26];
                    i13 = i23;
                    int i29 = b9 & ForkServer.ERROR;
                    if (this.l != 512 || ((65280 | (((byte) i29) & ForkServer.ERROR)) & 65526) != 65520) {
                        i9 = i20;
                        i11 = i28;
                    } else {
                        if (this.f2591n) {
                            i9 = i20;
                            i17 = i28;
                            break;
                        }
                        int i30 = i26 - 1;
                        c1521p.J(i26);
                        byte[] bArr2 = k2.f8279b;
                        if (c1521p.a() < i28) {
                            i17 = i28;
                        } else {
                            c1521p.i(bArr2, i24, i28);
                            k2.q(i22);
                            int i31 = k2.i(i28);
                            int i32 = this.f2592o;
                            if (i32 == -1 || i31 == i32) {
                                if (this.f2593p != -1) {
                                    byte[] bArr3 = k2.f8279b;
                                    if (c1521p.a() < i28) {
                                        i17 = i28;
                                        break;
                                    }
                                    c1521p.i(bArr3, i24, i28);
                                    k2.q(2);
                                    i18 = 4;
                                    i17 = i28;
                                    if (k2.i(4) == this.f2593p) {
                                        c1521p.J(i12);
                                    }
                                } else {
                                    i17 = i28;
                                    i18 = 4;
                                }
                                byte[] bArr4 = k2.f8279b;
                                if (c1521p.a() >= i18) {
                                    c1521p.i(bArr4, i24, i18);
                                    k2.q(14);
                                    int i33 = k2.i(13);
                                    if (i33 >= i25) {
                                        byte[] bArr5 = c1521p.f17717a;
                                        int i34 = c1521p.f17719c;
                                        int i35 = i30 + i33;
                                        if (i35 < i34) {
                                            byte b10 = bArr5[i35];
                                            i9 = -1;
                                            if (b10 != -1) {
                                                if (b10 == 73) {
                                                    int i36 = i35 + 1;
                                                    if (i36 != i34) {
                                                        if (bArr5[i36] == 68) {
                                                            int i37 = i35 + 2;
                                                            if (i37 != i34) {
                                                                if (bArr5[i37] == 51) {
                                                                    break;
                                                                }
                                                            } else {
                                                                break;
                                                            }
                                                        }
                                                    } else {
                                                        break;
                                                    }
                                                }
                                            } else {
                                                int i38 = i35 + 1;
                                                if (i38 != i34) {
                                                    byte b11 = bArr5[i38];
                                                    if (((65280 | (b11 & ForkServer.ERROR)) & 65526) == 65520 && ((b11 & 8) >> 3) == i31) {
                                                        break;
                                                    }
                                                } else {
                                                    break;
                                                }
                                            }
                                        } else {
                                            break;
                                        }
                                    }
                                } else {
                                    break;
                                }
                            } else {
                                i17 = i28;
                                i9 = -1;
                            }
                            i11 = i17;
                        }
                        i9 = -1;
                        i11 = i17;
                    }
                    int i39 = this.l;
                    int i40 = i39 | i29;
                    if (i40 == 329) {
                        i14 = 2;
                        c3 = 256;
                        i15 = 3;
                        i16 = 0;
                        this.l = 768;
                    } else if (i40 == 511) {
                        i14 = 2;
                        c3 = 256;
                        i15 = 3;
                        i16 = 0;
                        this.l = 512;
                    } else if (i40 == 836) {
                        i14 = 2;
                        c3 = 256;
                        i15 = 3;
                        i16 = 0;
                        this.l = 1024;
                    } else {
                        if (i40 == 1075) {
                            i10 = 2;
                            this.f2589j = 2;
                            this.f2590k = 3;
                            this.f2597t = 0;
                            c1521p2.J(0);
                            c1521p.J(i12);
                            break;
                        }
                        c3 = 256;
                        if (i39 != 256) {
                            this.l = 256;
                            i14 = 2;
                            i15 = 3;
                            i16 = 0;
                            i23 = i15;
                            i25 = 7;
                            i28 = i11 == true ? 1 : 0;
                            i19 = i14;
                            i20 = i9;
                            i24 = i16;
                            i22 = 4;
                        } else {
                            i14 = 2;
                            i15 = 3;
                            i16 = 0;
                        }
                    }
                    i26 = i12;
                    i23 = i15;
                    i25 = 7;
                    i28 = i11 == true ? 1 : 0;
                    i19 = i14;
                    i20 = i9;
                    i24 = i16;
                    i22 = 4;
                }
                this.f2594q = (b9 & 8) >> 3;
                this.m = (b9 & 1) == 0 ? i17 : false;
                if (this.f2591n) {
                    i11 = i17;
                    this.f2589j = i13;
                    this.f2590k = 0;
                } else {
                    i11 = i17;
                    this.f2589j = i11 == true ? 1 : 0;
                    this.f2590k = 0;
                }
                c1521p.J(i12);
                i10 = 2;
                z8 = i11;
                i19 = i10;
                i20 = i9;
            } else if (i21 != z8) {
                if (i21 == i19) {
                    byte[] bArr6 = c1521p2.f17717a;
                    int min = Math.min(c1521p.a(), 10 - this.f2590k);
                    c1521p.i(bArr6, this.f2590k, min);
                    int i41 = this.f2590k + min;
                    this.f2590k = i41;
                    if (i41 == 10) {
                        this.f2588i.d(c1521p2, 10, 0);
                        c1521p2.J(6);
                        a1.I i42 = this.f2588i;
                        int w9 = c1521p2.w() + 10;
                        this.f2589j = 4;
                        this.f2590k = 10;
                        this.f2599v = i42;
                        this.f2600w = 0L;
                        this.f2597t = w9;
                    }
                } else if (i21 == 3) {
                    int i43 = this.m ? 7 : 5;
                    byte[] bArr7 = k2.f8279b;
                    int min2 = Math.min(c1521p.a(), i43 - this.f2590k);
                    c1521p.i(bArr7, this.f2590k, min2);
                    int i44 = this.f2590k + min2;
                    this.f2590k = i44;
                    if (i44 == i43) {
                        k2.q(0);
                        if (this.f2595r) {
                            k2.t(10);
                        } else {
                            int i45 = k2.i(i19) + (z8 ? 1 : 0);
                            if (i45 != i19) {
                                AbstractC1506a.A("AdtsReader", "Detected audio object type: " + i45 + ", but assuming AAC LC.");
                                i45 = i19;
                            }
                            k2.t(5);
                            byte[] b12 = AbstractC0350b.b(i45, this.f2593p, k2.i(3));
                            C0349a r9 = AbstractC0350b.r(new K(b12, i19), false);
                            C1371n c1371n = new C1371n();
                            c1371n.f16920a = this.f2586g;
                            c1371n.l = AbstractC1341D.n(this.f2585f);
                            c1371n.m = AbstractC1341D.n("audio/mp4a-latm");
                            c1371n.f16929j = r9.f8283a;
                            c1371n.f16910E = r9.f8285c;
                            c1371n.f16911F = r9.f8284b;
                            c1371n.f16933p = Collections.singletonList(b12);
                            c1371n.f16923d = this.f2583d;
                            c1371n.f16925f = this.f2584e;
                            C1372o c1372o = new C1372o(c1371n);
                            this.f2596s = 1024000000 / c1372o.f16950G;
                            this.f2587h.c(c1372o);
                            this.f2595r = z8;
                        }
                        k2.t(4);
                        int i46 = k2.i(13);
                        int i47 = i46 - 7;
                        if (this.m) {
                            i47 = i46 - 9;
                        }
                        a1.I i48 = this.f2587h;
                        long j9 = this.f2596s;
                        this.f2589j = 4;
                        this.f2590k = 0;
                        this.f2599v = i48;
                        this.f2600w = j9;
                        this.f2597t = i47;
                    }
                } else {
                    if (i21 != 4) {
                        throw new IllegalStateException();
                    }
                    int min3 = Math.min(c1521p.a(), this.f2597t - this.f2590k);
                    this.f2599v.d(c1521p, min3, 0);
                    int i49 = this.f2590k + min3;
                    this.f2590k = i49;
                    if (i49 == this.f2597t) {
                        AbstractC1506a.i(this.f2598u != -9223372036854775807L ? z8 ? 1 : 0 : false);
                        this.f2599v.b(this.f2598u, 1, this.f2597t, 0, null);
                        this.f2598u += this.f2600w;
                        this.f2589j = 0;
                        this.f2590k = 0;
                        this.l = 256;
                    }
                }
            } else if (c1521p.a() != 0) {
                k2.f8279b[0] = c1521p.f17717a[c1521p.f17718b];
                k2.q(i19);
                int i50 = k2.i(4);
                int i51 = this.f2593p;
                if (i51 == i20 || i50 == i51) {
                    if (!this.f2591n) {
                        this.f2591n = z8;
                        this.f2592o = this.f2594q;
                        this.f2593p = i50;
                    }
                    this.f2589j = 3;
                    this.f2590k = 0;
                } else {
                    this.f2591n = false;
                    this.f2589j = 0;
                    this.f2590k = 0;
                    this.l = 256;
                }
            }
        }
    }

    @Override // H1.InterfaceC0051i
    public final void d(a1.s sVar, H h9) {
        h9.a();
        h9.b();
        this.f2586g = h9.f2548e;
        h9.b();
        a1.I w9 = sVar.w(h9.f2547d, 1);
        this.f2587h = w9;
        this.f2599v = w9;
        if (!this.f2580a) {
            this.f2588i = new a1.p();
            return;
        }
        h9.a();
        h9.b();
        a1.I w10 = sVar.w(h9.f2547d, 5);
        this.f2588i = w10;
        C1371n c1371n = new C1371n();
        h9.b();
        c1371n.f16920a = h9.f2548e;
        c1371n.l = AbstractC1341D.n(this.f2585f);
        c1371n.m = AbstractC1341D.n("application/id3");
        B2.v.p(c1371n, w10);
    }

    @Override // H1.InterfaceC0051i
    public final void f(int i9, long j9) {
        this.f2598u = j9;
    }

    @Override // H1.InterfaceC0051i
    public final void e(boolean z8) {
    }
}
