package Q0;

import A0.B;
import A0.g;
import A0.h;
import A0.t;
import H0.f;
import H0.j;
import S0.AbstractC0251a;
import S0.G;
import S0.H;
import S0.J;
import S0.q0;
import W0.i;
import W0.k;
import W0.m;
import W0.n;
import W0.o;
import W0.p;
import W0.q;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import i4.e;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.regex.Matcher;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import v0.AbstractC1382y;
import v0.C1342E;
import v0.C1378u;
import v0.C1381x;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import z5.C1563d;

/* loaded from: classes.dex */
public final class c extends AbstractC0251a implements i {

    /* renamed from: A, reason: collision with root package name */
    public final C1563d f5398A;

    /* renamed from: B, reason: collision with root package name */
    public final long f5399B;

    /* renamed from: C, reason: collision with root package name */
    public final f f5400C;

    /* renamed from: D, reason: collision with root package name */
    public final p f5401D;

    /* renamed from: E, reason: collision with root package name */
    public final ArrayList f5402E;

    /* renamed from: F, reason: collision with root package name */
    public h f5403F;

    /* renamed from: G, reason: collision with root package name */
    public n f5404G;

    /* renamed from: H, reason: collision with root package name */
    public o f5405H;

    /* renamed from: I, reason: collision with root package name */
    public B f5406I;

    /* renamed from: J, reason: collision with root package name */
    public long f5407J;

    /* renamed from: K, reason: collision with root package name */
    public R0.c f5408K;

    /* renamed from: L, reason: collision with root package name */
    public Handler f5409L;

    /* renamed from: M, reason: collision with root package name */
    public C1381x f5410M;

    /* renamed from: u, reason: collision with root package name */
    public final boolean f5411u;

    /* renamed from: v, reason: collision with root package name */
    public final Uri f5412v;

    /* renamed from: w, reason: collision with root package name */
    public final g f5413w;

    /* renamed from: x, reason: collision with root package name */
    public final I0.f f5414x;

    /* renamed from: y, reason: collision with root package name */
    public final e f5415y;

    /* renamed from: z, reason: collision with root package name */
    public final j f5416z;

    static {
        AbstractC1382y.a("media3.exoplayer.smoothstreaming");
    }

    public c(C1381x c1381x, g gVar, p pVar, I0.f fVar, e eVar, j jVar, C1563d c1563d, long j9) {
        this.f5410M = c1381x;
        C1378u c1378u = c1381x.f17010b;
        c1378u.getClass();
        this.f5408K = null;
        Uri uri = Uri.EMPTY;
        Uri uri2 = c1378u.f17002a;
        if (uri2.equals(uri)) {
            uri2 = null;
        } else {
            String path = uri2.getPath();
            if (path != null) {
                Matcher matcher = AbstractC1527v.f17736f.matcher(path);
                if (matcher.matches() && matcher.group(1) == null) {
                    uri2 = Uri.withAppendedPath(uri2, "Manifest");
                }
            }
        }
        this.f5412v = uri2;
        this.f5413w = gVar;
        this.f5401D = pVar;
        this.f5414x = fVar;
        this.f5415y = eVar;
        this.f5416z = jVar;
        this.f5398A = c1563d;
        this.f5399B = j9;
        this.f5400C = a(null);
        this.f5411u = false;
        this.f5402E = new ArrayList();
    }

    @Override // S0.AbstractC0251a
    public final H b(J j9, W0.e eVar, long j10) {
        f a2 = a(j9);
        f fVar = new f(this.f5964d.f2489c, 0, j9);
        R0.c cVar = this.f5408K;
        B b9 = this.f5406I;
        o oVar = this.f5405H;
        b bVar = new b(cVar, this.f5414x, b9, this.f5415y, this.f5416z, fVar, this.f5398A, a2, oVar, eVar);
        this.f5402E.add(bVar);
        return bVar;
    }

