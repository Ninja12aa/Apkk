package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.Key;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class EngineResource implements Resource {

    /* renamed from: b, reason: collision with root package name */
    private final boolean f6115b;

    /* renamed from: e, reason: collision with root package name */
    private final boolean f6116e;

    /* renamed from: f, reason: collision with root package name */
    private final Resource f6117f;

    /* renamed from: g, reason: collision with root package name */
    private final ResourceListener f6118g;

    /* renamed from: h, reason: collision with root package name */
    private final Key f6119h;

    /* renamed from: i, reason: collision with root package name */
    private int f6120i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f6121j;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    interface ResourceListener {
        void d(Key key, EngineResource engineResource);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public EngineResource(Resource resource, boolean z6, boolean z7, Key key, ResourceListener resourceListener) {
        this.f6117f = (Resource) a1.j.e(resource);
        this.f6115b = z6;
        this.f6116e = z7;
        this.f6119h = key;
        this.f6118g = (ResourceListener) a1.j.e(resourceListener);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void a() {
        if (!this.f6121j) {
            this.f6120i++;
        } else {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public synchronized void b() {
        if (this.f6120i <= 0) {
            if (!this.f6121j) {
                this.f6121j = true;
                if (this.f6116e) {
                    this.f6117f.b();
                }
            } else {
                throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
            }
        } else {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public int c() {
        return this.f6117f.c();
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public Class d() {
        return this.f6117f.d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Resource e() {
        return this.f6117f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean f() {
        return this.f6115b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void g() {
        boolean z6;
        synchronized (this) {
            int i6 = this.f6120i;
            if (i6 > 0) {
                z6 = true;
                int i7 = i6 - 1;
                this.f6120i = i7;
                if (i7 != 0) {
                    z6 = false;
                }
            } else {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
        }
        if (z6) {
            this.f6118g.d(this.f6119h, this);
        }
    }

    @Override // com.bumptech.glide.load.engine.Resource
    public Object get() {
        return this.f6117f.get();
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f6115b + ", listener=" + this.f6118g + ", key=" + this.f6119h + ", acquired=" + this.f6120i + ", isRecycled=" + this.f6121j + ", resource=" + this.f6117f + '}';
    }
}
