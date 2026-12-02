package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.engine.DataFetcherGenerator;
import com.bumptech.glide.load.model.ModelLoader;
import java.io.File;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class b implements DataFetcherGenerator, DataFetcher.DataCallback {

    /* renamed from: b, reason: collision with root package name */
    private final List f6122b;

    /* renamed from: e, reason: collision with root package name */
    private final e f6123e;

    /* renamed from: f, reason: collision with root package name */
    private final DataFetcherGenerator.FetcherReadyCallback f6124f;

    /* renamed from: g, reason: collision with root package name */
    private int f6125g;

    /* renamed from: h, reason: collision with root package name */
    private Key f6126h;

    /* renamed from: i, reason: collision with root package name */
    private List f6127i;

    /* renamed from: j, reason: collision with root package name */
    private int f6128j;

    /* renamed from: k, reason: collision with root package name */
    private volatile ModelLoader.a f6129k;

    /* renamed from: l, reason: collision with root package name */
    private File f6130l;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(e eVar, DataFetcherGenerator.FetcherReadyCallback fetcherReadyCallback) {
        this(eVar.c(), eVar, fetcherReadyCallback);
    }

    private boolean a() {
        if (this.f6128j < this.f6127i.size()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0015, code lost:
    
        if (r2 != false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001b, code lost:
    
        if (a() == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x001d, code lost:
    
        r0 = r7.f6127i;
        r3 = r7.f6128j;
        r7.f6128j = r3 + 1;
        r7.f6129k = ((com.bumptech.glide.load.model.ModelLoader) r0.get(r3)).b(r7.f6130l, r7.f6123e.t(), r7.f6123e.f(), r7.f6123e.k());
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0047, code lost:
    
        if (r7.f6129k == null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0057, code lost:
    
        if (r7.f6123e.u(r7.f6129k.f6407c.a()) == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0059, code lost:
    
        r7.f6129k.f6407c.e(r7.f6123e.l(), r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0066, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006d, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0012, code lost:
    
        r7.f6129k = null;
     */
    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean b() {
        b1.a.a("DataCacheGenerator.startNext");
        while (true) {
            try {
                boolean z6 = false;
                if (this.f6127i != null && a()) {
                    break;
                }
                int i6 = this.f6125g + 1;
                this.f6125g = i6;
                if (i6 >= this.f6122b.size()) {
                    return false;
                }
                Key key = (Key) this.f6122b.get(this.f6125g);
                File b7 = this.f6123e.d().b(new c(key, this.f6123e.p()));
                this.f6130l = b7;
                if (b7 != null) {
                    this.f6126h = key;
                    this.f6127i = this.f6123e.j(b7);
                    this.f6128j = 0;
                }
            } finally {
                b1.a.e();
            }
        }
    }

    @Override // com.bumptech.glide.load.data.DataFetcher.DataCallback
    public void c(Exception exc) {
        this.f6124f.a(this.f6126h, exc, this.f6129k.f6407c, com.bumptech.glide.load.a.DATA_DISK_CACHE);
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator
    public void cancel() {
        ModelLoader.a aVar = this.f6129k;
        if (aVar != null) {
            aVar.f6407c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.DataFetcher.DataCallback
    public void f(Object obj) {
        this.f6124f.d(this.f6126h, obj, this.f6129k.f6407c, com.bumptech.glide.load.a.DATA_DISK_CACHE, this.f6126h);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(List list, e eVar, DataFetcherGenerator.FetcherReadyCallback fetcherReadyCallback) {
        this.f6125g = -1;
        this.f6122b = list;
        this.f6123e = eVar;
        this.f6124f = fetcherReadyCallback;
    }
}
