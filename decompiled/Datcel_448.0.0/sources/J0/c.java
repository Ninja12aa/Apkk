package J0;

import D4.B;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import org.apache.tika.utils.StringUtils;
import v0.AbstractC1341D;
import v0.C1342E;
import v0.C1371n;
import v0.C1372o;
import x4.n0;
import y0.AbstractC1527v;
import z5.C1563d;

/* loaded from: classes.dex */
public final class c implements W0.i {

    /* renamed from: B, reason: collision with root package name */
    public static final B f3283B = new B(10);

    /* renamed from: a, reason: collision with root package name */
    public final D0.n f3285a;

    /* renamed from: b, reason: collision with root package name */
    public final s f3286b;

    /* renamed from: c, reason: collision with root package name */
    public final C1563d f3287c;

    /* renamed from: f, reason: collision with root package name */
    public H0.f f3290f;

    /* renamed from: t, reason: collision with root package name */
    public W0.n f3291t;

    /* renamed from: u, reason: collision with root package name */
    public Handler f3292u;

    /* renamed from: v, reason: collision with root package name */
    public I0.m f3293v;

    /* renamed from: w, reason: collision with root package name */
    public o f3294w;

    /* renamed from: x, reason: collision with root package name */
    public Uri f3295x;

    /* renamed from: y, reason: collision with root package name */
    public l f3296y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f3297z;

    /* renamed from: e, reason: collision with root package name */
    public final CopyOnWriteArrayList f3289e = new CopyOnWriteArrayList();

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f3288d = new HashMap();

    /* renamed from: A, reason: collision with root package name */
    public long f3284A = -9223372036854775807L;

    public c(D0.n nVar, C1563d c1563d, s sVar) {
        this.f3285a = nVar;
        this.f3286b = sVar;
        this.f3287c = c1563d;
    }

    public final l a(boolean z8, Uri uri) {
        HashMap hashMap = this.f3288d;
        l lVar = ((b) hashMap.get(uri)).f3274d;
        if (lVar != null && z8) {
            if (!uri.equals(this.f3295x)) {
                List list = this.f3294w.f3384e;
                int i9 = 0;
                while (true) {
                    if (i9 >= list.size()) {
                        break;
                    }
                    if (uri.equals(((n) list.get(i9)).f3376a)) {
                        l lVar2 = this.f3296y;
                        if (lVar2 == null || !lVar2.f3364o) {
                            this.f3295x = uri;
                            b bVar = (b) hashMap.get(uri);
                            l lVar3 = bVar.f3274d;
                            if (lVar3 == null || !lVar3.f3364o) {
                                bVar.f(b(uri));
                            } else {
                                this.f3296y = lVar3;
                                this.f3293v.y(lVar3);
                            }
                        }
                    } else {
                        i9++;
                    }
                }
            }
            b bVar2 = (b) hashMap.get(uri);
            l lVar4 = bVar2.f3274d;
            if (!bVar2.f3281x) {
                bVar2.f3281x = true;
                if (lVar4 != null && !lVar4.f3364o) {
                    bVar2.c(true);
                }
            }
        }
        return lVar;
    }

    public final Uri b(Uri uri) {
        h hVar;
        l lVar = this.f3296y;
        if (lVar == null || !lVar.f3371v.f3354e || (hVar = (h) ((n0) lVar.f3369t).get(uri)) == null) {
            return uri;
        }
        Uri.Builder buildUpon = uri.buildUpon();
        buildUpon.appendQueryParameter("_HLS_msn", String.valueOf(hVar.f3335b));
        int i9 = hVar.f3336c;
        if (i9 != -1) {
            buildUpon.appendQueryParameter("_HLS_part", String.valueOf(i9));
        }
        return buildUpon.build();
    }

