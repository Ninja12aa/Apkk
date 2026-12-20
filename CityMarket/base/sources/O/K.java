package O;

import android.util.Log;
import android.util.Size;
import android.view.Surface;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: DeferrableSurface.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class K {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Size f5290k = new Size(0, 0);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final boolean f5291l = androidx.camera.core.h0.e(3, "DeferrableSurface");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final AtomicInteger f5292m = new AtomicInteger(0);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final AtomicInteger f5293n = new AtomicInteger(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f5294a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5295b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f5296c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h0.b.a<Void> f5297d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h0.b.d f5298e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public h0.b.a<Void> f5299f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h0.b.d f5300g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Size f5301h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f5302i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Class<?> f5303j;

    /* JADX INFO: compiled from: DeferrableSurface.java */
    public static final class a extends Exception {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f5304a;

        public a(String str, K k10) {
            super(str);
            this.f5304a = k10;
        }
    }

    /* JADX INFO: compiled from: DeferrableSurface.java */
    public static final class b extends Exception {
        public b(String str) {
            super(str);
        }
    }

    public K() {
        this(f5290k, 0);
    }

    public K(Size size, int i10) {
        this.f5294a = new Object();
        this.f5295b = 0;
        this.f5296c = false;
        this.f5301h = size;
        this.f5302i = i10;
        h0.b.d dVarA = p111h0.b.a(new B.q(this, 10));
        this.f5298e = dVarA;
        this.f5300g = p111h0.b.a(new B.r(this, 4));
        if (androidx.camera.core.h0.e(3, "DeferrableSurface")) {
            e(f5293n.incrementAndGet(), f5292m.get(), "Surface created");
            dVarA.f28629b.c(new A3.c(9, this, Log.getStackTraceString(new Exception())), androidx.camera.core.impl.utils.executor.a.a());
        }
    }

    public void a() {
        h0.b.a<Void> aVar;
        synchronized (this.f5294a) {
            try {
                if (this.f5296c) {
                    aVar = null;
                } else {
                    this.f5296c = true;
                    this.f5299f.a(null);
                    if (this.f5295b == 0) {
                        aVar = this.f5297d;
                        this.f5297d = null;
                    } else {
                        aVar = null;
                    }
                    if (androidx.camera.core.h0.e(3, "DeferrableSurface")) {
                        androidx.camera.core.h0.a("DeferrableSurface", "surface closed,  useCount=" + this.f5295b + " closed=true " + this);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (aVar != null) {
            aVar.a(null);
        }
    }

    public final void b() {
        h0.b.a<Void> aVar;
        synchronized (this.f5294a) {
            try {
                int i10 = this.f5295b;
                if (i10 == 0) {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
                int i11 = i10 - 1;
                this.f5295b = i11;
                if (i11 == 0 && this.f5296c) {
                    aVar = this.f5297d;
                    this.f5297d = null;
                } else {
                    aVar = null;
                }
                if (androidx.camera.core.h0.e(3, "DeferrableSurface")) {
                    androidx.camera.core.h0.a("DeferrableSurface", "use count-1,  useCount=" + this.f5295b + " closed=" + this.f5296c + " " + this);
                    if (this.f5295b == 0) {
                        e(f5293n.get(), f5292m.decrementAndGet(), "Surface no longer in use");
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (aVar != null) {
            aVar.a(null);
        }
    }

    public final ListenableFuture<Surface> c() {
        synchronized (this.f5294a) {
            try {
                if (!this.f5296c) {
                    return f();
                }
                a aVar = new a("DeferrableSurface already closed.", this);
                R.g.a aVar2 = R.g.f6424a;
                return new R.j.a(aVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        synchronized (this.f5294a) {
            try {
                int i10 = this.f5295b;
                if (i10 == 0 && this.f5296c) {
                    throw new a("Cannot begin use on a closed surface.", this);
                }
                this.f5295b = i10 + 1;
                if (androidx.camera.core.h0.e(3, "DeferrableSurface")) {
                    if (this.f5295b == 1) {
                        e(f5293n.get(), f5292m.incrementAndGet(), "New surface in use");
                    }
                    androidx.camera.core.h0.a("DeferrableSurface", "use count+1, useCount=" + this.f5295b + " " + this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(int i10, int i11, String str) {
        if (!f5291l && androidx.camera.core.h0.e(3, "DeferrableSurface")) {
            androidx.camera.core.h0.a("DeferrableSurface", "DeferrableSurface usage statistics may be inaccurate since debug logging was not enabled at static initialization time. App restart may be required to enable accurate usage statistics.");
        }
        androidx.camera.core.h0.a("DeferrableSurface", str + "[total_surfaces=" + i10 + ", used_surfaces=" + i11 + "](" + this + "}");
    }

    public abstract ListenableFuture<Surface> f();
}
