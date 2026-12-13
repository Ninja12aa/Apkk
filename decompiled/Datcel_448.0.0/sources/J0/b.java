package J0;

import L0.w;
import S0.B;
import android.net.Uri;
import android.os.SystemClock;
import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import v0.C1342E;
import x4.AbstractC1451L;
import x4.AbstractC1484t;
import y0.AbstractC1506a;
import y0.AbstractC1527v;
import z5.C1563d;

/* loaded from: classes.dex */
public final class b implements W0.i {

    /* renamed from: a, reason: collision with root package name */
    public final Uri f3271a;

    /* renamed from: b, reason: collision with root package name */
    public final W0.n f3272b = new W0.n("DefaultHlsPlaylistTracker:MediaPlaylist");

    /* renamed from: c, reason: collision with root package name */
    public final A0.h f3273c;

    /* renamed from: d, reason: collision with root package name */
    public l f3274d;

    /* renamed from: e, reason: collision with root package name */
    public long f3275e;

    /* renamed from: f, reason: collision with root package name */
    public long f3276f;

    /* renamed from: t, reason: collision with root package name */
    public long f3277t;

    /* renamed from: u, reason: collision with root package name */
    public long f3278u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f3279v;

    /* renamed from: w, reason: collision with root package name */
    public IOException f3280w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f3281x;

    /* renamed from: y, reason: collision with root package name */
    public final /* synthetic */ c f3282y;

    public b(c cVar, Uri uri) {
        this.f3282y = cVar;
        this.f3271a = uri;
        this.f3273c = ((A0.g) cVar.f3285a.f1314b).t();
    }

