package C0;

import android.os.SystemClock;
import java.util.List;
import v0.AbstractC1352O;
import v0.C1344G;
import v0.C1349L;
import y0.AbstractC1527v;

/* loaded from: classes.dex */
public final class n0 {

    /* renamed from: u, reason: collision with root package name */
    public static final S0.J f960u = new S0.J(new Object());

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC1352O f961a;

    /* renamed from: b, reason: collision with root package name */
    public final S0.J f962b;

    /* renamed from: c, reason: collision with root package name */
    public final long f963c;

    /* renamed from: d, reason: collision with root package name */
    public final long f964d;

    /* renamed from: e, reason: collision with root package name */
    public final int f965e;

    /* renamed from: f, reason: collision with root package name */
    public final C0023p f966f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f967g;

    /* renamed from: h, reason: collision with root package name */
    public final S0.t0 f968h;

    /* renamed from: i, reason: collision with root package name */
    public final V0.u f969i;

    /* renamed from: j, reason: collision with root package name */
    public final List f970j;

    /* renamed from: k, reason: collision with root package name */
    public final S0.J f971k;
    public final boolean l;
    public final int m;

    /* renamed from: n, reason: collision with root package name */
    public final int f972n;

    /* renamed from: o, reason: collision with root package name */
    public final C1344G f973o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f974p;

    /* renamed from: q, reason: collision with root package name */
    public volatile long f975q;

    /* renamed from: r, reason: collision with root package name */
    public volatile long f976r;

    /* renamed from: s, reason: collision with root package name */
    public volatile long f977s;

    /* renamed from: t, reason: collision with root package name */
    public volatile long f978t;

    public n0(AbstractC1352O abstractC1352O, S0.J j9, long j10, long j11, int i9, C0023p c0023p, boolean z8, S0.t0 t0Var, V0.u uVar, List list, S0.J j12, boolean z9, int i10, int i11, C1344G c1344g, long j13, long j14, long j15, long j16, boolean z10) {
        this.f961a = abstractC1352O;
        this.f962b = j9;
        this.f963c = j10;
        this.f964d = j11;
        this.f965e = i9;
        this.f966f = c0023p;
        this.f967g = z8;
        this.f968h = t0Var;
        this.f969i = uVar;
        this.f970j = list;
        this.f971k = j12;
        this.l = z9;
        this.m = i10;
        this.f972n = i11;
        this.f973o = c1344g;
        this.f975q = j13;
        this.f976r = j14;
        this.f977s = j15;
        this.f978t = j16;
        this.f974p = z10;
    }

    public static n0 k(V0.u uVar) {
        C1349L c1349l = AbstractC1352O.f16803a;
        S0.J j9 = f960u;
        return new n0(c1349l, j9, -9223372036854775807L, 0L, 1, null, false, S0.t0.f6165d, uVar, x4.i0.f17552e, j9, false, 1, 0, C1344G.f16763d, 0L, 0L, 0L, 0L, false);
    }

    public final n0 a() {
        return new n0(this.f961a, this.f962b, this.f963c, this.f964d, this.f965e, this.f966f, this.f967g, this.f968h, this.f969i, this.f970j, this.f971k, this.l, this.m, this.f972n, this.f973o, this.f975q, this.f976r, l(), SystemClock.elapsedRealtime(), this.f974p);
    }

    public final n0 b(boolean z8) {
        return new n0(this.f961a, this.f962b, this.f963c, this.f964d, this.f965e, this.f966f, z8, this.f968h, this.f969i, this.f970j, this.f971k, this.l, this.m, this.f972n, this.f973o, this.f975q, this.f976r, this.f977s, this.f978t, this.f974p);
    }

    public final n0 c(S0.J j9) {
        return new n0(this.f961a, this.f962b, this.f963c, this.f964d, this.f965e, this.f966f, this.f967g, this.f968h, this.f969i, this.f970j, j9, this.l, this.m, this.f972n, this.f973o, this.f975q, this.f976r, this.f977s, this.f978t, this.f974p);
    }

    public final n0 d(S0.J j9, long j10, long j11, long j12, long j13, S0.t0 t0Var, V0.u uVar, List list) {
        return new n0(this.f961a, j9, j11, j12, this.f965e, this.f966f, this.f967g, t0Var, uVar, list, this.f971k, this.l, this.m, this.f972n, this.f973o, this.f975q, j13, j10, SystemClock.elapsedRealtime(), this.f974p);
    }

    public final n0 e(int i9, int i10, boolean z8) {
        return new n0(this.f961a, this.f962b, this.f963c, this.f964d, this.f965e, this.f966f, this.f967g, this.f968h, this.f969i, this.f970j, this.f971k, z8, i9, i10, this.f973o, this.f975q, this.f976r, this.f977s, this.f978t, this.f974p);
    }

    public final n0 f(C0023p c0023p) {
        return new n0(this.f961a, this.f962b, this.f963c, this.f964d, this.f965e, c0023p, this.f967g, this.f968h, this.f969i, this.f970j, this.f971k, this.l, this.m, this.f972n, this.f973o, this.f975q, this.f976r, this.f977s, this.f978t, this.f974p);
    }

    public final n0 g(C1344G c1344g) {
        return new n0(this.f961a, this.f962b, this.f963c, this.f964d, this.f965e, this.f966f, this.f967g, this.f968h, this.f969i, this.f970j, this.f971k, this.l, this.m, this.f972n, c1344g, this.f975q, this.f976r, this.f977s, this.f978t, this.f974p);
    }

    public final n0 h(int i9) {
        return new n0(this.f961a, this.f962b, this.f963c, this.f964d, i9, this.f966f, this.f967g, this.f968h, this.f969i, this.f970j, this.f971k, this.l, this.m, this.f972n, this.f973o, this.f975q, this.f976r, this.f977s, this.f978t, this.f974p);
    }

    public final n0 i(boolean z8) {
        return new n0(this.f961a, this.f962b, this.f963c, this.f964d, this.f965e, this.f966f, this.f967g, this.f968h, this.f969i, this.f970j, this.f971k, this.l, this.m, this.f972n, this.f973o, this.f975q, this.f976r, this.f977s, this.f978t, z8);
    }

    public final n0 j(AbstractC1352O abstractC1352O) {
        return new n0(abstractC1352O, this.f962b, this.f963c, this.f964d, this.f965e, this.f966f, this.f967g, this.f968h, this.f969i, this.f970j, this.f971k, this.l, this.m, this.f972n, this.f973o, this.f975q, this.f976r, this.f977s, this.f978t, this.f974p);
    }

    public final long l() {
        long j9;
        long j10;
        if (!m()) {
            return this.f977s;
        }
        do {
            j9 = this.f978t;
            j10 = this.f977s;
        } while (j9 != this.f978t);
        return AbstractC1527v.M(AbstractC1527v.Y(j10) + ((long) ((SystemClock.elapsedRealtime() - j9) * this.f973o.f16764a)));
    }

    public final boolean m() {
        return this.f965e == 3 && this.l && this.f972n == 0;
    }
}
