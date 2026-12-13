package E0;

import C0.C0014g;
import C0.C0015h;
import C0.C0030x;
import C0.I;
import C0.O;
import C0.Z;
import C0.u0;
import C0.v0;
import a1.AbstractC0350b;
import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioTrack;
import android.media.LoudnessCodecController;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import org.apache.tika.mime.MimeTypesReaderMetKeys;
import v0.AbstractC1341D;
import v0.C1344G;
import v0.C1361d;
import v0.C1362e;
import v0.C1371n;
import v0.C1372o;
import w0.AbstractC1404c;
import w0.C1411j;
import x4.AbstractC1451L;
import x4.i0;
import y0.AbstractC1506a;
import y0.AbstractC1508c;
import y0.AbstractC1527v;
import y0.C1523r;

/* loaded from: classes.dex */
public final class C extends L0.s implements Z {

    /* renamed from: S0, reason: collision with root package name */
    public final h f1856S0;

    /* renamed from: T0, reason: collision with root package name */
    public final A f1857T0;

    /* renamed from: U0, reason: collision with root package name */
    public final p2.b f1858U0;

    /* renamed from: V0, reason: collision with root package name */
    public int f1859V0;

    /* renamed from: W0, reason: collision with root package name */
    public boolean f1860W0;

    /* renamed from: X0, reason: collision with root package name */
    public C1372o f1861X0;

    /* renamed from: Y0, reason: collision with root package name */
    public C1372o f1862Y0;

    /* renamed from: Z0, reason: collision with root package name */
    public long f1863Z0;

    /* renamed from: a1, reason: collision with root package name */
    public boolean f1864a1;

    /* renamed from: b1, reason: collision with root package name */
    public boolean f1865b1;

    /* renamed from: c1, reason: collision with root package name */
    public boolean f1866c1;
    public int d1;

    /* renamed from: e1, reason: collision with root package name */
    public boolean f1867e1;

    /* renamed from: f1, reason: collision with root package name */
    public long f1868f1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(Context context, L0.k kVar, Handler handler, I i9, A a2) {
        super(1, kVar, 44100.0f);
        p2.b bVar = Build.VERSION.SDK_INT >= 35 ? new p2.b(12) : null;
        context.getApplicationContext();
        this.f1857T0 = a2;
        this.f1858U0 = bVar;
        this.d1 = -1000;
        this.f1856S0 = new h(handler, i9, 0);
        this.f1868f1 = -9223372036854775807L;
        a2.f1846s = new L5.c(this);
    }

    @Override // C0.Z
    public final void D(C1344G c1344g) {
        A a2 = this.f1857T0;
        a2.getClass();
        a2.f1796D = new C1344G(AbstractC1527v.h(c1344g.f16764a, 0.1f, 8.0f), AbstractC1527v.h(c1344g.f16765b, 0.1f, 8.0f));
        t tVar = a2.f1848u;
        if (tVar != null && tVar.f2001j) {
            a2.v();
            return;
        }
        u uVar = new u(c1344g, -9223372036854775807L, -9223372036854775807L);
        if (a2.o()) {
            a2.f1794B = uVar;
        } else {
            a2.f1795C = uVar;
        }
    }

    @Override // C0.Z
    public final long F() {
        if (this.f860u == 2) {
            N0();
        }
        return this.f1863Z0;
    }

    @Override // L0.s
    public final boolean H0(C1372o c1372o) {
        v0 v0Var = this.f856d;
        v0Var.getClass();
        if (v0Var.f1026a != 0) {
            int M02 = M0(c1372o);
            if ((M02 & 512) != 0) {
                v0 v0Var2 = this.f856d;
                v0Var2.getClass();
                if (v0Var2.f1026a == 2 || (M02 & 1024) != 0 || (c1372o.f16952I == 0 && c1372o.f16953J == 0)) {
                    return true;
                }
            }
        }
        return this.f1857T0.i(c1372o) != 0;
    }

