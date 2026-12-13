package L0;

import C0.AbstractC0013f;
import C0.C0014g;
import C0.C0015h;
import C0.C0023p;
import C0.O;
import C0.v0;
import E0.D;
import S0.J;
import S0.j0;
import a1.AbstractC0350b;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.os.Trace;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import org.apache.tika.fork.ForkServer;
import v0.AbstractC1363f;
import v0.C1371n;
import v0.C1372o;
import w0.InterfaceC1408g;
import y0.AbstractC1506a;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public abstract class s extends AbstractC0013f {

    /* renamed from: R0, reason: collision with root package name */
    public static final byte[] f4206R0 = {0, 0, 1, 103, 66, -64, 11, -38, 37, -112, 0, 0, 1, 104, -50, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, -50, 113, 24, -96, 0, 47, -65, 28, 49, -61, 39, 93, 120};

    /* renamed from: A0, reason: collision with root package name */
    public boolean f4207A0;

    /* renamed from: B0, reason: collision with root package name */
    public boolean f4208B0;

    /* renamed from: C0, reason: collision with root package name */
    public long f4209C0;

    /* renamed from: D0, reason: collision with root package name */
    public long f4210D0;

    /* renamed from: E0, reason: collision with root package name */
    public boolean f4211E0;

    /* renamed from: F, reason: collision with root package name */
    public final k f4212F;

    /* renamed from: F0, reason: collision with root package name */
    public boolean f4213F0;

    /* renamed from: G, reason: collision with root package name */
    public final j f4214G;

    /* renamed from: G0, reason: collision with root package name */
    public boolean f4215G0;

    /* renamed from: H, reason: collision with root package name */
    public final float f4216H;

    /* renamed from: H0, reason: collision with root package name */
    public boolean f4217H0;

    /* renamed from: I, reason: collision with root package name */
    public final B0.g f4218I;

    /* renamed from: I0, reason: collision with root package name */
    public C0023p f4219I0;

    /* renamed from: J, reason: collision with root package name */
    public final B0.g f4220J;

    /* renamed from: J0, reason: collision with root package name */
    public C0014g f4221J0;

    /* renamed from: K, reason: collision with root package name */
    public final B0.g f4222K;

    /* renamed from: K0, reason: collision with root package name */
    public r f4223K0;

    /* renamed from: L, reason: collision with root package name */
    public final h f4224L;

    /* renamed from: L0, reason: collision with root package name */
    public long f4225L0;

    /* renamed from: M, reason: collision with root package name */
    public final MediaCodec.BufferInfo f4226M;

    /* renamed from: M0, reason: collision with root package name */
    public boolean f4227M0;

    /* renamed from: N, reason: collision with root package name */
    public final ArrayDeque f4228N;

    /* renamed from: N0, reason: collision with root package name */
    public boolean f4229N0;

    /* renamed from: O, reason: collision with root package name */
    public final D f4230O;

    /* renamed from: O0, reason: collision with root package name */
    public boolean f4231O0;
    public C1372o P;

    /* renamed from: P0, reason: collision with root package name */
    public long f4232P0;

    /* renamed from: Q, reason: collision with root package name */
    public C1372o f4233Q;

    /* renamed from: Q0, reason: collision with root package name */
    public long f4234Q0;

    /* renamed from: R, reason: collision with root package name */
    public L5.c f4235R;

    /* renamed from: S, reason: collision with root package name */
    public L5.c f4236S;

    /* renamed from: T, reason: collision with root package name */
    public O f4237T;

    /* renamed from: U, reason: collision with root package name */
    public MediaCrypto f4238U;

    /* renamed from: V, reason: collision with root package name */
    public final long f4239V;

    /* renamed from: W, reason: collision with root package name */
    public float f4240W;

    /* renamed from: X, reason: collision with root package name */
    public float f4241X;

    /* renamed from: Y, reason: collision with root package name */
    public l f4242Y;

    /* renamed from: Z, reason: collision with root package name */
    public C1372o f4243Z;

    /* renamed from: a0, reason: collision with root package name */
    public MediaFormat f4244a0;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f4245b0;

    /* renamed from: c0, reason: collision with root package name */
    public float f4246c0;
    public ArrayDeque d0;

    /* renamed from: e0, reason: collision with root package name */
    public q f4247e0;

    /* renamed from: f0, reason: collision with root package name */
    public o f4248f0;

    /* renamed from: g0, reason: collision with root package name */
    public int f4249g0;

    /* renamed from: h0, reason: collision with root package name */
    public boolean f4250h0;

    /* renamed from: i0, reason: collision with root package name */
    public boolean f4251i0;

    /* renamed from: j0, reason: collision with root package name */
    public boolean f4252j0;

    /* renamed from: k0, reason: collision with root package name */
    public boolean f4253k0;

    /* renamed from: l0, reason: collision with root package name */
    public long f4254l0;

    /* renamed from: m0, reason: collision with root package name */
    public long f4255m0;

    /* renamed from: n0, reason: collision with root package name */
    public int f4256n0;

    /* renamed from: o0, reason: collision with root package name */
    public int f4257o0;

    /* renamed from: p0, reason: collision with root package name */
    public ByteBuffer f4258p0;

    /* renamed from: q0, reason: collision with root package name */
    public boolean f4259q0;

    /* renamed from: r0, reason: collision with root package name */
    public boolean f4260r0;

    /* renamed from: s0, reason: collision with root package name */
    public boolean f4261s0;

    /* renamed from: t0, reason: collision with root package name */
    public boolean f4262t0;

    /* renamed from: u0, reason: collision with root package name */
    public boolean f4263u0;

    /* renamed from: v0, reason: collision with root package name */
    public boolean f4264v0;

    /* renamed from: w0, reason: collision with root package name */
    public int f4265w0;

    /* renamed from: x0, reason: collision with root package name */
    public int f4266x0;

    /* renamed from: y0, reason: collision with root package name */
    public int f4267y0;

    /* renamed from: z0, reason: collision with root package name */
    public boolean f4268z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(int i9, k kVar, float f9) {
        super(i9);
        j jVar = j.f4184b;
        this.f4212F = kVar;
        this.f4214G = jVar;
        this.f4216H = f9;
        this.f4218I = new B0.g(0);
        this.f4220J = new B0.g(0);
        this.f4222K = new B0.g(2);
        h hVar = new h(2);
        hVar.f4181y = 32;
        this.f4224L = hVar;
        this.f4226M = new MediaCodec.BufferInfo();
        this.f4240W = 1.0f;
        this.f4241X = 1.0f;
        this.f4239V = -9223372036854775807L;
        this.f4228N = new ArrayDeque();
        this.f4223K0 = r.f4201e;
        hVar.C(0);
        hVar.f253e.order(ByteOrder.nativeOrder());
        D d4 = new D();
        d4.f1871a = InterfaceC1408g.f17242a;
        d4.f1873c = 0;
        d4.f1872b = 2;
        this.f4230O = d4;
        this.f4246c0 = -1.0f;
        this.f4249g0 = 0;
        this.f4265w0 = 0;
        this.f4256n0 = -1;
        this.f4257o0 = -1;
        this.f4255m0 = -9223372036854775807L;
        this.f4209C0 = -9223372036854775807L;
        this.f4210D0 = -9223372036854775807L;
        this.f4225L0 = -9223372036854775807L;
        this.f4254l0 = -9223372036854775807L;
        this.f4266x0 = 0;
        this.f4267y0 = 0;
        this.f4221J0 = new C0014g();
        this.f4232P0 = -9223372036854775807L;
        this.f4234Q0 = -9223372036854775807L;
    }

    public final void A0() {
        z0();
        this.f4219I0 = null;
        this.d0 = null;
        this.f4248f0 = null;
        this.f4243Z = null;
        this.f4244a0 = null;
        this.f4245b0 = false;
        this.f4208B0 = false;
        this.f4246c0 = -1.0f;
        this.f4249g0 = 0;
        this.f4250h0 = false;
        this.f4253k0 = false;
        this.f4264v0 = false;
        this.f4265w0 = 0;
    }

    public final void B0(L5.c cVar) {
        L5.c cVar2 = this.f4235R;
        if (cVar2 != cVar) {
            if (cVar != null) {
                cVar.F(null);
            }
            if (cVar2 != null) {
                cVar2.U(null);
            }
        }
        this.f4235R = cVar;
    }

    public final void C0(r rVar) {
        this.f4223K0 = rVar;
        if (rVar.f4204c != -9223372036854775807L) {
            this.f4227M0 = true;
            p0();
        }
    }

    public boolean D0(B0.g gVar) {
        return false;
    }

    public boolean E0() {
        return true;
    }

    public boolean F0(o oVar) {
        return true;
    }

    @Override // C0.t0
    public void G(float f9, float f10) {
        this.f4240W = f9;
        this.f4241X = f10;
        J0(this.f4243Z);
    }

    public boolean G0() {
        int i9 = this.f4267y0;
        if (i9 == 3 || (this.f4250h0 && !this.f4208B0)) {
            return true;
        }
        if (i9 != 2) {
            return false;
        }
        try {
            K0();
            return false;
        } catch (C0023p e9) {
            AbstractC1506a.B("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e9);
            return true;
        }
    }

    public boolean H0(C1372o c1372o) {
        return false;
    }

    @Override // C0.AbstractC0013f
    public void I() {
        this.P = null;
        C0(r.f4201e);
        this.f4228N.clear();
        if (!this.f4261s0) {
            X();
        } else {
            this.f4261s0 = false;
            y0();
        }
    }

    public abstract int I0(j jVar, C1372o c1372o);

    public final boolean J0(C1372o c1372o) {
        if (this.f4242Y != null && this.f4267y0 != 3 && this.f860u != 0) {
            float f9 = this.f4241X;
            c1372o.getClass();
            C1372o[] c1372oArr = this.f862w;
            c1372oArr.getClass();
            float a02 = a0(f9, c1372o, c1372oArr);
            float f10 = this.f4246c0;
            if (f10 != a02) {
                if (a02 == -1.0f) {
                    if (this.f4268z0) {
                        this.f4266x0 = 1;
                        this.f4267y0 = 3;
                        return false;
                    }
                    w0();
                    h0();
                    return false;
                }
                if (f10 != -1.0f || a02 > this.f4216H) {
                    Bundle bundle = new Bundle();
                    bundle.putFloat("operating-rate", a02);
                    l lVar = this.f4242Y;
                    lVar.getClass();
                    lVar.d(bundle);
                    this.f4246c0 = a02;
                }
            }
        }
        return true;
    }

    @Override // C0.AbstractC0013f
    public void K(long j9, boolean z8) {
        this.f4211E0 = false;
        this.f4213F0 = false;
        this.f4217H0 = false;
        if (this.f4261s0) {
            y0();
        } else if (X()) {
            h0();
        }
        if (this.f4223K0.f4205d.f() > 0) {
            this.f4215G0 = true;
        }
        l4.m mVar = this.f4223K0.f4205d;
        synchronized (mVar) {
            mVar.f14071a = 0;
            mVar.f14072b = 0;
            Arrays.fill((Object[]) mVar.f14074d, (Object) null);
        }
        this.f4228N.clear();
    }

    public final void K0() {
        L5.c cVar = this.f4236S;
        cVar.getClass();
        B0.b J8 = cVar.J();
        if (J8 instanceof H0.k) {
            try {
                MediaCrypto mediaCrypto = this.f4238U;
                mediaCrypto.getClass();
                ((H0.k) J8).getClass();
                mediaCrypto.setMediaDrmSession(null);
            } catch (MediaCryptoException e9) {
                throw H(e9, this.P, false, 6006);
            }
        }
        B0(this.f4236S);
        this.f4266x0 = 0;
        this.f4267y0 = 0;
    }

    public final void L0(long j9) {
        C1372o c1372o = (C1372o) this.f4223K0.f4205d.d(j9);
        if (c1372o == null && this.f4227M0 && this.f4244a0 != null) {
            c1372o = (C1372o) this.f4223K0.f4205d.c();
        }
        if (c1372o != null) {
            this.f4233Q = c1372o;
        } else if (!this.f4245b0 || this.f4233Q == null) {
            return;
        }
        C1372o c1372o2 = this.f4233Q;
        c1372o2.getClass();
        o0(c1372o2, this.f4244a0);
        this.f4245b0 = false;
        this.f4227M0 = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
    
        if (r4 >= r0) goto L16;
     */
    @Override // C0.AbstractC0013f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void P(C1372o[] c1372oArr, long j9, long j10, J j11) {
        if (this.f4223K0.f4204c == -9223372036854775807L) {
            C0(new r(-9223372036854775807L, j9, j10));
            if (this.f4229N0) {
                r0();
                return;
            }
            return;
        }
        ArrayDeque arrayDeque = this.f4228N;
        if (arrayDeque.isEmpty()) {
            long j12 = this.f4209C0;
            if (j12 != -9223372036854775807L) {
                long j13 = this.f4225L0;
                if (j13 != -9223372036854775807L) {
                }
            }
            C0(new r(-9223372036854775807L, j9, j10));
            if (this.f4223K0.f4204c != -9223372036854775807L) {
                r0();
                return;
            }
            return;
        }
        arrayDeque.add(new r(this.f4209C0, j9, j10));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    public final boolean R(long j9, long j10) {
        h hVar;
        int i9;
        int i10;
        int i11;
        AbstractC1506a.i(!this.f4213F0);
        h hVar2 = this.f4224L;
        if (hVar2.F()) {
            ByteBuffer byteBuffer = hVar2.f253e;
            int i12 = this.f4257o0;
            int i13 = hVar2.f4180x;
            long j11 = hVar2.f255t;
            boolean g02 = g0(this.f864y, hVar2.f4179w);
            boolean p9 = hVar2.p(4);
            C1372o c1372o = this.f4233Q;
            c1372o.getClass();
            hVar = hVar2;
            if (u0(j9, j10, null, byteBuffer, i12, 0, i13, j11, g02, p9, c1372o)) {
                q0(hVar.f4179w);
                hVar.A();
            }
        }
        hVar = hVar2;
        if (this.f4211E0) {
            this.f4213F0 = true;
            return false;
        }
        ?? r22 = 0;
        boolean z8 = this.f4262t0;
        B0.g gVar = this.f4222K;
        if (z8) {
            AbstractC1506a.i(hVar.E(gVar));
            this.f4262t0 = false;
        }
        if (this.f4263u0) {
            if (hVar.F()) {
                return true;
            }
            this.f4261s0 = false;
            y0();
            this.f4263u0 = false;
            h0();
            if (!this.f4261s0) {
                return false;
            }
        }
        AbstractC1506a.i(!this.f4211E0);
        A0.l lVar = this.f855c;
        lVar.I();
        gVar.A();
        while (true) {
            gVar.A();
            int Q8 = Q(lVar, gVar, r22);
            if (Q8 == -5) {
                n0(lVar);
                break;
            }
            if (Q8 != -4) {
                if (Q8 != -3) {
                    throw new IllegalStateException();
                }
                if (i()) {
                    this.f4210D0 = this.f4209C0;
                }
            } else {
                if (gVar.p(4)) {
                    this.f4211E0 = true;
                    this.f4210D0 = this.f4209C0;
                    break;
                }
                this.f4209C0 = Math.max(this.f4209C0, gVar.f255t);
                if (i() || this.f4220J.p(536870912)) {
                    this.f4210D0 = this.f4209C0;
                }
                byte[] bArr = null;
                if (this.f4215G0) {
                    C1372o c1372o2 = this.P;
                    c1372o2.getClass();
                    this.f4233Q = c1372o2;
                    if (Objects.equals(c1372o2.f16970n, "audio/opus") && !this.f4233Q.f16973q.isEmpty()) {
                        byte[] bArr2 = (byte[]) this.f4233Q.f16973q.get(r22);
                        int i14 = (bArr2[10] & ForkServer.ERROR) | ((bArr2[11] & ForkServer.ERROR) << 8);
                        C1371n a2 = this.f4233Q.a();
                        a2.f16913H = i14;
                        this.f4233Q = new C1372o(a2);
                    }
                    o0(this.f4233Q, null);
                    this.f4215G0 = r22;
                }
                gVar.D();
                C1372o c1372o3 = this.f4233Q;
                if (c1372o3 != null && Objects.equals(c1372o3.f16970n, "audio/opus")) {
                    if (gVar.p(268435456)) {
                        gVar.f251c = this.f4233Q;
                        e0(gVar);
                    }
                    if (this.f864y - gVar.f255t <= 80000) {
                        List list = this.f4233Q.f16973q;
                        D d4 = this.f4230O;
                        d4.getClass();
                        gVar.f253e.getClass();
                        if (gVar.f253e.limit() - gVar.f253e.position() != 0) {
                            if (d4.f1872b == 2 && (list.size() == 1 || list.size() == 3)) {
                                bArr = (byte[]) list.get(r22);
                            }
                            ByteBuffer byteBuffer2 = gVar.f253e;
                            int position = byteBuffer2.position();
                            int limit = byteBuffer2.limit();
                            int i15 = limit - position;
                            int i16 = (i15 + 255) / 255;
                            int i17 = i16 + 27 + i15;
                            if (d4.f1872b == 2) {
                                i9 = bArr != null ? bArr.length + 28 : 47;
                                i17 = i9 + 44 + i17;
                            } else {
                                i9 = r22;
                            }
                            if (d4.f1871a.capacity() < i17) {
                                d4.f1871a = ByteBuffer.allocate(i17).order(ByteOrder.LITTLE_ENDIAN);
                            } else {
                                d4.f1871a.clear();
                            }
                            ByteBuffer byteBuffer3 = d4.f1871a;
                            if (d4.f1872b == 2) {
                                if (bArr != null) {
                                    D.a(byteBuffer3, 0L, 0, 1, true);
                                    i11 = limit;
                                    byteBuffer3.put(P7.i.d(bArr.length));
                                    byteBuffer3.put(bArr);
                                    i10 = i9;
                                    byteBuffer3.putInt(22, AbstractC1527v.m(byteBuffer3.arrayOffset(), byteBuffer3.array(), bArr.length + 28, 0));
                                    byteBuffer3.position(bArr.length + 28);
                                } else {
                                    i10 = i9;
                                    i11 = limit;
                                    byteBuffer3.put(D.f1869d);
                                }
                                byteBuffer3.put(D.f1870e);
                            } else {
                                i10 = i9;
                                i11 = limit;
                            }
                            int m = d4.f1873c + ((int) ((AbstractC0350b.m(byteBuffer2.get(0), byteBuffer2.limit() > 1 ? byteBuffer2.get(1) : (byte) 0) * 48000) / 1000000));
                            d4.f1873c = m;
                            D.a(byteBuffer3, m, d4.f1872b, i16, false);
                            for (int i18 = 0; i18 < i16; i18++) {
                                if (i15 >= 255) {
                                    byteBuffer3.put((byte) -1);
                                    i15 -= 255;
                                } else {
                                    byteBuffer3.put((byte) i15);
                                    i15 = 0;
                                }
                            }
                            int i19 = i11;
                            while (position < i19) {
                                byteBuffer3.put(byteBuffer2.get(position));
                                position++;
                            }
                            byteBuffer2.position(byteBuffer2.limit());
                            byteBuffer3.flip();
                            if (d4.f1872b == 2) {
                                byteBuffer3.putInt(i10 + 66, AbstractC1527v.m(byteBuffer3.arrayOffset() + i10 + 44, byteBuffer3.array(), byteBuffer3.limit() - byteBuffer3.position(), 0));
                            } else {
                                byteBuffer3.putInt(22, AbstractC1527v.m(byteBuffer3.arrayOffset(), byteBuffer3.array(), byteBuffer3.limit() - byteBuffer3.position(), 0));
                            }
                            d4.f1872b++;
                            d4.f1871a = byteBuffer3;
                            gVar.A();
                            gVar.C(d4.f1871a.remaining());
                            gVar.f253e.put(d4.f1871a);
                            gVar.D();
                        }
                    }
                }
                if (hVar.F()) {
                    long j12 = this.f864y;
                    if (g0(j12, hVar.f4179w) != g0(j12, gVar.f255t)) {
                        break;
                    }
                }
                if (!hVar.E(gVar)) {
                    break;
                }
                r22 = 0;
            }
        }
        this.f4262t0 = true;
        if (hVar.F()) {
            hVar.D();
        }
        return hVar.F() || this.f4211E0 || this.f4263u0;
    }

    public abstract C0015h S(o oVar, C1372o c1372o, C1372o c1372o2);

    public n T(IllegalStateException illegalStateException, o oVar) {
        return new n(illegalStateException, oVar);
    }

    public final boolean U(long j9, long j10) {
        l lVar = this.f4242Y;
        lVar.getClass();
        boolean z8 = this.f4257o0 >= 0;
        MediaCodec.BufferInfo bufferInfo = this.f4226M;
        if (!z8) {
            int g2 = lVar.g(bufferInfo);
            if (g2 < 0) {
                if (g2 == -2) {
                    this.f4208B0 = true;
                    l lVar2 = this.f4242Y;
                    lVar2.getClass();
                    MediaFormat n2 = lVar2.n();
                    if (this.f4249g0 != 0 && n2.getInteger("width") == 32 && n2.getInteger("height") == 32) {
                        this.f4252j0 = true;
                        return true;
                    }
                    this.f4244a0 = n2;
                    this.f4245b0 = true;
                    return true;
                }
                if (this.f4253k0 && (this.f4211E0 || this.f4266x0 == 2)) {
                    t0();
                }
                long j11 = this.f4254l0;
                if (j11 != -9223372036854775807L) {
                    long j12 = j11 + 100;
                    this.f859t.getClass();
                    if (j12 < System.currentTimeMillis()) {
                        t0();
                        return false;
                    }
                }
                return false;
            }
            if (this.f4252j0) {
                this.f4252j0 = false;
                lVar.i(g2);
                return true;
            }
            if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                t0();
                return false;
            }
            this.f4257o0 = g2;
            ByteBuffer v9 = lVar.v(g2);
            this.f4258p0 = v9;
            if (v9 != null) {
                v9.position(bufferInfo.offset);
                this.f4258p0.limit(bufferInfo.offset + bufferInfo.size);
            }
            L0(bufferInfo.presentationTimeUs);
        }
        long j13 = bufferInfo.presentationTimeUs;
        this.f4259q0 = j13 < this.f864y;
        long j14 = this.f4210D0;
        this.f4260r0 = j14 != -9223372036854775807L && j14 <= j13;
        if (this.f4231O0) {
            long j15 = this.f4232P0;
            if (j15 == -9223372036854775807L || j13 > j15) {
                this.f4232P0 = j13;
                this.f4259q0 = true;
                this.f4260r0 = false;
            } else {
                this.f4231O0 = false;
                this.f4232P0 = -9223372036854775807L;
            }
        }
        ByteBuffer byteBuffer = this.f4258p0;
        int i9 = this.f4257o0;
        int i10 = bufferInfo.flags;
        boolean z9 = this.f4259q0;
        boolean z10 = this.f4260r0;
        C1372o c1372o = this.f4233Q;
        c1372o.getClass();
        if (!u0(j9, j10, lVar, byteBuffer, i9, i10, 1, j13, z9, z10, c1372o)) {
            return false;
        }
        q0(bufferInfo.presentationTimeUs);
        boolean z11 = (bufferInfo.flags & 4) != 0;
        if (!z11 && this.f4207A0 && this.f4260r0) {
            this.f859t.getClass();
            this.f4254l0 = System.currentTimeMillis();
        }
        this.f4257o0 = -1;
        this.f4258p0 = null;
        if (!z11) {
            return true;
        }
        t0();
        return false;
    }

    public final boolean V() {
        l lVar = this.f4242Y;
        if (lVar != null && this.f4266x0 != 2 && !this.f4211E0) {
            int i9 = this.f4256n0;
            B0.g gVar = this.f4220J;
            if (i9 < 0) {
                int B8 = lVar.B();
                this.f4256n0 = B8;
                if (B8 >= 0) {
                    gVar.f253e = lVar.r(B8);
                    gVar.A();
                }
            }
            if (this.f4266x0 == 1) {
                if (!this.f4253k0) {
                    this.f4207A0 = true;
                    lVar.f(this.f4256n0, 0, 0L, 4);
                    this.f4256n0 = -1;
                    gVar.f253e = null;
                }
                this.f4266x0 = 2;
                return false;
            }
            if (this.f4251i0) {
                this.f4251i0 = false;
                ByteBuffer byteBuffer = gVar.f253e;
                byteBuffer.getClass();
                byteBuffer.put(f4206R0);
                lVar.f(this.f4256n0, 38, 0L, 0);
                this.f4256n0 = -1;
                gVar.f253e = null;
                this.f4268z0 = true;
                return true;
            }
            if (this.f4265w0 == 1) {
                int i10 = 0;
                while (true) {
                    C1372o c1372o = this.f4243Z;
                    c1372o.getClass();
                    if (i10 >= c1372o.f16973q.size()) {
                        break;
                    }
                    byte[] bArr = (byte[]) this.f4243Z.f16973q.get(i10);
                    ByteBuffer byteBuffer2 = gVar.f253e;
                    byteBuffer2.getClass();
                    byteBuffer2.put(bArr);
                    i10++;
                }
                this.f4265w0 = 2;
            }
            ByteBuffer byteBuffer3 = gVar.f253e;
            byteBuffer3.getClass();
            int position = byteBuffer3.position();
            A0.l lVar2 = this.f855c;
            lVar2.I();
            try {
                int Q8 = Q(lVar2, gVar, 0);
                if (Q8 == -3) {
                    if (i()) {
                        this.f4210D0 = this.f4209C0;
                        return false;
                    }
                } else {
                    if (Q8 == -5) {
                        if (this.f4265w0 == 2) {
                            gVar.A();
                            this.f4265w0 = 1;
                        }
                        n0(lVar2);
                        return true;
                    }
                    if (!gVar.p(4)) {
                        if (!this.f4268z0 && !gVar.p(1)) {
                            gVar.A();
                            if (this.f4265w0 == 2) {
                                this.f4265w0 = 1;
                                return true;
                            }
                        } else if (!D0(gVar)) {
                            boolean p9 = gVar.p(1073741824);
                            if (p9) {
                                B0.c cVar = gVar.f252d;
                                if (position == 0) {
                                    cVar.getClass();
                                } else {
                                    if (cVar.f244d == null) {
                                        int[] iArr = new int[1];
                                        cVar.f244d = iArr;
                                        cVar.f249i.numBytesOfClearData = iArr;
                                    }
                                    int[] iArr2 = cVar.f244d;
                                    iArr2[0] = iArr2[0] + position;
                                }
                            }
                            long j9 = gVar.f255t;
                            if (this.f4215G0) {
                                ArrayDeque arrayDeque = this.f4228N;
                                if (arrayDeque.isEmpty()) {
                                    l4.m mVar = this.f4223K0.f4205d;
                                    C1372o c1372o2 = this.P;
                                    c1372o2.getClass();
                                    mVar.a(c1372o2, j9);
                                } else {
                                    l4.m mVar2 = ((r) arrayDeque.peekLast()).f4205d;
                                    C1372o c1372o3 = this.P;
                                    c1372o3.getClass();
                                    mVar2.a(c1372o3, j9);
                                }
                                this.f4215G0 = false;
                            }
                            this.f4209C0 = Math.max(this.f4209C0, j9);
                            if (i() || gVar.p(536870912)) {
                                this.f4210D0 = this.f4209C0;
                            }
                            gVar.D();
                            if (gVar.p(268435456)) {
                                e0(gVar);
                            }
                            s0(gVar);
                            int Z8 = Z(gVar);
                            if (Build.VERSION.SDK_INT < 34 || (Z8 & 32) == 0) {
                                v0 v0Var = this.f856d;
                                v0Var.getClass();
                                if (!v0Var.f1027b) {
                                    this.f4234Q0 = Math.max(this.f4234Q0, gVar.f255t);
                                }
                            }
                            if (p9) {
                                lVar.e(this.f4256n0, gVar.f252d, j9, Z8);
                            } else {
                                int i11 = this.f4256n0;
                                ByteBuffer byteBuffer4 = gVar.f253e;
                                byteBuffer4.getClass();
                                lVar.f(i11, byteBuffer4.limit(), j9, Z8);
                            }
                            this.f4256n0 = -1;
                            gVar.f253e = null;
                            this.f4268z0 = true;
                            this.f4265w0 = 0;
                            this.f4221J0.f872c++;
                            return true;
                        }
                        return true;
                    }
                    this.f4210D0 = this.f4209C0;
                    if (this.f4265w0 == 2) {
                        gVar.A();
                        this.f4265w0 = 1;
                    }
                    this.f4211E0 = true;
                    if (!this.f4268z0) {
                        t0();
                        return false;
                    }
                    if (!this.f4253k0) {
                        this.f4207A0 = true;
                        lVar.f(this.f4256n0, 0, 0L, 4);
                        this.f4256n0 = -1;
                        gVar.f253e = null;
                        return false;
                    }
                }
            } catch (B0.f e9) {
                k0(e9);
                v0(0);
                W();
                return true;
            }
        }
        return false;
    }

    public final void W() {
        try {
            l lVar = this.f4242Y;
            AbstractC1506a.j(lVar);
            lVar.flush();
        } finally {
            z0();
        }
    }

    public final boolean X() {
        if (this.f4242Y != null) {
            if (G0()) {
                w0();
                return true;
            }
            if (E0()) {
                W();
                return false;
            }
            long j9 = this.f4234Q0;
            if (j9 != -9223372036854775807L && this.f864y <= j9 && this.f4225L0 < j9) {
                this.f4231O0 = true;
                this.f4234Q0 = -9223372036854775807L;
            }
        }
        return false;
    }

    public final List Y(boolean z8) {
        C1372o c1372o = this.P;
        c1372o.getClass();
        j jVar = this.f4214G;
        ArrayList b02 = b0(jVar, c1372o, z8);
        if (!b02.isEmpty() || !z8) {
            return b02;
        }
        ArrayList b03 = b0(jVar, c1372o, false);
        if (!b03.isEmpty()) {
            AbstractC1506a.A("MediaCodecRenderer", "Drm session requires secure decoder for " + c1372o.f16970n + ", but no secure decoder available. Trying to proceed with " + b03 + ".");
        }
        return b03;
    }

    public int Z(B0.g gVar) {
        return 0;
    }

    public abstract float a0(float f9, C1372o c1372o, C1372o[] c1372oArr);

    public abstract ArrayList b0(j jVar, C1372o c1372o, boolean z8);

    /* JADX WARN: Removed duplicated region for block: B:42:0x0078 A[LOOP:1: B:33:0x0053->B:42:0x0078, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0079 A[EDGE_INSN: B:43:0x0079->B:44:? BREAK  A[LOOP:1: B:33:0x0053->B:42:0x0078], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0099 A[LOOP:2: B:45:0x0079->B:54:0x0099, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009a A[EDGE_INSN: B:55:0x009a->B:56:0x009a BREAK  A[LOOP:2: B:45:0x0079->B:54:0x0099], SYNTHETIC] */
    @Override // C0.t0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void c(long j9, long j10) {
        boolean z8;
        boolean z9;
        boolean z10 = false;
        if (this.f4217H0) {
            this.f4217H0 = false;
            t0();
        }
        C0023p c0023p = this.f4219I0;
        if (c0023p != null) {
            this.f4219I0 = null;
            throw c0023p;
        }
        try {
            if (this.f4213F0) {
                x0();
                return;
            }
            if (this.P != null || v0(2)) {
                h0();
                if (this.f4261s0) {
                    Trace.beginSection("bypassRender");
                    while (R(j9, j10)) {
                    }
                    Trace.endSection();
                } else if (this.f4242Y != null) {
                    this.f859t.getClass();
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    Trace.beginSection("drainAndFeed");
                    while (U(j9, j10)) {
                        long j11 = this.f4239V;
                        if (j11 != -9223372036854775807L) {
                            this.f859t.getClass();
                            if (SystemClock.elapsedRealtime() - elapsedRealtime >= j11) {
                                z9 = false;
                                if (z9) {
                                    break;
                                }
                            }
                        }
                        z9 = true;
                        if (z9) {
                        }
                    }
                    while (V()) {
                        long j12 = this.f4239V;
                        if (j12 != -9223372036854775807L) {
                            this.f859t.getClass();
                            if (SystemClock.elapsedRealtime() - elapsedRealtime >= j12) {
                                z8 = false;
                                if (z8) {
                                    break;
                                }
                            }
                        }
                        z8 = true;
                        if (z8) {
                        }
                    }
                    Trace.endSection();
                } else {
                    C0014g c0014g = this.f4221J0;
                    int i9 = c0014g.f873d;
                    j0 j0Var = this.f861v;
                    j0Var.getClass();
                    c0014g.f873d = i9 + j0Var.h(j9 - this.f863x);
                    v0(1);
                }
                synchronized (this.f4221J0) {
                }
            }
        } catch (MediaCodec.CryptoException e9) {
            throw H(e9, this.P, false, AbstractC1527v.w(e9.getErrorCode()));
        } catch (IllegalStateException e10) {
            boolean z11 = e10 instanceof MediaCodec.CodecException;
            if (!z11) {
                StackTraceElement[] stackTrace = e10.getStackTrace();
                if (stackTrace.length <= 0 || !stackTrace[0].getClassName().equals("android.media.MediaCodec")) {
                    throw e10;
                }
            }
            k0(e10);
            if (z11 && ((MediaCodec.CodecException) e10).isRecoverable()) {
                z10 = true;
            }
            if (z10) {
                w0();
            }
            n T2 = T(e10, this.f4248f0);
            throw H(T2, this.P, z10, T2.f4185a == 1101 ? 4006 : 4003);
        }
    }

    public long c0(long j9, long j10) {
        return super.k(j9, j10);
    }

    public abstract com.google.crypto.tink.internal.r d0(o oVar, C1372o c1372o, MediaCrypto mediaCrypto, float f9);

    @Override // C0.u0
    public final int e(C1372o c1372o) {
        try {
            return I0(this.f4214G, c1372o);
        } catch (v e9) {
            throw H(e9, c1372o, false, 4002);
        }
    }

    public abstract void e0(B0.g gVar);

    @Override // C0.t0
    public boolean f() {
        boolean f9;
        if (this.P != null) {
            if (i()) {
                f9 = this.f848A;
            } else {
                j0 j0Var = this.f861v;
                j0Var.getClass();
                f9 = j0Var.f();
            }
            if (!f9) {
                if (!(this.f4257o0 >= 0)) {
                    if (this.f4255m0 != -9223372036854775807L) {
                        this.f859t.getClass();
                        if (SystemClock.elapsedRealtime() < this.f4255m0) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0146  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f0(o oVar, MediaCrypto mediaCrypto) {
        int i9;
        boolean equals;
        String stringId;
        LogSessionId unused;
        this.f4248f0 = oVar;
        C1372o c1372o = this.P;
        c1372o.getClass();
        String str = oVar.f4186a;
        int i10 = Build.VERSION.SDK_INT;
        float f9 = this.f4241X;
        C1372o[] c1372oArr = this.f862w;
        c1372oArr.getClass();
        float a02 = a0(f9, c1372o, c1372oArr);
        if (a02 <= this.f4216H) {
            a02 = -1.0f;
        }
        this.f859t.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        com.google.crypto.tink.internal.r d0 = d0(oVar, c1372o, mediaCrypto, a02);
        if (i10 >= 31) {
            D0.o oVar2 = this.f858f;
            oVar2.getClass();
            LogSessionId a2 = oVar2.a();
            unused = LogSessionId.LOG_SESSION_ID_NONE;
            equals = a2.equals(LogSessionId.LOG_SESSION_ID_NONE);
            if (!equals) {
                MediaFormat mediaFormat = (MediaFormat) d0.f10777b;
                stringId = a2.getStringId();
                mediaFormat.setString("log-session-id", stringId);
            }
        }
        try {
            Trace.beginSection("createCodec:" + str);
            l A8 = this.f4212F.A(d0);
            this.f4242Y = A8;
            A8.m(new E0.x(this, 7));
            Trace.endSection();
            this.f859t.getClass();
            float f10 = a02;
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (!oVar.e(c1372o)) {
                String c3 = C1372o.c(c1372o);
                Locale locale = Locale.US;
                AbstractC1506a.A("MediaCodecRenderer", B2.v.l("Format exceeds selected codec's capabilities [", c3, ", ", str, "]"));
            }
            this.f4246c0 = f10;
            this.f4243Z = c1372o;
            boolean z8 = false;
            if (i10 <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
                String str2 = Build.MODEL;
                if (str2.startsWith("SM-T585") || str2.startsWith("SM-A510") || str2.startsWith("SM-A520") || str2.startsWith("SM-J700")) {
                    i9 = 2;
                    this.f4249g0 = i9;
                    this.f4250h0 = i10 != 29 && "c2.android.aac.decoder".equals(str);
                    String str3 = oVar.f4186a;
                    if ((i10 <= 25 && "OMX.rk.video_decoder.avc".equals(str3)) || ((i10 <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str3) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str3) || "OMX.bcm.vdec.avc.tunnel".equals(str3) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str3) || "OMX.bcm.vdec.hevc.tunnel".equals(str3) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str3))) || ("Amazon".equals(Build.MANUFACTURER) && "AFTS".equals(Build.MODEL) && oVar.f4191f))) {
                        z8 = true;
                    }
                    this.f4253k0 = z8;
                    this.f4242Y.getClass();
                    if (this.f860u == 2) {
                        this.f859t.getClass();
                        this.f4255m0 = SystemClock.elapsedRealtime() + 1000;
                    }
                    this.f4221J0.f870a++;
                    l0(elapsedRealtime2, elapsedRealtime2 - elapsedRealtime, str);
                }
            }
            i9 = 0;
            this.f4249g0 = i9;
            this.f4250h0 = i10 != 29 && "c2.android.aac.decoder".equals(str);
            String str32 = oVar.f4186a;
            if (i10 <= 25) {
                z8 = true;
                this.f4253k0 = z8;
                this.f4242Y.getClass();
                if (this.f860u == 2) {
                }
                this.f4221J0.f870a++;
                l0(elapsedRealtime2, elapsedRealtime2 - elapsedRealtime, str);
            }
            z8 = true;
            this.f4253k0 = z8;
            this.f4242Y.getClass();
            if (this.f860u == 2) {
            }
            this.f4221J0.f870a++;
            l0(elapsedRealtime2, elapsedRealtime2 - elapsedRealtime, str);
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final boolean g0(long j9, long j10) {
        if (j10 >= j9) {
            return false;
        }
        C1372o c1372o = this.f4233Q;
        return c1372o == null || !Objects.equals(c1372o.f16970n, "audio/opus") || j9 - j10 > 80000;
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x0078, code lost:
    
        if (r7 != 4) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0091, code lost:
    
        if (r1.K() != null) goto L78;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h0() {
        C1372o c1372o;
        MediaCrypto mediaCrypto;
        if (this.f4242Y != null || this.f4261s0 || (c1372o = this.P) == null) {
            return;
        }
        boolean z8 = true;
        boolean z9 = this.f4236S == null && H0(c1372o);
        String str = c1372o.f16970n;
        if (z9) {
            this.f4261s0 = false;
            y0();
            boolean equals = "audio/mp4a-latm".equals(str);
            h hVar = this.f4224L;
            if (equals || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
                hVar.getClass();
                hVar.f4181y = 32;
            } else {
                hVar.getClass();
                hVar.f4181y = 1;
            }
            this.f4261s0 = true;
            return;
        }
        B0(this.f4236S);
        if (this.f4235R != null) {
            AbstractC1506a.i(this.f4238U == null);
            L5.c cVar = this.f4235R;
            B0.b J8 = cVar.J();
            if (H0.k.f2492a && (J8 instanceof H0.k)) {
                int M8 = cVar.M();
                if (M8 == 1) {
                    H0.d K8 = cVar.K();
                    K8.getClass();
                    throw H(K8, this.P, false, K8.f2485a);
                }
            }
            if (J8 != null) {
                if (J8 instanceof H0.k) {
                    try {
                        this.f4238U = new MediaCrypto(null, null);
                    } catch (MediaCryptoException e9) {
                        throw H(e9, this.P, false, 6006);
                    }
                }
            }
        }
        try {
            L5.c cVar2 = this.f4235R;
            if (cVar2 != null) {
                if (cVar2.M() != 3) {
                    if (this.f4235R.M() == 4) {
                    }
                }
                L5.c cVar3 = this.f4235R;
                AbstractC1506a.j(str);
                if (cVar3.V(str)) {
                    i0(this.f4238U, z8);
                    mediaCrypto = this.f4238U;
                    if (mediaCrypto == null && this.f4242Y == null) {
                        mediaCrypto.release();
                        this.f4238U = null;
                        return;
                    }
                }
            }
            z8 = false;
            i0(this.f4238U, z8);
            mediaCrypto = this.f4238U;
            if (mediaCrypto == null) {
            }
        } catch (q e10) {
            throw H(e10, c1372o, false, 4001);
        }
    }

    public final void i0(MediaCrypto mediaCrypto, boolean z8) {
        C1372o c1372o = this.P;
        c1372o.getClass();
        if (this.d0 == null) {
            try {
                List Y3 = Y(z8);
                this.d0 = new ArrayDeque();
                ArrayList arrayList = (ArrayList) Y3;
                if (!arrayList.isEmpty()) {
                    this.d0.add((o) arrayList.get(0));
                }
                this.f4247e0 = null;
            } catch (v e9) {
                throw new q(c1372o, e9, z8, -49998);
            }
        }
        if (this.d0.isEmpty()) {
            throw new q(c1372o, null, z8, -49999);
        }
        ArrayDeque arrayDeque = this.d0;
        arrayDeque.getClass();
        while (this.f4242Y == null) {
            o oVar = (o) arrayDeque.peekFirst();
            oVar.getClass();
            if (!j0(c1372o) || !F0(oVar)) {
                return;
            }
            try {
                f0(oVar, mediaCrypto);
            } catch (Exception e10) {
                AbstractC1506a.B("MediaCodecRenderer", "Failed to initialize decoder: " + oVar, e10);
                arrayDeque.removeFirst();
                q qVar = new q("Decoder init failed: " + oVar.f4186a + ", " + c1372o, e10, c1372o.f16970n, z8, oVar, e10 instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) e10).getDiagnosticInfo() : null);
                k0(qVar);
                q qVar2 = this.f4247e0;
                if (qVar2 == null) {
                    this.f4247e0 = qVar;
                } else {
                    this.f4247e0 = new q(qVar2.getMessage(), qVar2.getCause(), qVar2.f4197a, qVar2.f4198b, qVar2.f4199c, qVar2.f4200d);
                }
                if (arrayDeque.isEmpty()) {
                    throw this.f4247e0;
                }
            }
        }
        this.d0 = null;
    }

    public boolean j0(C1372o c1372o) {
        return true;
    }

    @Override // C0.t0
    public final long k(long j9, long j10) {
        return c0(j9, j10);
    }

    public abstract void k0(Exception exc);

    public abstract void l0(long j9, long j10, String str);

    public abstract void m0(String str);

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00e3, code lost:
    
        if (r4.V(r3) != false) goto L128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0015h n0(A0.l lVar) {
        C1372o c1372o;
        int i9;
        B0.b J8;
        B0.b J9;
        this.f4215G0 = true;
        C1372o c1372o2 = (C1372o) lVar.f51c;
        c1372o2.getClass();
        String str = c1372o2.f16970n;
        if (str == null) {
            throw H(new IllegalArgumentException("Sample MIME type is null."), c1372o2, false, 4005);
        }
        if ((str.equals("video/av01") || str.equals("video/x-vnd.on2.vp9")) && !c1372o2.f16973q.isEmpty()) {
            C1371n a2 = c1372o2.a();
            a2.f16933p = null;
            c1372o = new C1372o(a2);
        } else {
            c1372o = c1372o2;
        }
        L5.c cVar = (L5.c) lVar.f50b;
        L5.c cVar2 = this.f4236S;
        if (cVar2 != cVar) {
            if (cVar != null) {
                cVar.F(null);
            }
            if (cVar2 != null) {
                cVar2.U(null);
            }
        }
        this.f4236S = cVar;
        this.P = c1372o;
        if (this.f4261s0) {
            this.f4263u0 = true;
            return null;
        }
        l lVar2 = this.f4242Y;
        if (lVar2 == null) {
            this.d0 = null;
            h0();
            return null;
        }
        o oVar = this.f4248f0;
        oVar.getClass();
        C1372o c1372o3 = this.f4243Z;
        c1372o3.getClass();
        L5.c cVar3 = this.f4235R;
        L5.c cVar4 = this.f4236S;
        if (cVar3 != cVar4) {
            if (cVar4 != null && cVar3 != null && (J8 = cVar4.J()) != null && (J9 = cVar3.J()) != null && J8.getClass().equals(J9.getClass())) {
                if (J8 instanceof H0.k) {
                    if (cVar4.L().equals(cVar3.L())) {
                        UUID uuid = AbstractC1363f.f16883e;
                        if (!uuid.equals(cVar3.L()) && !uuid.equals(cVar4.L())) {
                            if (!oVar.f4191f) {
                                if (cVar4.M() != 2) {
                                    if (cVar4.M() == 3 || cVar4.M() == 4) {
                                        String str2 = c1372o.f16970n;
                                        str2.getClass();
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (this.f4268z0) {
                this.f4266x0 = 1;
                this.f4267y0 = 3;
            } else {
                w0();
                h0();
            }
            return new C0015h(oVar.f4186a, c1372o3, c1372o, 0, 128);
        }
        boolean z8 = this.f4236S != this.f4235R;
        C0015h S8 = S(oVar, c1372o3, c1372o);
        int i10 = S8.f889d;
        if (i10 != 0) {
            if (i10 == 1) {
                if (J0(c1372o)) {
                    this.f4243Z = c1372o;
                    if (z8) {
                        if (this.f4268z0) {
                            this.f4266x0 = 1;
                            this.f4267y0 = 2;
                        } else {
                            K0();
                        }
                    } else if (this.f4268z0) {
                        this.f4266x0 = 1;
                        this.f4267y0 = 1;
                    }
                }
                i9 = 16;
            } else if (i10 == 2) {
                if (J0(c1372o)) {
                    this.f4264v0 = true;
                    this.f4265w0 = 1;
                    int i11 = this.f4249g0;
                    this.f4251i0 = i11 == 2 || (i11 == 1 && c1372o.f16977u == c1372o3.f16977u && c1372o.f16978v == c1372o3.f16978v);
                    this.f4243Z = c1372o;
                    if (z8) {
                        if (this.f4268z0) {
                            this.f4266x0 = 1;
                            this.f4267y0 = 2;
                        } else {
                            K0();
                        }
                    }
                }
                i9 = 16;
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException();
                }
                if (J0(c1372o)) {
                    this.f4243Z = c1372o;
                    if (z8) {
                        if (this.f4268z0) {
                            this.f4266x0 = 1;
                            this.f4267y0 = 2;
                        } else {
                            K0();
                        }
                    }
                }
                i9 = 16;
            }
            return (i10 != 0 || (this.f4242Y == lVar2 && this.f4267y0 != 3)) ? S8 : new C0015h(oVar.f4186a, c1372o3, c1372o, 0, i9);
        }
        if (this.f4268z0) {
            this.f4266x0 = 1;
            this.f4267y0 = 3;
        } else {
            w0();
            h0();
        }
        i9 = 0;
        if (i10 != 0) {
        }
    }

    @Override // C0.AbstractC0013f, C0.u0
    public final int o() {
        return 8;
    }

    public abstract void o0(C1372o c1372o, MediaFormat mediaFormat);

    public void q0(long j9) {
        this.f4225L0 = j9;
        while (true) {
            ArrayDeque arrayDeque = this.f4228N;
            if (arrayDeque.isEmpty() || j9 < ((r) arrayDeque.peek()).f4202a) {
                return;
            }
            r rVar = (r) arrayDeque.poll();
            rVar.getClass();
            C0(rVar);
            r0();
        }
    }

    public abstract void r0();

    public final void t0() {
        int i9 = this.f4267y0;
        if (i9 == 1) {
            W();
            return;
        }
        if (i9 == 2) {
            W();
            K0();
        } else if (i9 != 3) {
            this.f4213F0 = true;
            x0();
        } else {
            w0();
            h0();
        }
    }

    public abstract boolean u0(long j9, long j10, l lVar, ByteBuffer byteBuffer, int i9, int i10, int i11, long j11, boolean z8, boolean z9, C1372o c1372o);

    public final boolean v0(int i9) {
        A0.l lVar = this.f855c;
        lVar.I();
        B0.g gVar = this.f4218I;
        gVar.A();
        int Q8 = Q(lVar, gVar, i9 | 4);
        if (Q8 == -5) {
            n0(lVar);
            return true;
        }
        if (Q8 != -4 || !gVar.p(4)) {
            return false;
        }
        this.f4211E0 = true;
        t0();
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void w0() {
        try {
            l lVar = this.f4242Y;
            if (lVar != null) {
                lVar.release();
                this.f4221J0.f871b++;
                o oVar = this.f4248f0;
                oVar.getClass();
                m0(oVar.f4186a);
            }
            this.f4242Y = null;
            try {
                MediaCrypto mediaCrypto = this.f4238U;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
            }
        } catch (Throwable th) {
            this.f4242Y = null;
            try {
                MediaCrypto mediaCrypto2 = this.f4238U;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
            }
        }
    }

    public abstract void x0();

    public final void y0() {
        this.f4209C0 = -9223372036854775807L;
        this.f4210D0 = -9223372036854775807L;
        this.f4225L0 = -9223372036854775807L;
        this.f4263u0 = false;
        this.f4224L.A();
        this.f4222K.A();
        this.f4262t0 = false;
        D d4 = this.f4230O;
        d4.getClass();
        d4.f1871a = InterfaceC1408g.f17242a;
        d4.f1873c = 0;
        d4.f1872b = 2;
    }

    public void z0() {
        this.f4256n0 = -1;
        this.f4220J.f253e = null;
        this.f4257o0 = -1;
        this.f4258p0 = null;
        this.f4209C0 = -9223372036854775807L;
        this.f4210D0 = -9223372036854775807L;
        this.f4225L0 = -9223372036854775807L;
        this.f4255m0 = -9223372036854775807L;
        this.f4207A0 = false;
        this.f4254l0 = -9223372036854775807L;
        this.f4268z0 = false;
        this.f4251i0 = false;
        this.f4252j0 = false;
        this.f4259q0 = false;
        this.f4260r0 = false;
        this.f4266x0 = 0;
        this.f4267y0 = 0;
        this.f4265w0 = this.f4264v0 ? 1 : 0;
        this.f4231O0 = false;
        this.f4232P0 = -9223372036854775807L;
        this.f4234Q0 = -9223372036854775807L;
    }

    public void p0() {
    }

    public void s0(B0.g gVar) {
    }
}
