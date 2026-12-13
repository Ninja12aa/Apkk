package I0;

import A0.B;
import S0.AbstractC0251a;
import S0.H;
import S0.J;
import S0.q0;
import android.net.Uri;
import android.os.Looper;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import v0.AbstractC1382y;
import v0.C1377t;
import v0.C1378u;
import v0.C1381x;
import x4.AbstractC1451L;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import z5.C1563d;

/* loaded from: classes.dex */
public final class m extends AbstractC0251a {

    /* renamed from: A, reason: collision with root package name */
    public final int f3108A;

    /* renamed from: B, reason: collision with root package name */
    public final J0.c f3109B;

    /* renamed from: C, reason: collision with root package name */
    public final long f3110C;

    /* renamed from: D, reason: collision with root package name */
    public C1377t f3111D;

    /* renamed from: E, reason: collision with root package name */
    public B f3112E;

    /* renamed from: F, reason: collision with root package name */
    public C1381x f3113F;

    /* renamed from: u, reason: collision with root package name */
    public final c f3114u;

    /* renamed from: v, reason: collision with root package name */
    public final D0.n f3115v;

    /* renamed from: w, reason: collision with root package name */
    public final i4.e f3116w;

    /* renamed from: x, reason: collision with root package name */
    public final H0.j f3117x;

    /* renamed from: y, reason: collision with root package name */
    public final C1563d f3118y;

    /* renamed from: z, reason: collision with root package name */
    public final boolean f3119z;

    static {
        AbstractC1382y.a("media3.exoplayer.hls");
    }

    public m(C1381x c1381x, D0.n nVar, c cVar, i4.e eVar, H0.j jVar, C1563d c1563d, J0.c cVar2, long j9, boolean z8, int i9) {
        this.f3113F = c1381x;
        this.f3111D = c1381x.f17011c;
        this.f3115v = nVar;
        this.f3114u = cVar;
        this.f3116w = eVar;
        this.f3117x = jVar;
        this.f3118y = c1563d;
        this.f3109B = cVar2;
        this.f3110C = j9;
        this.f3119z = z8;
        this.f3108A = i9;
    }

    public static J0.g x(long j9, AbstractC1451L abstractC1451L) {
        J0.g gVar = null;
        for (int i9 = 0; i9 < abstractC1451L.size(); i9++) {
            J0.g gVar2 = (J0.g) abstractC1451L.get(i9);
            long j10 = gVar2.f3343e;
            if (j10 > j9 || !gVar2.f3332y) {
                if (j10 > j9) {
                    break;
                }
            } else {
                gVar = gVar2;
            }
        }
        return gVar;
    }

    @Override // S0.AbstractC0251a
    public final H b(J j9, W0.e eVar, long j10) {
        H0.f a2 = a(j9);
        H0.f fVar = new H0.f(this.f5964d.f2489c, 0, j9);
        B b9 = this.f3112E;
        D0.o oVar = this.f5967t;
        AbstractC1506a.j(oVar);
        return new l(this.f3114u, this.f3109B, this.f3115v, b9, this.f3117x, fVar, this.f3118y, a2, eVar, this.f3116w, this.f3119z, this.f3108A, oVar);
    }

    @Override // S0.AbstractC0251a
    public final synchronized C1381x j() {
        return this.f3113F;
    }

    @Override // S0.AbstractC0251a
    public final void l() {
        J0.c cVar = this.f3109B;
        W0.n nVar = cVar.f3291t;
        if (nVar != null) {
            nVar.a();
        }
        Uri uri = cVar.f3295x;
        if (uri != null) {
            J0.b bVar = (J0.b) cVar.f3288d.get(uri);
            bVar.f3272b.a();
            IOException iOException = bVar.f3280w;
            if (iOException != null) {
                throw iOException;
            }
        }
    }

    @Override // S0.AbstractC0251a
    public final void n(B b9) {
        this.f3112E = b9;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        D0.o oVar = this.f5967t;
        AbstractC1506a.j(oVar);
        H0.j jVar = this.f3117x;
        jVar.d(myLooper, oVar);
        jVar.a();
        H0.f a2 = a(null);
        C1378u c1378u = j().f17010b;
        c1378u.getClass();
        J0.c cVar = this.f3109B;
        cVar.getClass();
        cVar.f3292u = AbstractC1527v.n(null);
        cVar.f3290f = a2;
        cVar.f3293v = this;
        Map map = Collections.EMPTY_MAP;
        Uri uri = c1378u.f17002a;
        AbstractC1506a.k(uri, "The uri must be set.");
        W0.q qVar = new W0.q(((A0.g) cVar.f3285a.f1314b).t(), new A0.k(uri, 1, null, map, 0L, -1L, null, 1), 4, cVar.f3286b.x());
        AbstractC1506a.i(cVar.f3291t == null);
        W0.n nVar = new W0.n("DefaultHlsPlaylistTracker:MultivariantPlaylist");
        cVar.f3291t = nVar;
        nVar.f(qVar, cVar, cVar.f3287c.k(qVar.f7227c));
    }

    @Override // S0.AbstractC0251a
    public final void q(H h9) {
        l lVar = (l) h9;
        lVar.f3096b.f3289e.remove(lVar);
        for (r rVar : lVar.f3091G) {
            if (rVar.f3150Q) {
                for (q qVar : rVar.f3143I) {
                    qVar.h();
                    L5.c cVar = qVar.f6084h;
                    if (cVar != null) {
                        cVar.U(qVar.f6081e);
                        qVar.f6084h = null;
                        qVar.f6083g = null;
                    }
                }
            }
            j jVar = rVar.f3166d;
            J0.b bVar = (J0.b) jVar.f3046g.f3288d.get(jVar.f3044e[jVar.f3055r.g()]);
            if (bVar != null) {
                bVar.f3281x = false;
            }
            jVar.f3051n = null;
            rVar.f3179w.e(rVar);
            rVar.f3139E.removeCallbacksAndMessages(null);
            rVar.f3154U = true;
            rVar.f3140F.clear();
        }
        lVar.f3088D = null;
    }

