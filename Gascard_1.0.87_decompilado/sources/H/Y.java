package H;

import B.RunnableC0004c;
import O2.AbstractC0161a6;
import android.util.Log;
import android.util.Size;
import d3.InterfaceFutureC0908a;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class Y {

    /* renamed from: k, reason: collision with root package name */
    public static final Size f1252k = new Size(0, 0);

    /* renamed from: l, reason: collision with root package name */
    public static final boolean f1253l = E1.x.j("DeferrableSurface");

    /* renamed from: m, reason: collision with root package name */
    public static final AtomicInteger f1254m = new AtomicInteger(0);

    /* renamed from: n, reason: collision with root package name */
    public static final AtomicInteger f1255n = new AtomicInteger(0);

    /* renamed from: a, reason: collision with root package name */
    public final Object f1256a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public int f1257b = 0;

    /* renamed from: c, reason: collision with root package name */
    public boolean f1258c = false;

    /* renamed from: d, reason: collision with root package name */
    public a0.i f1259d;

    /* renamed from: e, reason: collision with root package name */
    public final a0.m f1260e;

    /* renamed from: f, reason: collision with root package name */
    public a0.i f1261f;

    /* renamed from: g, reason: collision with root package name */
    public final a0.m f1262g;

    /* renamed from: h, reason: collision with root package name */
    public final Size f1263h;

    /* renamed from: i, reason: collision with root package name */
    public final int f1264i;
    public Class j;

    public Y(Size size, int i6) {
        this.f1263h = size;
        this.f1264i = i6;
        final int i7 = 0;
        a0.m a6 = AbstractC0161a6.a(new a0.k(this) { // from class: H.V

            /* renamed from: L, reason: collision with root package name */
            public final /* synthetic */ Y f1235L;

            {
                this.f1235L = this;
            }

            @Override // a0.k
            public final Object d(a0.i iVar) {
                switch (i7) {
                    case 0:
                        Y y2 = this.f1235L;
                        synchronized (y2.f1256a) {
                            y2.f1259d = iVar;
                        }
                        return "DeferrableSurface-termination(" + y2 + ")";
                    default:
                        Y y6 = this.f1235L;
                        synchronized (y6.f1256a) {
                            y6.f1261f = iVar;
                        }
                        return "DeferrableSurface-close(" + y6 + ")";
                }
            }
        });
        this.f1260e = a6;
        final int i8 = 1;
        this.f1262g = AbstractC0161a6.a(new a0.k(this) { // from class: H.V

            /* renamed from: L, reason: collision with root package name */
            public final /* synthetic */ Y f1235L;

            {
                this.f1235L = this;
            }

            @Override // a0.k
            public final Object d(a0.i iVar) {
                switch (i8) {
                    case 0:
                        Y y2 = this.f1235L;
                        synchronized (y2.f1256a) {
                            y2.f1259d = iVar;
                        }
                        return "DeferrableSurface-termination(" + y2 + ")";
                    default:
                        Y y6 = this.f1235L;
                        synchronized (y6.f1256a) {
                            y6.f1261f = iVar;
                        }
                        return "DeferrableSurface-close(" + y6 + ")";
                }
            }
        });
        if (E1.x.j("DeferrableSurface")) {
            e("Surface created", f1255n.incrementAndGet(), f1254m.get());
            a6.f5390L.a(new RunnableC0004c(this, 8, Log.getStackTraceString(new Exception())), O2.O0.a());
        }
    }

    public void a() {
        a0.i iVar;
        synchronized (this.f1256a) {
            try {
                if (!this.f1258c) {
                    this.f1258c = true;
                    this.f1261f.a(null);
                    if (this.f1257b == 0) {
                        iVar = this.f1259d;
                        this.f1259d = null;
                    } else {
                        iVar = null;
                    }
                    if (E1.x.j("DeferrableSurface")) {
                        E1.x.a("DeferrableSurface", "surface closed,  useCount=" + this.f1257b + " closed=true " + this);
                    }
                } else {
                    iVar = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (iVar != null) {
            iVar.a(null);
        }
    }

    public final void b() {
        a0.i iVar;
        synchronized (this.f1256a) {
            try {
                int i6 = this.f1257b;
                if (i6 != 0) {
                    int i7 = i6 - 1;
                    this.f1257b = i7;
                    if (i7 == 0 && this.f1258c) {
                        iVar = this.f1259d;
                        this.f1259d = null;
                    } else {
                        iVar = null;
                    }
                    if (E1.x.j("DeferrableSurface")) {
                        E1.x.a("DeferrableSurface", "use count-1,  useCount=" + this.f1257b + " closed=" + this.f1258c + " " + this);
                        if (this.f1257b == 0) {
                            e("Surface no longer in use", f1255n.get(), f1254m.decrementAndGet());
                        }
                    }
                } else {
                    throw new IllegalStateException("Decrementing use count occurs more times than incrementing");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (iVar != null) {
            iVar.a(null);
        }
    }

    public final InterfaceFutureC0908a c() {
        synchronized (this.f1256a) {
            try {
                if (this.f1258c) {
                    return new K.k(1, new W("DeferrableSurface already closed.", this));
                }
                return f();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        synchronized (this.f1256a) {
            try {
                int i6 = this.f1257b;
                if (i6 == 0 && this.f1258c) {
                    throw new W("Cannot begin use on a closed surface.", this);
                }
                this.f1257b = i6 + 1;
                if (E1.x.j("DeferrableSurface")) {
                    if (this.f1257b == 1) {
                        e("New surface in use", f1255n.get(), f1254m.incrementAndGet());
                    }
                    E1.x.a("DeferrableSurface", "use count+1, useCount=" + this.f1257b + " " + this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(String str, int i6, int i7) {
        if (!f1253l && E1.x.j("DeferrableSurface")) {
            E1.x.a("DeferrableSurface", "DeferrableSurface usage statistics may be inaccurate since debug logging was not enabled at static initialization time. App restart may be required to enable accurate usage statistics.");
        }
        E1.x.a("DeferrableSurface", str + "[total_surfaces=" + i6 + ", used_surfaces=" + i7 + "](" + this + "}");
    }

    public abstract InterfaceFutureC0908a f();
}
