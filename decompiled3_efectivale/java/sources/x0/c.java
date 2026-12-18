package x0;

import a1.f;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.Log;
import com.bumptech.glide.b;
import com.bumptech.glide.e;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.g;
import com.bumptech.glide.load.engine.k;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.request.RequestCoordinator;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.ResourceCallback;
import com.bumptech.glide.request.target.SizeReadyCallback;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.TransitionFactory;
import j$.util.Objects;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import t0.d;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public final class c implements Request, SizeReadyCallback, ResourceCallback {
    private static final boolean E = Log.isLoggable("GlideRequest", 2);
    private int A;
    private int B;
    private boolean C;
    private RuntimeException D;

    /* renamed from: a, reason: collision with root package name */
    private int f15418a;

    /* renamed from: b, reason: collision with root package name */
    private final String f15419b;

    /* renamed from: c, reason: collision with root package name */
    private final com.bumptech.glide.util.pool.a f15420c;

    /* renamed from: d, reason: collision with root package name */
    private final Object f15421d;

    /* renamed from: e, reason: collision with root package name */
    private final RequestListener f15422e;

    /* renamed from: f, reason: collision with root package name */
    private final RequestCoordinator f15423f;

    /* renamed from: g, reason: collision with root package name */
    private final Context f15424g;

    /* renamed from: h, reason: collision with root package name */
    private final com.bumptech.glide.c f15425h;

    /* renamed from: i, reason: collision with root package name */
    private final Object f15426i;

    /* renamed from: j, reason: collision with root package name */
    private final Class f15427j;

    /* renamed from: k, reason: collision with root package name */
    private final x0.a f15428k;

    /* renamed from: l, reason: collision with root package name */
    private final int f15429l;

    /* renamed from: m, reason: collision with root package name */
    private final int f15430m;

    /* renamed from: n, reason: collision with root package name */
    private final e f15431n;

    /* renamed from: o, reason: collision with root package name */
    private final Target f15432o;

    /* renamed from: p, reason: collision with root package name */
    private final List f15433p;

    /* renamed from: q, reason: collision with root package name */
    private final TransitionFactory f15434q;

    /* renamed from: r, reason: collision with root package name */
    private final Executor f15435r;

    /* renamed from: s, reason: collision with root package name */
    private Resource f15436s;

    /* renamed from: t, reason: collision with root package name */
    private g.d f15437t;

    /* renamed from: u, reason: collision with root package name */
    private long f15438u;

    /* renamed from: v, reason: collision with root package name */
    private volatile g f15439v;

    /* renamed from: w, reason: collision with root package name */
    private a f15440w;

    /* renamed from: x, reason: collision with root package name */
    private Drawable f15441x;

    /* renamed from: y, reason: collision with root package name */
    private Drawable f15442y;

    /* renamed from: z, reason: collision with root package name */
    private Drawable f15443z;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public enum a {
        PENDING,
        RUNNING,
        WAITING_FOR_SIZE,
        COMPLETE,
        FAILED,
        CLEARED
    }

    private c(Context context, com.bumptech.glide.c cVar, Object obj, Object obj2, Class cls, x0.a aVar, int i6, int i7, e eVar, Target target, RequestListener requestListener, List list, RequestCoordinator requestCoordinator, g gVar, TransitionFactory transitionFactory, Executor executor) {
        String str;
        if (E) {
            str = String.valueOf(super.hashCode());
        } else {
            str = null;
        }
        this.f15419b = str;
        this.f15420c = com.bumptech.glide.util.pool.a.a();
        this.f15421d = obj;
        this.f15424g = context;
        this.f15425h = cVar;
        this.f15426i = obj2;
        this.f15427j = cls;
        this.f15428k = aVar;
        this.f15429l = i6;
        this.f15430m = i7;
        this.f15431n = eVar;
        this.f15432o = target;
        this.f15422e = requestListener;
        this.f15433p = list;
        this.f15423f = requestCoordinator;
        this.f15439v = gVar;
        this.f15434q = transitionFactory;
        this.f15435r = executor;
        this.f15440w = a.PENDING;
        if (this.D == null && cVar.g().a(b.c.class)) {
            this.D = new RuntimeException("Glide request origin trace");
        }
    }

    private void A(k kVar, int i6) {
        boolean z6;
        this.f15420c.c();
        synchronized (this.f15421d) {
            try {
                kVar.k(this.D);
                int h6 = this.f15425h.h();
                if (h6 <= i6) {
                    Log.w("Glide", "Load failed for [" + this.f15426i + "] with dimensions [" + this.A + "x" + this.B + "]", kVar);
                    if (h6 <= 4) {
                        kVar.g("Glide");
                    }
                }
                this.f15437t = null;
                this.f15440w = a.FAILED;
                x();
                boolean z7 = true;
                this.C = true;
                try {
                    List list = this.f15433p;
                    if (list != null) {
                        Iterator it = list.iterator();
                        z6 = false;
                        while (it.hasNext()) {
                            z6 |= ((RequestListener) it.next()).a(kVar, this.f15426i, this.f15432o, t());
                        }
                    } else {
                        z6 = false;
                    }
                    RequestListener requestListener = this.f15422e;
                    if (requestListener == null || !requestListener.a(kVar, this.f15426i, this.f15432o, t())) {
                        z7 = false;
                    }
                    if (!(z6 | z7)) {
                        C();
                    }
                    this.C = false;
                    b1.a.f("GlideRequest", this.f15418a);
                } catch (Throwable th) {
                    this.C = false;
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void B(Resource resource, Object obj, com.bumptech.glide.load.a aVar, boolean z6) {
        boolean z7;
        boolean t6 = t();
        this.f15440w = a.COMPLETE;
        this.f15436s = resource;
        if (this.f15425h.h() <= 3) {
            obj.getClass();
            Objects.toString(aVar);
            Objects.toString(this.f15426i);
            f.a(this.f15438u);
        }
        y();
        boolean z8 = true;
        this.C = true;
        try {
            List list = this.f15433p;
            if (list != null) {
                Iterator it = list.iterator();
                z7 = false;
                while (it.hasNext()) {
                    Object obj2 = obj;
                    com.bumptech.glide.load.a aVar2 = aVar;
                    z7 |= ((RequestListener) it.next()).b(obj2, this.f15426i, this.f15432o, aVar2, t6);
                    obj = obj2;
                    aVar = aVar2;
                }
            } else {
                z7 = false;
            }
            Object obj3 = obj;
            com.bumptech.glide.load.a aVar3 = aVar;
            RequestListener requestListener = this.f15422e;
            if (requestListener == null || !requestListener.b(obj3, this.f15426i, this.f15432o, aVar3, t6)) {
                z8 = false;
            }
            if (!(z8 | z7)) {
                this.f15432o.c(obj3, this.f15434q.a(aVar3, t6));
            }
            this.C = false;
            b1.a.f("GlideRequest", this.f15418a);
        } catch (Throwable th) {
            this.C = false;
            throw th;
        }
    }

    private void C() {
        Drawable drawable;
        if (!m()) {
            return;
        }
        if (this.f15426i == null) {
            drawable = r();
        } else {
            drawable = null;
        }
        if (drawable == null) {
            drawable = q();
        }
        if (drawable == null) {
            drawable = s();
        }
        this.f15432o.e(drawable);
    }

    private void k() {
        if (!this.C) {
        } else {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    private boolean l() {
        RequestCoordinator requestCoordinator = this.f15423f;
        if (requestCoordinator != null && !requestCoordinator.k(this)) {
            return false;
        }
        return true;
    }

    private boolean m() {
        RequestCoordinator requestCoordinator = this.f15423f;
        if (requestCoordinator != null && !requestCoordinator.c(this)) {
            return false;
        }
        return true;
    }

    private boolean n() {
        RequestCoordinator requestCoordinator = this.f15423f;
        if (requestCoordinator != null && !requestCoordinator.f(this)) {
            return false;
        }
        return true;
    }

    private void o() {
        k();
        this.f15420c.c();
        this.f15432o.a(this);
        g.d dVar = this.f15437t;
        if (dVar != null) {
            dVar.a();
            this.f15437t = null;
        }
    }

    private void p(Object obj) {
        List<RequestListener> list = this.f15433p;
        if (list != null) {
            for (RequestListener requestListener : list) {
            }
        }
    }

    private Drawable q() {
        if (this.f15441x == null) {
            Drawable i6 = this.f15428k.i();
            this.f15441x = i6;
            if (i6 == null && this.f15428k.h() > 0) {
                this.f15441x = u(this.f15428k.h());
            }
        }
        return this.f15441x;
    }

    private Drawable r() {
        if (this.f15443z == null) {
            Drawable j6 = this.f15428k.j();
            this.f15443z = j6;
            if (j6 == null && this.f15428k.k() > 0) {
                this.f15443z = u(this.f15428k.k());
            }
        }
        return this.f15443z;
    }

    private Drawable s() {
        if (this.f15442y == null) {
            Drawable p6 = this.f15428k.p();
            this.f15442y = p6;
            if (p6 == null && this.f15428k.q() > 0) {
                this.f15442y = u(this.f15428k.q());
            }
        }
        return this.f15442y;
    }

    private boolean t() {
        RequestCoordinator requestCoordinator = this.f15423f;
        if (requestCoordinator != null && requestCoordinator.getRoot().b()) {
            return false;
        }
        return true;
    }

    private Drawable u(int i6) {
        Resources.Theme theme;
        if (this.f15428k.v() != null) {
            theme = this.f15428k.v();
        } else {
            theme = this.f15424g.getTheme();
        }
        return d.a(this.f15424g, i6, theme);
    }

    private static int w(int i6, float f6) {
        if (i6 == Integer.MIN_VALUE) {
            return i6;
        }
        return Math.round(f6 * i6);
    }

    private void x() {
        RequestCoordinator requestCoordinator = this.f15423f;
        if (requestCoordinator != null) {
            requestCoordinator.a(this);
        }
    }

    private void y() {
        RequestCoordinator requestCoordinator = this.f15423f;
        if (requestCoordinator != null) {
            requestCoordinator.h(this);
        }
    }

    public static c z(Context context, com.bumptech.glide.c cVar, Object obj, Object obj2, Class cls, x0.a aVar, int i6, int i7, e eVar, Target target, RequestListener requestListener, List list, RequestCoordinator requestCoordinator, g gVar, TransitionFactory transitionFactory, Executor executor) {
        return new c(context, cVar, obj, obj2, cls, aVar, i6, i7, eVar, target, requestListener, list, requestCoordinator, gVar, transitionFactory, executor);
    }

    @Override // com.bumptech.glide.request.ResourceCallback
    public void a(k kVar) {
        A(kVar, 5);
    }

    @Override // com.bumptech.glide.request.Request
    public boolean b() {
        boolean z6;
        synchronized (this.f15421d) {
            if (this.f15440w == a.COMPLETE) {
                z6 = true;
            } else {
                z6 = false;
            }
        }
        return z6;
    }

    @Override // com.bumptech.glide.request.ResourceCallback
    public void c(Resource resource, com.bumptech.glide.load.a aVar, boolean z6) {
        Object obj;
        String str;
        this.f15420c.c();
        Resource resource2 = null;
        try {
            synchronized (this.f15421d) {
                try {
                    this.f15437t = null;
                    if (resource == null) {
                        a(new k("Expected to receive a Resource<R> with an object of " + this.f15427j + " inside, but instead got null."));
                        return;
                    }
                    Object obj2 = resource.get();
                    try {
                        if (obj2 != null && this.f15427j.isAssignableFrom(obj2.getClass())) {
                            if (!n()) {
                                this.f15436s = null;
                                this.f15440w = a.COMPLETE;
                                b1.a.f("GlideRequest", this.f15418a);
                                this.f15439v.k(resource);
                            }
                            B(resource, obj2, aVar, z6);
                            return;
                        }
                        this.f15436s = null;
                        StringBuilder sb = new StringBuilder();
                        sb.append("Expected to receive an object of ");
                        sb.append(this.f15427j);
                        sb.append(" but instead got ");
                        if (obj2 != null) {
                            obj = obj2.getClass();
                        } else {
                            obj = "";
                        }
                        sb.append(obj);
                        sb.append("{");
                        sb.append(obj2);
                        sb.append("} inside Resource{");
                        sb.append(resource);
                        sb.append("}.");
                        if (obj2 != null) {
                            str = "";
                        } else {
                            str = " To indicate failure return a null Resource object, rather than a Resource object containing null data.";
                        }
                        sb.append(str);
                        a(new k(sb.toString()));
                        this.f15439v.k(resource);
                    } catch (Throwable th) {
                        resource2 = resource;
                        th = th;
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            if (resource2 != null) {
                this.f15439v.k(resource2);
            }
            throw th3;
        }
    }

    @Override // com.bumptech.glide.request.Request
    public void clear() {
        synchronized (this.f15421d) {
            try {
                k();
                this.f15420c.c();
                a aVar = this.f15440w;
                a aVar2 = a.CLEARED;
                if (aVar == aVar2) {
                    return;
                }
                o();
                Resource resource = this.f15436s;
                if (resource != null) {
                    this.f15436s = null;
                } else {
                    resource = null;
                }
                if (l()) {
                    this.f15432o.i(s());
                }
                b1.a.f("GlideRequest", this.f15418a);
                this.f15440w = aVar2;
                if (resource != null) {
                    this.f15439v.k(resource);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.Request
    public boolean d(Request request) {
        int i6;
        int i7;
        Object obj;
        Class cls;
        x0.a aVar;
        e eVar;
        int i8;
        int i9;
        int i10;
        Object obj2;
        Class cls2;
        x0.a aVar2;
        e eVar2;
        int i11;
        if (!(request instanceof c)) {
            return false;
        }
        synchronized (this.f15421d) {
            try {
                i6 = this.f15429l;
                i7 = this.f15430m;
                obj = this.f15426i;
                cls = this.f15427j;
                aVar = this.f15428k;
                eVar = this.f15431n;
                List list = this.f15433p;
                if (list != null) {
                    i8 = list.size();
                } else {
                    i8 = 0;
                }
            } finally {
            }
        }
        c cVar = (c) request;
        synchronized (cVar.f15421d) {
            try {
                i9 = cVar.f15429l;
                i10 = cVar.f15430m;
                obj2 = cVar.f15426i;
                cls2 = cVar.f15427j;
                aVar2 = cVar.f15428k;
                eVar2 = cVar.f15431n;
                List list2 = cVar.f15433p;
                if (list2 != null) {
                    i11 = list2.size();
                } else {
                    i11 = 0;
                }
            } finally {
            }
        }
        if (i6 != i9 || i7 != i10 || !a1.k.c(obj, obj2) || !cls.equals(cls2) || !a1.k.b(aVar, aVar2) || eVar != eVar2 || i8 != i11) {
            return false;
        }
        return true;
    }

    @Override // com.bumptech.glide.request.Request
    public void e() {
        synchronized (this.f15421d) {
            try {
                if (isRunning()) {
                    clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bumptech.glide.request.target.SizeReadyCallback
    public void f(int i6, int i7) {
        c cVar = this;
        cVar.f15420c.c();
        Object obj = cVar.f15421d;
        synchronized (obj) {
            try {
                try {
                    boolean z6 = E;
                    if (z6) {
                        cVar.v("Got onSizeReady in " + f.a(cVar.f15438u));
                    }
                    if (cVar.f15440w == a.WAITING_FOR_SIZE) {
                        a aVar = a.RUNNING;
                        cVar.f15440w = aVar;
                        float u6 = cVar.f15428k.u();
                        cVar.A = w(i6, u6);
                        cVar.B = w(i7, u6);
                        if (z6) {
                            cVar.v("finished setup for calling load in " + f.a(cVar.f15438u));
                        }
                        try {
                            g gVar = cVar.f15439v;
                            com.bumptech.glide.c cVar2 = cVar.f15425h;
                            try {
                                Object obj2 = cVar.f15426i;
                                Key t6 = cVar.f15428k.t();
                                try {
                                    int i8 = cVar.A;
                                    int i9 = cVar.B;
                                    Class s6 = cVar.f15428k.s();
                                    Class cls = cVar.f15427j;
                                    try {
                                        e eVar = cVar.f15431n;
                                        com.bumptech.glide.load.engine.f g6 = cVar.f15428k.g();
                                        Map w6 = cVar.f15428k.w();
                                        boolean H = cVar.f15428k.H();
                                        boolean D = cVar.f15428k.D();
                                        com.bumptech.glide.load.e m6 = cVar.f15428k.m();
                                        boolean B = cVar.f15428k.B();
                                        boolean y6 = cVar.f15428k.y();
                                        boolean x6 = cVar.f15428k.x();
                                        boolean l6 = cVar.f15428k.l();
                                        Executor executor = cVar.f15435r;
                                        cVar = obj;
                                        try {
                                            cVar.f15437t = gVar.f(cVar2, obj2, t6, i8, i9, s6, cls, eVar, g6, w6, H, D, m6, B, y6, x6, l6, cVar, executor);
                                            if (cVar.f15440w != aVar) {
                                                cVar.f15437t = null;
                                            }
                                            if (z6) {
                                                cVar.v("finished onSizeReady in " + f.a(cVar.f15438u));
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        cVar = obj;
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    cVar = obj;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                cVar = obj;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            cVar = obj;
                        }
                    }
                } catch (Throwable th6) {
                    th = th6;
                    cVar = obj;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        }
    }

    @Override // com.bumptech.glide.request.Request
    public boolean g() {
        boolean z6;
        synchronized (this.f15421d) {
            if (this.f15440w == a.CLEARED) {
                z6 = true;
            } else {
                z6 = false;
            }
        }
        return z6;
    }

    @Override // com.bumptech.glide.request.ResourceCallback
    public Object h() {
        this.f15420c.c();
        return this.f15421d;
    }

    @Override // com.bumptech.glide.request.Request
    public void i() {
        int i6;
        synchronized (this.f15421d) {
            try {
                k();
                this.f15420c.c();
                this.f15438u = f.b();
                Object obj = this.f15426i;
                if (obj == null) {
                    if (a1.k.t(this.f15429l, this.f15430m)) {
                        this.A = this.f15429l;
                        this.B = this.f15430m;
                    }
                    if (r() == null) {
                        i6 = 5;
                    } else {
                        i6 = 3;
                    }
                    A(new k("Received null model"), i6);
                    return;
                }
                a aVar = this.f15440w;
                a aVar2 = a.RUNNING;
                if (aVar != aVar2) {
                    if (aVar == a.COMPLETE) {
                        c(this.f15436s, com.bumptech.glide.load.a.MEMORY_CACHE, false);
                        return;
                    }
                    p(obj);
                    this.f15418a = b1.a.b("GlideRequest");
                    a aVar3 = a.WAITING_FOR_SIZE;
                    this.f15440w = aVar3;
                    if (a1.k.t(this.f15429l, this.f15430m)) {
                        f(this.f15429l, this.f15430m);
                    } else {
                        this.f15432o.j(this);
                    }
                    a aVar4 = this.f15440w;
                    if ((aVar4 == aVar2 || aVar4 == aVar3) && m()) {
                        this.f15432o.g(s());
                    }
                    if (E) {
                        v("finished run method in " + f.a(this.f15438u));
                    }
                    return;
                }
                throw new IllegalArgumentException("Cannot restart a running request");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bumptech.glide.request.Request
    public boolean isRunning() {
        boolean z6;
        synchronized (this.f15421d) {
            try {
                a aVar = this.f15440w;
                if (aVar != a.RUNNING && aVar != a.WAITING_FOR_SIZE) {
                    z6 = false;
                }
                z6 = true;
            } finally {
            }
        }
        return z6;
    }

    @Override // com.bumptech.glide.request.Request
    public boolean j() {
        boolean z6;
        synchronized (this.f15421d) {
            if (this.f15440w == a.COMPLETE) {
                z6 = true;
            } else {
                z6 = false;
            }
        }
        return z6;
    }

    public String toString() {
        Object obj;
        Class cls;
        synchronized (this.f15421d) {
            obj = this.f15426i;
            cls = this.f15427j;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + "]";
    }

    private void v(String str) {
    }
}
