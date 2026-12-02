package com.bumptech.glide.load.engine;

import androidx.core.util.Pools$Pool;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.DecodeJob;
import com.bumptech.glide.load.engine.EngineResource;
import com.bumptech.glide.load.engine.executor.GlideExecutor;
import com.bumptech.glide.request.ResourceCallback;
import com.bumptech.glide.util.pool.FactoryPools;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class h implements DecodeJob.Callback, FactoryPools.Poolable {
    private static final c C = new c();
    private volatile boolean A;
    private boolean B;

    /* renamed from: b, reason: collision with root package name */
    final e f6280b;

    /* renamed from: e, reason: collision with root package name */
    private final com.bumptech.glide.util.pool.a f6281e;

    /* renamed from: f, reason: collision with root package name */
    private final EngineResource.ResourceListener f6282f;

    /* renamed from: g, reason: collision with root package name */
    private final Pools$Pool f6283g;

    /* renamed from: h, reason: collision with root package name */
    private final c f6284h;

    /* renamed from: i, reason: collision with root package name */
    private final EngineJobListener f6285i;

    /* renamed from: j, reason: collision with root package name */
    private final GlideExecutor f6286j;

    /* renamed from: k, reason: collision with root package name */
    private final GlideExecutor f6287k;

    /* renamed from: l, reason: collision with root package name */
    private final GlideExecutor f6288l;

    /* renamed from: m, reason: collision with root package name */
    private final GlideExecutor f6289m;

    /* renamed from: n, reason: collision with root package name */
    private final AtomicInteger f6290n;

    /* renamed from: o, reason: collision with root package name */
    private Key f6291o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f6292p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f6293q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f6294r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f6295s;

    /* renamed from: t, reason: collision with root package name */
    private Resource f6296t;

    /* renamed from: u, reason: collision with root package name */
    com.bumptech.glide.load.a f6297u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f6298v;

    /* renamed from: w, reason: collision with root package name */
    k f6299w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f6300x;

    /* renamed from: y, reason: collision with root package name */
    EngineResource f6301y;

    /* renamed from: z, reason: collision with root package name */
    private DecodeJob f6302z;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private final ResourceCallback f6303b;

        a(ResourceCallback resourceCallback) {
            this.f6303b = resourceCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f6303b.h()) {
                synchronized (h.this) {
                    try {
                        if (h.this.f6280b.b(this.f6303b)) {
                            h.this.f(this.f6303b);
                        }
                        h.this.i();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private final ResourceCallback f6305b;

        b(ResourceCallback resourceCallback) {
            this.f6305b = resourceCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f6305b.h()) {
                synchronized (h.this) {
                    try {
                        if (h.this.f6280b.b(this.f6305b)) {
                            h.this.f6301y.a();
                            h.this.g(this.f6305b);
                            h.this.r(this.f6305b);
                        }
                        h.this.i();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class c {
        c() {
        }

        public EngineResource a(Resource resource, boolean z6, Key key, EngineResource.ResourceListener resourceListener) {
            return new EngineResource(resource, z6, true, key, resourceListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        final ResourceCallback f6307a;

        /* renamed from: b, reason: collision with root package name */
        final Executor f6308b;

        d(ResourceCallback resourceCallback, Executor executor) {
            this.f6307a = resourceCallback;
            this.f6308b = executor;
        }

        public boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.f6307a.equals(((d) obj).f6307a);
            }
            return false;
        }

        public int hashCode() {
            return this.f6307a.hashCode();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class e implements Iterable {

        /* renamed from: b, reason: collision with root package name */
        private final List f6309b;

        e() {
            this(new ArrayList(2));
        }

        private static d d(ResourceCallback resourceCallback) {
            return new d(resourceCallback, a1.e.a());
        }

        void a(ResourceCallback resourceCallback, Executor executor) {
            this.f6309b.add(new d(resourceCallback, executor));
        }

        boolean b(ResourceCallback resourceCallback) {
            return this.f6309b.contains(d(resourceCallback));
        }

        e c() {
            return new e(new ArrayList(this.f6309b));
        }

        void clear() {
            this.f6309b.clear();
        }

        void e(ResourceCallback resourceCallback) {
            this.f6309b.remove(d(resourceCallback));
        }

        boolean isEmpty() {
            return this.f6309b.isEmpty();
        }

        @Override // java.lang.Iterable
        public Iterator iterator() {
            return this.f6309b.iterator();
        }

        int size() {
            return this.f6309b.size();
        }

        e(List list) {
            this.f6309b = list;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(GlideExecutor glideExecutor, GlideExecutor glideExecutor2, GlideExecutor glideExecutor3, GlideExecutor glideExecutor4, EngineJobListener engineJobListener, EngineResource.ResourceListener resourceListener, Pools$Pool pools$Pool) {
        this(glideExecutor, glideExecutor2, glideExecutor3, glideExecutor4, engineJobListener, resourceListener, pools$Pool, C);
    }

    private GlideExecutor j() {
        if (this.f6293q) {
            return this.f6288l;
        }
        if (this.f6294r) {
            return this.f6289m;
        }
        return this.f6287k;
    }

    private boolean m() {
        if (!this.f6300x && !this.f6298v && !this.A) {
            return false;
        }
        return true;
    }

    private synchronized void q() {
        if (this.f6291o != null) {
            this.f6280b.clear();
            this.f6291o = null;
            this.f6301y = null;
            this.f6296t = null;
            this.f6300x = false;
            this.A = false;
            this.f6298v = false;
            this.B = false;
            this.f6302z.w(false);
            this.f6302z = null;
            this.f6299w = null;
            this.f6297u = null;
            this.f6283g.a(this);
        } else {
            throw new IllegalArgumentException();
        }
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.Callback
    public void a(k kVar) {
        synchronized (this) {
            this.f6299w = kVar;
        }
        n();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void b(ResourceCallback resourceCallback, Executor executor) {
        try {
            this.f6281e.c();
            this.f6280b.a(resourceCallback, executor);
            if (this.f6298v) {
                k(1);
                executor.execute(new b(resourceCallback));
            } else if (this.f6300x) {
                k(1);
                executor.execute(new a(resourceCallback));
            } else {
                a1.j.b(!this.A, "Cannot add callbacks to a cancelled EngineJob");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.Callback
    public void c(Resource resource, com.bumptech.glide.load.a aVar, boolean z6) {
        synchronized (this) {
            this.f6296t = resource;
            this.f6297u = aVar;
            this.B = z6;
        }
        o();
    }

    @Override // com.bumptech.glide.load.engine.DecodeJob.Callback
    public void d(DecodeJob decodeJob) {
        j().execute(decodeJob);
    }

    @Override // com.bumptech.glide.util.pool.FactoryPools.Poolable
    public com.bumptech.glide.util.pool.a e() {
        return this.f6281e;
    }

    void f(ResourceCallback resourceCallback) {
        try {
            resourceCallback.a(this.f6299w);
        } catch (Throwable th) {
            throw new com.bumptech.glide.load.engine.a(th);
        }
    }

    void g(ResourceCallback resourceCallback) {
        try {
            resourceCallback.c(this.f6301y, this.f6297u, this.B);
        } catch (Throwable th) {
            throw new com.bumptech.glide.load.engine.a(th);
        }
    }

    void h() {
        if (m()) {
            return;
        }
        this.A = true;
        this.f6302z.b();
        this.f6285i.c(this, this.f6291o);
    }

    void i() {
        boolean z6;
        EngineResource engineResource;
        synchronized (this) {
            try {
                this.f6281e.c();
                a1.j.b(m(), "Not yet complete!");
                int decrementAndGet = this.f6290n.decrementAndGet();
                if (decrementAndGet >= 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                a1.j.b(z6, "Can't decrement below 0");
                if (decrementAndGet == 0) {
                    engineResource = this.f6301y;
                    q();
                } else {
                    engineResource = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (engineResource != null) {
            engineResource.g();
        }
    }

    synchronized void k(int i6) {
        EngineResource engineResource;
        a1.j.b(m(), "Not yet complete!");
        if (this.f6290n.getAndAdd(i6) == 0 && (engineResource = this.f6301y) != null) {
            engineResource.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized h l(Key key, boolean z6, boolean z7, boolean z8, boolean z9) {
        this.f6291o = key;
        this.f6292p = z6;
        this.f6293q = z7;
        this.f6294r = z8;
        this.f6295s = z9;
        return this;
    }

    void n() {
        synchronized (this) {
            try {
                this.f6281e.c();
                if (this.A) {
                    q();
                    return;
                }
                if (!this.f6280b.isEmpty()) {
                    if (!this.f6300x) {
                        this.f6300x = true;
                        Key key = this.f6291o;
                        e c7 = this.f6280b.c();
                        k(c7.size() + 1);
                        this.f6285i.b(this, key, null);
                        Iterator it = c7.iterator();
                        while (it.hasNext()) {
                            d dVar = (d) it.next();
                            dVar.f6308b.execute(new a(dVar.f6307a));
                        }
                        i();
                        return;
                    }
                    throw new IllegalStateException("Already failed once");
                }
                throw new IllegalStateException("Received an exception without any callbacks to notify");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    void o() {
        synchronized (this) {
            try {
                this.f6281e.c();
                if (this.A) {
                    this.f6296t.b();
                    q();
                    return;
                }
                if (!this.f6280b.isEmpty()) {
                    if (!this.f6298v) {
                        this.f6301y = this.f6284h.a(this.f6296t, this.f6292p, this.f6291o, this.f6282f);
                        this.f6298v = true;
                        e c7 = this.f6280b.c();
                        k(c7.size() + 1);
                        this.f6285i.b(this, this.f6291o, this.f6301y);
                        Iterator it = c7.iterator();
                        while (it.hasNext()) {
                            d dVar = (d) it.next();
                            dVar.f6308b.execute(new b(dVar.f6307a));
                        }
                        i();
                        return;
                    }
                    throw new IllegalStateException("Already have resource");
                }
                throw new IllegalStateException("Received a resource without any callbacks to notify");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean p() {
        return this.f6295s;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void r(ResourceCallback resourceCallback) {
        try {
            this.f6281e.c();
            this.f6280b.e(resourceCallback);
            if (this.f6280b.isEmpty()) {
                h();
                if (!this.f6298v) {
                    if (this.f6300x) {
                    }
                }
                if (this.f6290n.get() == 0) {
                    q();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void s(DecodeJob decodeJob) {
        GlideExecutor j6;
        try {
            this.f6302z = decodeJob;
            if (decodeJob.E()) {
                j6 = this.f6286j;
            } else {
                j6 = j();
            }
            j6.execute(decodeJob);
        } catch (Throwable th) {
            throw th;
        }
    }

    h(GlideExecutor glideExecutor, GlideExecutor glideExecutor2, GlideExecutor glideExecutor3, GlideExecutor glideExecutor4, EngineJobListener engineJobListener, EngineResource.ResourceListener resourceListener, Pools$Pool pools$Pool, c cVar) {
        this.f6280b = new e();
        this.f6281e = com.bumptech.glide.util.pool.a.a();
        this.f6290n = new AtomicInteger();
        this.f6286j = glideExecutor;
        this.f6287k = glideExecutor2;
        this.f6288l = glideExecutor3;
        this.f6289m = glideExecutor4;
        this.f6285i = engineJobListener;
        this.f6282f = resourceListener;
        this.f6283g = pools$Pool;
        this.f6284h = cVar;
    }
}