    @Override // S0.AbstractC0251a
    public final void t() {
        J0.c cVar = this.f3109B;
        cVar.f3295x = null;
        cVar.f3296y = null;
        cVar.f3294w = null;
        cVar.f3284A = -9223372036854775807L;
        cVar.f3291t.e(null);
        cVar.f3291t = null;
        HashMap hashMap = cVar.f3288d;
        Iterator it = hashMap.values().iterator();
        while (it.hasNext()) {
            ((J0.b) it.next()).f3272b.e(null);
        }
        cVar.f3292u.removeCallbacksAndMessages(null);
        cVar.f3292u = null;
        hashMap.clear();
        this.f3117x.release();
    }

    @Override // S0.AbstractC0251a
    public final synchronized void w(C1381x c1381x) {
        this.f3113F = c1381x;
    }

    public final void y(J0.l lVar) {
        long j9;
        q0 q0Var;
        long j10;
        long j11;
        boolean z8 = lVar.f3365p;
        long j12 = lVar.f3359h;
        long Y3 = z8 ? AbstractC1527v.Y(j12) : -9223372036854775807L;
        int i9 = lVar.f3355d;
        long j13 = (i9 == 2 || i9 == 1) ? Y3 : -9223372036854775807L;
        J0.c cVar = this.f3109B;
        cVar.f3294w.getClass();
        i4.e eVar = new i4.e(5);
        boolean z9 = cVar.f3297z;
        long j14 = lVar.f3370u;
        long j15 = 0;
        AbstractC1451L abstractC1451L = lVar.f3367r;
        boolean z10 = lVar.f3358g;
        long j16 = lVar.f3356e;
        if (z9) {
            long j17 = j12 - cVar.f3284A;
            boolean z11 = lVar.f3364o;
            long j18 = z11 ? j17 + j14 : -9223372036854775807L;
            long M8 = lVar.f3365p ? AbstractC1527v.M(AbstractC1527v.z(this.f3110C)) - (j12 + j14) : 0L;
            long j19 = this.f3111D.f16997a;
            J0.k kVar = lVar.f3371v;
            if (j19 != -9223372036854775807L) {
                j11 = AbstractC1527v.M(j19);
            } else {
                if (j16 != -9223372036854775807L) {
                    j10 = j14 - j16;
                } else {
                    long j20 = kVar.f3353d;
                    if (j20 == -9223372036854775807L || lVar.f3363n == -9223372036854775807L) {
                        j10 = kVar.f3352c;
                        if (j10 == -9223372036854775807L) {
                            j10 = lVar.m * 3;
                        }
                    } else {
                        j10 = j20;
                    }
                }
                j11 = j10 + M8;
            }
            long j21 = j14 + M8;
            long j22 = AbstractC1527v.j(j11, M8, j21);
            C1377t c1377t = j().f17011c;
            boolean z12 = c1377t.f17000d == -3.4028235E38f && c1377t.f17001e == -3.4028235E38f && kVar.f3352c == -9223372036854775807L && kVar.f3353d == -9223372036854775807L;
            G0.t tVar = new G0.t();
            tVar.f2372a = AbstractC1527v.Y(j22);
            tVar.f2375d = z12 ? 1.0f : this.f3111D.f17000d;
            tVar.f2376e = z12 ? 1.0f : this.f3111D.f17001e;
            C1377t c1377t2 = new C1377t(tVar);
            this.f3111D = c1377t2;
            long M9 = j16 != -9223372036854775807L ? j16 : j21 - AbstractC1527v.M(c1377t2.f16997a);
            if (!z10) {
                J0.g x8 = x(M9, lVar.f3368s);
                if (x8 != null) {
                    M9 = x8.f3343e;
                } else {
                    if (!abstractC1451L.isEmpty()) {
                        J0.i iVar = (J0.i) abstractC1451L.get(AbstractC1527v.c(abstractC1451L, Long.valueOf(M9), true));
                        J0.g x9 = x(M9, iVar.f3338z);
                        M9 = x9 != null ? x9.f3343e : iVar.f3343e;
                    }
                    q0Var = new q0(j13, Y3, j18, lVar.f3370u, j17, j15, true, !z11, i9 != 2 && lVar.f3357f, eVar, j(), this.f3111D);
                }
            }
            j15 = M9;
            q0Var = new q0(j13, Y3, j18, lVar.f3370u, j17, j15, true, !z11, i9 != 2 && lVar.f3357f, eVar, j(), this.f3111D);
        } else {
            if (j16 == -9223372036854775807L || abstractC1451L.isEmpty()) {
                j9 = 0;
            } else {
                if (!z10 && j16 != j14) {
                    j16 = ((J0.i) abstractC1451L.get(AbstractC1527v.c(abstractC1451L, Long.valueOf(j16), true))).f3343e;
                }
                j9 = j16;
            }
            C1381x j23 = j();
            long j24 = lVar.f3370u;
            q0Var = new q0(j13, Y3, j24, j24, 0L, j9, true, false, true, eVar, j23, null);
        }
        o(q0Var);
    }
}
