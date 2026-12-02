package com.bumptech.glide.load.engine.cache;

import a1.g;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.cache.MemoryCache;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class e extends g implements MemoryCache {

    /* renamed from: e, reason: collision with root package name */
    private MemoryCache.ResourceRemovedListener f6200e;

    public e(long j6) {
        super(j6);
    }

    @Override // com.bumptech.glide.load.engine.cache.MemoryCache
    public void a(int i6) {
        if (i6 >= 40) {
            b();
        } else {
            if (i6 < 20 && i6 != 15) {
                return;
            }
            m(h() / 2);
        }
    }

    @Override // com.bumptech.glide.load.engine.cache.MemoryCache
    public /* bridge */ /* synthetic */ Resource c(Key key, Resource resource) {
        return (Resource) super.k(key, resource);
    }

    @Override // com.bumptech.glide.load.engine.cache.MemoryCache
    public /* bridge */ /* synthetic */ Resource d(Key key) {
        return (Resource) super.l(key);
    }

    @Override // com.bumptech.glide.load.engine.cache.MemoryCache
    public void e(MemoryCache.ResourceRemovedListener resourceRemovedListener) {
        this.f6200e = resourceRemovedListener;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // a1.g
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public int i(Resource resource) {
        if (resource == null) {
            return super.i(null);
        }
        return resource.c();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // a1.g
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public void j(Key key, Resource resource) {
        MemoryCache.ResourceRemovedListener resourceRemovedListener = this.f6200e;
        if (resourceRemovedListener != null && resource != null) {
            resourceRemovedListener.a(resource);
        }
    }
}
