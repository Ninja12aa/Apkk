package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.manager.ConnectivityMonitor;
import com.bumptech.glide.manager.ConnectivityMonitorFactory;
import com.bumptech.glide.manager.Lifecycle;
import com.bumptech.glide.manager.LifecycleListener;
import com.bumptech.glide.manager.RequestManagerTreeNode;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.request.target.Target;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class j implements ComponentCallbacks2, LifecycleListener, ModelTypes {

    /* renamed from: p, reason: collision with root package name */
    private static final x0.b f5949p = (x0.b) x0.b.e0(Bitmap.class).K();

    /* renamed from: q, reason: collision with root package name */
    private static final x0.b f5950q = (x0.b) x0.b.e0(com.bumptech.glide.load.resource.gif.c.class).K();

    /* renamed from: r, reason: collision with root package name */
    private static final x0.b f5951r = (x0.b) ((x0.b) x0.b.f0(com.bumptech.glide.load.engine.f.f6251c).R(e.LOW)).Y(true);

    /* renamed from: b, reason: collision with root package name */
    protected final Glide f5952b;

    /* renamed from: e, reason: collision with root package name */
    protected final Context f5953e;

    /* renamed from: f, reason: collision with root package name */
    final Lifecycle f5954f;

    /* renamed from: g, reason: collision with root package name */
    private final com.bumptech.glide.manager.i f5955g;

    /* renamed from: h, reason: collision with root package name */
    private final RequestManagerTreeNode f5956h;

    /* renamed from: i, reason: collision with root package name */
    private final com.bumptech.glide.manager.j f5957i;

    /* renamed from: j, reason: collision with root package name */
    private final Runnable f5958j;

    /* renamed from: k, reason: collision with root package name */
    private final ConnectivityMonitor f5959k;

    /* renamed from: l, reason: collision with root package name */
    private final CopyOnWriteArrayList f5960l;

    /* renamed from: m, reason: collision with root package name */
    private x0.b f5961m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f5962n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f5963o;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            j jVar = j.this;
            jVar.f5954f.e(jVar);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private class b implements ConnectivityMonitor.ConnectivityListener {

        /* renamed from: a, reason: collision with root package name */
        private final com.bumptech.glide.manager.i f5965a;

        b(com.bumptech.glide.manager.i iVar) {
            this.f5965a = iVar;
        }

        @Override // com.bumptech.glide.manager.ConnectivityMonitor.ConnectivityListener
        public void a(boolean z6) {
            if (z6) {
                synchronized (j.this) {
                    this.f5965a.e();
                }
            }
        }
    }

    public j(Glide glide, Lifecycle lifecycle, RequestManagerTreeNode requestManagerTreeNode, Context context) {
        this(glide, lifecycle, requestManagerTreeNode, new com.bumptech.glide.manager.i(), glide.g(), context);
    }

    private void A(Target target) {
        boolean z6 = z(target);
        Request h6 = target.h();
        if (!z6 && !this.f5952b.p(target) && h6 != null) {
            target.d(null);
            h6.clear();
        }
    }

    private synchronized void o() {
        try {
            Iterator it = this.f5957i.l().iterator();
            while (it.hasNext()) {
                n((Target) it.next());
            }
            this.f5957i.k();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public synchronized void b() {
        w();
        this.f5957i.b();
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public synchronized void f() {
        try {
            this.f5957i.f();
            if (this.f5963o) {
                o();
            } else {
                v();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public i k(Class cls) {
        return new i(this.f5952b, this, cls, this.f5953e);
    }

    public i l() {
        return k(Bitmap.class).a(f5949p);
    }

    public i m() {
        return k(Drawable.class);
    }

    public void n(Target target) {
        if (target == null) {
            return;
        }
        A(target);
    }

    @Override // com.bumptech.glide.manager.LifecycleListener
    public synchronized void onDestroy() {
        this.f5957i.onDestroy();
        o();
        this.f5955g.b();
        this.f5954f.f(this);
        this.f5954f.f(this.f5959k);
        a1.k.w(this.f5958j);
        this.f5952b.s(this);
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i6) {
        if (i6 == 60 && this.f5962n) {
            u();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List p() {
        return this.f5960l;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized x0.b q() {
        return this.f5961m;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public k r(Class cls) {
        return this.f5952b.i().e(cls);
    }

    public i s(String str) {
        return m().s0(str);
    }

    public synchronized void t() {
        this.f5955g.c();
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.f5955g + ", treeNode=" + this.f5956h + "}";
    }

    public synchronized void u() {
        t();
        Iterator it = this.f5956h.a().iterator();
        while (it.hasNext()) {
            ((j) it.next()).t();
        }
    }

    public synchronized void v() {
        this.f5955g.d();
    }

    public synchronized void w() {
        this.f5955g.f();
    }

    protected synchronized void x(x0.b bVar) {
        this.f5961m = (x0.b) ((x0.b) bVar.clone()).b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void y(Target target, Request request) {
        this.f5957i.m(target);
        this.f5955g.g(request);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized boolean z(Target target) {
        Request h6 = target.h();
        if (h6 == null) {
            return true;
        }
        if (this.f5955g.a(h6)) {
            this.f5957i.n(target);
            target.d(null);
            return true;
        }
        return false;
    }

    j(Glide glide, Lifecycle lifecycle, RequestManagerTreeNode requestManagerTreeNode, com.bumptech.glide.manager.i iVar, ConnectivityMonitorFactory connectivityMonitorFactory, Context context) {
        this.f5957i = new com.bumptech.glide.manager.j();
        a aVar = new a();
        this.f5958j = aVar;
        this.f5952b = glide;
        this.f5954f = lifecycle;
        this.f5956h = requestManagerTreeNode;
        this.f5955g = iVar;
        this.f5953e = context;
        ConnectivityMonitor a7 = connectivityMonitorFactory.a(context.getApplicationContext(), new b(iVar));
        this.f5959k = a7;
        glide.o(this);
        if (a1.k.q()) {
            a1.k.v(aVar);
        } else {
            lifecycle.e(this);
        }
        lifecycle.e(a7);
        this.f5960l = new CopyOnWriteArrayList(glide.i().c());
        x(glide.i().d());
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }
}
