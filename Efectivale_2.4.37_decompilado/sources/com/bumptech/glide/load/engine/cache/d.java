package com.bumptech.glide.load.engine.cache;

import android.content.Context;
import com.bumptech.glide.load.engine.cache.DiskLruCacheFactory;
import java.io.File;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class d extends DiskLruCacheFactory {

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements DiskLruCacheFactory.CacheDirectoryGetter {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f6198a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f6199b;

        a(Context context, String str) {
            this.f6198a = context;
            this.f6199b = str;
        }

        @Override // com.bumptech.glide.load.engine.cache.DiskLruCacheFactory.CacheDirectoryGetter
        public File a() {
            File cacheDir = this.f6198a.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            if (this.f6199b != null) {
                return new File(cacheDir, this.f6199b);
            }
            return cacheDir;
        }
    }

    public d(Context context) {
        this(context, "image_manager_disk_cache", 262144000L);
    }

    public d(Context context, String str, long j6) {
        super(new a(context, str), j6);
    }
}
