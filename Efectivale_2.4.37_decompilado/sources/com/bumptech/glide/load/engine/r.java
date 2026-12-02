package com.bumptech.glide.load.engine;

import android.util.Log;
import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.data.DataRewinder;
import com.bumptech.glide.load.engine.DataFetcherGenerator;
import com.bumptech.glide.load.engine.cache.DiskCache;
import com.bumptech.glide.load.model.ModelLoader;
import j$.util.Objects;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class r implements DataFetcherGenerator, DataFetcherGenerator.FetcherReadyCallback {

    /* renamed from: b, reason: collision with root package name */
    private final e f6360b;

    /* renamed from: e, reason: collision with root package name */
    private final DataFetcherGenerator.FetcherReadyCallback f6361e;

    /* renamed from: f, reason: collision with root package name */
    private volatile int f6362f;

    /* renamed from: g, reason: collision with root package name */
    private volatile b f6363g;

    /* renamed from: h, reason: collision with root package name */
    private volatile Object f6364h;

    /* renamed from: i, reason: collision with root package name */
    private volatile ModelLoader.a f6365i;

    /* renamed from: j, reason: collision with root package name */
    private volatile c f6366j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a implements DataFetcher.DataCallback {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ModelLoader.a f6367b;

        a(ModelLoader.a aVar) {
            this.f6367b = aVar;
        }

        @Override // com.bumptech.glide.load.data.DataFetcher.DataCallback
        public void c(Exception exc) {
            if (r.this.g(this.f6367b)) {
                r.this.i(this.f6367b, exc);
            }
        }

        @Override // com.bumptech.glide.load.data.DataFetcher.DataCallback
        public void f(Object obj) {
            if (r.this.g(this.f6367b)) {
                r.this.h(this.f6367b, obj);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public r(e eVar, DataFetcherGenerator.FetcherReadyCallback fetcherReadyCallback) {
        this.f6360b = eVar;
        this.f6361e = fetcherReadyCallback;
    }

    private boolean e(Object obj) {
        Throwable th;
        long b7 = a1.f.b();
        boolean z6 = false;
        try {
            DataRewinder o6 = this.f6360b.o(obj);
            Object a7 = o6.a();
            Encoder q6 = this.f6360b.q(a7);
            d dVar = new d(q6, a7, this.f6360b.k());
            c cVar = new c(this.f6365i.f6405a, this.f6360b.p());
            DiskCache d6 = this.f6360b.d();
            d6.a(cVar, dVar);
            if (Log.isLoggable("SourceGenerator", 2)) {
                cVar.toString();
                Objects.toString(obj);
                Objects.toString(q6);
                a1.f.a(b7);
            }
            if (d6.b(cVar) != null) {
                this.f6366j = cVar;
                this.f6363g = new b(Collections.singletonList(this.f6365i.f6405a), this.f6360b, this);
                this.f6365i.f6407c.b();
                return true;
            }
            if (Log.isLoggable("SourceGenerator", 3)) {
                Objects.toString(this.f6366j);
                Objects.toString(obj);
            }
            try {
                this.f6361e.d(this.f6365i.f6405a, o6.a(), this.f6365i.f6407c, this.f6365i.f6407c.d(), this.f6365i.f6405a);
                return false;
            } catch (Throwable th2) {
                th = th2;
                z6 = true;
                if (!z6) {
                    this.f6365i.f6407c.b();
                    throw th;
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private boolean f() {
        if (this.f6362f < this.f6360b.g().size()) {
            return true;
        }
        return false;
    }

    private void j(ModelLoader.a aVar) {
        this.f6365i.f6407c.e(this.f6360b.l(), new a(aVar));
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator.FetcherReadyCallback
    public void a(Key key, Exception exc, DataFetcher dataFetcher, com.bumptech.glide.load.a aVar) {
        this.f6361e.a(key, exc, dataFetcher, this.f6365i.f6407c.d());
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator
    public boolean b() {
        if (this.f6364h != null) {
            Object obj = this.f6364h;
            this.f6364h = null;
            try {
                if (!e(obj)) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        if (this.f6363g != null && this.f6363g.b()) {
            return true;
        }
        this.f6363g = null;
        this.f6365i = null;
        boolean z6 = false;
        while (!z6 && f()) {
            List g6 = this.f6360b.g();
            int i6 = this.f6362f;
            this.f6362f = i6 + 1;
            this.f6365i = (ModelLoader.a) g6.get(i6);
            if (this.f6365i != null && (this.f6360b.e().c(this.f6365i.f6407c.d()) || this.f6360b.u(this.f6365i.f6407c.a()))) {
                j(this.f6365i);
                z6 = true;
            }
        }
        return z6;
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator.FetcherReadyCallback
    public void c() {
        throw new UnsupportedOperationException();
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator
    public void cancel() {
        ModelLoader.a aVar = this.f6365i;
        if (aVar != null) {
            aVar.f6407c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator.FetcherReadyCallback
    public void d(Key key, Object obj, DataFetcher dataFetcher, com.bumptech.glide.load.a aVar, Key key2) {
        this.f6361e.d(key, obj, dataFetcher, this.f6365i.f6407c.d(), key);
    }

    boolean g(ModelLoader.a aVar) {
        ModelLoader.a aVar2 = this.f6365i;
        if (aVar2 != null && aVar2 == aVar) {
            return true;
        }
        return false;
    }

    void h(ModelLoader.a aVar, Object obj) {
        f e6 = this.f6360b.e();
        if (obj != null && e6.c(aVar.f6407c.d())) {
            this.f6364h = obj;
            this.f6361e.c();
        } else {
            DataFetcherGenerator.FetcherReadyCallback fetcherReadyCallback = this.f6361e;
            Key key = aVar.f6405a;
            DataFetcher dataFetcher = aVar.f6407c;
            fetcherReadyCallback.d(key, obj, dataFetcher, dataFetcher.d(), this.f6366j);
        }
    }

    void i(ModelLoader.a aVar, Exception exc) {
        DataFetcherGenerator.FetcherReadyCallback fetcherReadyCallback = this.f6361e;
        c cVar = this.f6366j;
        DataFetcher dataFetcher = aVar.f6407c;
        fetcherReadyCallback.a(cVar, exc, dataFetcher, dataFetcher.d());
    }
}
