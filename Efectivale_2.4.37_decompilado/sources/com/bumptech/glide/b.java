package com.bumptech.glide;

import android.content.Context;
import com.bumptech.glide.Glide;
import com.bumptech.glide.GlideExperiments;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.engine.bitmap_recycle.LruBitmapPool;
import com.bumptech.glide.load.engine.cache.DiskCache;
import com.bumptech.glide.load.engine.cache.MemoryCache;
import com.bumptech.glide.load.engine.cache.MemorySizeCalculator;
import com.bumptech.glide.load.engine.executor.GlideExecutor;
import com.bumptech.glide.manager.ConnectivityMonitorFactory;
import com.bumptech.glide.manager.RequestManagerRetriever;
import j$.util.DesugarCollections;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: c, reason: collision with root package name */
    private com.bumptech.glide.load.engine.g f5846c;

    /* renamed from: d, reason: collision with root package name */
    private BitmapPool f5847d;

    /* renamed from: e, reason: collision with root package name */
    private ArrayPool f5848e;

    /* renamed from: f, reason: collision with root package name */
    private MemoryCache f5849f;

    /* renamed from: g, reason: collision with root package name */
    private GlideExecutor f5850g;

    /* renamed from: h, reason: collision with root package name */
    private GlideExecutor f5851h;

    /* renamed from: i, reason: collision with root package name */
    private DiskCache.Factory f5852i;

    /* renamed from: j, reason: collision with root package name */
    private MemorySizeCalculator f5853j;

    /* renamed from: k, reason: collision with root package name */
    private ConnectivityMonitorFactory f5854k;

    /* renamed from: n, reason: collision with root package name */
    private RequestManagerRetriever.RequestManagerFactory f5857n;

    /* renamed from: o, reason: collision with root package name */
    private GlideExecutor f5858o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f5859p;

    /* renamed from: q, reason: collision with root package name */
    private List f5860q;

    /* renamed from: a, reason: collision with root package name */
    private final Map f5844a = new k.a();

    /* renamed from: b, reason: collision with root package name */
    private final GlideExperiments.a f5845b = new GlideExperiments.a();

    /* renamed from: l, reason: collision with root package name */
    private int f5855l = 4;

    /* renamed from: m, reason: collision with root package name */
    private Glide.RequestOptionsFactory f5856m = new a();

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements Glide.RequestOptionsFactory {
        a() {
        }

        @Override // com.bumptech.glide.Glide.RequestOptionsFactory
        public x0.b build() {
            return new x0.b();
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: com.bumptech.glide.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    static final class C0074b implements GlideExperiments.Experiment {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class c implements GlideExperiments.Experiment {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class d implements GlideExperiments.Experiment {
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class e implements GlideExperiments.Experiment {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Glide a(Context context, List list, com.bumptech.glide.module.a aVar) {
        if (this.f5850g == null) {
            this.f5850g = GlideExecutor.W();
        }
        if (this.f5851h == null) {
            this.f5851h = GlideExecutor.R();
        }
        if (this.f5858o == null) {
            this.f5858o = GlideExecutor.y();
        }
        if (this.f5853j == null) {
            this.f5853j = new MemorySizeCalculator.a(context).a();
        }
        if (this.f5854k == null) {
            this.f5854k = new com.bumptech.glide.manager.c();
        }
        if (this.f5847d == null) {
            int b7 = this.f5853j.b();
            if (b7 > 0) {
                this.f5847d = new LruBitmapPool(b7);
            } else {
                this.f5847d = new com.bumptech.glide.load.engine.bitmap_recycle.b();
            }
        }
        if (this.f5848e == null) {
            this.f5848e = new com.bumptech.glide.load.engine.bitmap_recycle.f(this.f5853j.a());
        }
        if (this.f5849f == null) {
            this.f5849f = new com.bumptech.glide.load.engine.cache.e(this.f5853j.d());
        }
        if (this.f5852i == null) {
            this.f5852i = new com.bumptech.glide.load.engine.cache.d(context);
        }
        if (this.f5846c == null) {
            this.f5846c = new com.bumptech.glide.load.engine.g(this.f5849f, this.f5852i, this.f5851h, this.f5850g, GlideExecutor.b0(), this.f5858o, this.f5859p);
        }
        List list2 = this.f5860q;
        if (list2 == null) {
            this.f5860q = Collections.EMPTY_LIST;
        } else {
            this.f5860q = DesugarCollections.unmodifiableList(list2);
        }
        return new Glide(context, this.f5846c, this.f5849f, this.f5847d, this.f5848e, new RequestManagerRetriever(this.f5857n), this.f5854k, this.f5855l, this.f5856m, this.f5844a, this.f5860q, list, aVar, this.f5845b.b());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(RequestManagerRetriever.RequestManagerFactory requestManagerFactory) {
        this.f5857n = requestManagerFactory;
    }
}
