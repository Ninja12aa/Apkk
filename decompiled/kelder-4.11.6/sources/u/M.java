package u;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import y.C1887a;

/* loaded from: classes.dex */
public final class M {
    public static final long j;

    /* renamed from: k, reason: collision with root package name */
    public static final long f11887k;

    /* renamed from: a, reason: collision with root package name */
    public final int f11888a;

    /* renamed from: b, reason: collision with root package name */
    public final G.k f11889b;

    /* renamed from: c, reason: collision with root package name */
    public final G.e f11890c;

    /* renamed from: d, reason: collision with root package name */
    public final C1772l f11891d;

    /* renamed from: e, reason: collision with root package name */
    public final C1887a f11892e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f11893f;

    /* renamed from: g, reason: collision with root package name */
    public long f11894g = j;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f11895h = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public final K f11896i = new K(this);

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        j = timeUnit.toNanos(1L);
        f11887k = timeUnit.toNanos(5L);
    }

    public M(int i5, G.k kVar, G.e eVar, C1772l c1772l, boolean z2, C1887a c1887a) {
        this.f11888a = i5;
        this.f11889b = kVar;
        this.f11890c = eVar;
        this.f11891d = c1772l;
        this.f11893f = z2;
        this.f11892e = c1887a;
    }

    public final ListenableFuture a(int i5) {
        ListenableFuture listenableFuture = H.n.f1756U;
        if (this.f11895h.isEmpty()) {
            return listenableFuture;
        }
        if (this.f11896i.a()) {
            O o6 = new O(null);
            C1772l c1772l = this.f11891d;
            c1772l.p(o6);
            e.c cVar = new e.c(19, c1772l, o6);
            listenableFuture = o6.f11898b;
            listenableFuture.addListener(cVar, c1772l.f12003c);
        }
        H.d a3 = H.d.a(listenableFuture);
        J j6 = new J(i5, this);
        a3.getClass();
        G.k kVar = this.f11889b;
        return H.l.j(H.l.j(a3, j6, kVar), new k2.b(10, this), kVar);
    }
}
