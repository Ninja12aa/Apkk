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

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class c implements Request, SizeReadyCallback, ResourceCallback {
    private static final boolean E = Log.isLoggable("GlideRequest", 2);
    private int A;
    private int B;
    private boolean C;
    private RuntimeException D;

    /* renamed from: a, reason: collision with root package name */
    private int f15432a;

    /* renamed from: b, reason: collision with root package name */
    private final String f15433b;

    /* renamed from: c, reason: collision with root package name */
    private final com.bumptech.glide.util.pool.a f15434c;

    /* renamed from: d, reason: collision with root package name */
    private final Object f15435d;

    /* renamed from: e, reason: collision with root package name */
    private final RequestListener f15436e;

    /* renamed from: f, reason: collision with root package name */
    private final RequestCoordinator f15437f;

    /* renamed from: g, reason: collision with root package name */
    private final Context f15438g;

    /* renamed from: h, reason: collision with root package name */
    private final com.bumptech.glide.c f15439h;

    /* renamed from: i, reason: collision with root package name */
    private final Object f15440i;

    /* renamed from: j, reason: collision with root package name */
    private final Class f15441j;

    /* renamed from: k, reason: collision with root package name */
    private final x0.a f15442k;

    /* renamed from: l, reason: collision with root package name */
    private final int f15443l;

    /* renamed from: m, reason: collision with root package name */
    private final int f15444m;

    /* renamed from: n, reason: collision with root package name */
    private final e f15445n;

    /* renamed from: o, reason: collision with root package name */
    private final Target f15446o;

    /* renamed from: p, reason: collision with root package name */
    private final List f15447p;

    /* renamed from: q, reason: collision with root package name */
    private final TransitionFactory f15448q;

    /* renamed from: r, reason: collision with root package name */
    private final Executor f15449r;

    /* renamed from: s, reason: collision with root package name */
    private Resource f15450s;

    /* renamed from: t, reason: collision with root package name */
    private g.d f15451t;

    /* renamed from: u, reason: collision with root package name */
    private long f15452u;

    /* renamed from: v, reason: collision with root package name */
    private volatile g f15453v;

    /* renamed from: w, reason: collision with root package name */
    private a f15454w;

    /* renamed from: x, reason: collision with root package name */
    private Drawable f15455x;

    /* renamed from: y, reason: collision with root package name */
    private Drawable f15456y;

    /* renamed from: z, reason: collision with root package name */
    private Drawable f15457z;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
        this.f15433b = str;
        this.f15434c = com.bumptech.glide.util.pool.a.a();
        this.f15435d = obj;
        this.f15438g = context;
        this.f15439h = cVar;
        this.f15440i = obj2;
        this.f15441j = cls;
        this.f15442k = aVar;
        this.f15443l = i6;
        this.f15444m = i7;
        this.f15445n = eVar;
        this.f15446o = target;
        this.f15436e = requestListener;
        this.f15447p = list;
        this.f15437f = requestCoordinator;
        this.f15453v = gVar;
        this.f15448q = transitionFactory;
        this.f15449r = executor;
        this.f15454w = a.PENDING;
        if (this.D == null && cVar.g().a(b.c.class)) {
            this.D = new RuntimeException("Glide request origin trace");
        }
    }

    private void A(k kVar, int i6) {
        boolean z6;
        this.f15434c.c();
        synchronized (this.f15435d) {
            try {
                kVar.k(this.D);
                int h6 = this.f15439h.h();
                if (h6 <= i6) {
                    Log.w("Glide", "Load failed for [" + this.f15440i + "] with dimensions [" + this.A + "x" + this.B + "]", kVar);
                    if (h6 <= 4) {
                        kVar.g("Glide");
                    }
                }
                this.f15451t = null;
                this.f15454w = a.FAILED;
                x();
                boolean z7 = true;
                this.C = true;
                try {
                    List list = this.f15447p;
                    if (list != null) {
                        Iterator it = list.iterator();
                        z6 = false;
                        while (it.hasNext()) {
                            z6 |= ((RequestListener) it.next()).a(kVar, this.f15440i, this.f15446o, t());
                        }
                    } else {
                        z6 = false;
                    }
                    RequestListener requestListener = this.f15436e;
                    if (requestListener == null || !requestListener.a(kVar, this.f15440i, this.f15446o, t())) {
                        z7 = false;
                    }
                    if (!(z6 | z7)) {
                        C();
                    }
                    this.C = false;
                    b1.a.f("GlideRequest", this.f15432a);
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
        this.f15454w = a.COMPLETE;
        this.f15450s = resource;
        if (this.f15439h.h() <= 3) {
            obj.getClass();
            Objects.toString(aVar);
            Objects.toString(this.f15440i);
            f.a(this.f15452u);
        }
        y();
        boolean z8 = true;
        this.C = true;
        try {
            List list = this.f15447p;
            if (list != null) {
                Iterator it = list.iterator();
                z7 = false;
                while (it.hasNext()) {
                    Object obj2 = obj;
                    com.bumptech.glide.load.a aVar2 = aVar;
                    z7 |= ((RequestListener) it.next()).b(obj2, this.f15440i, this.f15446o, aVar2, t6);
                    obj = obj2;
                    aVar = aVar2;
                }
            } else {
                z7 = false;
            }
            Object obj3 = obj;
            com.bumptech.glide.load.a aVar3 = aVar;
            RequestListener requestListener = this.f15436e;
            if (requestListener == null || !requestListener.b(obj3, this.f15440i, this.f15446o, aVar3, t6)) {
                z8 = false;
            }
            if (!(z8 | z7)) {
                this.f15446o.c(obj3, this.f15448q.a(aVar3, t6));
            }
            this.C = false;
            b1.a.f("GlideRequest", this.f15432a);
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
        if (this.f15440i == null) {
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
        this.f15446o.e(drawable);
    }

    private void k() {
        if (!this.C) {
        } else {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    private boolean l() {
        RequestCoordinator requestCoordinator = this.f15437f;
        if (requestCoordinator != null && !requestCoordinator.k(this)) {
            return false;
        }
        return true;
    }

    private boolean m() {
        RequestCoordinator requestCoordinator = this.f15437f;
        if (requestCoordinator != null && !requestCoordinator.c(this)) {
            return false;
        }
        return true;
    }

    private boolean n() {
        RequestCoordinator requestCoordinator = this.f15437f;
        if (requestCoordinator != null && !requestCoordinator.f(this)) {
            return false;
        }
        return true;
    }

    private void o() {
        k();
        this.f15434c.c();
        this.f15446o.a(this);
        g.d dVar = this.f15451t;
        if (dVar != null) {
            dVar.a();
            this.f15451t = null;
        }
    }

    private void p(Object obj) {
        List<RequestListener> list = this.f15447p;
        if (list != null) {
            for (RequestListener requestListener : list) {
            }
        }
    }

    private Drawable q() {
        if (this.f15455x == null) {
            Drawable i6 = this.f15442k.i();
            this.f15455x = i6;
            if (i6 == null && this.f15442k.h() > 0) {
                this.f15455x = u(this.f15442k.h());
            }
        }
        return this.f15455x;
    }

    private Drawable r() {
        if (this.f15457z == null) {
            Drawable j6 = this.f15442k.j();
            this.f15457z = j6;
            if (j6 == null && this.f15442k.k() > 0) {
                this.f15457z = u(this.f15442k.k());
            }
        }
        return this.f15457z;
    }

    private Drawable s() {
        if (this.f15456y == null) {
            Drawable p6 = this.f15442k.p();
            this.f15456y = p6;
            if (p6 == null && this.f15442k.q() > 0) {
                this.f15456y = u(this.f15442k.q());
            }
        }
        return this.f15456y;
    }

    private boolean t() {
        RequestCoordinator requestCoordinator = this.f15437f;
        if (requestCoordinator != null && requestCoordinator.getRoot().b()) {
            return false;
        }
        return true;
    }

    private Drawable u(int i6) {
        Resources.Theme theme;
        if (this.f15442k.v() != null) {
            theme = this.f15442k.v();
        } else {
            theme = this.f15438g.getTheme();
        }
        return d.a(this.f15438g, i6, theme);
    }

    private static int w(int i6, float f6) {
        if (i6 == Integer.MIN_VALUE) {
            return i6;
        }
        return Math.round(f6 * i6);
    }

    private void x() {
        RequestCoordinator requestCoordinator = this.f15437f;
        if (requestCoordinator != null) {
            requestCoordinator.a(this);
        }
    }

    private void y() {
        RequestCoordinator requestCoordinator = this.f15437f;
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
        synchronized (this.f15435d) {
            if (this.f15454w == a.COMPLETE) {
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
        this.f15434c.c();
        Resource resource2 = null;
        try {
            synchronized (this.f15435d) {
                try {
                    this.f15451t = null;
                    if (resource == null) {
                        a(new k("Expected to receive a Resource<R> with an object of " + this.f15441j + " inside, but instead got null."));
                        return;
                    }
                    Object obj2 = resource.get();
                    try {
                        if (obj2 != null && this.f15441j.isAssignableFrom(obj2.getClass())) {
                            if (!n()) {
                                this.f15450s = null;
                                this.f15454w = a.COMPLETE;
                                b1.a.f("GlideRequest", this.f15432a);
                                this.f15453v.k(resource);
                            }
                            B(resource, obj2, aVar, z6);
                            return;
                        }
                        this.f15450s = null;
                        StringBuilder sb = new StringBuilder();
                        sb.append("Expected to receive an object of ");
                        sb.append(this.f15441j);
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
                        this.f15453v.k(resource);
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
                this.f15453v.k(resource2);
            }
            throw th3;
        }
    }

    @Override // com.bumptech.glide.request.Request
    public void clear() {
        synchronized (this.f15435d) {
            try {
                k();
                this.f15434c.c();
                a aVar = this.f15454w;
                a aVar2 = a.CLEARED;
                if (aVar == aVar2) {
                    return;
                }
                o();
                Resource resource = this.f15450s;
                if (resource != null) {
                    this.f15450s = null;
                } else {
                    resource = null;
                }
                if (l()) {
                    this.f15446o.i(s());
                }
                b1.a.f("GlideRequest", this.f15432a);
                this.f15454w = aVar2;
                if (resource != null) {
                    this.f15453v.k(resource);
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
        synchronized (this.f15435d) {
            try {
                i6 = this.f15443l;
                i7 = this.f15444m;
                obj = this.f15440i;
                cls = this.f15441j;
                aVar = this.f15442k;
                eVar = this.f15445n;
                List list = this.f15447p;
                if (list != null) {
                    i8 = list.size();
                } else {
                    i8 = 0;
                }
            } finally {
            }
        }
        c cVar = (c) request;
        synchronized (cVar.f15435d) {
            try {
                i9 = cVar.f15443l;
                i10 = cVar.f15444m;
                obj2 = cVar.f15440i;
                cls2 = cVar.f15441j;
                aVar2 = cVar.f15442k;
                eVar2 = cVar.f15445n;
                List list2 = cVar.f15447p;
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
        synchronized (this.f15435d) {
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
        cVar.f15434c.c();
        Object obj = cVar.f15435d;
        synchronized (obj) {
            try {
                try {
                    boolean z6 = E;
                    if (z6) {
                        cVar.v("Got onSizeReady in " + f.a(cVar.f15452u));
                    }
                    if (cVar.f15454w == a.WAITING_FOR_SIZE) {
                        a aVar = a.RUNNING;
                        cVar.f15454w = aVar;
                        float u6 = cVar.f15442k.u();
                        cVar.A = w(i6, u6);
                        cVar.B = w(i7, u6);
                        if (z6) {
                            cVar.v("finished setup for calling load in " + f.a(cVar.f15452u));
                        }
                        try {
                            g gVar = cVar.f15453v;
                            com.bumptech.glide.c cVar2 = cVar.f15439h;
                            try {
                                Object obj2 = cVar.f15440i;
                                Key t6 = cVar.f15442k.t();
                                try {
                                    int i8 = cVar.A;
                                    int i9 = cVar.B;
                                    Class s6 = cVar.f15442k.s();
                                    Class cls = cVar.f15441j;
                                    try {
                                        e eVar = cVar.f15445n;
                                        com.bumptech.glide.load.engine.f g6 = cVar.f15442k.g();
                                        Map w6 = cVar.f15442k.w();
                                        boolean H = cVar.f15442k.H();
                                        boolean D = cVar.f15442k.D();
                                        com.bumptech.glide.load.e m6 = cVar.f15442k.m();
                                        boolean B = cVar.f15442k.B();
                                        boolean y6 = cVar.f15442k.y();
                                        boolean x6 = cVar.f15442k.x();
                                        boolean l6 = cVar.f15442k.l();
                                        Executor executor = cVar.f15449r;
                                        cVar = obj;
                                        try {
                                            cVar.f15451t = gVar.f(cVar2, obj2, t6, i8, i9, s6, cls, eVar, g6, w6, H, D, m6, B, y6, x6, l6, cVar, executor);
                                            if (cVar.f15454w != aVar) {
                                                cVar.f15451t = null;
                                            }
                                            if (z6) {
                                                cVar.v("finished onSizeReady in " + f.a(cVar.f15452u));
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
        synchronized (this.f15435d) {
            if (this.f15454w == a.CLEARED) {
                z6 = true;
            } else {
                z6 = false;
            }
        }
        return z6;
    }

    @Override // com.bumptech.glide.request.ResourceCallback
    public Object h() {
        this.f15434c.c();
        return this.f15435d;
    }

    @Override // com.bumptech.glide.request.Request
    public void i() {
        int i6;
        synchronized (this.f15435d) {
            try {
                k();
                this.f15434c.c();
                this.f15452u = f.b();
                Object obj = this.f15440i;
                if (obj == null) {
                    if (a1.k.t(this.f15443l, this.f15444m)) {
                        this.A = this.f15443l;
                        this.B = this.f15444m;
                    }
                    if (r() == null) {
                        i6 = 5;
                    } else {
                        i6 = 3;
                    }
                    A(new k("Received null model"), i6);
                    return;
                }
                a aVar = this.f15454w;
                a aVar2 = a.RUNNING;
                if (aVar != aVar2) {
                    if (aVar == a.COMPLETE) {
                        c(this.f15450s, com.bumptech.glide.load.a.MEMORY_CACHE, false);
                        return;
                    }
                    p(obj);
                    this.f15432a = b1.a.b("GlideRequest");
                    a aVar3 = a.WAITING_FOR_SIZE;
                    this.f15454w = aVar3;
                    if (a1.k.t(this.f15443l, this.f15444m)) {
                        f(this.f15443l, this.f15444m);
                    } else {
                        this.f15446o.j(this);
                    }
                    a aVar4 = this.f15454w;
                    if ((aVar4 == aVar2 || aVar4 == aVar3) && m()) {
                        this.f15446o.g(s());
                    }
                    if (E) {
                        v("finished run method in " + f.a(this.f15452u));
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
        synchronized (this.f15435d) {
            try {
                a aVar = this.f15454w;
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
        synchronized (this.f15435d) {
            if (this.f15454w == a.COMPLETE) {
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
        synchronized (this.f15435d) {
            obj = this.f15440i;
            cls = this.f15441j;
        }
        return super.toString() + "[model=" + obj + ", transcodeClass=" + cls + "]";
    }

    private void v(String str) {
    }
}
