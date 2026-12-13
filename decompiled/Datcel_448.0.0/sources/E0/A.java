package E0;

import C0.C0030x;
import C0.M;
import C0.O;
import a1.AbstractC0350b;
import a1.K;
import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import com.google.android.gms.dynamite.descriptors.com.google.firebase.auth.ModuleDescriptor;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.apache.tika.fork.ContentHandlerProxy;
import org.apache.tika.fork.ForkServer;
import org.apache.tika.pipes.PipesServer;
import u7.AbstractC1330t;
import v0.AbstractC1341D;
import v0.C1344G;
import v0.C1361d;
import v0.C1362e;
import v0.C1372o;
import w0.AbstractC1404c;
import w0.C1405d;
import w0.C1406e;
import w0.C1407f;
import w0.C1411j;
import w0.C1412k;
import w0.InterfaceC1408g;
import x4.AbstractC1451L;
import x4.AbstractC1484t;
import x4.C1447H;
import x4.C1448I;
import x4.i0;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import z4.AbstractC1558d;

/* loaded from: classes.dex */
public final class A {

    /* renamed from: n0, reason: collision with root package name */
    public static final Object f1790n0 = new Object();

    /* renamed from: o0, reason: collision with root package name */
    public static ScheduledExecutorService f1791o0;

    /* renamed from: p0, reason: collision with root package name */
    public static int f1792p0;

    /* renamed from: A, reason: collision with root package name */
    public C1361d f1793A;

    /* renamed from: B, reason: collision with root package name */
    public u f1794B;

    /* renamed from: C, reason: collision with root package name */
    public u f1795C;

    /* renamed from: D, reason: collision with root package name */
    public C1344G f1796D;

    /* renamed from: E, reason: collision with root package name */
    public boolean f1797E;

    /* renamed from: F, reason: collision with root package name */
    public ByteBuffer f1798F;

    /* renamed from: G, reason: collision with root package name */
    public int f1799G;

    /* renamed from: H, reason: collision with root package name */
    public long f1800H;

    /* renamed from: I, reason: collision with root package name */
    public long f1801I;

    /* renamed from: J, reason: collision with root package name */
    public long f1802J;

    /* renamed from: K, reason: collision with root package name */
    public long f1803K;

    /* renamed from: L, reason: collision with root package name */
    public int f1804L;

    /* renamed from: M, reason: collision with root package name */
    public boolean f1805M;

    /* renamed from: N, reason: collision with root package name */
    public boolean f1806N;

    /* renamed from: O, reason: collision with root package name */
    public long f1807O;
    public float P;

    /* renamed from: Q, reason: collision with root package name */
    public ByteBuffer f1808Q;

    /* renamed from: R, reason: collision with root package name */
    public int f1809R;

    /* renamed from: S, reason: collision with root package name */
    public ByteBuffer f1810S;

    /* renamed from: T, reason: collision with root package name */
    public boolean f1811T;

    /* renamed from: U, reason: collision with root package name */
    public boolean f1812U;

    /* renamed from: V, reason: collision with root package name */
    public boolean f1813V;

    /* renamed from: W, reason: collision with root package name */
    public boolean f1814W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f1815X;

    /* renamed from: Y, reason: collision with root package name */
    public int f1816Y;

    /* renamed from: Z, reason: collision with root package name */
    public boolean f1817Z;

    /* renamed from: a, reason: collision with root package name */
    public final Context f1818a;

    /* renamed from: a0, reason: collision with root package name */
    public C1362e f1819a0;

    /* renamed from: b, reason: collision with root package name */
    public final p2.b f1820b;

    /* renamed from: b0, reason: collision with root package name */
    public D0.n f1821b0;

    /* renamed from: c, reason: collision with root package name */
    public final q f1822c;

    /* renamed from: c0, reason: collision with root package name */
    public boolean f1823c0;

    /* renamed from: d, reason: collision with root package name */
    public final G f1824d;
    public long d0;

    /* renamed from: e, reason: collision with root package name */
    public final C1412k f1825e;

    /* renamed from: e0, reason: collision with root package name */
    public long f1826e0;

    /* renamed from: f, reason: collision with root package name */
    public final F f1827f;

    /* renamed from: f0, reason: collision with root package name */
    public boolean f1828f0;

    /* renamed from: g, reason: collision with root package name */
    public final i0 f1829g;

    /* renamed from: g0, reason: collision with root package name */
    public boolean f1830g0;

    /* renamed from: h, reason: collision with root package name */
    public final p f1831h;

    /* renamed from: h0, reason: collision with root package name */
    public Looper f1832h0;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayDeque f1833i;

    /* renamed from: i0, reason: collision with root package name */
    public long f1834i0;

    /* renamed from: j, reason: collision with root package name */
    public int f1835j;

    /* renamed from: j0, reason: collision with root package name */
    public long f1836j0;

    /* renamed from: k, reason: collision with root package name */
    public p2.b f1837k;

    /* renamed from: k0, reason: collision with root package name */
    public Handler f1838k0;
    public final w l;

    /* renamed from: l0, reason: collision with root package name */
    public Context f1839l0;
    public final w m;

    /* renamed from: m0, reason: collision with root package name */
    public final boolean f1840m0;

    /* renamed from: n, reason: collision with root package name */
    public final B f1841n;

    /* renamed from: o, reason: collision with root package name */
    public final A0.l f1842o;

    /* renamed from: p, reason: collision with root package name */
    public final B f1843p;

    /* renamed from: q, reason: collision with root package name */
    public final int f1844q;

    /* renamed from: r, reason: collision with root package name */
    public D0.o f1845r;

    /* renamed from: s, reason: collision with root package name */
    public L5.c f1846s;

    /* renamed from: t, reason: collision with root package name */
    public t f1847t;

    /* renamed from: u, reason: collision with root package name */
    public t f1848u;

    /* renamed from: v, reason: collision with root package name */
    public C1405d f1849v;

    /* renamed from: w, reason: collision with root package name */
    public AudioTrack f1850w;

    /* renamed from: x, reason: collision with root package name */
    public C0037b f1851x;

    /* renamed from: y, reason: collision with root package name */
    public C0039d f1852y;

    /* renamed from: z, reason: collision with root package name */
    public s3.k f1853z;

