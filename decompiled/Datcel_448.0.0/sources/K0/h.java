package K0;

import A0.l;
import C0.AbstractC0013f;
import C0.u0;
import S0.J;
import android.graphics.Bitmap;
import android.os.Trace;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import v0.C1372o;
import y0.AbstractC1506a;

/* loaded from: classes.dex */
public final class h extends AbstractC0013f {

    /* renamed from: F, reason: collision with root package name */
    public final b f4038F;

    /* renamed from: G, reason: collision with root package name */
    public final B0.g f4039G;

    /* renamed from: H, reason: collision with root package name */
    public final ArrayDeque f4040H;

    /* renamed from: I, reason: collision with root package name */
    public boolean f4041I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f4042J;

    /* renamed from: K, reason: collision with root package name */
    public f f4043K;

    /* renamed from: L, reason: collision with root package name */
    public long f4044L;

    /* renamed from: M, reason: collision with root package name */
    public long f4045M;

    /* renamed from: N, reason: collision with root package name */
    public int f4046N;

    /* renamed from: O, reason: collision with root package name */
    public int f4047O;
    public C1372o P;

    /* renamed from: Q, reason: collision with root package name */
    public c f4048Q;

    /* renamed from: R, reason: collision with root package name */
    public B0.g f4049R;

    /* renamed from: S, reason: collision with root package name */
    public e f4050S;

    /* renamed from: T, reason: collision with root package name */
    public Bitmap f4051T;

    /* renamed from: U, reason: collision with root package name */
    public boolean f4052U;

    /* renamed from: V, reason: collision with root package name */
    public g f4053V;

    /* renamed from: W, reason: collision with root package name */
    public g f4054W;

    /* renamed from: X, reason: collision with root package name */
    public int f4055X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f4056Y;

    public h(b bVar) {
        super(4);
        this.f4038F = bVar;
        this.f4050S = e.f4031a;
        this.f4039G = new B0.g(0);
        this.f4043K = f.f4032c;
        this.f4040H = new ArrayDeque();
        this.f4045M = -9223372036854775807L;
        this.f4044L = -9223372036854775807L;
        this.f4046N = 0;
        this.f4047O = 1;
    }

    @Override // C0.AbstractC0013f
    public final void I() {
        this.P = null;
        this.f4043K = f.f4032c;
        this.f4040H.clear();
        U();
        this.f4050S.getClass();
    }

    @Override // C0.AbstractC0013f
    public final void J(boolean z8, boolean z9) {
        this.f4047O = z9 ? 1 : 0;
    }

    @Override // C0.AbstractC0013f
    public final void K(long j9, boolean z8) {
        this.f4047O = Math.min(this.f4047O, 1);
        this.f4042J = false;
        this.f4041I = false;
        this.f4051T = null;
        this.f4053V = null;
        this.f4054W = null;
        this.f4052U = false;
        this.f4049R = null;
        c cVar = this.f4048Q;
        if (cVar != null) {
            cVar.flush();
        }
        this.f4040H.clear();
    }

    @Override // C0.AbstractC0013f
    public final void L() {
        U();
    }

