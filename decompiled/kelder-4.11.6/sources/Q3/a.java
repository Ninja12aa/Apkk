package Q3;

import B.G;
import F2.C0138n;
import F2.C0141q;
import K3.l;
import K3.n;
import U2.C0184d;
import Y2.A5;
import Y2.B5;
import Y2.C0400d7;
import Y2.C0590z0;
import Y2.M;
import Y2.T7;
import Y2.U7;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public final class a extends K3.f {

    /* renamed from: i, reason: collision with root package name */
    public static boolean f2947i = true;

    /* renamed from: d, reason: collision with root package name */
    public final f f2948d;

    /* renamed from: e, reason: collision with root package name */
    public final T7 f2949e;

    /* renamed from: f, reason: collision with root package name */
    public final U.g f2950f;

    /* renamed from: g, reason: collision with root package name */
    public final O3.h f2951g;
    public static final N3.a j = N3.a.f2754b;

    /* renamed from: h, reason: collision with root package name */
    public static final l f2946h = new l(0, (byte) 0);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(T7 t7, f fVar, O3.h hVar) {
        super(f2946h);
        hVar.getClass();
        this.f2949e = t7;
        this.f2948d = fVar;
        this.f2950f = new U.g(K3.h.c().b(), 14);
        this.f2951g = hVar;
    }

    public final O3.f b(M3.a aVar) {
        O3.f a3;
        synchronized (this) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            try {
                a3 = this.f2948d.a(aVar);
                c(A5.NO_ERROR, elapsedRealtime, aVar);
                f2947i = false;
            } catch (G3.a e6) {
                c(e6.f1712S == 14 ? A5.MODEL_NOT_DOWNLOADED : A5.UNKNOWN_ERROR, elapsedRealtime, aVar);
                throw e6;
            }
        }
        return a3;
    }

    public final void c(A5 a52, long j6, M3.a aVar) {
        final long elapsedRealtime = SystemClock.elapsedRealtime() - j6;
        this.f2949e.b(new G(this, elapsedRealtime, a52, aVar), B5.ON_DEVICE_TEXT_DETECT);
        M m6 = new M();
        m6.f4529S = a52;
        m6.f4530T = Boolean.valueOf(f2947i);
        C0184d c0184d = new C0184d(9, false);
        this.f2951g.getClass();
        c0184d.f3142T = e.a(1);
        m6.f4531U = new C0400d7(c0184d);
        final C0590z0 c0590z0 = new C0590z0(m6);
        final J3.c cVar = new J3.c(28, this);
        n nVar = n.f2301S;
        final T7 t7 = this.f2949e;
        nVar.execute(new Runnable() { // from class: Y2.R7
            {
                B5 b52 = B5.UNKNOWN_EVENT;
            }

            @Override // java.lang.Runnable
            public final void run() {
                T7 t72 = t7;
                HashMap hashMap = t72.j;
                B5 b52 = B5.AGGREGATED_ON_DEVICE_TEXT_DETECTION;
                if (!hashMap.containsKey(b52)) {
                    C0491o c0491o = new C0491o();
                    C0446j c0446j = new C0446j();
                    if (!c0491o.isEmpty()) {
                        throw new IllegalArgumentException();
                    }
                    c0446j.f4753U = c0491o;
                    hashMap.put(b52, c0446j);
                }
                C0446j c0446j2 = (C0446j) hashMap.get(b52);
                Long valueOf = Long.valueOf(elapsedRealtime);
                C0491o c0491o2 = c0446j2.f4753U;
                C0590z0 c0590z02 = c0590z0;
                Collection collection = (Collection) c0491o2.get(c0590z02);
                if (collection == null) {
                    ArrayList arrayList = new ArrayList(3);
                    if (!arrayList.add(valueOf)) {
                        throw new AssertionError("New Collection violated the Collection spec");
                    }
                    c0491o2.put(c0590z02, arrayList);
                } else {
                    collection.add(valueOf);
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                if (t72.d(b52, elapsedRealtime2)) {
                    t72.f4599i.put(b52, Long.valueOf(elapsedRealtime2));
                    K3.n.f2301S.execute(new H.k(t72, cVar));
                }
            }
        });
        long currentTimeMillis = System.currentTimeMillis();
        long j7 = currentTimeMillis - elapsedRealtime;
        U.g gVar = this.f2950f;
        int e6 = this.f2951g.e();
        int i5 = a52.f4183S;
        synchronized (gVar) {
            AtomicLong atomicLong = (AtomicLong) gVar.f3122U;
            long elapsedRealtime2 = SystemClock.elapsedRealtime();
            if (atomicLong.get() != -1 && elapsedRealtime2 - ((AtomicLong) gVar.f3122U).get() <= TimeUnit.MINUTES.toMillis(30L)) {
                return;
            }
            ((H2.e) gVar.f3121T).e(new C0141q(Arrays.asList(new C0138n(e6, i5, 0, j7, currentTimeMillis, null, null, 0, -1)), 0)).n(new U7(gVar, elapsedRealtime2, 0));
        }
    }
}
