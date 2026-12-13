package H1;

import C0.S;
import a1.K;
import java.util.Arrays;
import java.util.Collections;
import org.apache.tika.fork.ForkServer;
import v0.AbstractC1341D;
import v0.C1371n;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import y0.C1521p;

/* loaded from: classes.dex */
public final class n implements InterfaceC0051i {
    public static final float[] l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};

    /* renamed from: a, reason: collision with root package name */
    public final s3.k f2660a;

    /* renamed from: b, reason: collision with root package name */
    public final C1521p f2661b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean[] f2662c = new boolean[4];

    /* renamed from: d, reason: collision with root package name */
    public final l f2663d;

    /* renamed from: e, reason: collision with root package name */
    public final S f2664e;

    /* renamed from: f, reason: collision with root package name */
    public m f2665f;

    /* renamed from: g, reason: collision with root package name */
    public long f2666g;

    /* renamed from: h, reason: collision with root package name */
    public String f2667h;

    /* renamed from: i, reason: collision with root package name */
    public a1.I f2668i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f2669j;

    /* renamed from: k, reason: collision with root package name */
    public long f2670k;

    public n(s3.k kVar) {
        this.f2660a = kVar;
        l lVar = new l();
        lVar.f2651e = new byte[128];
        this.f2663d = lVar;
        this.f2670k = -9223372036854775807L;
        this.f2664e = new S(178);
        this.f2661b = new C1521p();
    }

    @Override // H1.InterfaceC0051i
    public final void a() {
        z0.o.a(this.f2662c);
        l lVar = this.f2663d;
        lVar.f2647a = false;
        lVar.f2649c = 0;
        lVar.f2648b = 0;
        m mVar = this.f2665f;
        if (mVar != null) {
            mVar.f2653b = false;
            mVar.f2654c = false;
            mVar.f2655d = false;
            mVar.f2656e = -1;
        }
        S s5 = this.f2664e;
        if (s5 != null) {
            s5.g();
        }
        this.f2666g = 0L;
        this.f2670k = -9223372036854775807L;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0141  */
    @Override // H1.InterfaceC0051i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(C1521p c1521p) {
        int i9;
        char c3;
        int i10;
        float f9;
        boolean z8 = true;
        AbstractC1506a.j(this.f2665f);
        AbstractC1506a.j(this.f2668i);
        int i11 = c1521p.f17718b;
        int i12 = c1521p.f17719c;
        byte[] bArr = c1521p.f17717a;
        this.f2666g += c1521p.a();
        this.f2668i.d(c1521p, c1521p.a(), 0);
        while (true) {
            int b9 = z0.o.b(bArr, i11, i12, this.f2662c);
            l lVar = this.f2663d;
            S s5 = this.f2664e;
            if (b9 == i12) {
                if (!this.f2669j) {
                    lVar.a(bArr, i11, i12);
                }
                this.f2665f.a(bArr, i11, i12);
                if (s5 != null) {
                    s5.a(bArr, i11, i12);
                    return;
                }
                return;
            }
            int i13 = b9 + 3;
            byte b10 = c1521p.f17717a[i13];
            int i14 = b10 & ForkServer.ERROR;
            int i15 = b9 - i11;
            if (this.f2669j) {
                i9 = i12;
            } else {
                if (i15 > 0) {
                    lVar.a(bArr, i11, b9);
                }
                int i16 = i15 < 0 ? -i15 : 0;
                int i17 = lVar.f2648b;
                if (i17 != 0) {
                    i9 = i12;
                    if (i17 != z8) {
                        if (i17 != 2) {
                            int i18 = i16;
                            if (i17 != 3) {
                                if (i17 != 4) {
                                    throw new IllegalStateException();
                                }
                                if (i14 == 179 || i14 == 181) {
                                    lVar.f2649c -= i18;
                                    lVar.f2647a = false;
                                    a1.I i19 = this.f2668i;
                                    int i20 = lVar.f2650d;
                                    String str = this.f2667h;
                                    str.getClass();
                                    byte[] copyOf = Arrays.copyOf(lVar.f2651e, lVar.f2649c);
                                    K k2 = new K(copyOf, copyOf.length);
                                    k2.u(i20);
                                    k2.u(4);
                                    k2.s();
                                    k2.t(8);
                                    if (k2.h()) {
                                        k2.t(4);
                                        k2.t(3);
                                    }
                                    int i21 = k2.i(4);
                                    if (i21 == 15) {
                                        int i22 = k2.i(8);
                                        int i23 = k2.i(8);
                                        if (i23 == 0) {
                                            AbstractC1506a.A("H263Reader", "Invalid aspect ratio");
                                            f9 = 1.0f;
                                            if (k2.h()) {
                                                k2.t(2);
                                                k2.t(1);
                                                if (k2.h()) {
                                                    k2.t(15);
                                                    k2.s();
                                                    k2.t(15);
                                                    k2.s();
                                                    k2.t(15);
                                                    k2.s();
                                                    k2.t(3);
                                                    k2.t(11);
                                                    k2.s();
                                                    k2.t(15);
                                                    k2.s();
                                                }
                                            }
                                            if (k2.i(2) != 0) {
                                                AbstractC1506a.A("H263Reader", "Unhandled video object layer shape");
                                            }
                                            k2.s();
                                            int i24 = k2.i(16);
                                            k2.s();
                                            if (k2.h()) {
                                                if (i24 == 0) {
                                                    AbstractC1506a.A("H263Reader", "Invalid vop_increment_time_resolution");
                                                } else {
                                                    int i25 = 0;
                                                    for (int i26 = i24 - 1; i26 > 0; i26 >>= 1) {
                                                        i25++;
                                                    }
                                                    k2.t(i25);
                                                }
                                            }
                                            k2.s();
                                            int i27 = k2.i(13);
                                            k2.s();
                                            int i28 = k2.i(13);
                                            k2.s();
                                            k2.s();
                                            C1371n c1371n = new C1371n();
                                            c1371n.f16920a = str;
                                            c1371n.l = AbstractC1341D.n("video/mp2t");
                                            c1371n.m = AbstractC1341D.n("video/mp4v-es");
                                            c1371n.f16937t = i27;
                                            c1371n.f16938u = i28;
                                            c1371n.f16943z = f9;
                                            c1371n.f16933p = Collections.singletonList(copyOf);
                                            B2.v.p(c1371n, i19);
                                            this.f2669j = true;
                                        } else {
                                            f9 = i22 / i23;
                                            if (k2.h()) {
                                            }
                                            if (k2.i(2) != 0) {
                                            }
                                            k2.s();
                                            int i242 = k2.i(16);
                                            k2.s();
                                            if (k2.h()) {
                                            }
                                            k2.s();
                                            int i272 = k2.i(13);
                                            k2.s();
                                            int i282 = k2.i(13);
                                            k2.s();
                                            k2.s();
                                            C1371n c1371n2 = new C1371n();
                                            c1371n2.f16920a = str;
                                            c1371n2.l = AbstractC1341D.n("video/mp2t");
                                            c1371n2.m = AbstractC1341D.n("video/mp4v-es");
                                            c1371n2.f16937t = i272;
                                            c1371n2.f16938u = i282;
                                            c1371n2.f16943z = f9;
                                            c1371n2.f16933p = Collections.singletonList(copyOf);
                                            B2.v.p(c1371n2, i19);
                                            this.f2669j = true;
                                        }
                                    } else if (i21 < 7) {
                                        f9 = l[i21];
                                        if (k2.h()) {
                                        }
                                        if (k2.i(2) != 0) {
                                        }
                                        k2.s();
                                        int i2422 = k2.i(16);
                                        k2.s();
                                        if (k2.h()) {
                                        }
                                        k2.s();
                                        int i2722 = k2.i(13);
                                        k2.s();
                                        int i2822 = k2.i(13);
                                        k2.s();
                                        k2.s();
                                        C1371n c1371n22 = new C1371n();
                                        c1371n22.f16920a = str;
                                        c1371n22.l = AbstractC1341D.n("video/mp2t");
                                        c1371n22.m = AbstractC1341D.n("video/mp4v-es");
                                        c1371n22.f16937t = i2722;
                                        c1371n22.f16938u = i2822;
                                        c1371n22.f16943z = f9;
                                        c1371n22.f16933p = Collections.singletonList(copyOf);
                                        B2.v.p(c1371n22, i19);
                                        this.f2669j = true;
                                    } else {
                                        AbstractC1506a.A("H263Reader", "Invalid aspect ratio");
                                        f9 = 1.0f;
                                        if (k2.h()) {
                                        }
                                        if (k2.i(2) != 0) {
                                        }
                                        k2.s();
                                        int i24222 = k2.i(16);
                                        k2.s();
                                        if (k2.h()) {
                                        }
                                        k2.s();
                                        int i27222 = k2.i(13);
                                        k2.s();
                                        int i28222 = k2.i(13);
                                        k2.s();
                                        k2.s();
                                        C1371n c1371n222 = new C1371n();
                                        c1371n222.f16920a = str;
                                        c1371n222.l = AbstractC1341D.n("video/mp2t");
                                        c1371n222.m = AbstractC1341D.n("video/mp4v-es");
                                        c1371n222.f16937t = i27222;
                                        c1371n222.f16938u = i28222;
                                        c1371n222.f16943z = f9;
                                        c1371n222.f16933p = Collections.singletonList(copyOf);
                                        B2.v.p(c1371n222, i19);
                                        this.f2669j = true;
                                    }
                                }
                            } else if ((b10 & 240) != 32) {
                                AbstractC1506a.A("H263Reader", "Unexpected start code value");
                                lVar.f2647a = false;
                                lVar.f2649c = 0;
                                lVar.f2648b = 0;
                            } else {
                                lVar.f2650d = lVar.f2649c;
                                lVar.f2648b = 4;
                            }
                        } else if (i14 > 31) {
                            AbstractC1506a.A("H263Reader", "Unexpected start code value");
                            lVar.f2647a = false;
                            lVar.f2649c = 0;
                            lVar.f2648b = 0;
                        } else {
                            lVar.f2648b = 3;
                        }
                    } else if (i14 != 181) {
                        AbstractC1506a.A("H263Reader", "Unexpected start code value");
                        lVar.f2647a = false;
                        lVar.f2649c = 0;
                        lVar.f2648b = 0;
                    } else {
                        lVar.f2648b = 2;
                    }
                } else {
                    i9 = i12;
                    if (i14 == 176) {
                        lVar.f2648b = 1;
                        lVar.f2647a = true;
                    }
                }
                c3 = 3;
                lVar.a(l.f2646f, 0, 3);
                this.f2665f.a(bArr, i11, b9);
                if (s5 != null) {
                    if (i15 > 0) {
                        s5.a(bArr, i11, b9);
                        i10 = 0;
                    } else {
                        i10 = -i15;
                    }
                    if (s5.e(i10)) {
                        int m = z0.o.m((byte[]) s5.f714f, s5.f713e);
                        String str2 = AbstractC1527v.f17731a;
                        byte[] bArr2 = (byte[]) s5.f714f;
                        C1521p c1521p2 = this.f2661b;
                        c1521p2.H(bArr2, m);
                        this.f2660a.r(this.f2670k, c1521p2);
                    }
                    if (i14 == 178) {
                        z8 = true;
                        if (c1521p.f17717a[b9 + 2] == 1) {
                            s5.h(i14);
                        }
                        int i29 = i9 - b9;
                        this.f2665f.b(i29, this.f2666g - i29, this.f2669j);
                        m mVar = this.f2665f;
                        long j9 = this.f2670k;
                        mVar.f2656e = i14;
                        mVar.f2655d = false;
                        mVar.f2653b = (i14 != 182 || i14 == 179) ? z8 : false;
                        mVar.f2654c = i14 == 182 ? z8 : false;
                        mVar.f2657f = 0;
                        mVar.f2659h = j9;
                        i11 = i13;
                        i12 = i9;
                    }
                }
                z8 = true;
                int i292 = i9 - b9;
                this.f2665f.b(i292, this.f2666g - i292, this.f2669j);
                m mVar2 = this.f2665f;
                long j92 = this.f2670k;
                mVar2.f2656e = i14;
                mVar2.f2655d = false;
                mVar2.f2653b = (i14 != 182 || i14 == 179) ? z8 : false;
                mVar2.f2654c = i14 == 182 ? z8 : false;
                mVar2.f2657f = 0;
                mVar2.f2659h = j92;
                i11 = i13;
                i12 = i9;
            }
            c3 = 3;
            this.f2665f.a(bArr, i11, b9);
            if (s5 != null) {
            }
            z8 = true;
            int i2922 = i9 - b9;
            this.f2665f.b(i2922, this.f2666g - i2922, this.f2669j);
            m mVar22 = this.f2665f;
            long j922 = this.f2670k;
            mVar22.f2656e = i14;
            mVar22.f2655d = false;
            mVar22.f2653b = (i14 != 182 || i14 == 179) ? z8 : false;
            mVar22.f2654c = i14 == 182 ? z8 : false;
            mVar22.f2657f = 0;
            mVar22.f2659h = j922;
            i11 = i13;
            i12 = i9;
        }
    }

    @Override // H1.InterfaceC0051i
    public final void d(a1.s sVar, H h9) {
        h9.a();
        h9.b();
        this.f2667h = h9.f2548e;
        h9.b();
        a1.I w9 = sVar.w(h9.f2547d, 2);
        this.f2668i = w9;
        this.f2665f = new m(w9);
        this.f2660a.s(sVar, h9);
    }

    @Override // H1.InterfaceC0051i
    public final void e(boolean z8) {
        AbstractC1506a.j(this.f2665f);
        if (z8) {
            this.f2665f.b(0, this.f2666g, this.f2669j);
            m mVar = this.f2665f;
            mVar.f2653b = false;
            mVar.f2654c = false;
            mVar.f2655d = false;
            mVar.f2656e = -1;
        }
    }

    @Override // H1.InterfaceC0051i
    public final void f(int i9, long j9) {
        this.f2670k = j9;
    }
}