    @Override // W0.i
    public final void d(k kVar, long j9, long j10, int i9) {
        S0.B b9;
        q qVar = (q) kVar;
        if (i9 == 0) {
            long j11 = qVar.f7225a;
            b9 = new S0.B(qVar.f7226b);
        } else {
            long j12 = qVar.f7225a;
            Uri uri = qVar.f7228d.f3c;
            b9 = new S0.B(j10);
        }
        S0.B b10 = b9;
        this.f5400C.h(b10, qVar.f7227c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i9);
    }

    @Override // W0.i
    public final void i(k kVar, long j9, long j10, boolean z8) {
        q qVar = (q) kVar;
        long j11 = qVar.f7225a;
        Uri uri = qVar.f7228d.f3c;
        S0.B b9 = new S0.B(j10);
        this.f5398A.getClass();
        this.f5400C.c(b9, qVar.f7227c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override // S0.AbstractC0251a
    public final synchronized C1381x j() {
        return this.f5410M;
    }

    @Override // S0.AbstractC0251a
    public final void l() {
        this.f5405H.a();
    }

    @Override // S0.AbstractC0251a
    public final void n(B b9) {
        this.f5406I = b9;
        Looper myLooper = Looper.myLooper();
        D0.o oVar = this.f5967t;
        AbstractC1506a.j(oVar);
        j jVar = this.f5416z;
        jVar.d(myLooper, oVar);
        jVar.a();
        if (this.f5411u) {
            this.f5405H = new e(26);
            x();
            return;
        }
        this.f5403F = this.f5413w.t();
        n nVar = new n("SsMediaSource");
        this.f5404G = nVar;
        this.f5405H = nVar;
        this.f5409L = AbstractC1527v.n(null);
        y();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0054  */
    @Override // W0.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final I1.f p(k kVar, long j9, long j10, IOException iOException, int i9) {
        long j11;
        q qVar = (q) kVar;
        long j12 = qVar.f7225a;
        Uri uri = qVar.f7228d.f3c;
        S0.B b9 = new S0.B(j10);
        this.f5398A.getClass();
        if (!(iOException instanceof C1342E) && !(iOException instanceof FileNotFoundException) && !(iOException instanceof t) && !(iOException instanceof m)) {
            int i10 = A0.i.f32b;
            for (Throwable th = iOException; th != null; th = th.getCause()) {
                if (!(th instanceof A0.i) || ((A0.i) th).f33a != 2008) {
                }
            }
            j11 = Math.min((i9 - 1) * PipesIterator.DEFAULT_QUEUE_SIZE, 5000);
            I1.f fVar = j11 != -9223372036854775807L ? n.f7221f : new I1.f(0, j11, false);
            this.f5400C.g(b9, qVar.f7227c, iOException, !fVar.a());
            return fVar;
        }
        j11 = -9223372036854775807L;
        if (j11 != -9223372036854775807L) {
        }
        this.f5400C.g(b9, qVar.f7227c, iOException, !fVar.a());
        return fVar;
    }

    @Override // S0.AbstractC0251a
    public final void q(H h9) {
        b bVar = (b) h9;
        for (T0.g gVar : bVar.f5397z) {
            gVar.C(null);
        }
        bVar.f5395x = null;
        this.f5402E.remove(h9);
    }

    @Override // W0.i
    public final void r(k kVar, long j9, long j10) {
        q qVar = (q) kVar;
        long j11 = qVar.f7225a;
        Uri uri = qVar.f7228d.f3c;
        S0.B b9 = new S0.B(j10);
        this.f5398A.getClass();
        this.f5400C.d(b9, qVar.f7227c);
        this.f5408K = (R0.c) qVar.f7230f;
        this.f5407J = j9 - j10;
        x();
        if (this.f5408K.f5679d) {
            this.f5409L.postDelayed(new A6.m(this, 19), Math.max(0L, (this.f5407J + 5000) - SystemClock.elapsedRealtime()));
        }
    }

    @Override // S0.AbstractC0251a
    public final void t() {
        this.f5408K = this.f5411u ? this.f5408K : null;
        this.f5403F = null;
        this.f5407J = 0L;
        n nVar = this.f5404G;
        if (nVar != null) {
            nVar.e(null);
            this.f5404G = null;
        }
        Handler handler = this.f5409L;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f5409L = null;
        }
        this.f5416z.release();
    }

    @Override // S0.AbstractC0251a
    public final synchronized void w(C1381x c1381x) {
        this.f5410M = c1381x;
    }

    public final void x() {
        q0 q0Var;
        int i9;
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f5402E;
            if (i10 >= arrayList.size()) {
                break;
            }
            b bVar = (b) arrayList.get(i10);
            R0.c cVar = this.f5408K;
            bVar.f5396y = cVar;
            T0.g[] gVarArr = bVar.f5397z;
            int length = gVarArr.length;
            int i11 = 0;
            while (i11 < length) {
                a aVar = (a) gVarArr[i11].f6406e;
                R0.b[] bVarArr = aVar.f5381f.f5681f;
                int i12 = aVar.f5377b;
                R0.b bVar2 = bVarArr[i12];
                int i13 = bVar2.f5672k;
                R0.b bVar3 = cVar.f5681f[i12];
                if (i13 == 0 || bVar3.f5672k == 0) {
                    i9 = i10;
                    aVar.f5382g += i13;
                } else {
                    int i14 = i13 - 1;
                    long[] jArr = bVar2.f5674o;
                    long b9 = bVar2.b(i14) + jArr[i14];
                    i9 = i10;
                    long j9 = bVar3.f5674o[0];
                    if (b9 <= j9) {
                        aVar.f5382g += i13;
                    } else {
                        aVar.f5382g = AbstractC1527v.e(jArr, j9, true) + aVar.f5382g;
                    }
                }
                aVar.f5381f = cVar;
                i11++;
                i10 = i9;
            }
            G g2 = bVar.f5395x;
            g2.getClass();
            g2.i(bVar);
            i10++;
        }
        long j10 = Long.MIN_VALUE;
        long j11 = Long.MAX_VALUE;
        for (R0.b bVar4 : this.f5408K.f5681f) {
            if (bVar4.f5672k > 0) {
                long[] jArr2 = bVar4.f5674o;
                j11 = Math.min(j11, jArr2[0]);
                int i15 = bVar4.f5672k - 1;
                j10 = Math.max(j10, bVar4.b(i15) + jArr2[i15]);
            }
        }
        if (j11 == Long.MAX_VALUE) {
            long j12 = this.f5408K.f5679d ? -9223372036854775807L : 0L;
            R0.c cVar2 = this.f5408K;
            boolean z8 = cVar2.f5679d;
            q0Var = new q0(j12, 0L, 0L, 0L, true, z8, z8, cVar2, j());
        } else {
            R0.c cVar3 = this.f5408K;
            if (cVar3.f5679d) {
                long j13 = cVar3.f5683h;
                if (j13 != -9223372036854775807L && j13 > 0) {
                    j11 = Math.max(j11, j10 - j13);
                }
                long j14 = j11;
                long j15 = j10 - j14;
                long M8 = j15 - AbstractC1527v.M(this.f5399B);
                if (M8 < 5000000) {
                    M8 = Math.min(5000000L, j15 / 2);
                }
                q0Var = new q0(-9223372036854775807L, j15, j14, M8, true, true, true, this.f5408K, j());
            } else {
                long j16 = cVar3.f5682g;
                if (j16 == -9223372036854775807L) {
                    j16 = j10 - j11;
                }
                long j17 = j16;
                q0Var = new q0(-9223372036854775807L, -9223372036854775807L, j11 + j17, j17, j11, 0L, true, false, false, this.f5408K, j(), null);
            }
        }
        o(q0Var);
    }

    public final void y() {
        if (this.f5404G.c()) {
            return;
        }
        Map map = Collections.EMPTY_MAP;
        Uri uri = this.f5412v;
        AbstractC1506a.k(uri, "The uri must be set.");
        q qVar = new q(this.f5403F, new A0.k(uri, 1, null, map, 0L, -1L, null, 1), 4, this.f5401D);
        this.f5404G.f(qVar, this, this.f5398A.k(qVar.f7227c));
    }
}