    @Override // C0.AbstractC0013f
    public final void M() {
        U();
        this.f4047O = Math.min(this.f4047O, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
    
        if (r2 >= r6) goto L15;
     */
    @Override // C0.AbstractC0013f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P(C1372o[] c1372oArr, long j9, long j10, J j11) {
        if (this.f4043K.f4034b != -9223372036854775807L) {
            ArrayDeque arrayDeque = this.f4040H;
            if (arrayDeque.isEmpty()) {
                long j12 = this.f4045M;
                if (j12 != -9223372036854775807L) {
                    long j13 = this.f4044L;
                    if (j13 != -9223372036854775807L) {
                    }
                }
            }
            arrayDeque.add(new f(this.f4045M, j10));
            return;
        }
        this.f4043K = new f(-9223372036854775807L, j10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x0144, code lost:
    
        if (r14.f4035a == ((r0.f16957N * r1.f16956M) - 1)) goto L79;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean R(long j9) {
        boolean z8;
        Bitmap bitmap;
        Bitmap bitmap2 = this.f4051T;
        if ((bitmap2 == null || this.f4053V != null) && (this.f4047O != 0 || this.f860u == 2)) {
            ArrayDeque arrayDeque = this.f4040H;
            if (bitmap2 == null) {
                AbstractC1506a.j(this.f4048Q);
                a aVar = (a) this.f4048Q.d();
                if (aVar != null) {
                    if (!aVar.p(4)) {
                        AbstractC1506a.k(aVar.f4026e, "Non-EOS buffer came back from the decoder without bitmap.");
                        this.f4051T = aVar.f4026e;
                        aVar.B();
                    } else {
                        if (this.f4046N == 3) {
                            U();
                            AbstractC1506a.j(this.P);
                            T();
                            return false;
                        }
                        aVar.B();
                        if (arrayDeque.isEmpty()) {
                            this.f4042J = true;
                            return false;
                        }
                    }
                }
            }
            if (this.f4052U && this.f4051T != null && this.f4053V != null) {
                AbstractC1506a.j(this.P);
                C1372o c1372o = this.P;
                int i9 = c1372o.f16956M;
                int i10 = c1372o.f16957N;
                boolean z9 = ((i9 == 1 && i10 == 1) || i9 == -1 || i10 == -1) ? false : true;
                g gVar = this.f4053V;
                if (((Bitmap) gVar.f4037c) == null) {
                    if (z9) {
                        AbstractC1506a.j(this.f4051T);
                        int width = this.f4051T.getWidth();
                        C1372o c1372o2 = this.P;
                        AbstractC1506a.j(c1372o2);
                        int i11 = width / c1372o2.f16956M;
                        int height = this.f4051T.getHeight();
                        C1372o c1372o3 = this.P;
                        AbstractC1506a.j(c1372o3);
                        int i12 = height / c1372o3.f16957N;
                        int i13 = this.P.f16956M;
                        int i14 = gVar.f4035a;
                        bitmap = Bitmap.createBitmap(this.f4051T, (i14 % i13) * i11, (i14 / i13) * i12, i11, i12);
                    } else {
                        bitmap = this.f4051T;
                        AbstractC1506a.j(bitmap);
                    }
                    gVar.f4037c = bitmap;
                }
                AbstractC1506a.j((Bitmap) this.f4053V.f4037c);
                long j10 = this.f4053V.f4036b - j9;
                boolean z10 = this.f860u == 2;
                int i15 = this.f4047O;
                if (i15 != 0) {
                    if (i15 == 1) {
                        z10 = true;
                    } else {
                        if (i15 != 3) {
                            throw new IllegalStateException();
                        }
                        z10 = false;
                    }
                }
                if (z10 || j10 < 30000) {
                    e eVar = this.f4050S;
                    long j11 = this.f4043K.f4034b;
                    eVar.getClass();
                    z8 = true;
                } else {
                    z8 = false;
                }
                if (z8) {
                    g gVar2 = this.f4053V;
                    AbstractC1506a.j(gVar2);
                    long j12 = gVar2.f4036b;
                    this.f4044L = j12;
                    while (!arrayDeque.isEmpty() && j12 >= ((f) arrayDeque.peek()).f4033a) {
                        this.f4043K = (f) arrayDeque.removeFirst();
                    }
                    this.f4047O = 3;
                    if (z9) {
                        g gVar3 = this.f4053V;
                        AbstractC1506a.j(gVar3);
                        C1372o c1372o4 = this.P;
                        AbstractC1506a.j(c1372o4);
                        C1372o c1372o5 = this.P;
                        AbstractC1506a.j(c1372o5);
                    }
                    this.f4051T = null;
                    this.f4053V = this.f4054W;
                    this.f4054W = null;
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x002b, code lost:
    
        if (r2 == null) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x010e, code lost:
    
        if (r2 == false) goto L81;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean S(long j9) {
        boolean z8;
        B0.g gVar;
        C1372o c1372o;
        int i9;
        B0.g gVar2;
        if (!this.f4052U || this.f4053V == null) {
            l lVar = this.f855c;
            lVar.I();
            c cVar = this.f4048Q;
            if (cVar != null && this.f4046N != 3 && !this.f4041I) {
                if (this.f4049R == null) {
                    B0.g gVar3 = (B0.g) cVar.e();
                    this.f4049R = gVar3;
                }
                if (this.f4046N == 2) {
                    AbstractC1506a.j(this.f4049R);
                    this.f4049R.f240b = 4;
                    c cVar2 = this.f4048Q;
                    AbstractC1506a.j(cVar2);
                    cVar2.a(this.f4049R);
                    this.f4049R = null;
                    this.f4046N = 3;
                    return false;
                }
                int Q8 = Q(lVar, this.f4049R, 0);
                if (Q8 == -5) {
                    C1372o c1372o2 = (C1372o) lVar.f51c;
                    AbstractC1506a.j(c1372o2);
                    this.P = c1372o2;
                    this.f4056Y = true;
                    this.f4046N = 2;
                    return true;
                }
                if (Q8 == -4) {
                    this.f4049R.D();
                    ByteBuffer byteBuffer = this.f4049R.f253e;
                    if (byteBuffer == null || byteBuffer.remaining() <= 0) {
                        B0.g gVar4 = this.f4049R;
                        AbstractC1506a.j(gVar4);
                        if (!gVar4.p(4)) {
                            z8 = false;
                            if (z8) {
                                B0.g gVar5 = this.f4049R;
                                AbstractC1506a.j(gVar5);
                                gVar5.f251c = this.P;
                                c cVar3 = this.f4048Q;
                                AbstractC1506a.j(cVar3);
                                B0.g gVar6 = this.f4049R;
                                AbstractC1506a.j(gVar6);
                                cVar3.a(gVar6);
                                this.f4055X = 0;
                            }
                            gVar = this.f4049R;
                            AbstractC1506a.j(gVar);
                            if (gVar.p(4)) {
                                int i10 = this.f4055X;
                                long j10 = gVar.f255t;
                                g gVar7 = new g();
                                gVar7.f4035a = i10;
                                gVar7.f4036b = j10;
                                this.f4054W = gVar7;
                                this.f4055X = i10 + 1;
                                if (!this.f4052U) {
                                    boolean z9 = j10 - 30000 <= j9 && j9 <= 30000 + j10;
                                    g gVar8 = this.f4053V;
                                    boolean z10 = gVar8 != null && gVar8.f4036b <= j9 && j9 < j10;
                                    C1372o c1372o3 = this.P;
                                    AbstractC1506a.j(c1372o3);
                                    this.f4052U = z9 || z10 || (c1372o3.f16956M == -1 || (i9 = (c1372o = this.P).f16957N) == -1 || i10 == (i9 * c1372o.f16956M) - 1);
                                    if (z10) {
                                    }
                                }
                                this.f4053V = this.f4054W;
                                this.f4054W = null;
                            } else {
                                this.f4052U = true;
                            }
                            gVar2 = this.f4049R;
                            AbstractC1506a.j(gVar2);
                            if (!gVar2.p(4)) {
                                this.f4041I = true;
                                this.f4049R = null;
                                return false;
                            }
                            long j11 = this.f4045M;
                            B0.g gVar9 = this.f4049R;
                            AbstractC1506a.j(gVar9);
                            this.f4045M = Math.max(j11, gVar9.f255t);
                            if (z8) {
                                this.f4049R = null;
                            } else {
                                B0.g gVar10 = this.f4049R;
                                AbstractC1506a.j(gVar10);
                                gVar10.A();
                            }
                            return !this.f4052U;
                        }
                    }
                    z8 = true;
                    if (z8) {
                    }
                    gVar = this.f4049R;
                    AbstractC1506a.j(gVar);
                    if (gVar.p(4)) {
                    }
                    gVar2 = this.f4049R;
                    AbstractC1506a.j(gVar2);
                    if (!gVar2.p(4)) {
                    }
                } else if (Q8 != -3) {
                    throw new IllegalStateException();
                }
            }
        }
        return false;
    }

    public final void T() {
        if (this.f4056Y) {
            C1372o c1372o = this.P;
            c1372o.getClass();
            b bVar = this.f4038F;
            bVar.getClass();
            int a2 = b.a(c1372o);
            if (a2 != u0.A(4, 0, 0, 0) && a2 != u0.A(3, 0, 0, 0)) {
                throw H(new d("Provided decoder factory can't create decoder for format."), this.P, false, 4005);
            }
            c cVar = this.f4048Q;
            if (cVar != null) {
                cVar.release();
            }
            this.f4048Q = new c(bVar.f4028a);
            this.f4056Y = false;
        }
    }

    public final void U() {
        this.f4049R = null;
        this.f4046N = 0;
        this.f4045M = -9223372036854775807L;
        c cVar = this.f4048Q;
        if (cVar != null) {
            cVar.release();
            this.f4048Q = null;
        }
    }

    @Override // C0.AbstractC0013f, C0.t0
    public final boolean b() {
        return this.f4042J;
    }

    @Override // C0.t0
    public final void c(long j9, long j10) {
        if (this.f4042J) {
            return;
        }
        if (this.P == null) {
            l lVar = this.f855c;
            lVar.I();
            B0.g gVar = this.f4039G;
            gVar.A();
            int Q8 = Q(lVar, gVar, 2);
            if (Q8 != -5) {
                if (Q8 == -4) {
                    AbstractC1506a.i(gVar.p(4));
                    this.f4041I = true;
                    this.f4042J = true;
                    return;
                }
                return;
            }
            C1372o c1372o = (C1372o) lVar.f51c;
            AbstractC1506a.j(c1372o);
            this.P = c1372o;
            this.f4056Y = true;
        }
        if (this.f4048Q == null) {
            T();
        }
        try {
            Trace.beginSection("drainAndFeedDecoder");
            while (R(j9)) {
            }
            while (S(j9)) {
            }
            Trace.endSection();
        } catch (d e9) {
            throw H(e9, null, false, 4003);
        }
    }

    @Override // C0.u0
    public final int e(C1372o c1372o) {
        this.f4038F.getClass();
        return b.a(c1372o);
    }

    @Override // C0.t0
    public final boolean f() {
        int i9 = this.f4047O;
        if (i9 != 3) {
            return i9 == 0 && this.f4052U;
        }
        return true;
    }

    @Override // C0.t0, C0.u0
    public final String getName() {
        return "ImageRenderer";
    }

    @Override // C0.AbstractC0013f, C0.p0
    public final void q(int i9, Object obj) {
        if (i9 != 15) {
            return;
        }
        e eVar = obj instanceof e ? (e) obj : null;
        if (eVar == null) {
            eVar = e.f4031a;
        }
        this.f4050S = eVar;
    }
}
