package com.bumptech.glide.load.engine;

import androidx.core.util.Pools$Pool;
import com.bumptech.glide.util.pool.FactoryPools;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class n implements Resource, FactoryPools.Poolable {

    /* renamed from: h, reason: collision with root package name */
    private static final Pools$Pool f6334h = FactoryPools.d(20, new a());

    /* renamed from: b, reason: collision with root package name */
    private final com.bumptech.glide.util.pool.a f6335b = com.bumptech.glide.util.pool.a.a();

    /* renamed from: e, reason: collision with root package name */
    private Resource f6336e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f6337f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f6338g;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements FactoryPools.Factory {
        a() {
        }

        @Override // com.bumptech.glide.util.pool.FactoryPools.Factory
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public n a() {
            return new n();
        }
    }

    n() {
    }

    private void a(Resource resource) {
        this.f6338g = false;
        this.f6337f = true;
        this.f6336e = resource;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static n f(Resource resource) {
        n nVar = (n) a1.j.e((n) f6334h.b());
        nVar.a(resource);
        return nVar;
    }

    private void g() {
        this.f6336e = null;
        f6334h.a(this);
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public synchronized void b() {
        this.f6335b.c();
        this.f6338g = true;
        if (!this.f6337f) {
            this.f6336e.b();
            g();
        }
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public int c() {
        return this.f6336e.c();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public Class d() {
        return this.f6336e.d();
    }

    @Override // com.bumptech.glide.util.pool.FactoryPools.Poolable
    public com.bumptech.glide.util.pool.a e() {
        return this.f6335b;
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public Object get() {
        return this.f6336e.get();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void h() {
        this.f6335b.c();
        if (this.f6337f) {
            this.f6337f = false;
            if (this.f6338g) {
                b();
            }
        } else {
            throw new IllegalStateException("Already unlocked");
        }
    }
}