    public final boolean c(Uri uri) {
        int i9;
        b bVar = (b) this.f3288d.get(uri);
        if (bVar.f3274d == null) {
            return false;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long max = Math.max(30000L, AbstractC1527v.Y(bVar.f3274d.f3370u));
        l lVar = bVar.f3274d;
        return lVar.f3364o || (i9 = lVar.f3355d) == 2 || i9 == 1 || bVar.f3275e + max > elapsedRealtime;
    }

    @Override // W0.i
    public final void d(W0.k kVar, long j9, long j10, int i9) {
        S0.B b9;
        W0.q qVar = (W0.q) kVar;
        if (i9 == 0) {
            long j11 = qVar.f7225a;
            b9 = new S0.B(qVar.f7226b);
        } else {
            long j12 = qVar.f7225a;
            Uri uri = qVar.f7228d.f3c;
            b9 = new S0.B(j10);
        }
        this.f3290f.h(b9, qVar.f7227c, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, i9);
    }

    @Override // W0.i
    public final void i(W0.k kVar, long j9, long j10, boolean z8) {
        W0.q qVar = (W0.q) kVar;
        long j11 = qVar.f7225a;
        Uri uri = qVar.f7228d.f3c;
        S0.B b9 = new S0.B(j10);
        this.f3287c.getClass();
        this.f3290f.c(b9, 4, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005f  */
    @Override // W0.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final I1.f p(W0.k kVar, long j9, long j10, IOException iOException, int i9) {
        long j11;
        W0.q qVar = (W0.q) kVar;
        long j12 = qVar.f7225a;
        Uri uri = qVar.f7228d.f3c;
        S0.B b9 = new S0.B(j10);
        this.f3287c.getClass();
        if (!(iOException instanceof C1342E) && !(iOException instanceof FileNotFoundException) && !(iOException instanceof A0.t) && !(iOException instanceof W0.m)) {
            int i10 = A0.i.f32b;
            for (Throwable th = iOException; th != null; th = th.getCause()) {
                if (!(th instanceof A0.i) || ((A0.i) th).f33a != 2008) {
                }
            }
            j11 = Math.min((i9 - 1) * PipesIterator.DEFAULT_QUEUE_SIZE, 5000);
            boolean z8 = j11 == -9223372036854775807L;
            this.f3290f.g(b9, qVar.f7227c, iOException, z8);
            return !z8 ? W0.n.f7221f : new I1.f(0, j11, false);
        }
        j11 = -9223372036854775807L;
        if (j11 == -9223372036854775807L) {
        }
        this.f3290f.g(b9, qVar.f7227c, iOException, z8);
        if (!z8) {
        }
    }

    @Override // W0.i
    public final void r(W0.k kVar, long j9, long j10) {
        o oVar;
        W0.q qVar = (W0.q) kVar;
        p pVar = (p) qVar.f7230f;
        boolean z8 = pVar instanceof l;
        if (z8) {
            String str = pVar.f3391a;
            o oVar2 = o.f3382n;
            Uri parse = Uri.parse(str);
            C1371n c1371n = new C1371n();
            c1371n.f16920a = "0";
            c1371n.l = AbstractC1341D.n("application/x-mpegURL");
            List singletonList = Collections.singletonList(new n(parse, new C1372o(c1371n), null, null, null, null));
            List list = Collections.EMPTY_LIST;
            oVar = new o(StringUtils.EMPTY, list, singletonList, list, list, list, list, null, null, false, Collections.EMPTY_MAP, list);
        } else {
            oVar = (o) pVar;
        }
        this.f3294w = oVar;
        this.f3295x = ((n) oVar.f3384e.get(0)).f3376a;
        this.f3289e.add(new a(this));
        List list2 = oVar.f3383d;
        int size = list2.size();
        for (int i9 = 0; i9 < size; i9++) {
            Uri uri = (Uri) list2.get(i9);
            this.f3288d.put(uri, new b(this, uri));
        }
        Uri uri2 = qVar.f7228d.f3c;
        S0.B b9 = new S0.B(j10);
        b bVar = (b) this.f3288d.get(this.f3295x);
        if (z8) {
            bVar.g((l) pVar, b9);
        } else {
            bVar.c(false);
        }
        this.f3287c.getClass();
        this.f3290f.d(b9, 4);
    }
}
