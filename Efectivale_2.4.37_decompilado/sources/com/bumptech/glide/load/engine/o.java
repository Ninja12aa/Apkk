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
public class o implements DataFetcherGenerator, DataFetcher.DataCallback {

    /* renamed from: b, reason: collision with root package name */
    private final DataFetcherGenerator.FetcherReadyCallback f6339b;

    /* renamed from: e, reason: collision with root package name */
    private final e f6340e;

    /* renamed from: f, reason: collision with root package name */
    private int f6341f;

    /* renamed from: g, reason: collision with root package name */
    private int f6342g = -1;

    /* renamed from: h, reason: collision with root package name */
    private Key f6343h;

    /* renamed from: i, reason: collision with root package name */
    private List f6344i;

    /* renamed from: j, reason: collision with root package name */
    private int f6345j;

    /* renamed from: k, reason: collision with root package name */
    private volatile ModelLoader.a f6346k;

    /* renamed from: l, reason: collision with root package name */
    private File f6347l;

    /* renamed from: m, reason: collision with root package name */
    private p f6348m;

    /* JADX INFO: Access modifiers changed from: package-private */
    public o(e eVar, DataFetcherGenerator.FetcherReadyCallback fetcherReadyCallback) {
        this.f6340e = eVar;
        this.f6339b = fetcherReadyCallback;
    }

    private boolean a() {
        if (this.f6345j < this.f6344i.size()) {
            return true;
        }
        return false;
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator
    public boolean b() {
        b1.a.a("ResourceCacheGenerator.startNext");
        try {
            List c7 = this.f6340e.c();
            boolean z6 = false;
            if (c7.isEmpty()) {
                b1.a.e();
                return false;
            }
            List m6 = this.f6340e.m();
            if (m6.isEmpty()) {
                if (File.class.equals(this.f6340e.r())) {
                    b1.a.e();
                    return false;
                }
                throw new IllegalStateException("Failed to find any load path from " + this.f6340e.i() + " to " + this.f6340e.r());
            }
            while (true) {
                if (this.f6344i != null && a()) {
                    this.f6346k = null;
                    while (!z6 && a()) {
                        List list = this.f6344i;
                        int i6 = this.f6345j;
                        this.f6345j = i6 + 1;
                        this.f6346k = ((ModelLoader) list.get(i6)).b(this.f6347l, this.f6340e.t(), this.f6340e.f(), this.f6340e.k());
                        if (this.f6346k != null && this.f6340e.u(this.f6346k.f6407c.a())) {
                            this.f6346k.f6407c.e(this.f6340e.l(), this);
                            z6 = true;
                        }
                    }
                    b1.a.e();
                    return z6;
                }
                int i7 = this.f6342g + 1;
                this.f6342g = i7;
                if (i7 >= m6.size()) {
                    int i8 = this.f6341f + 1;
                    this.f6341f = i8;
                    if (i8 >= c7.size()) {
                        b1.a.e();
                        return false;
                    }
                    this.f6342g = 0;
                }
                Key key = (Key) c7.get(this.f6341f);
                Class cls = (Class) m6.get(this.f6342g);
                this.f6348m = new p(this.f6340e.b(), key, this.f6340e.p(), this.f6340e.t(), this.f6340e.f(), this.f6340e.s(cls), cls, this.f6340e.k());
                File b7 = this.f6340e.d().b(this.f6348m);
                this.f6347l = b7;
                if (b7 != null) {
                    this.f6343h = key;
                    this.f6344i = this.f6340e.j(b7);
                    this.f6345j = 0;
                }
            }
        } catch (Throwable th) {
            b1.a.e();
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.data.DataFetcher.DataCallback
    public void c(Exception exc) {
        this.f6339b.a(this.f6348m, exc, this.f6346k.f6407c, com.bumptech.glide.load.a.RESOURCE_DISK_CACHE);
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator
    public void cancel() {
        ModelLoader.a aVar = this.f6346k;
        if (aVar != null) {
            aVar.f6407c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.DataFetcher.DataCallback
    public void f(Object obj) {
        this.f6339b.d(this.f6343h, obj, this.f6346k.f6407c, com.bumptech.glide.load.a.RESOURCE_DISK_CACHE, this.f6348m);
    }
}
