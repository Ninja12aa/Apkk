package D;

import B.RunnableC0008c;
import X2.AbstractC0329u;
import X2.K3;
import android.util.Log;
import android.util.Size;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public abstract class X {

    /* renamed from: k, reason: collision with root package name */
    public static final Size f1011k = new Size(0, 0);

    /* renamed from: l, reason: collision with root package name */
    public static final boolean f1012l = B5.a.e("DeferrableSurface");

    /* renamed from: m, reason: collision with root package name */
    public static final AtomicInteger f1013m = new AtomicInteger(0);

    /* renamed from: n, reason: collision with root package name */
    public static final AtomicInteger f1014n = new AtomicInteger(0);

    /* renamed from: a, reason: collision with root package name */
    public final Object f1015a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public int f1016b = 0;

    /* renamed from: c, reason: collision with root package name */
    public boolean f1017c = false;

    /* renamed from: d, reason: collision with root package name */
    public androidx.concurrent.futures.k f1018d;

    /* renamed from: e, reason: collision with root package name */
    public final androidx.concurrent.futures.n f1019e;

    /* renamed from: f, reason: collision with root package name */
    public androidx.concurrent.futures.k f1020f;

    /* renamed from: g, reason: collision with root package name */
    public final androidx.concurrent.futures.n f1021g;

    /* renamed from: h, reason: collision with root package name */
    public final Size f1022h;

    /* renamed from: i, reason: collision with root package name */
    public final int f1023i;
    public Class j;

    public X(Size size, int i5) {
        this.f1022h = size;
        this.f1023i = i5;
        final int i6 = 0;
        androidx.concurrent.futures.n a3 = K3.a(new androidx.concurrent.futures.l(this) { // from class: D.V

            /* renamed from: T, reason: collision with root package name */
            public final /* synthetic */ X f1004T;

            {
                this.f1004T = this;
            }

            @Override // androidx.concurrent.futures.l
            public final Object s(androidx.concurrent.futures.k kVar) {
                switch (i6) {
                    case 0:
                        X x6 = this.f1004T;
                        synchronized (x6.f1015a) {
                            x6.f1018d = kVar;
                        }
                        return "DeferrableSurface-termination(" + x6 + ")";
                    default:
                        X x7 = this.f1004T;
                        synchronized (x7.f1015a) {
                            x7.f1020f = kVar;
                        }
                        return "DeferrableSurface-close(" + x7 + ")";
                }
            }
        });
        this.f1019e = a3;
        final int i7 = 1;
        this.f1021g = K3.a(new androidx.concurrent.futures.l(this) { // from class: D.V

            /* renamed from: T, reason: collision with root package name */
            public final /* synthetic */ X f1004T;

            {
                this.f1004T = this;
            }

            @Override // androidx.concurrent.futures.l
            public final Object s(androidx.concurrent.futures.k kVar) {
                switch (i7) {
                    case 0:
                        X x6 = this.f1004T;
                        synchronized (x6.f1015a) {
                            x6.f1018d = kVar;
                        }
                        return "DeferrableSurface-termination(" + x6 + ")";
                    default:
                        X x7 = this.f1004T;
                        synchronized (x7.f1015a) {
                            x7.f1020f = kVar;
                        }
                        return "DeferrableSurface-close(" + x7 + ")";
                }
            }
        });
        if (B5.a.e("DeferrableSurface")) {
            e(f1014n.incrementAndGet(), "Surface created", f1013m.get());
            a3.addListener(new RunnableC0008c(12, this, Log.getStackTraceString(new Exception())), AbstractC0329u.a());
        }
    }

    public void a() {
        androidx.concurrent.futures.k kVar;
        synchronized (this.f1015a) {
            try {
                if (this.f1017c) {
                    kVar = null;
                } else {
                    this.f1017c = true;
                    this.f1020f.b(null);
                    if (this.f1016b == 0) {
                        kVar = this.f1018d;
                        this.f1018d = null;
                    } else {
                        kVar = null;
                    }
                    if (B5.a.e("DeferrableSurface")) {
                        B5.a.b("DeferrableSurface", "surface closed,  useCount=" + this.f1016b + " closed=true " + this);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (kVar != null) {
            kVar.b(null);
        }
    }

    public final void b() {
        androidx.concurrent.futures.k kVar;
        synchronized (this.f1015a) {
            try {
                int i5 = this.f1016b;
                if (i5 == 0) {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
                int i6 = i5 - 1;
                this.f1016b = i6;
                if (i6 == 0 && this.f1017c) {
                    kVar = this.f1018d;
                    this.f1018d = null;
                } else {
                    kVar = null;
                }
                if (B5.a.e("DeferrableSurface")) {
                    B5.a.b("DeferrableSurface", "use count-1,  useCount=" + this.f1016b + " closed=" + this.f1017c + " " + this);
                    if (this.f1016b == 0) {
                        e(f1014n.get(), "Surface no longer in use", f1013m.decrementAndGet());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (kVar != null) {
            kVar.b(null);
        }
    }

    public final ListenableFuture c() {
        synchronized (this.f1015a) {
            try {
                if (this.f1017c) {
                    return new H.n(1, new W("DeferrableSurface already closed.", this));
                }
                return f();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        synchronized (this.f1015a) {
            try {
                int i5 = this.f1016b;
                if (i5 == 0 && this.f1017c) {
                    throw new W("Cannot begin use on a closed surface.", this);
                }
                this.f1016b = i5 + 1;
                if (B5.a.e("DeferrableSurface")) {
                    if (this.f1016b == 1) {
                        e(f1014n.get(), "New surface in use", f1013m.incrementAndGet());
                    }
                    B5.a.b("DeferrableSurface", "use count+1, useCount=" + this.f1016b + " " + this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(int i5, String str, int i6) {
        if (!f1012l && B5.a.e("DeferrableSurface")) {
            B5.a.b("DeferrableSurface", "DeferrableSurface usage statistics may be inaccurate since debug logging was not enabled at static initialization time. App restart may be required to enable accurate usage statistics.");
        }
        B5.a.b("DeferrableSurface", str + "[total_surfaces=" + i5 + ", used_surfaces=" + i6 + "](" + this + "}");
    }

    public abstract ListenableFuture f();
}