    @Override // L0.s, C0.AbstractC0013f
    public final void I() {
        h hVar = this.f1856S0;
        this.f1865b1 = true;
        this.f1861X0 = null;
        this.f1868f1 = -9223372036854775807L;
        try {
            this.f1857T0.g();
            try {
                super.I();
            } finally {
            }
        } catch (Throwable th) {
            try {
                super.I();
                throw th;
            } finally {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0043, code lost:
    
        if ((r5.isEmpty() ? null : (L0.o) r5.get(0)) != null) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x010a  */
    @Override // L0.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int I0(L0.j jVar, C1372o c1372o) {
        int i9;
        String str;
        C1371n c1371n;
        i0 f9;
        L0.o oVar;
        boolean z8;
        if (!AbstractC1341D.i(c1372o.f16970n)) {
            return u0.A(0, 0, 0, 0);
        }
        boolean z9 = true;
        int i10 = c1372o.f16958O;
        boolean z10 = i10 != 0;
        boolean z11 = i10 == 0 || i10 == 2;
        int i11 = 8;
        A a2 = this.f1857T0;
        if (z11) {
            if (z10) {
                List d4 = L0.y.d("audio/raw", false, false);
            }
            i9 = M0(c1372o);
            if (a2.i(c1372o) != 0) {
                return u0.A(4, 8, 32, i9);
            }
            str = c1372o.f16970n;
            if (!"audio/raw".equals(str) && a2.i(c1372o) == 0) {
                return u0.A(1, 0, 0, 0);
            }
            c1371n = new C1371n();
            c1371n.m = AbstractC1341D.n("audio/raw");
            c1371n.f16910E = c1372o.f16949F;
            c1371n.f16911F = c1372o.f16950G;
            c1371n.f16912G = 2;
            if (a2.i(new C1372o(c1371n)) != 0) {
                return u0.A(1, 0, 0, 0);
            }
            if (str == null) {
                f9 = i0.f17552e;
            } else {
                if (a2.i(c1372o) != 0) {
                    List d7 = L0.y.d("audio/raw", false, false);
                    L0.o oVar2 = d7.isEmpty() ? null : (L0.o) d7.get(0);
                    if (oVar2 != null) {
                        f9 = AbstractC1451L.H(oVar2);
                    }
                }
                f9 = L0.y.f(jVar, c1372o, false, false);
            }
            if (f9.isEmpty()) {
                return u0.A(1, 0, 0, 0);
            }
            if (!z11) {
                return u0.A(2, 0, 0, 0);
            }
            L0.o oVar3 = (L0.o) f9.get(0);
            boolean e9 = oVar3.e(c1372o);
            if (!e9) {
                for (int i12 = 1; i12 < f9.f17554d; i12++) {
                    oVar = (L0.o) f9.get(i12);
                    if (oVar.e(c1372o)) {
                        z8 = false;
                        break;
                    }
                }
            }
            oVar = oVar3;
            z8 = true;
            z9 = e9;
            int i13 = z9 ? 4 : 3;
            if (z9 && oVar.f(c1372o)) {
                i11 = 16;
            }
            return (oVar.f4192g ? 64 : 0) | i13 | i11 | 32 | (z8 ? 128 : 0) | i9;
        }
        i9 = 0;
        str = c1372o.f16970n;
        if (!"audio/raw".equals(str)) {
        }
        c1371n = new C1371n();
        c1371n.m = AbstractC1341D.n("audio/raw");
        c1371n.f16910E = c1372o.f16949F;
        c1371n.f16911F = c1372o.f16950G;
        c1371n.f16912G = 2;
        if (a2.i(new C1372o(c1371n)) != 0) {
        }
    }

    @Override // C0.AbstractC0013f
    public final void J(boolean z8, boolean z9) {
        C0014g c0014g = new C0014g();
        this.f4221J0 = c0014g;
        h hVar = this.f1856S0;
        Handler handler = hVar.f1923a;
        if (handler != null) {
            handler.post(new RunnableC0042g(hVar, c0014g, 4));
        }
        v0 v0Var = this.f856d;
        v0Var.getClass();
        boolean z10 = v0Var.f1027b;
        A a2 = this.f1857T0;
        if (z10) {
            AbstractC1506a.i(a2.f1815X);
            if (!a2.f1823c0) {
                a2.f1823c0 = true;
                a2.g();
            }
        } else if (a2.f1823c0) {
            a2.f1823c0 = false;
            a2.g();
        }
        D0.o oVar = this.f858f;
        oVar.getClass();
        a2.f1845r = oVar;
        C1523r c1523r = this.f859t;
        c1523r.getClass();
        a2.f1831h.f1958F = c1523r;
    }

    @Override // L0.s, C0.AbstractC0013f
    public final void K(long j9, boolean z8) {
        super.K(j9, z8);
        this.f1857T0.g();
        this.f1863Z0 = j9;
        this.f1868f1 = -9223372036854775807L;
        this.f1866c1 = false;
        this.f1864a1 = true;
    }

    @Override // C0.AbstractC0013f
    public final void L() {
        p2.b bVar;
        C0039d c0039d = this.f1857T0.f1852y;
        if (c0039d != null && c0039d.f1913j) {
            c0039d.f1910g = null;
            Context context = c0039d.f1904a;
            B6.d dVar = c0039d.f1907d;
            if (dVar != null) {
                AbstractC1404c.k(context).unregisterAudioDeviceCallback(dVar);
            }
            context.unregisterReceiver(c0039d.f1908e);
            C0038c c0038c = c0039d.f1909f;
            if (c0038c != null) {
                c0038c.f1901a.unregisterContentObserver(c0038c);
            }
            c0039d.f1913j = false;
        }
        if (Build.VERSION.SDK_INT < 35 || (bVar = this.f1858U0) == null) {
            return;
        }
        ((HashSet) bVar.f14912b).clear();
        LoudnessCodecController loudnessCodecController = (LoudnessCodecController) bVar.f14914d;
        if (loudnessCodecController != null) {
            loudnessCodecController.close();
        }
    }

    @Override // C0.AbstractC0013f
    public final void M() {
        A a2 = this.f1857T0;
        this.f1866c1 = false;
        this.f1868f1 = -9223372036854775807L;
        try {
            try {
                this.f4261s0 = false;
                y0();
                w0();
                L5.c cVar = this.f4236S;
                if (cVar != null) {
                    cVar.U(null);
                }
                this.f4236S = null;
            } catch (Throwable th) {
                L5.c cVar2 = this.f4236S;
                if (cVar2 != null) {
                    cVar2.U(null);
                }
                this.f4236S = null;
                throw th;
            }
        } finally {
            if (this.f1865b1) {
                this.f1865b1 = false;
                a2.u();
            }
        }
    }

    public final int M0(C1372o c1372o) {
        C0041f h9 = this.f1857T0.h(c1372o);
        if (!h9.f1918a) {
            return 0;
        }
        int i9 = h9.f1919b ? 1536 : 512;
        return h9.f1920c ? i9 | 2048 : i9;
    }

    @Override // C0.AbstractC0013f
    public final void N() {
        this.f1857T0.r();
        this.f1867e1 = true;
    }

    public final void N0() {
        long j9;
        ArrayDeque arrayDeque;
        long j10;
        b();
        A a2 = this.f1857T0;
        if (!a2.o() || a2.f1806N) {
            j9 = Long.MIN_VALUE;
        } else {
            long min = Math.min(a2.f1831h.a(), AbstractC1527v.S(a2.f1848u.f1996e, a2.k()));
            while (true) {
                arrayDeque = a2.f1833i;
                if (arrayDeque.isEmpty() || min < ((u) arrayDeque.getFirst()).f2005c) {
                    break;
                } else {
                    a2.f1795C = (u) arrayDeque.remove();
                }
            }
            u uVar = a2.f1795C;
            long j11 = min - uVar.f2005c;
            long y8 = AbstractC1527v.y(j11, uVar.f2003a.f16764a);
            boolean isEmpty = arrayDeque.isEmpty();
            p2.b bVar = a2.f1820b;
            if (isEmpty) {
                C1411j c1411j = (C1411j) bVar.f14914d;
                if (c1411j.isActive()) {
                    if (c1411j.f17282o >= 1024) {
                        long j12 = c1411j.f17281n;
                        c1411j.f17279j.getClass();
                        long j13 = j12 - ((r12.f17260k * r12.f17251b) * 2);
                        int i9 = c1411j.f17277h.f17238a;
                        int i10 = c1411j.f17276g.f17238a;
                        j11 = i9 == i10 ? AbstractC1527v.U(j11, j13, c1411j.f17282o, RoundingMode.DOWN) : AbstractC1527v.U(j11, j13 * i9, c1411j.f17282o * i10, RoundingMode.DOWN);
                    } else {
                        j11 = (long) (c1411j.f17272c * j11);
                    }
                }
                u uVar2 = a2.f1795C;
                j10 = uVar2.f2004b + j11;
                uVar2.f2006d = j11 - y8;
            } else {
                u uVar3 = a2.f1795C;
                j10 = uVar3.f2004b + y8 + uVar3.f2006d;
            }
            long j14 = ((E) bVar.f14913c).f1880q;
            j9 = AbstractC1527v.S(a2.f1848u.f1996e, j14) + j10;
            long j15 = a2.f1834i0;
            if (j14 > j15) {
                long S8 = AbstractC1527v.S(a2.f1848u.f1996e, j14 - j15);
                a2.f1834i0 = j14;
                a2.f1836j0 += S8;
                if (a2.f1838k0 == null) {
                    a2.f1838k0 = new Handler(Looper.myLooper());
                }
                a2.f1838k0.removeCallbacksAndMessages(null);
                a2.f1838k0.postDelayed(new A6.m(a2, 8), 100L);
            }
        }
        if (j9 != Long.MIN_VALUE) {
            if (!this.f1864a1) {
                j9 = Math.max(this.f1863Z0, j9);
            }
            this.f1863Z0 = j9;
            this.f1864a1 = false;
        }
    }

    @Override // C0.AbstractC0013f
    public final void O() {
        N0();
        this.f1867e1 = false;
        A a2 = this.f1857T0;
        a2.f1814W = false;
        if (a2.o()) {
            p pVar = a2.f1831h;
            pVar.f();
            if (pVar.f1979w == -9223372036854775807L) {
                o oVar = pVar.f1963e;
                oVar.getClass();
                oVar.a(0);
            }
            pVar.f1981y = pVar.b();
            if (!a2.f1812U || A.p(a2.f1850w)) {
                a2.f1850w.pause();
            }
        }
    }

    @Override // L0.s
    public final C0015h S(L0.o oVar, C1372o c1372o, C1372o c1372o2) {
        C0015h b9 = oVar.b(c1372o, c1372o2);
        boolean z8 = this.f4236S == null && H0(c1372o2);
        int i9 = b9.f890e;
        if (z8) {
            i9 |= 32768;
        }
        "OMX.google.raw.decoder".equals(oVar.f4186a);
        if (c1372o2.f16971o > this.f1859V0) {
            i9 |= 64;
        }
        int i10 = i9;
        return new C0015h(oVar.f4186a, c1372o, c1372o2, i10 == 0 ? b9.f889d : 0, i10);
    }

    @Override // L0.s
    public final float a0(float f9, C1372o c1372o, C1372o[] c1372oArr) {
        int i9 = -1;
        for (C1372o c1372o2 : c1372oArr) {
            int i10 = c1372o2.f16950G;
            if (i10 != -1) {
                i9 = Math.max(i9, i10);
            }
        }
        if (i9 == -1) {
            return -1.0f;
        }
        return i9 * f9;
    }

    @Override // C0.AbstractC0013f, C0.t0
    public final boolean b() {
        if (!this.f4213F0) {
            return false;
        }
        A a2 = this.f1857T0;
        if (a2.o()) {
            return a2.f1811T && !a2.m();
        }
        return true;
    }

    @Override // L0.s
    public final ArrayList b0(L0.j jVar, C1372o c1372o, boolean z8) {
        i0 f9;
        if (c1372o.f16970n == null) {
            f9 = i0.f17552e;
        } else {
            if (this.f1857T0.i(c1372o) != 0) {
                List d4 = L0.y.d("audio/raw", false, false);
                L0.o oVar = d4.isEmpty() ? null : (L0.o) d4.get(0);
                if (oVar != null) {
                    f9 = AbstractC1451L.H(oVar);
                }
            }
            f9 = L0.y.f(jVar, c1372o, z8, false);
        }
        HashMap hashMap = L0.y.f4275a;
        ArrayList arrayList = new ArrayList(f9);
        Collections.sort(arrayList, new L0.t(new C0030x(c1372o, 15)));
        return arrayList;
    }

    @Override // L0.s
    public final long c0(long j9, long j10) {
        long U8;
        boolean z8 = this.f1868f1 != -9223372036854775807L;
        if (this.f1867e1) {
            A a2 = this.f1857T0;
            if (a2.o()) {
                AudioTrack audioTrack = a2.f1850w;
                t tVar = a2.f1848u;
                if (tVar.f1994c == 0) {
                    U8 = AbstractC1527v.S(tVar.f1996e, audioTrack.getBufferSizeInFrames());
                } else {
                    long bufferSizeInFrames = audioTrack.getBufferSizeInFrames();
                    int k2 = AbstractC0350b.k(tVar.f1998g);
                    AbstractC1506a.i(k2 != -2147483647);
                    U8 = AbstractC1527v.U(bufferSizeInFrames, 1000000L, k2, RoundingMode.DOWN);
                }
            } else {
                U8 = -9223372036854775807L;
            }
            if (z8 && U8 != -9223372036854775807L) {
                float min = Math.min(U8, this.f1868f1 - j9);
                C1344G c1344g = a2.f1796D;
                float f9 = c1344g != null ? c1344g.f16764a : 1.0f;
                this.f859t.getClass();
                return Math.max(10000L, ((long) ((min / f9) / 2.0f)) - (AbstractC1527v.M(SystemClock.elapsedRealtime()) - j10));
            }
        } else if (z8 || this.f4213F0) {
            return 1000000L;
        }
        return 10000L;
    }

    @Override // L0.s
    public final com.google.crypto.tink.internal.r d0(L0.o oVar, C1372o c1372o, MediaCrypto mediaCrypto, float f9) {
        C1372o[] c1372oArr = this.f862w;
        c1372oArr.getClass();
        String str = oVar.f4186a;
        "OMX.google.raw.decoder".equals(str);
        int i9 = c1372o.f16971o;
        if (c1372oArr.length != 1) {
            for (C1372o c1372o2 : c1372oArr) {
                if (oVar.b(c1372o, c1372o2).f889d != 0) {
                    "OMX.google.raw.decoder".equals(str);
                    i9 = Math.max(i9, c1372o2.f16971o);
                }
            }
        }
        this.f1859V0 = i9;
        this.f1860W0 = str.equals("OMX.google.opus.decoder") || str.equals("c2.android.opus.decoder") || str.equals("OMX.google.vorbis.decoder") || str.equals("c2.android.vorbis.decoder");
        int i10 = this.f1859V0;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", oVar.f4188c);
        int i11 = c1372o.f16949F;
        mediaFormat.setInteger("channel-count", i11);
        int i12 = c1372o.f16950G;
        mediaFormat.setInteger("sample-rate", i12);
        AbstractC1506a.z(mediaFormat, c1372o.f16973q);
        AbstractC1506a.v(mediaFormat, "max-input-size", i10);
        int i13 = Build.VERSION.SDK_INT;
        mediaFormat.setInteger(MimeTypesReaderMetKeys.MAGIC_PRIORITY_ATTR, 0);
        if (f9 != -1.0f) {
            mediaFormat.setFloat("operating-rate", f9);
        }
        String str2 = c1372o.f16970n;
        if ("audio/ac4".equals(str2)) {
            Pair c3 = AbstractC1508c.c(c1372o);
            if (c3 != null) {
                AbstractC1506a.v(mediaFormat, "profile", ((Integer) c3.first).intValue());
                AbstractC1506a.v(mediaFormat, "level", ((Integer) c3.second).intValue());
            }
            if (i13 <= 28) {
                mediaFormat.setInteger("ac4-is-sync", 1);
            }
        }
        C1371n c1371n = new C1371n();
        c1371n.m = AbstractC1341D.n("audio/raw");
        c1371n.f16910E = i11;
        c1371n.f16911F = i12;
        c1371n.f16912G = 4;
        if (this.f1857T0.i(new C1372o(c1371n)) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        if (i13 >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        if (i13 >= 35) {
            mediaFormat.setInteger("importance", Math.max(0, -this.d1));
        }
        this.f1862Y0 = (!"audio/raw".equals(oVar.f4187b) || "audio/raw".equals(str2)) ? null : c1372o;
        return new com.google.crypto.tink.internal.r(oVar, mediaFormat, c1372o, null, mediaCrypto, this.f1858U0);
    }

    @Override // L0.s
    public final void e0(B0.g gVar) {
        C1372o c1372o;
        t tVar;
        if (Build.VERSION.SDK_INT < 29 || (c1372o = gVar.f251c) == null || !Objects.equals(c1372o.f16970n, "audio/opus") || !this.f4261s0) {
            return;
        }
        ByteBuffer byteBuffer = gVar.f256u;
        byteBuffer.getClass();
        C1372o c1372o2 = gVar.f251c;
        c1372o2.getClass();
        if (byteBuffer.remaining() == 8) {
            int i9 = (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000);
            A a2 = this.f1857T0;
            AudioTrack audioTrack = a2.f1850w;
            if (audioTrack == null || !A.p(audioTrack) || (tVar = a2.f1848u) == null || !tVar.f2002k) {
                return;
            }
            a2.f1850w.setOffloadDelayPadding(c1372o2.f16952I, i9);
        }
    }

    @Override // L0.s, C0.t0
    public final boolean f() {
        return this.f1857T0.m() || super.f();
    }

    @Override // C0.t0, C0.u0
    public final String getName() {
        return "MediaCodecAudioRenderer";
    }

    @Override // L0.s
    public final void k0(Exception exc) {
        AbstractC1506a.n("MediaCodecAudioRenderer", "Audio codec error", exc);
        h hVar = this.f1856S0;
        Handler handler = hVar.f1923a;
        if (handler != null) {
            handler.post(new RunnableC0042g(hVar, exc, 0));
        }
    }

    @Override // L0.s
    public final void l0(long j9, long j10, String str) {
        h hVar = this.f1856S0;
        Handler handler = hVar.f1923a;
        if (handler != null) {
            handler.post(new RunnableC0042g(hVar, str, j9, j10));
        }
    }

    @Override // C0.Z
    public final boolean m() {
        boolean z8 = this.f1866c1;
        this.f1866c1 = false;
        return z8;
    }

    @Override // L0.s
    public final void m0(String str) {
        h hVar = this.f1856S0;
        Handler handler = hVar.f1923a;
        if (handler != null) {
            handler.post(new RunnableC0042g(hVar, str, 3));
        }
    }

    @Override // L0.s
    public final C0015h n0(A0.l lVar) {
        C1372o c1372o = (C1372o) lVar.f51c;
        c1372o.getClass();
        this.f1861X0 = c1372o;
        C0015h n02 = super.n0(lVar);
        h hVar = this.f1856S0;
        Handler handler = hVar.f1923a;
        if (handler != null) {
            handler.post(new RunnableC0042g(hVar, c1372o, n02));
        }
        return n02;
    }

    @Override // L0.s
    public final void o0(C1372o c1372o, MediaFormat mediaFormat) {
        C1372o c1372o2 = this.f1862Y0;
        boolean z8 = true;
        int[] iArr = null;
        if (c1372o2 != null) {
            c1372o = c1372o2;
        } else if (this.f4242Y != null) {
            mediaFormat.getClass();
            int integer = "audio/raw".equals(c1372o.f16970n) ? c1372o.f16951H : mediaFormat.containsKey("pcm-encoding") ? mediaFormat.getInteger("pcm-encoding") : mediaFormat.containsKey("v-bits-per-sample") ? AbstractC1527v.A(mediaFormat.getInteger("v-bits-per-sample"), ByteOrder.LITTLE_ENDIAN) : 2;
            C1371n c1371n = new C1371n();
            c1371n.m = AbstractC1341D.n("audio/raw");
            c1371n.f16912G = integer;
            c1371n.f16913H = c1372o.f16952I;
            c1371n.f16914I = c1372o.f16953J;
            c1371n.f16930k = c1372o.l;
            c1371n.f16920a = c1372o.f16959a;
            c1371n.f16921b = c1372o.f16960b;
            c1371n.f16922c = AbstractC1451L.D(c1372o.f16961c);
            c1371n.f16923d = c1372o.f16962d;
            c1371n.f16924e = c1372o.f16963e;
            c1371n.f16925f = c1372o.f16964f;
            c1371n.f16910E = mediaFormat.getInteger("channel-count");
            c1371n.f16911F = mediaFormat.getInteger("sample-rate");
            c1372o = new C1372o(c1371n);
            if (this.f1860W0) {
                int i9 = c1372o.f16949F;
                if (i9 == 3) {
                    iArr = new int[]{0, 2, 1};
                } else if (i9 == 5) {
                    iArr = new int[]{0, 2, 1, 3, 4};
                } else if (i9 == 6) {
                    iArr = new int[]{0, 2, 1, 5, 3, 4};
                } else if (i9 == 7) {
                    iArr = new int[]{0, 2, 1, 6, 5, 3, 4};
                } else if (i9 == 8) {
                    iArr = new int[]{0, 2, 1, 7, 5, 6, 3, 4};
                }
            }
        }
        try {
            int i10 = Build.VERSION.SDK_INT;
            A a2 = this.f1857T0;
            if (i10 >= 29) {
                if (this.f4261s0) {
                    v0 v0Var = this.f856d;
                    v0Var.getClass();
                    if (v0Var.f1026a != 0) {
                        v0 v0Var2 = this.f856d;
                        v0Var2.getClass();
                        int i11 = v0Var2.f1026a;
                        a2.getClass();
                        if (i10 < 29) {
                            z8 = false;
                        }
                        AbstractC1506a.i(z8);
                        a2.f1835j = i11;
                    }
                }
                a2.getClass();
                if (i10 < 29) {
                    z8 = false;
                }
                AbstractC1506a.i(z8);
                a2.f1835j = 0;
            }
            a2.d(c1372o, iArr);
        } catch (j e9) {
            throw H(e9, e9.f1931a, false, 5001);
        }
    }

    @Override // L0.s
    public final void p0() {
        this.f1857T0.getClass();
    }

    @Override // C0.AbstractC0013f, C0.p0
    public final void q(int i9, Object obj) {
        D0.n nVar;
        p2.b bVar;
        A a2 = this.f1857T0;
        if (i9 == 2) {
            obj.getClass();
            float floatValue = ((Float) obj).floatValue();
            if (a2.P != floatValue) {
                a2.P = floatValue;
                if (a2.o()) {
                    a2.f1850w.setVolume(a2.P);
                    return;
                }
                return;
            }
            return;
        }
        if (i9 == 3) {
            C1361d c1361d = (C1361d) obj;
            c1361d.getClass();
            if (a2.f1793A.equals(c1361d)) {
                return;
            }
            a2.f1793A = c1361d;
            if (a2.f1823c0) {
                return;
            }
            C0039d c0039d = a2.f1852y;
            if (c0039d != null) {
                c0039d.f1912i = c1361d;
                c0039d.a(C0037b.c(c0039d.f1904a, c1361d, c0039d.f1911h));
            }
            a2.g();
            return;
        }
        if (i9 == 6) {
            C1362e c1362e = (C1362e) obj;
            c1362e.getClass();
            if (a2.f1819a0.equals(c1362e)) {
                return;
            }
            if (a2.f1850w != null) {
                a2.f1819a0.getClass();
            }
            a2.f1819a0 = c1362e;
            return;
        }
        if (i9 == 12) {
            AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
            if (audioDeviceInfo == null) {
                nVar = null;
            } else {
                a2.getClass();
                nVar = new D0.n(audioDeviceInfo, 1);
            }
            a2.f1821b0 = nVar;
            C0039d c0039d2 = a2.f1852y;
            if (c0039d2 != null) {
                c0039d2.b(audioDeviceInfo);
            }
            AudioTrack audioTrack = a2.f1850w;
            if (audioTrack != null) {
                D0.n nVar2 = a2.f1821b0;
                audioTrack.setPreferredDevice(nVar2 != null ? (AudioDeviceInfo) nVar2.f1314b : null);
                return;
            }
            return;
        }
        if (i9 == 16) {
            obj.getClass();
            this.d1 = ((Integer) obj).intValue();
            L0.l lVar = this.f4242Y;
            if (lVar != null && Build.VERSION.SDK_INT >= 35) {
                Bundle bundle = new Bundle();
                bundle.putInt("importance", Math.max(0, -this.d1));
                lVar.d(bundle);
                return;
            }
            return;
        }
        if (i9 == 9) {
            obj.getClass();
            a2.f1797E = ((Boolean) obj).booleanValue();
            t tVar = a2.f1848u;
            u uVar = new u((tVar == null || !tVar.f2001j) ? a2.f1796D : C1344G.f16763d, -9223372036854775807L, -9223372036854775807L);
            if (a2.o()) {
                a2.f1794B = uVar;
                return;
            } else {
                a2.f1795C = uVar;
                return;
            }
        }
        if (i9 != 10) {
            if (i9 == 11) {
                O o8 = (O) obj;
                o8.getClass();
                this.f4237T = o8;
                return;
            }
            return;
        }
        obj.getClass();
        int intValue = ((Integer) obj).intValue();
        if (a2.f1817Z) {
            if (a2.f1816Y == intValue) {
                a2.f1817Z = false;
            }
            if (Build.VERSION.SDK_INT >= 35 || (bVar = this.f1858U0) == null) {
            }
            bVar.B(intValue);
            return;
        }
        if (a2.f1816Y != intValue) {
            a2.f1816Y = intValue;
            a2.f1815X = intValue != 0;
            a2.g();
        }
        if (Build.VERSION.SDK_INT >= 35) {
        }
    }

    @Override // L0.s
    public final void r0() {
        this.f1857T0.f1805M = true;
    }

    @Override // L0.s
    public final boolean u0(long j9, long j10, L0.l lVar, ByteBuffer byteBuffer, int i9, int i10, int i11, long j11, boolean z8, boolean z9, C1372o c1372o) {
        int i12;
        int i13;
        byteBuffer.getClass();
        this.f1868f1 = -9223372036854775807L;
        if (this.f1862Y0 != null && (i10 & 2) != 0) {
            lVar.getClass();
            lVar.i(i9);
            return true;
        }
        A a2 = this.f1857T0;
        if (z8) {
            if (lVar != null) {
                lVar.i(i9);
            }
            this.f4221J0.f875f += i11;
            a2.f1805M = true;
            return true;
        }
        try {
            if (!a2.l(j11, byteBuffer, i11)) {
                this.f1868f1 = j11;
                return false;
            }
            if (lVar != null) {
                lVar.i(i9);
            }
            this.f4221J0.f874e += i11;
            return true;
        } catch (k e9) {
            C1372o c1372o2 = this.f1861X0;
            if (this.f4261s0) {
                v0 v0Var = this.f856d;
                v0Var.getClass();
                if (v0Var.f1026a != 0) {
                    i13 = 5004;
                    throw H(e9, c1372o2, e9.f1933b, i13);
                }
            }
            i13 = 5001;
            throw H(e9, c1372o2, e9.f1933b, i13);
        } catch (m e10) {
            if (this.f4261s0) {
                v0 v0Var2 = this.f856d;
                v0Var2.getClass();
                if (v0Var2.f1026a != 0) {
                    i12 = 5003;
                    throw H(e10, c1372o, e10.f1935b, i12);
                }
            }
            i12 = 5002;
            throw H(e10, c1372o, e10.f1935b, i12);
        }
    }

    @Override // L0.s
    public final void x0() {
        try {
            A a2 = this.f1857T0;
            if (!a2.f1811T && a2.o() && a2.f()) {
                a2.s();
                a2.f1811T = true;
            }
            long j9 = this.f4210D0;
            if (j9 != -9223372036854775807L) {
                this.f1868f1 = j9;
            }
        } catch (m e9) {
            throw H(e9, e9.f1936c, e9.f1935b, this.f4261s0 ? 5003 : 5002);
        }
    }

    @Override // C0.Z
    public final C1344G z() {
        return this.f1857T0.f1796D;
    }

    @Override // C0.AbstractC0013f, C0.t0
    public final Z C() {
        return this;
    }
}