    public static boolean a(b bVar, long j9) {
        bVar.f3278u = SystemClock.elapsedRealtime() + j9;
        c cVar = bVar.f3282y;
        if (!bVar.f3271a.equals(cVar.f3295x)) {
            return false;
        }
        List list = cVar.f3294w.f3384e;
        int size = list.size();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i9 = 0; i9 < size; i9++) {
            b bVar2 = (b) cVar.f3288d.get(((n) list.get(i9)).f3376a);
            bVar2.getClass();
            if (elapsedRealtime > bVar2.f3278u) {
                Uri uri = bVar2.f3271a;
                cVar.f3295x = uri;
                bVar2.f(cVar.b(uri));
                return false;
            }
        }
        return true;
    }

    public final Uri b() {
        l lVar = this.f3274d;
        Uri uri = this.f3271a;
        if (lVar != null) {
            k kVar = lVar.f3371v;
            if (kVar.f3350a != -9223372036854775807L || kVar.f3354e) {
                Uri.Builder buildUpon = uri.buildUpon();
                l lVar2 = this.f3274d;
                if (lVar2.f3371v.f3354e) {
                    buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(lVar2.f3362k + lVar2.f3367r.size()));
                    l lVar3 = this.f3274d;
                    if (lVar3.f3363n != -9223372036854775807L) {
                        AbstractC1451L abstractC1451L = lVar3.f3368s;
                        int size = abstractC1451L.size();
                        if (!abstractC1451L.isEmpty() && ((g) AbstractC1484t.j(abstractC1451L)).f3333z) {
                            size--;
                        }
                        buildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                k kVar2 = this.f3274d.f3371v;
                if (kVar2.f3350a != -9223372036854775807L) {
                    buildUpon.appendQueryParameter("_HLS_skip", kVar2.f3351b ? "v2" : "YES");
                }
                return buildUpon.build();
            }
        }
        return uri;
    }

    public final void c(boolean z8) {
        f(z8 ? b() : this.f3271a);
    }

    @Override // W0.i
    public final void d(W0.k kVar, long j9, long j10, int i9) {
        B b9;
        W0.q qVar = (W0.q) kVar;
        if (i9 == 0) {
            long j11 = qVar.f7225a;
            b9 = new B(qVar.f7226b);
        } else {
            long j12 = qVar.f7225a;
            Uri uri = qVar.f7228d.f3c;
            b9 = new B(j10);
        }
        this.f3282y.f3290f.h(b9, qVar.f7227c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i9);
    }

    public final void e(Uri uri) {
        c cVar = this.f3282y;
        W0.p p9 = cVar.f3286b.p(cVar.f3294w, this.f3274d);
        Map map = Collections.EMPTY_MAP;
        AbstractC1506a.k(uri, "The uri must be set.");
        W0.q qVar = new W0.q(this.f3273c, new A0.k(uri, 1, null, map, 0L, -1L, null, 1), 4, p9);
        this.f3272b.f(qVar, this, cVar.f3287c.k(qVar.f7227c));
    }

    public final void f(Uri uri) {
        this.f3278u = 0L;
        if (this.f3279v) {
            return;
        }
        W0.n nVar = this.f3272b;
        if (nVar.d() || nVar.c()) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j9 = this.f3277t;
        if (elapsedRealtime >= j9) {
            e(uri);
        } else {
            this.f3279v = true;
            this.f3282y.f3292u.postDelayed(new A6.l(15, this, uri), j9 - elapsedRealtime);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(l lVar, B b9) {
        long j9;
        long j10;
        boolean z8;
        int i9;
        l lVar2;
        F0.b bVar;
        boolean z9;
        boolean z10;
        long j11;
        int size;
        int size2;
        int size3;
        l lVar3 = this.f3274d;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f3275e = elapsedRealtime;
        c cVar = this.f3282y;
        cVar.getClass();
        if (lVar3 != null) {
            long j12 = lVar.f3362k;
            long j13 = lVar3.f3362k;
            if (j12 <= j13) {
                boolean z11 = lVar3.f3364o;
                AbstractC1451L abstractC1451L = lVar3.f3368s;
                AbstractC1451L abstractC1451L2 = lVar3.f3367r;
                boolean z12 = lVar.f3364o;
                if (j12 < j13 || ((size = lVar.f3367r.size() - abstractC1451L2.size()) == 0 ? !((size2 = lVar.f3368s.size()) > (size3 = abstractC1451L.size()) || (size2 == size3 && z12 && !z11)) : size <= 0)) {
                    lVar2 = (!z12 || z11) ? lVar3 : new l(lVar3.f3355d, lVar3.f3391a, lVar3.f3392b, lVar3.f3356e, lVar3.f3358g, lVar3.f3359h, lVar3.f3360i, lVar3.f3361j, lVar3.f3362k, lVar3.l, lVar3.m, lVar3.f3363n, lVar3.f3393c, true, lVar3.f3365p, lVar3.f3366q, abstractC1451L2, abstractC1451L, lVar3.f3371v, lVar3.f3369t, lVar3.f3372w);
                    this.f3274d = lVar2;
                    CopyOnWriteArrayList copyOnWriteArrayList = cVar.f3289e;
                    Uri uri = this.f3271a;
                    boolean z13 = lVar2.f3364o;
                    if (lVar2 != lVar3) {
                        this.f3280w = null;
                        this.f3276f = elapsedRealtime;
                        if (uri.equals(cVar.f3295x)) {
                            if (cVar.f3296y == null) {
                                cVar.f3297z = !z13;
                                cVar.f3284A = lVar2.f3359h;
                            }
                            cVar.f3296y = lVar2;
                            cVar.f3293v.y(lVar2);
                        }
                        Iterator it = copyOnWriteArrayList.iterator();
                        while (it.hasNext()) {
                            ((t) it.next()).a();
                        }
                    } else if (!z13) {
                        long size4 = lVar.f3362k + lVar.f3367r.size();
                        l lVar4 = this.f3274d;
                        if (size4 < lVar4.f3362k) {
                            bVar = new F0.b();
                            z9 = true;
                        } else {
                            bVar = ((double) (elapsedRealtime - this.f3276f)) > ((double) AbstractC1527v.Y(lVar4.m)) * 3.5d ? new F0.b() : null;
                            z9 = false;
                        }
                        if (bVar != null) {
                            this.f3280w = bVar;
                            w wVar = new w(bVar, 1);
                            Iterator it2 = copyOnWriteArrayList.iterator();
                            while (it2.hasNext()) {
                                ((t) it2.next()).d(uri, wVar, z9);
                            }
                        }
                    }
                    l lVar5 = this.f3274d;
                    z10 = lVar5.f3371v.f3354e;
                    long j14 = lVar5.m;
                    if (z10) {
                        if (lVar5 == lVar3) {
                            long j15 = lVar5.f3363n;
                            if (j15 != -9223372036854775807L) {
                                j11 = j15 / 2;
                            } else {
                                j14 /= 2;
                            }
                        } else {
                            j11 = 0;
                        }
                        this.f3277t = (AbstractC1527v.Y(j11) + elapsedRealtime) - b9.f5878a;
                        if (this.f3274d.f3364o) {
                            if (uri.equals(cVar.f3295x) || this.f3281x) {
                                f(b());
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (lVar5 == lVar3) {
                        j14 /= 2;
                    }
                    j11 = j14;
                    this.f3277t = (AbstractC1527v.Y(j11) + elapsedRealtime) - b9.f5878a;
                    if (this.f3274d.f3364o) {
                    }
                }
            }
        } else {
            lVar.getClass();
        }
        boolean z14 = lVar.f3365p;
        long j16 = lVar.f3362k;
        if (z14) {
            j9 = lVar.f3359h;
        } else {
            l lVar6 = cVar.f3296y;
            j9 = lVar6 != null ? lVar6.f3359h : 0L;
            if (lVar3 != null) {
                AbstractC1451L abstractC1451L3 = lVar3.f3367r;
                int size5 = abstractC1451L3.size();
                long j17 = lVar3.f3362k;
                int i10 = (int) (j16 - j17);
                i iVar = i10 < abstractC1451L3.size() ? (i) abstractC1451L3.get(i10) : null;
                long j18 = lVar3.f3359h;
                if (iVar != null) {
                    j9 = iVar.f3343e + j18;
                } else {
                    j10 = j16;
                    if (size5 == j10 - j17) {
                        j9 = j18 + lVar3.f3370u;
                    }
                    long j19 = j9;
                    z8 = lVar.f3360i;
                    AbstractC1451L abstractC1451L4 = lVar.f3367r;
                    if (z8) {
                        l lVar7 = cVar.f3296y;
                        int i11 = lVar7 != null ? lVar7.f3361j : 0;
                        if (lVar3 != null) {
                            int i12 = (int) (j10 - lVar3.f3362k);
                            AbstractC1451L abstractC1451L5 = lVar3.f3367r;
                            i iVar2 = i12 < abstractC1451L5.size() ? (i) abstractC1451L5.get(i12) : null;
                            if (iVar2 != null) {
                                i11 = (lVar3.f3361j + iVar2.f3342d) - ((i) abstractC1451L4.get(0)).f3342d;
                                i9 = i11;
                            }
                        }
                        i9 = i11;
                    } else {
                        i9 = lVar.f3361j;
                    }
                    lVar2 = new l(lVar.f3355d, lVar.f3391a, lVar.f3392b, lVar.f3356e, lVar.f3358g, j19, true, i9, lVar.f3362k, lVar.l, lVar.m, lVar.f3363n, lVar.f3393c, lVar.f3364o, lVar.f3365p, lVar.f3366q, abstractC1451L4, lVar.f3368s, lVar.f3371v, lVar.f3369t, lVar.f3372w);
                    this.f3274d = lVar2;
                    CopyOnWriteArrayList copyOnWriteArrayList2 = cVar.f3289e;
                    Uri uri2 = this.f3271a;
                    boolean z132 = lVar2.f3364o;
                    if (lVar2 != lVar3) {
                    }
                    l lVar52 = this.f3274d;
                    z10 = lVar52.f3371v.f3354e;
                    long j142 = lVar52.m;
                    if (z10) {
                    }
                    j11 = j142;
                    this.f3277t = (AbstractC1527v.Y(j11) + elapsedRealtime) - b9.f5878a;
                    if (this.f3274d.f3364o) {
                    }
                }
            }
        }
        j10 = j16;
        long j192 = j9;
        z8 = lVar.f3360i;
        AbstractC1451L abstractC1451L42 = lVar.f3367r;
        if (z8) {
        }
        lVar2 = new l(lVar.f3355d, lVar.f3391a, lVar.f3392b, lVar.f3356e, lVar.f3358g, j192, true, i9, lVar.f3362k, lVar.l, lVar.m, lVar.f3363n, lVar.f3393c, lVar.f3364o, lVar.f3365p, lVar.f3366q, abstractC1451L42, lVar.f3368s, lVar.f3371v, lVar.f3369t, lVar.f3372w);
        this.f3274d = lVar2;
        CopyOnWriteArrayList copyOnWriteArrayList22 = cVar.f3289e;
        Uri uri22 = this.f3271a;
        boolean z1322 = lVar2.f3364o;
        if (lVar2 != lVar3) {
        }
        l lVar522 = this.f3274d;
        z10 = lVar522.f3371v.f3354e;
        long j1422 = lVar522.m;
        if (z10) {
        }
        j11 = j1422;
        this.f3277t = (AbstractC1527v.Y(j11) + elapsedRealtime) - b9.f5878a;
        if (this.f3274d.f3364o) {
        }
    }

    @Override // W0.i
    public final void i(W0.k kVar, long j9, long j10, boolean z8) {
        W0.q qVar = (W0.q) kVar;
        long j11 = qVar.f7225a;
        Uri uri = qVar.f7228d.f3c;
        B b9 = new B(j10);
        c cVar = this.f3282y;
        cVar.f3287c.getClass();
        cVar.f3290f.c(b9, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    @Override // W0.i
    public final I1.f p(W0.k kVar, long j9, long j10, IOException iOException, int i9) {
        W0.q qVar = (W0.q) kVar;
        long j11 = qVar.f7225a;
        Uri uri = qVar.f7228d.f3c;
        B b9 = new B(j10);
        boolean z8 = uri.getQueryParameter("_HLS_msn") != null;
        boolean z9 = iOException instanceof q;
        I1.f fVar = W0.n.f7220e;
        c cVar = this.f3282y;
        int i10 = qVar.f7227c;
        if (z8 || z9) {
            int i11 = iOException instanceof A0.w ? ((A0.w) iOException).f88d : com.google.android.gms.common.api.f.API_PRIORITY_OTHER;
            if (z9 || i11 == 400 || i11 == 503) {
                this.f3277t = SystemClock.elapsedRealtime();
                c(false);
                H0.f fVar2 = cVar.f3290f;
                String str = AbstractC1527v.f17731a;
                fVar2.g(b9, i10, iOException, true);
                return fVar;
            }
        }
        w wVar = new w(iOException, i9);
        Iterator it = cVar.f3289e.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            z10 |= !((t) it.next()).d(this.f3271a, wVar, false);
        }
        C1563d c1563d = cVar.f3287c;
        if (z10) {
            c1563d.getClass();
            long m = C1563d.m(wVar);
            fVar = m != -9223372036854775807L ? new I1.f(0, m, false) : W0.n.f7221f;
        }
        boolean a2 = fVar.a();
        cVar.f3290f.g(b9, i10, iOException, true ^ a2);
        if (!a2) {
            c1563d.getClass();
        }
        return fVar;
    }

    @Override // W0.i
    public final void r(W0.k kVar, long j9, long j10) {
        W0.q qVar = (W0.q) kVar;
        p pVar = (p) qVar.f7230f;
        Uri uri = qVar.f7228d.f3c;
        B b9 = new B(j10);
        if (pVar instanceof l) {
            g((l) pVar, b9);
            this.f3282y.f3290f.d(b9, 4);
        } else {
            C1342E b10 = C1342E.b("Loaded playlist has unexpected type.", null);
            this.f3280w = b10;
            this.f3282y.f3290f.g(b9, 4, b10, true);
        }
        this.f3282y.f3287c.getClass();
    }
}
