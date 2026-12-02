package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.core.util.Pools$Pool;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.DecodeJob;
import com.bumptech.glide.load.engine.EngineResource;
import com.bumptech.glide.load.engine.cache.DiskCache;
import com.bumptech.glide.load.engine.cache.MemoryCache;
import com.bumptech.glide.load.engine.executor.GlideExecutor;
import com.bumptech.glide.request.ResourceCallback;
import com.bumptech.glide.util.pool.FactoryPools;
import j$.util.Objects;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class g implements EngineJobListener, MemoryCache.ResourceRemovedListener, EngineResource.ResourceListener {

    /* renamed from: i, reason: collision with root package name */
    private static final boolean f6254i = Log.isLoggable("Engine", 2);

    /* renamed from: a, reason: collision with root package name */
    private final l f6255a;

    /* renamed from: b, reason: collision with root package name */
    private final j f6256b;

    /* renamed from: c, reason: collision with root package name */
    private final MemoryCache f6257c;

    /* renamed from: d, reason: collision with root package name */
    private final b f6258d;

    /* renamed from: e, reason: collision with root package name */
    private final q f6259e;

    /* renamed from: f, reason: collision with root package name */
    private final c f6260f;

    /* renamed from: g, reason: collision with root package name */
    private final a f6261g;

    /* renamed from: h, reason: collision with root package name */
    private final ActiveResources f6262h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        final DecodeJob.DiskCacheProvider f6263a;

        /* renamed from: b, reason: collision with root package name */
        final Pools$Pool f6264b = FactoryPools.d(150, new C0077a());

        /* renamed from: c, reason: collision with root package name */
        private int f6265c;

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* renamed from: com.bumptech.glide.load.engine.g$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class C0077a implements FactoryPools.Factory {
            C0077a() {
            }

            @Override // com.bumptech.glide.util.pool.FactoryPools.Factory
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public DecodeJob a() {
                a aVar = a.this;
                return new DecodeJob(aVar.f6263a, aVar.f6264b);
            }
        }

        a(DecodeJob.DiskCacheProvider diskCacheProvider) {
            this.f6263a = diskCacheProvider;
        }

        DecodeJob a(com.bumptech.glide.c cVar, Object obj, i iVar, Key key, int i6, int i7, Class cls, Class cls2, com.bumptech.glide.e eVar, f fVar, Map map, boolean z6, boolean z7, boolean z8, com.bumptech.glide.load.e eVar2, DecodeJob.Callback callback) {
            DecodeJob decodeJob = (DecodeJob) a1.j.e((DecodeJob) this.f6264b.b());
            int i8 = this.f6265c;
            this.f6265c = i8 + 1;
            return decodeJob.n(cVar, obj, iVar, key, i6, i7, cls, cls2, eVar, fVar, map, z6, z7, z8, eVar2, callback, i8);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        final GlideExecutor f6267a;

        /* renamed from: b, reason: collision with root package name */
        final GlideExecutor f6268b;

        /* renamed from: c, reason: collision with root package name */
        final GlideExecutor f6269c;

        /* renamed from: d, reason: collision with root package name */
        final GlideExecutor f6270d;

        /* renamed from: e, reason: collision with root package name */
        final EngineJobListener f6271e;

        /* renamed from: f, reason: collision with root package name */
        final EngineResource.ResourceListener f6272f;

        /* renamed from: g, reason: collision with root package name */
        final Pools$Pool f6273g = FactoryPools.d(150, new a());

        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* loaded from: classes.dex */
        class a implements FactoryPools.Factory {
            a() {
            }

            @Override // com.bumptech.glide.util.pool.FactoryPools.Factory
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public h a() {
                b bVar = b.this;
                return new h(bVar.f6267a, bVar.f6268b, bVar.f6269c, bVar.f6270d, bVar.f6271e, bVar.f6272f, bVar.f6273g);
            }
        }

        b(GlideExecutor glideExecutor, GlideExecutor glideExecutor2, GlideExecutor glideExecutor3, GlideExecutor glideExecutor4, EngineJobListener engineJobListener, EngineResource.ResourceListener resourceListener) {
            this.f6267a = glideExecutor;
            this.f6268b = glideExecutor2;
            this.f6269c = glideExecutor3;
            this.f6270d = glideExecutor4;
            this.f6271e = engineJobListener;
            this.f6272f = resourceListener;
        }

        h a(Key key, boolean z6, boolean z7, boolean z8, boolean z9) {
            return ((h) a1.j.e((h) this.f6273g.b())).l(key, z6, z7, z8, z9);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class c implements DecodeJob.DiskCacheProvider {

        /* renamed from: a, reason: collision with root package name */
        private final DiskCache.Factory f6275a;

        /* renamed from: b, reason: collision with root package name */
        private volatile DiskCache f6276b;

        c(DiskCache.Factory factory) {
            this.f6275a = factory;
        }

        @Override // com.bumptech.glide.load.engine.DecodeJob.DiskCacheProvider
        public DiskCache a() {
            if (this.f6276b == null) {
                synchronized (this) {
                    try {
                        if (this.f6276b == null) {
                            this.f6276b = this.f6275a.build();
                        }
                        if (this.f6276b == null) {
                            this.f6276b = new com.bumptech.glide.load.engine.cache.a();
                        }
                    } finally {
                    }
                }
            }
            return this.f6276b;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class d {

        /* renamed from: a, reason: collision with root package name */
        private final h f6277a;

        /* renamed from: b, reason: collision with root package name */
        private final ResourceCallback f6278b;

        d(ResourceCallback resourceCallback, h hVar) {
            this.f6278b = resourceCallback;
            this.f6277a = hVar;
        }

        public void a() {
            synchronized (g.this) {
                this.f6277a.r(this.f6278b);
            }
        }
    }

    public g(MemoryCache memoryCache, DiskCache.Factory factory, GlideExecutor glideExecutor, GlideExecutor glideExecutor2, GlideExecutor glideExecutor3, GlideExecutor glideExecutor4, boolean z6) {
        this(memoryCache, factory, glideExecutor, glideExecutor2, glideExecutor3, glideExecutor4, null, null, null, null, null, null, z6);
    }

    private EngineResource e(Key key) {
        Resource d6 = this.f6257c.d(key);
        if (d6 == null) {
            return null;
        }
        if (d6 instanceof EngineResource) {
            return (EngineResource) d6;
        }
        return new EngineResource(d6, true, true, key, this);
    }

    private EngineResource g(Key key) {
        EngineResource e6 = this.f6262h.e(key);
        if (e6 != null) {
            e6.a();
        }
        return e6;
    }

    private EngineResource h(Key key) {
        EngineResource e6 = e(key);
        if (e6 != null) {
            e6.a();
            this.f6262h.a(key, e6);
        }
        return e6;
    }

    private EngineResource i(i iVar, boolean z6, long j6) {
        if (!z6) {
            return null;
        }
        EngineResource g6 = g(iVar);
        if (g6 != null) {
            if (f6254i) {
                j("Loaded resource from active resources", j6, iVar);
            }
            return g6;
        }
        EngineResource h6 = h(iVar);
        if (h6 == null) {
            return null;
        }
        if (f6254i) {
            j("Loaded resource from cache", j6, iVar);
        }
        return h6;
    }

    private static void j(String str, long j6, Key key) {
        a1.f.a(j6);
        Objects.toString(key);
    }

    private d l(com.bumptech.glide.c cVar, Object obj, Key key, int i6, int i7, Class cls, Class cls2, com.bumptech.glide.e eVar, f fVar, Map map, boolean z6, boolean z7, com.bumptech.glide.load.e eVar2, boolean z8, boolean z9, boolean z10, boolean z11, ResourceCallback resourceCallback, Executor executor, i iVar, long j6) {
        h a7 = this.f6255a.a(iVar, z11);
        if (a7 != null) {
            a7.b(resourceCallback, executor);
            if (f6254i) {
                j("Added to existing load", j6, iVar);
            }
            return new d(resourceCallback, a7);
        }
        h a8 = this.f6258d.a(iVar, z8, z9, z10, z11);
        DecodeJob a9 = this.f6261g.a(cVar, obj, iVar, key, i6, i7, cls, cls2, eVar, fVar, map, z6, z7, z11, eVar2, a8);
        this.f6255a.c(iVar, a8);
        a8.b(resourceCallback, executor);
        a8.s(a9);
        if (f6254i) {
            j("Started new load", j6, iVar);
        }
        return new d(resourceCallback, a8);
    }

    @Override // com.bumptech.glide.load.engine.cache.MemoryCache.ResourceRemovedListener
    public void a(Resource resource) {
        this.f6259e.a(resource, true);
    }

    @Override // com.bumptech.glide.load.engine.EngineJobListener
    public synchronized void b(h hVar, Key key, EngineResource engineResource) {
        if (engineResource != null) {
            try {
                if (engineResource.f()) {
                    this.f6262h.a(key, engineResource);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f6255a.d(key, hVar);
    }

    @Override // com.bumptech.glide.load.engine.EngineJobListener
    public synchronized void c(h hVar, Key key) {
        this.f6255a.d(key, hVar);
    }

    @Override // com.bumptech.glide.load.engine.EngineResource.ResourceListener
    public void d(Key key, EngineResource engineResource) {
        this.f6262h.d(key);
        if (engineResource.f()) {
            this.f6257c.c(key, engineResource);
        } else {
            this.f6259e.a(engineResource, false);
        }
    }

    public d f(com.bumptech.glide.c cVar, Object obj, Key key, int i6, int i7, Class cls, Class cls2, com.bumptech.glide.e eVar, f fVar, Map map, boolean z6, boolean z7, com.bumptech.glide.load.e eVar2, boolean z8, boolean z9, boolean z10, boolean z11, ResourceCallback resourceCallback, Executor executor) {
        long b7 = f6254i ? a1.f.b() : 0L;
        i a7 = this.f6256b.a(obj, key, i6, i7, map, cls, cls2, eVar2);
        synchronized (this) {
            try {
                EngineResource i8 = i(a7, z8, b7);
                if (i8 == null) {
                    return l(cVar, obj, key, i6, i7, cls, cls2, eVar, fVar, map, z6, z7, eVar2, z8, z9, z10, z11, resourceCallback, executor, a7, b7);
                }
                resourceCallback.c(i8, com.bumptech.glide.load.a.MEMORY_CACHE, false);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void k(Resource resource) {
        if (resource instanceof EngineResource) {
            ((EngineResource) resource).g();
            return;
        }
        throw new IllegalArgumentException("Cannot release anything but an EngineResource");
    }

    g(MemoryCache memoryCache, DiskCache.Factory factory, GlideExecutor glideExecutor, GlideExecutor glideExecutor2, GlideExecutor glideExecutor3, GlideExecutor glideExecutor4, l lVar, j jVar, ActiveResources activeResources, b bVar, a aVar, q qVar, boolean z6) {
        this.f6257c = memoryCache;
        c cVar = new c(factory);
        this.f6260f = cVar;
        ActiveResources activeResources2 = activeResources == null ? new ActiveResources(z6) : activeResources;
        this.f6262h = activeResources2;
        activeResources2.f(this);
        this.f6256b = jVar == null ? new j() : jVar;
        this.f6255a = lVar == null ? new l() : lVar;
        this.f6258d = bVar == null ? new b(glideExecutor, glideExecutor2, glideExecutor3, glideExecutor4, this, this) : bVar;
        this.f6261g = aVar == null ? new a(cVar) : aVar;
        this.f6259e = qVar == null ? new q() : qVar;
        memoryCache.e(this);
    }
}