    /* JADX WARN: Code restructure failed: missing block: B:10:0x00ad, code lost:
    
        r11 = r0.getDeviceId();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public A(s sVar) {
        int deviceId;
        Context context = (Context) sVar.f1986b;
        Context applicationContext = context == null ? null : context.getApplicationContext();
        this.f1818a = applicationContext;
        this.f1793A = C1361d.f16874e;
        this.f1851x = applicationContext == null ? (C0037b) sVar.f1987c : null;
        this.f1820b = (p2.b) sVar.f1988d;
        int i9 = Build.VERSION.SDK_INT;
        this.f1835j = 0;
        this.f1841n = (B) sVar.f1989e;
        A0.l lVar = (A0.l) sVar.f1991g;
        lVar.getClass();
        this.f1842o = lVar;
        this.f1831h = new p(new x(this, 0));
        q qVar = new q();
        this.f1822c = qVar;
        G g2 = new G();
        g2.m = AbstractC1527v.f17732b;
        this.f1824d = g2;
        this.f1825e = new C1412k();
        this.f1827f = new F();
        this.f1829g = AbstractC1451L.I(g2, qVar);
        this.P = 1.0f;
        this.f1816Y = 0;
        this.f1819a0 = new C1362e();
        C1344G c1344g = C1344G.f16763d;
        this.f1795C = new u(c1344g, 0L, 0L);
        this.f1796D = c1344g;
        this.f1797E = false;
        this.f1833i = new ArrayDeque();
        this.l = new w();
        this.m = new w();
        this.f1843p = (B) sVar.f1990f;
        int i10 = -1;
        if (i9 >= 34 && context != null && deviceId != 0 && deviceId != -1) {
            i10 = deviceId;
        }
        this.f1844q = i10;
        this.f1840m0 = true;
    }

    public static boolean p(AudioTrack audioTrack) {
        boolean isOffloadedPlayback;
        if (Build.VERSION.SDK_INT < 29) {
            return false;
        }
        isOffloadedPlayback = audioTrack.isOffloadedPlayback();
        return isOffloadedPlayback;
    }

    public final void a(long j9) {
        C1344G c1344g;
        t tVar = this.f1848u;
        boolean z8 = false;
        boolean z9 = tVar != null && tVar.f2001j;
        p2.b bVar = this.f1820b;
        if (z9) {
            c1344g = C1344G.f16763d;
        } else {
            if (this.f1823c0 || tVar.f1994c != 0) {
                c1344g = C1344G.f16763d;
            } else {
                int i9 = tVar.f1992a.f16951H;
                c1344g = this.f1796D;
                bVar.getClass();
                float f9 = c1344g.f16764a;
                C1411j c1411j = (C1411j) bVar.f14914d;
                c1411j.getClass();
                AbstractC1506a.c(f9 > 0.0f);
                if (c1411j.f17272c != f9) {
                    c1411j.f17272c = f9;
                    c1411j.f17278i = true;
                }
                float f10 = c1344g.f16765b;
                AbstractC1506a.c(f10 > 0.0f);
                if (c1411j.f17273d != f10) {
                    c1411j.f17273d = f10;
                    c1411j.f17278i = true;
                }
            }
            this.f1796D = c1344g;
        }
        C1344G c1344g2 = c1344g;
        if (!this.f1823c0) {
            t tVar2 = this.f1848u;
            if (tVar2.f1994c == 0) {
                int i10 = tVar2.f1992a.f16951H;
                z8 = this.f1797E;
                ((E) bVar.f14913c).f1878o = z8;
            }
        }
        this.f1797E = z8;
        this.f1833i.add(new u(c1344g2, Math.max(0L, j9), AbstractC1527v.S(this.f1848u.f1996e, k())));
        C1405d c1405d = this.f1848u.f2000i;
        this.f1849v = c1405d;
        c1405d.b();
        L5.c cVar = this.f1846s;
        if (cVar != null) {
            boolean z10 = this.f1797E;
            h hVar = ((C) cVar.f4340a).f1856S0;
            Handler handler = hVar.f1923a;
            if (handler != null) {
                handler.post(new A6.b(hVar, z10, 1));
            }
        }
    }

    public final AudioTrack b(i iVar, C1361d c1361d, int i9, C1372o c1372o, Context context) {
        try {
            try {
                AudioTrack a2 = this.f1843p.a(iVar, c1361d, i9, context);
                int state = a2.getState();
                if (state == 1) {
                    return a2;
                }
                try {
                    a2.release();
                } catch (Exception unused) {
                }
                throw new k(state, iVar.f1926b, iVar.f1927c, iVar.f1925a, iVar.f1930f, c1372o, iVar.f1929e, null);
            } catch (IllegalArgumentException e9) {
                e = e9;
                RuntimeException runtimeException = e;
                throw new k(0, iVar.f1926b, iVar.f1927c, iVar.f1925a, iVar.f1930f, c1372o, iVar.f1929e, runtimeException);
            } catch (UnsupportedOperationException e10) {
                e = e10;
                RuntimeException runtimeException2 = e;
                throw new k(0, iVar.f1926b, iVar.f1927c, iVar.f1925a, iVar.f1930f, c1372o, iVar.f1929e, runtimeException2);
            }
        } catch (IllegalArgumentException e11) {
            e = e11;
        } catch (UnsupportedOperationException e12) {
            e = e12;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AudioTrack c(t tVar) {
        A a2;
        k kVar;
        L5.c cVar;
        Context context;
        int i9;
        Context createDeviceContext;
        try {
            int i10 = this.f1816Y;
            int i11 = this.f1844q;
            try {
                if (i11 != -1) {
                    try {
                        Context context2 = this.f1818a;
                        if (context2 != null && Build.VERSION.SDK_INT >= 34) {
                            if (this.f1839l0 == null) {
                                createDeviceContext = context2.createDeviceContext(i11);
                                this.f1839l0 = createDeviceContext;
                            }
                            context = this.f1839l0;
                            i9 = 0;
                            a2 = this;
                            return a2.b(tVar.a(), this.f1793A, i9, tVar.f1992a, context);
                        }
                    } catch (k e9) {
                        kVar = e9;
                        a2 = this;
                        cVar = a2.f1846s;
                        if (cVar != null) {
                        }
                    }
                }
                return a2.b(tVar.a(), this.f1793A, i9, tVar.f1992a, context);
            } catch (k e10) {
                e = e10;
                kVar = e;
                cVar = a2.f1846s;
                if (cVar != null) {
                    throw kVar;
                }
                cVar.R(kVar);
                throw kVar;
            }
            i9 = i10;
            context = null;
            a2 = this;
        } catch (k e11) {
            e = e11;
            a2 = this;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x018a, code lost:
    
        if (r7 > 0) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x018d, code lost:
    
        if (r15 > 0) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0190, code lost:
    
        if (r15 < 0) goto L72;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(C1372o c1372o, int[] iArr) {
        int intValue;
        int intValue2;
        int i9;
        C1405d c1405d;
        boolean z8;
        boolean z9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int k2;
        q();
        boolean equals = "audio/raw".equals(c1372o.f16970n);
        B b9 = this.f1843p;
        String str = c1372o.f16970n;
        int i19 = c1372o.f16950G;
        int i20 = c1372o.f16949F;
        if (equals) {
            int i21 = c1372o.f16951H;
            AbstractC1506a.c(AbstractC1527v.G(i21));
            int r9 = AbstractC1527v.r(i21) * i20;
            C1447H c1447h = new C1447H(4);
            c1447h.c(this.f1829g);
            c1447h.a(this.f1825e);
            InterfaceC1408g[] interfaceC1408gArr = (InterfaceC1408g[]) this.f1820b.f14912b;
            int length = interfaceC1408gArr.length;
            AbstractC1484t.b(length, interfaceC1408gArr);
            c1447h.d(length);
            System.arraycopy(interfaceC1408gArr, 0, c1447h.f17486a, c1447h.f17487b, length);
            c1447h.f17487b += length;
            C1405d c1405d2 = new C1405d(c1447h.f());
            if (c1405d2.equals(this.f1849v)) {
                c1405d2 = this.f1849v;
            }
            int i22 = c1372o.f16952I;
            G g2 = this.f1824d;
            g2.f1887i = i22;
            g2.f1888j = c1372o.f16953J;
            this.f1822c.f1983i = iArr;
            try {
                C1406e a2 = c1405d2.a(new C1406e(i19, i20, i21));
                b9.getClass();
                int i23 = a2.f17239b;
                intValue2 = AbstractC1527v.q(i23);
                intValue = a2.f17240c;
                i11 = AbstractC1527v.r(intValue) * i23;
                i9 = a2.f17238a;
                c1405d = c1405d2;
                i10 = r9;
                i12 = 0;
                z8 = false;
                z9 = false;
            } catch (C1407f e9) {
                throw new j(e9, c1372o);
            }
        } else {
            C1405d c1405d3 = new C1405d(i0.f17552e);
            C0041f h9 = this.f1835j != 0 ? h(c1372o) : C0041f.f1917d;
            if (this.f1835j == 0 || !h9.f1918a) {
                Pair d4 = this.f1851x.d(c1372o, this.f1793A);
                if (d4 == null) {
                    throw new j("Unable to configure passthrough for: " + c1372o, c1372o);
                }
                intValue = ((Integer) d4.first).intValue();
                intValue2 = ((Integer) d4.second).intValue();
                i9 = i19;
                c1405d = c1405d3;
                z8 = false;
                z9 = false;
                i10 = -1;
                i11 = -1;
                i12 = 2;
            } else {
                str.getClass();
                int c3 = AbstractC1341D.c(str, c1372o.f16969k);
                b9.getClass();
                int q4 = AbstractC1527v.q(i20);
                z8 = h9.f1919b;
                z9 = true;
                i11 = -1;
                i9 = i19;
                intValue = c3;
                c1405d = c1405d3;
                intValue2 = q4;
                i12 = 1;
                i10 = -1;
            }
        }
        if (intValue == 0) {
            throw new j("Invalid output encoding (mode=" + i12 + ") for: " + c1372o, c1372o);
        }
        if (intValue2 == 0) {
            throw new j("Invalid output channel config (mode=" + i12 + ") for: " + c1372o, c1372o);
        }
        boolean equals2 = "audio/vnd.dts.hd;profile=lbr".equals(str);
        int i24 = c1372o.f16968j;
        if (equals2 && i24 == -1) {
            i24 = 768000;
        }
        int minBufferSize = AudioTrack.getMinBufferSize(i9, intValue2, intValue);
        AbstractC1506a.i(minBufferSize != -2);
        int i25 = i11 != -1 ? i11 : 1;
        double d7 = z9 ? 8.0d : 1.0d;
        this.f1841n.getClass();
        if (i12 != 0) {
            if (i12 == 1) {
                i13 = i10;
                int k8 = AbstractC0350b.k(intValue);
                AbstractC1506a.i(k8 != -2147483647);
                i16 = D3.c.l((50000000 * k8) / 1000000);
            } else {
                if (i12 != 2) {
                    throw new IllegalArgumentException();
                }
                if (intValue == 5) {
                    i18 = 500000;
                } else if (intValue == 8) {
                    i18 = 1000000;
                } else {
                    i17 = 8;
                    i18 = 250000;
                    if (i24 == -1) {
                        RoundingMode roundingMode = RoundingMode.CEILING;
                        roundingMode.getClass();
                        int i26 = i24 / 8;
                        int i27 = i24 - (i17 * i26);
                        if (i27 != 0) {
                            int i28 = ((i24 ^ 8) >> 31) | 1;
                            switch (AbstractC1558d.f18048a[roundingMode.ordinal()]) {
                                case 1:
                                    if (i27 != 0) {
                                        throw new ArithmeticException("mode was UNNECESSARY, but rounding was necessary");
                                    }
                                    break;
                                case 2:
                                    break;
                                case 3:
                                    break;
                                case 4:
                                    i26 += i28;
                                    break;
                                case 5:
                                    break;
                                case 6:
                                case 7:
                                case 8:
                                    int abs = Math.abs(i27);
                                    int abs2 = abs - (Math.abs(i17) - abs);
                                    if (abs2 == 0) {
                                        RoundingMode roundingMode2 = RoundingMode.HALF_UP;
                                        RoundingMode roundingMode3 = RoundingMode.HALF_EVEN;
                                        break;
                                    }
                                    break;
                                default:
                                    throw new AssertionError();
                            }
                        }
                        k2 = i26;
                    } else {
                        k2 = AbstractC0350b.k(intValue);
                        AbstractC1506a.i(k2 != -2147483647);
                    }
                    i13 = i10;
                    i16 = D3.c.l((i18 * k2) / 1000000);
                }
                i17 = 8;
                if (i24 == -1) {
                }
                i13 = i10;
                i16 = D3.c.l((i18 * k2) / 1000000);
            }
            i15 = i25;
            i14 = i12;
        } else {
            i13 = i10;
            i14 = i12;
            long j9 = i9;
            long j10 = 250000 * j9;
            long j11 = i25;
            int l = D3.c.l((j10 * j11) / 1000000);
            i15 = i25;
            i16 = AbstractC1527v.i(minBufferSize * 4, l, D3.c.l(((750000 * j9) * j11) / 1000000));
        }
        this.f1828f0 = false;
        int i29 = i13;
        t tVar = new t(c1372o, i29, i14, i11, i9, intValue2, intValue, (((Math.max(minBufferSize, (int) (i16 * d7)) + i15) - 1) / i15) * i15, c1405d, z9, z8, this.f1823c0);
        if (o()) {
            this.f1847t = tVar;
        } else {
            this.f1848u = tVar;
        }
    }

    public final void e(long j9) {
        int write;
        L5.c cVar;
        O o8;
        boolean z8;
        if (this.f1810S == null) {
            return;
        }
        w wVar = this.m;
        if (((Exception) wVar.f2010c) != null) {
            synchronized (f1790n0) {
                z8 = f1792p0 > 0;
            }
            if (z8 || SystemClock.elapsedRealtime() < wVar.f2009b) {
                return;
            }
        }
        int remaining = this.f1810S.remaining();
        if (this.f1823c0) {
            AbstractC1506a.i(j9 != -9223372036854775807L);
            if (j9 == Long.MIN_VALUE) {
                j9 = this.d0;
            } else {
                this.d0 = j9;
            }
            AudioTrack audioTrack = this.f1850w;
            ByteBuffer byteBuffer = this.f1810S;
            if (Build.VERSION.SDK_INT >= 26) {
                write = audioTrack.write(byteBuffer, remaining, 1, 1000 * j9);
            } else {
                if (this.f1798F == null) {
                    ByteBuffer allocate = ByteBuffer.allocate(16);
                    this.f1798F = allocate;
                    allocate.order(ByteOrder.BIG_ENDIAN);
                    this.f1798F.putInt(1431633921);
                }
                if (this.f1799G == 0) {
                    this.f1798F.putInt(4, remaining);
                    this.f1798F.putLong(8, j9 * 1000);
                    this.f1798F.position(0);
                    this.f1799G = remaining;
                }
                int remaining2 = this.f1798F.remaining();
                if (remaining2 > 0) {
                    int write2 = audioTrack.write(this.f1798F, remaining2, 1);
                    if (write2 < 0) {
                        this.f1799G = 0;
                        write = write2;
                    } else if (write2 < remaining2) {
                        write = 0;
                    }
                }
                write = audioTrack.write(byteBuffer, remaining, 1);
                if (write < 0) {
                    this.f1799G = 0;
                } else {
                    this.f1799G -= write;
                }
            }
        } else {
            write = this.f1850w.write(this.f1810S, remaining, 1);
        }
        this.f1826e0 = SystemClock.elapsedRealtime();
        if (write < 0) {
            if (write == -6 || write == -32) {
                if (k() <= 0) {
                    if (p(this.f1850w)) {
                        if (this.f1848u.f1994c == 1) {
                            this.f1828f0 = true;
                        }
                    }
                }
                r2 = true;
            }
            m mVar = new m(write, this.f1848u.f1992a, r2);
            L5.c cVar2 = this.f1846s;
            if (cVar2 != null) {
                cVar2.R(mVar);
            }
            if (!mVar.f1935b || this.f1818a == null) {
                wVar.c(mVar);
                return;
            }
            C0037b c0037b = C0037b.f1896c;
            this.f1851x = c0037b;
            this.f1852y.a(c0037b);
            throw mVar;
        }
        wVar.f2010c = null;
        wVar.f2008a = -9223372036854775807L;
        wVar.f2009b = -9223372036854775807L;
        if (p(this.f1850w)) {
            if (this.f1803K > 0) {
                this.f1830g0 = false;
            }
            if (this.f1814W && (cVar = this.f1846s) != null && write < remaining && !this.f1830g0 && (o8 = ((C) cVar.f4340a).f4237T) != null) {
                o8.f700a.d0 = true;
            }
        }
        int i9 = this.f1848u.f1994c;
        if (i9 == 0) {
            this.f1802J += write;
        }
        if (write == remaining) {
            if (i9 != 0) {
                AbstractC1506a.i(this.f1810S == this.f1808Q);
                this.f1803K = (this.f1804L * this.f1809R) + this.f1803K;
            }
            this.f1810S = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0044 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0043 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f() {
        ByteBuffer byteBuffer;
        if (!this.f1849v.e()) {
            e(Long.MIN_VALUE);
            return this.f1810S == null;
        }
        C1405d c1405d = this.f1849v;
        if (c1405d.e() && !c1405d.f17236d) {
            c1405d.f17236d = true;
            ((InterfaceC1408g) c1405d.f17234b.get(0)).e();
        }
        t(Long.MIN_VALUE);
        if (!this.f1849v.d() || ((byteBuffer = this.f1810S) != null && byteBuffer.hasRemaining())) {
        }
    }

    public final void g() {
        if (o()) {
            this.f1800H = 0L;
            this.f1801I = 0L;
            this.f1802J = 0L;
            this.f1803K = 0L;
            this.f1830g0 = false;
            this.f1804L = 0;
            this.f1795C = new u(this.f1796D, 0L, 0L);
            this.f1807O = 0L;
            this.f1794B = null;
            this.f1833i.clear();
            this.f1808Q = null;
            this.f1809R = 0;
            this.f1810S = null;
            this.f1812U = false;
            this.f1811T = false;
            this.f1813V = false;
            this.f1798F = null;
            this.f1799G = 0;
            this.f1824d.f1891o = 0L;
            C1405d c1405d = this.f1848u.f2000i;
            this.f1849v = c1405d;
            c1405d.b();
            AudioTrack audioTrack = this.f1831h.f1961c;
            audioTrack.getClass();
            if (audioTrack.getPlayState() == 3) {
                this.f1850w.pause();
            }
            if (p(this.f1850w)) {
                p2.b bVar = this.f1837k;
                bVar.getClass();
                this.f1850w.unregisterStreamEventCallback((z) bVar.f14913c);
                ((Handler) bVar.f14912b).removeCallbacksAndMessages(null);
            }
            i a2 = this.f1848u.a();
            t tVar = this.f1847t;
            if (tVar != null) {
                this.f1848u = tVar;
                this.f1847t = null;
            }
            p pVar = this.f1831h;
            pVar.f();
            pVar.f1961c = null;
            pVar.f1963e = null;
            s3.k kVar = this.f1853z;
            if (kVar != null) {
                v vVar = (v) kVar.f16023d;
                vVar.getClass();
                ((AudioTrack) kVar.f16021b).removeOnRoutingChangedListener(vVar);
                kVar.f16023d = null;
                this.f1853z = null;
            }
            AudioTrack audioTrack2 = this.f1850w;
            L5.c cVar = this.f1846s;
            Handler handler = new Handler(Looper.myLooper());
            synchronized (f1790n0) {
                try {
                    if (f1791o0 == null) {
                        String str = AbstractC1527v.f17731a;
                        f1791o0 = Executors.newSingleThreadScheduledExecutor(new j8.a(1));
                    }
                    f1792p0++;
                    f1791o0.schedule(new A6.k(audioTrack2, cVar, handler, a2, 3), 20L, TimeUnit.MILLISECONDS);
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f1850w = null;
        }
        w wVar = this.m;
        wVar.f2010c = null;
        wVar.f2008a = -9223372036854775807L;
        wVar.f2009b = -9223372036854775807L;
        w wVar2 = this.l;
        wVar2.f2010c = null;
        wVar2.f2008a = -9223372036854775807L;
        wVar2.f2009b = -9223372036854775807L;
        this.f1834i0 = 0L;
        this.f1836j0 = 0L;
        Handler handler2 = this.f1838k0;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
        }
    }

    public final C0041f h(C1372o c1372o) {
        int i9;
        boolean booleanValue;
        boolean isOffloadedPlaybackSupported;
        int playbackOffloadSupport;
        if (this.f1828f0) {
            return C0041f.f1917d;
        }
        C1361d c1361d = this.f1793A;
        A0.l lVar = this.f1842o;
        lVar.getClass();
        c1372o.getClass();
        c1361d.getClass();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 29 || (i9 = c1372o.f16950G) == -1) {
            return C0041f.f1917d;
        }
        Boolean bool = (Boolean) lVar.f51c;
        boolean z8 = false;
        if (bool != null) {
            booleanValue = bool.booleanValue();
        } else {
            Context context = (Context) lVar.f50b;
            if (context != null) {
                String parameters = AbstractC1404c.k(context).getParameters("offloadVariableRateSupported");
                lVar.f51c = Boolean.valueOf(parameters != null && parameters.equals("offloadVariableRateSupported=1"));
            } else {
                lVar.f51c = Boolean.FALSE;
            }
            booleanValue = ((Boolean) lVar.f51c).booleanValue();
        }
        String str = c1372o.f16970n;
        str.getClass();
        int c3 = AbstractC1341D.c(str, c1372o.f16969k);
        if (c3 == 0 || i10 < AbstractC1527v.p(c3)) {
            return C0041f.f1917d;
        }
        int q4 = AbstractC1527v.q(c1372o.f16949F);
        if (q4 == 0) {
            return C0041f.f1917d;
        }
        try {
            AudioFormat build = new AudioFormat.Builder().setSampleRate(i9).setChannelMask(q4).setEncoding(c3).build();
            if (i10 < 31) {
                isOffloadedPlaybackSupported = AudioManager.isOffloadedPlaybackSupported(build, (AudioAttributes) c1361d.a().f16873a);
                if (!isOffloadedPlaybackSupported) {
                    return C0041f.f1917d;
                }
                C0040e c0040e = new C0040e();
                c0040e.f1914a = true;
                c0040e.f1916c = booleanValue;
                return c0040e.a();
            }
            playbackOffloadSupport = AudioManager.getPlaybackOffloadSupport(build, (AudioAttributes) c1361d.a().f16873a);
            if (playbackOffloadSupport == 0) {
                return C0041f.f1917d;
            }
            C0040e c0040e2 = new C0040e();
            if (i10 > 32 && playbackOffloadSupport == 2) {
                z8 = true;
            }
            c0040e2.f1914a = true;
            c0040e2.f1915b = z8;
            c0040e2.f1916c = booleanValue;
            return c0040e2.a();
        } catch (IllegalArgumentException unused) {
            return C0041f.f1917d;
        }
    }

    public final int i(C1372o c1372o) {
        q();
        if ("audio/raw".equals(c1372o.f16970n)) {
            int i9 = c1372o.f16951H;
            if (!AbstractC1527v.G(i9)) {
                AbstractC1330t.i("Invalid PCM encoding: ", i9, "DefaultAudioSink");
                return 0;
            }
            if (i9 != 2) {
                return 1;
            }
        } else if (this.f1851x.d(c1372o, this.f1793A) == null) {
            return 0;
        }
        return 2;
    }

    public final long j() {
        return this.f1848u.f1994c == 0 ? this.f1800H / r0.f1993b : this.f1801I;
    }

    public final long k() {
        t tVar = this.f1848u;
        if (tVar.f1994c != 0) {
            return this.f1803K;
        }
        long j9 = this.f1802J;
        long j10 = tVar.f1995d;
        String str = AbstractC1527v.f17731a;
        return ((j9 + j10) - 1) / j10;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x039c, code lost:
    
        if (r14 == 0) goto L206;
     */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x00b3, code lost:
    
        if (n() == false) goto L12;
     */
    /* JADX WARN: Removed duplicated region for block: B:133:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0283  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean l(long j9, ByteBuffer byteBuffer, int i9) {
        int i10;
        long j10;
        int i11;
        int m;
        int i12;
        byte b9;
        int i13;
        byte b10;
        int i14;
        int i15;
        int i16;
        ByteBuffer byteBuffer2 = this.f1808Q;
        AbstractC1506a.c(byteBuffer2 == null || byteBuffer == byteBuffer2);
        t tVar = this.f1847t;
        p pVar = this.f1831h;
        if (tVar != null) {
            if (f()) {
                t tVar2 = this.f1847t;
                t tVar3 = this.f1848u;
                tVar2.getClass();
                if (tVar3.f1994c == tVar2.f1994c && tVar3.f1998g == tVar2.f1998g && tVar3.f1996e == tVar2.f1996e && tVar3.f1997f == tVar2.f1997f && tVar3.f1995d == tVar2.f1995d && tVar3.f2001j == tVar2.f2001j && tVar3.f2002k == tVar2.f2002k) {
                    this.f1848u = this.f1847t;
                    this.f1847t = null;
                    AudioTrack audioTrack = this.f1850w;
                    if (audioTrack != null && p(audioTrack) && this.f1848u.f2002k) {
                        if (this.f1850w.getPlayState() == 3) {
                            this.f1850w.setOffloadEndOfStream();
                            pVar.f1956D = true;
                            o oVar = pVar.f1963e;
                            if (oVar != null) {
                                oVar.f1944a.f1942f = true;
                            }
                        }
                        AudioTrack audioTrack2 = this.f1850w;
                        C1372o c1372o = this.f1848u.f1992a;
                        audioTrack2.setOffloadDelayPadding(c1372o.f16952I, c1372o.f16953J);
                        this.f1830g0 = true;
                    }
                } else {
                    s();
                    if (!m()) {
                        g();
                    }
                }
                a(j9);
            }
            return false;
        }
        boolean o8 = o();
        w wVar = this.l;
        if (!o8) {
            try {
            } catch (k e9) {
                if (e9.f1933b) {
                    throw e9;
                }
                wVar.c(e9);
                return false;
            }
        }
        wVar.f2010c = null;
        wVar.f2008a = -9223372036854775807L;
        wVar.f2009b = -9223372036854775807L;
        if (this.f1806N) {
            this.f1807O = Math.max(0L, j9);
            this.f1805M = false;
            this.f1806N = false;
            t tVar4 = this.f1848u;
            if (tVar4 != null && tVar4.f2001j) {
                v();
            }
            a(j9);
            if (this.f1814W) {
                r();
            }
        }
        k();
        AudioTrack audioTrack3 = pVar.f1961c;
        audioTrack3.getClass();
        audioTrack3.getPlayState();
        AudioTrack audioTrack4 = pVar.f1961c;
        audioTrack4.getClass();
        int underrunCount = audioTrack4.getUnderrunCount();
        boolean z8 = underrunCount > pVar.f1969k;
        pVar.f1969k = underrunCount;
        if (z8) {
            int i17 = pVar.f1962d;
            j10 = 0;
            long Y3 = AbstractC1527v.Y(pVar.f1965g);
            A a2 = (A) pVar.f1959a.f2012b;
            if (a2.f1846s != null) {
                i10 = 5;
                long elapsedRealtime = SystemClock.elapsedRealtime() - a2.f1826e0;
                h hVar = ((C) a2.f1846s.f4340a).f1856S0;
                Handler handler = hVar.f1923a;
                if (handler != null) {
                    handler.post(new RunnableC0042g(hVar, i17, Y3, elapsedRealtime));
                }
            } else {
                i10 = 5;
            }
        } else {
            i10 = 5;
            j10 = 0;
        }
        if (this.f1808Q == null) {
            AbstractC1506a.c(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (byteBuffer.hasRemaining()) {
                t tVar5 = this.f1848u;
                if (tVar5.f1994c != 0 && this.f1804L == 0) {
                    int i18 = tVar5.f1998g;
                    if (i18 != 20) {
                        m = 1024;
                        if (i18 != 30) {
                            switch (i18) {
                                case 5:
                                case 6:
                                    if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
                                        m = AbstractC0350b.f8288c[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
                                        break;
                                    } else {
                                        m = 1536;
                                        break;
                                    }
                                case 7:
                                case 8:
                                    break;
                                case ContentHandlerProxy.PROCESSING_INSTRUCTION /* 9 */:
                                    int position = byteBuffer.position();
                                    String str = AbstractC1527v.f17731a;
                                    int i19 = byteBuffer.getInt(position);
                                    if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                                        i19 = Integer.reverseBytes(i19);
                                    }
                                    if ((i19 & (-2097152)) == -2097152 && (i14 = (i19 >>> 19) & 3) != 1 && (i15 = (i19 >>> 17) & 3) != 0) {
                                        int i20 = (i19 >>> 12) & 15;
                                        int i21 = (i19 >>> 10) & 3;
                                        if (i20 != 0 && i20 != 15 && i21 != 3) {
                                            int i22 = 1152;
                                            if (i15 != 1) {
                                                if (i15 != 2) {
                                                    if (i15 != 3) {
                                                        throw new IllegalArgumentException();
                                                    }
                                                    i22 = 384;
                                                }
                                            } else if (i14 != 3) {
                                                i22 = 576;
                                            }
                                            m = i22;
                                            if (m == -1) {
                                                throw new IllegalArgumentException();
                                            }
                                        }
                                    }
                                    m = -1;
                                    if (m == -1) {
                                    }
                                    break;
                                case 10:
                                    break;
                                case ModuleDescriptor.MODULE_VERSION /* 11 */:
                                case 12:
                                    m = 2048;
                                    break;
                                default:
                                    char c3 = 16;
                                    switch (i18) {
                                        case 14:
                                            int position2 = byteBuffer.position();
                                            int limit = byteBuffer.limit() - 10;
                                            int i23 = position2;
                                            while (true) {
                                                if (i23 <= limit) {
                                                    String str2 = AbstractC1527v.f17731a;
                                                    int i24 = byteBuffer.getInt(i23 + 4);
                                                    char c9 = c3;
                                                    if (byteBuffer.order() != ByteOrder.BIG_ENDIAN) {
                                                        i24 = Integer.reverseBytes(i24);
                                                    }
                                                    if ((i24 & (-2)) == -126718022) {
                                                        i16 = i23 - position2;
                                                    } else {
                                                        i23++;
                                                        c3 = c9;
                                                    }
                                                } else {
                                                    i16 = -1;
                                                }
                                            }
                                            if (i16 == -1) {
                                                m = 0;
                                                break;
                                            } else {
                                                m = (40 << ((byteBuffer.get((byteBuffer.position() + i16) + ((byteBuffer.get((byteBuffer.position() + i16) + 7) & ForkServer.ERROR) == 187 ? 9 : 8)) >> 4) & 7)) * 16;
                                                break;
                                            }
                                        case 15:
                                            m = 512;
                                            break;
                                        case 16:
                                            break;
                                        case PipesServer.TIMEOUT_EXIT_CODE /* 17 */:
                                            byte[] bArr = new byte[16];
                                            int position3 = byteBuffer.position();
                                            byteBuffer.get(bArr);
                                            byteBuffer.position(position3);
                                            m = AbstractC0350b.q(new K(bArr, 16)).f7689c;
                                            break;
                                        case 18:
                                            break;
                                        default:
                                            throw new IllegalStateException(h.e.i(i18, "Unexpected audio encoding: "));
                                    }
                            }
                        }
                        if (byteBuffer.getInt(0) != -233094848 && byteBuffer.getInt(0) != -398277519) {
                            if (byteBuffer.getInt(0) == 622876772) {
                                m = 4096;
                            } else {
                                int position4 = byteBuffer.position();
                                byte b11 = byteBuffer.get(position4);
                                if (b11 != -2) {
                                    if (b11 == -1) {
                                        i12 = (byteBuffer.get(position4 + 4) & 7) << 4;
                                        b10 = byteBuffer.get(position4 + 7);
                                    } else if (b11 != 31) {
                                        i12 = (byteBuffer.get(position4 + 4) & 1) << 6;
                                        b9 = byteBuffer.get(position4 + 5);
                                    } else {
                                        i12 = (byteBuffer.get(position4 + 5) & 7) << 4;
                                        b10 = byteBuffer.get(position4 + 6);
                                    }
                                    i13 = b10 & 60;
                                    m = (((i13 >> 2) | i12) + 1) * 32;
                                } else {
                                    i12 = (byteBuffer.get(position4 + 5) & 1) << 6;
                                    b9 = byteBuffer.get(position4 + 4);
                                }
                                i13 = b9 & 252;
                                m = (((i13 >> 2) | i12) + 1) * 32;
                            }
                        }
                    } else {
                        if ((byteBuffer.get(i10) & 2) == 0) {
                            i11 = 0;
                        } else {
                            byte b12 = byteBuffer.get(26);
                            int i25 = 28;
                            int i26 = 28;
                            for (int i27 = 0; i27 < b12; i27++) {
                                i26 += byteBuffer.get(i27 + 27);
                            }
                            byte b13 = byteBuffer.get(i26 + 26);
                            for (int i28 = 0; i28 < b13; i28++) {
                                i25 += byteBuffer.get(i26 + 27 + i28);
                            }
                            i11 = i26 + i25;
                        }
                        int i29 = byteBuffer.get(i11 + 26) + 27 + i11;
                        m = (int) ((AbstractC0350b.m(byteBuffer.get(i29), byteBuffer.limit() - i29 > 1 ? byteBuffer.get(i29 + 1) : (byte) 0) * 48000) / 1000000);
                    }
                    this.f1804L = m;
                }
                if (this.f1794B != null) {
                    if (f()) {
                        a(j9);
                        this.f1794B = null;
                    }
                    return false;
                }
                long S8 = AbstractC1527v.S(this.f1848u.f1992a.f16950G, j() - this.f1824d.f1891o) + this.f1807O;
                if (!this.f1805M && Math.abs(S8 - j9) > 200000) {
                    L5.c cVar = this.f1846s;
                    if (cVar != null) {
                        cVar.R(new l("Unexpected audio track timestamp discontinuity: expected " + S8 + ", got " + j9));
                    }
                    this.f1805M = true;
                }
                if (this.f1805M) {
                    if (f()) {
                        long j11 = j9 - S8;
                        this.f1807O += j11;
                        this.f1805M = false;
                        a(j9);
                        L5.c cVar2 = this.f1846s;
                        if (cVar2 != null && j11 != j10) {
                            ((C) cVar2.f4340a).f1864a1 = true;
                        }
                    }
                    return false;
                }
                if (this.f1848u.f1994c == 0) {
                    this.f1800H += byteBuffer.remaining();
                } else {
                    this.f1801I = (this.f1804L * i9) + this.f1801I;
                }
                this.f1808Q = byteBuffer;
                this.f1809R = i9;
            }
            return true;
        }
        t(j9);
        if (!this.f1808Q.hasRemaining()) {
            this.f1808Q = null;
            this.f1809R = 0;
            return true;
        }
        long k2 = k();
        if (pVar.f1980x != -9223372036854775807L && k2 > j10) {
            pVar.f1958F.getClass();
            if (SystemClock.elapsedRealtime() - pVar.f1980x >= 200) {
                AbstractC1506a.A("DefaultAudioSink", "Resetting stalled audio track");
                g();
                return true;
            }
        }
        return false;
    }

    public final boolean m() {
        boolean isOffloadedPlayback;
        if (!o()) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 29) {
            isOffloadedPlayback = this.f1850w.isOffloadedPlayback();
            if (isOffloadedPlayback && this.f1813V) {
                return false;
            }
        }
        long k2 = k();
        p pVar = this.f1831h;
        long a2 = pVar.a();
        int i9 = pVar.f1964f;
        String str = AbstractC1527v.f17731a;
        return k2 > AbstractC1527v.U(a2, (long) i9, 1000000L, RoundingMode.UP);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean n() {
        boolean z8;
        AudioTrack c3;
        p2.b bVar;
        D0.o oVar;
        boolean equals;
        boolean z9;
        LogSessionId unused;
        w wVar = this.l;
        if (((Exception) wVar.f2010c) != null) {
            synchronized (f1790n0) {
                z9 = f1792p0 > 0;
            }
            if (z9 || SystemClock.elapsedRealtime() < wVar.f2009b) {
                z8 = true;
                if (!z8) {
                    return false;
                }
                try {
                    t tVar = this.f1848u;
                    tVar.getClass();
                    c3 = c(tVar);
                } catch (k e9) {
                    t tVar2 = this.f1848u;
                    if (tVar2.f1999h > 1000000) {
                        t tVar3 = new t(tVar2.f1992a, tVar2.f1993b, tVar2.f1994c, tVar2.f1995d, tVar2.f1996e, tVar2.f1997f, tVar2.f1998g, 1000000, tVar2.f2000i, tVar2.f2001j, tVar2.f2002k, tVar2.l);
                        try {
                            c3 = c(tVar3);
                            this.f1848u = tVar3;
                        } catch (k e10) {
                            e9.addSuppressed(e10);
                            if (this.f1848u.f1994c == 1) {
                                throw e9;
                            }
                            this.f1828f0 = true;
                            throw e9;
                        }
                    }
                    if (this.f1848u.f1994c == 1) {
                    }
                }
                this.f1850w = c3;
                if (p(c3)) {
                    AudioTrack audioTrack = this.f1850w;
                    if (this.f1837k == null) {
                        this.f1837k = new p2.b(this);
                    }
                    p2.b bVar2 = this.f1837k;
                    Handler handler = (Handler) bVar2.f14912b;
                    Objects.requireNonNull(handler);
                    audioTrack.registerStreamEventCallback(new y(handler, 0), (z) bVar2.f14913c);
                    t tVar4 = this.f1848u;
                    if (tVar4.f2002k) {
                        AudioTrack audioTrack2 = this.f1850w;
                        C1372o c1372o = tVar4.f1992a;
                        audioTrack2.setOffloadDelayPadding(c1372o.f16952I, c1372o.f16953J);
                    }
                }
                int i9 = Build.VERSION.SDK_INT;
                if (i9 >= 31 && (oVar = this.f1845r) != null) {
                    AudioTrack audioTrack3 = this.f1850w;
                    LogSessionId a2 = oVar.a();
                    unused = LogSessionId.LOG_SESSION_ID_NONE;
                    equals = a2.equals(LogSessionId.LOG_SESSION_ID_NONE);
                    if (!equals) {
                        audioTrack3.setLogSessionId(a2);
                    }
                }
                AudioTrack audioTrack4 = this.f1850w;
                t tVar5 = this.f1848u;
                int i10 = tVar5.f1994c;
                int i11 = tVar5.f1998g;
                int i12 = tVar5.f1995d;
                int i13 = tVar5.f1999h;
                p pVar = this.f1831h;
                pVar.f1961c = audioTrack4;
                pVar.f1962d = i13;
                pVar.f1963e = new o(audioTrack4, pVar.f1959a);
                pVar.f1964f = audioTrack4.getSampleRate();
                boolean G8 = AbstractC1527v.G(i11);
                pVar.f1972p = G8;
                pVar.f1965g = G8 ? AbstractC1527v.S(pVar.f1964f, i13 / i12) : -9223372036854775807L;
                pVar.f1975s = 0L;
                pVar.f1976t = 0L;
                pVar.f1956D = false;
                pVar.f1957E = 0L;
                pVar.f1979w = -9223372036854775807L;
                pVar.f1980x = -9223372036854775807L;
                pVar.f1973q = 0L;
                pVar.f1971o = 0L;
                pVar.f1966h = 1.0f;
                pVar.f1969k = 0;
                pVar.f1968j = -9223372036854775807L;
                pVar.f1953A = this.f1840m0;
                if (o()) {
                    this.f1850w.setVolume(this.P);
                }
                this.f1819a0.getClass();
                D0.n nVar = this.f1821b0;
                if (nVar != null) {
                    this.f1850w.setPreferredDevice((AudioDeviceInfo) nVar.f1314b);
                    C0039d c0039d = this.f1852y;
                    if (c0039d != null) {
                        c0039d.b((AudioDeviceInfo) this.f1821b0.f1314b);
                    }
                }
                C0039d c0039d2 = this.f1852y;
                if (c0039d2 != null) {
                    this.f1853z = new s3.k(this.f1850w, c0039d2);
                }
                this.f1806N = true;
                int audioSessionId = this.f1850w.getAudioSessionId();
                boolean z10 = audioSessionId != this.f1816Y;
                this.f1816Y = audioSessionId;
                L5.c cVar = this.f1846s;
                if (cVar != null) {
                    i a4 = this.f1848u.a();
                    h hVar = ((C) cVar.f4340a).f1856S0;
                    Handler handler2 = hVar.f1923a;
                    if (handler2 != null) {
                        handler2.post(new RunnableC0042g(hVar, a4, 1));
                    }
                    if (z10) {
                        this.f1817Z = true;
                        L5.c cVar2 = this.f1846s;
                        int i14 = this.f1816Y;
                        C c9 = (C) cVar2.f4340a;
                        if (i9 >= 35 && (bVar = c9.f1858U0) != null) {
                            bVar.B(i14);
                        }
                        h hVar2 = c9.f1856S0;
                        Handler handler3 = hVar2.f1923a;
                        if (handler3 != null) {
                            handler3.post(new M(hVar2, i14, 1));
                        }
                    }
                }
                return true;
            }
        }
        z8 = false;
        if (!z8) {
        }
    }

    public final boolean o() {
        return this.f1850w != null;
    }

    public final void q() {
        Context context;
        C0037b c0037b;
        Looper myLooper = Looper.myLooper();
        boolean z8 = this.f1852y == null || this.f1832h0 == myLooper;
        StringBuilder sb = new StringBuilder("DefaultAudioSink accessed on multiple threads: ");
        Looper looper = this.f1832h0;
        sb.append(looper == null ? "null" : looper.getThread().getName());
        sb.append(" and ");
        sb.append(myLooper != null ? myLooper.getThread().getName() : "null");
        AbstractC1506a.h(sb.toString(), z8);
        if (this.f1852y == null && (context = this.f1818a) != null) {
            this.f1832h0 = myLooper;
            C0039d c0039d = new C0039d(context, new C0030x(this, 10), this.f1793A, this.f1821b0);
            this.f1852y = c0039d;
            if (c0039d.f1913j) {
                c0037b = c0039d.f1910g;
                c0037b.getClass();
            } else {
                c0039d.f1913j = true;
                C0038c c0038c = c0039d.f1909f;
                if (c0038c != null) {
                    c0038c.f1901a.registerContentObserver(c0038c.f1902b, false, c0038c);
                }
                Handler handler = c0039d.f1906c;
                Context context2 = c0039d.f1904a;
                B6.d dVar = c0039d.f1907d;
                if (dVar != null) {
                    AbstractC1404c.k(context2).registerAudioDeviceCallback(dVar, handler);
                }
                C0037b b9 = C0037b.b(context2, context2.registerReceiver(c0039d.f1908e, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler), c0039d.f1912i, c0039d.f1911h);
                c0039d.f1910g = b9;
                c0037b = b9;
            }
            this.f1851x = c0037b;
        }
        this.f1851x.getClass();
    }

    public final void r() {
        this.f1814W = true;
        if (o()) {
            p pVar = this.f1831h;
            if (pVar.f1979w != -9223372036854775807L) {
                pVar.f1958F.getClass();
                pVar.f1979w = AbstractC1527v.M(SystemClock.elapsedRealtime());
            }
            pVar.f1968j = AbstractC1527v.S(pVar.f1964f, pVar.b());
            o oVar = pVar.f1963e;
            oVar.getClass();
            oVar.a(0);
            if (!this.f1812U || p(this.f1850w)) {
                this.f1850w.play();
            }
        }
    }

    public final void s() {
        if (this.f1812U) {
            return;
        }
        this.f1812U = true;
        long k2 = k();
        p pVar = this.f1831h;
        pVar.f1981y = pVar.b();
        pVar.f1958F.getClass();
        pVar.f1979w = AbstractC1527v.M(SystemClock.elapsedRealtime());
        pVar.f1982z = k2;
        if (p(this.f1850w)) {
            this.f1813V = false;
        }
        this.f1850w.stop();
        this.f1799G = 0;
    }

    public final void t(long j9) {
        ByteBuffer byteBuffer;
        e(j9);
        if (this.f1810S != null) {
            return;
        }
        if (!this.f1849v.e()) {
            ByteBuffer byteBuffer2 = this.f1808Q;
            if (byteBuffer2 != null) {
                w(byteBuffer2);
                e(j9);
                return;
            }
            return;
        }
        while (!this.f1849v.d()) {
            do {
                C1405d c1405d = this.f1849v;
                if (c1405d.e()) {
                    ByteBuffer byteBuffer3 = c1405d.f17235c[c1405d.c()];
                    if (byteBuffer3.hasRemaining()) {
                        byteBuffer = byteBuffer3;
                    } else {
                        c1405d.f(InterfaceC1408g.f17242a);
                        byteBuffer = c1405d.f17235c[c1405d.c()];
                    }
                } else {
                    byteBuffer = InterfaceC1408g.f17242a;
                }
                if (byteBuffer.hasRemaining()) {
                    w(byteBuffer);
                    e(j9);
                } else {
                    ByteBuffer byteBuffer4 = this.f1808Q;
                    if (byteBuffer4 == null || !byteBuffer4.hasRemaining()) {
                        return;
                    }
                    C1405d c1405d2 = this.f1849v;
                    ByteBuffer byteBuffer5 = this.f1808Q;
                    if (c1405d2.e() && !c1405d2.f17236d) {
                        c1405d2.f(byteBuffer5);
                    }
                }
            } while (this.f1810S == null);
            return;
        }
    }

    public final void u() {
        g();
        C1448I listIterator = this.f1829g.listIterator(0);
        while (listIterator.hasNext()) {
            ((InterfaceC1408g) listIterator.next()).a();
        }
        this.f1825e.a();
        this.f1827f.a();
        C1405d c1405d = this.f1849v;
        if (c1405d != null) {
            int i9 = 0;
            while (true) {
                i0 i0Var = c1405d.f17233a;
                if (i9 >= i0Var.f17554d) {
                    break;
                }
                InterfaceC1408g interfaceC1408g = (InterfaceC1408g) i0Var.get(i9);
                interfaceC1408g.flush();
                interfaceC1408g.a();
                i9++;
            }
            c1405d.f17235c = new ByteBuffer[0];
            C1406e c1406e = C1406e.f17237e;
            c1405d.f17236d = false;
        }
        this.f1814W = false;
        this.f1828f0 = false;
    }

    public final void v() {
        if (o()) {
            try {
                this.f1850w.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(this.f1796D.f16764a).setPitch(this.f1796D.f16765b).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e9) {
                AbstractC1506a.B("DefaultAudioSink", "Failed to set playback params", e9);
            }
            C1344G c1344g = new C1344G(this.f1850w.getPlaybackParams().getSpeed(), this.f1850w.getPlaybackParams().getPitch());
            this.f1796D = c1344g;
            p pVar = this.f1831h;
            pVar.f1966h = c1344g.f16764a;
            o oVar = pVar.f1963e;
            if (oVar != null) {
                oVar.a(0);
            }
            pVar.f();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01ec A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0055 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void w(ByteBuffer byteBuffer) {
        ByteBuffer byteBuffer2;
        int i9;
        byte b9;
        int i10;
        int i11;
        AbstractC1506a.i(this.f1810S == null);
        if (byteBuffer.hasRemaining()) {
            if (this.f1848u.f1994c == 0) {
                int U8 = (int) AbstractC1527v.U(AbstractC1527v.M(20L), this.f1848u.f1996e, 1000000L, RoundingMode.UP);
                long k2 = k();
                long j9 = U8;
                if (k2 < j9) {
                    t tVar = this.f1848u;
                    int i12 = tVar.f1998g;
                    int i13 = (int) k2;
                    byteBuffer2 = ByteBuffer.allocateDirect(byteBuffer.remaining()).order(ByteOrder.nativeOrder());
                    int position = byteBuffer.position();
                    while (byteBuffer.hasRemaining() && i13 < U8) {
                        if (i12 != 2) {
                            if (i12 == 3) {
                                i11 = (byteBuffer.get() & ForkServer.ERROR) << 24;
                            } else if (i12 == 4) {
                                float h9 = AbstractC1527v.h(byteBuffer.getFloat(), -1.0f, 1.0f);
                                i11 = (int) (h9 < 0.0f ? (-h9) * (-2.1474836E9f) : h9 * 2.1474836E9f);
                            } else if (i12 == 21) {
                                i9 = ((byteBuffer.get() & ForkServer.ERROR) << 8) | ((byteBuffer.get() & ForkServer.ERROR) << 16);
                                b9 = byteBuffer.get();
                            } else if (i12 != 22) {
                                if (i12 == 268435456) {
                                    i9 = (byteBuffer.get() & ForkServer.ERROR) << 24;
                                    i10 = (byteBuffer.get() & ForkServer.ERROR) << 16;
                                } else if (i12 == 1342177280) {
                                    i9 = ((byteBuffer.get() & ForkServer.ERROR) << 24) | ((byteBuffer.get() & ForkServer.ERROR) << 16);
                                    i10 = (byteBuffer.get() & ForkServer.ERROR) << 8;
                                } else {
                                    if (i12 != 1610612736) {
                                        throw new IllegalStateException();
                                    }
                                    i9 = ((byteBuffer.get() & ForkServer.ERROR) << 24) | ((byteBuffer.get() & ForkServer.ERROR) << 16) | ((byteBuffer.get() & ForkServer.ERROR) << 8);
                                    i10 = byteBuffer.get() & ForkServer.ERROR;
                                }
                                i11 = i9 | i10;
                            } else {
                                i9 = (byteBuffer.get() & ForkServer.ERROR) | ((byteBuffer.get() & ForkServer.ERROR) << 8) | ((byteBuffer.get() & ForkServer.ERROR) << 16);
                                b9 = byteBuffer.get();
                            }
                            int i14 = (int) ((i11 * i13) / j9);
                            if (i12 != 2) {
                                byteBuffer2.put((byte) (i14 >> 16));
                                byteBuffer2.put((byte) (i14 >> 24));
                            } else if (i12 == 3) {
                                byteBuffer2.put((byte) (i14 >> 24));
                            } else if (i12 != 4) {
                                if (i12 == 21) {
                                    byteBuffer2.put((byte) (i14 >> 8));
                                    byteBuffer2.put((byte) (i14 >> 16));
                                    byteBuffer2.put((byte) (i14 >> 24));
                                } else if (i12 == 22) {
                                    byteBuffer2.put((byte) i14);
                                    byteBuffer2.put((byte) (i14 >> 8));
                                    byteBuffer2.put((byte) (i14 >> 16));
                                    byteBuffer2.put((byte) (i14 >> 24));
                                } else if (i12 == 268435456) {
                                    byteBuffer2.put((byte) (i14 >> 24));
                                    byteBuffer2.put((byte) (i14 >> 16));
                                } else if (i12 == 1342177280) {
                                    byteBuffer2.put((byte) (i14 >> 24));
                                    byteBuffer2.put((byte) (i14 >> 16));
                                    byteBuffer2.put((byte) (i14 >> 8));
                                } else {
                                    if (i12 != 1610612736) {
                                        throw new IllegalStateException();
                                    }
                                    byteBuffer2.put((byte) (i14 >> 24));
                                    byteBuffer2.put((byte) (i14 >> 16));
                                    byteBuffer2.put((byte) (i14 >> 8));
                                    byteBuffer2.put((byte) i14);
                                }
                            } else if (i14 < 0) {
                                byteBuffer2.putFloat((-i14) / (-2.1474836E9f));
                            } else {
                                byteBuffer2.putFloat(i14 / 2.1474836E9f);
                            }
                            if (byteBuffer.position() != tVar.f1995d + position) {
                                i13++;
                                position = byteBuffer.position();
                            }
                        } else {
                            i9 = (byteBuffer.get() & ForkServer.ERROR) << 16;
                            b9 = byteBuffer.get();
                        }
                        i10 = (b9 & ForkServer.ERROR) << 24;
                        i11 = i9 | i10;
                        int i142 = (int) ((i11 * i13) / j9);
                        if (i12 != 2) {
                        }
                        if (byteBuffer.position() != tVar.f1995d + position) {
                        }
                    }
                    byteBuffer2.put(byteBuffer);
                    byteBuffer2.flip();
                    this.f1810S = byteBuffer2;
                }
            }
            byteBuffer2 = byteBuffer;
            this.f1810S = byteBuffer2;
        }
    }
}
