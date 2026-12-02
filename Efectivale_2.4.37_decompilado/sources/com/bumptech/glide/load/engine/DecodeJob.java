package com.bumptech.glide.load.engine;

import android.os.Build;
import android.os.Process;
import android.util.Log;
import androidx.core.util.Pools$Pool;
import com.bumptech.glide.GlideExperiments;
import com.bumptech.glide.b;
import com.bumptech.glide.g;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.Option;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.data.DataRewinder;
import com.bumptech.glide.load.engine.DataFetcherGenerator;
import com.bumptech.glide.load.engine.DecodePath;
import com.bumptech.glide.load.engine.cache.DiskCache;
import com.bumptech.glide.load.resource.bitmap.Downsampler;
import com.bumptech.glide.util.pool.FactoryPools;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class DecodeJob implements DataFetcherGenerator.FetcherReadyCallback, Runnable, Comparable, FactoryPools.Poolable {
    public static final Option L = Option.e("glide_thread_priority_override");
    private Supplier A;
    private Thread B;
    private Key C;
    private Key D;
    private Object E;
    private com.bumptech.glide.load.a F;
    private DataFetcher G;
    private volatile DataFetcherGenerator H;
    private volatile boolean I;
    private volatile boolean J;
    private boolean K;

    /* renamed from: g, reason: collision with root package name */
    private final DiskCacheProvider f6068g;

    /* renamed from: h, reason: collision with root package name */
    private final Pools$Pool f6069h;

    /* renamed from: k, reason: collision with root package name */
    private com.bumptech.glide.c f6072k;

    /* renamed from: l, reason: collision with root package name */
    private Key f6073l;

    /* renamed from: m, reason: collision with root package name */
    private com.bumptech.glide.e f6074m;

    /* renamed from: n, reason: collision with root package name */
    private i f6075n;

    /* renamed from: o, reason: collision with root package name */
    private int f6076o;

    /* renamed from: p, reason: collision with root package name */
    private int f6077p;

    /* renamed from: q, reason: collision with root package name */
    private com.bumptech.glide.load.engine.f f6078q;

    /* renamed from: r, reason: collision with root package name */
    private com.bumptech.glide.load.e f6079r;

    /* renamed from: s, reason: collision with root package name */
    private Callback f6080s;

    /* renamed from: t, reason: collision with root package name */
    private int f6081t;

    /* renamed from: u, reason: collision with root package name */
    private f f6082u;

    /* renamed from: v, reason: collision with root package name */
    private e f6083v;

    /* renamed from: w, reason: collision with root package name */
    private long f6084w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f6085x;

    /* renamed from: y, reason: collision with root package name */
    private Object f6086y;

    /* renamed from: z, reason: collision with root package name */
    private GlideExperiments f6087z;

    /* renamed from: b, reason: collision with root package name */
    private final com.bumptech.glide.load.engine.e f6065b = new com.bumptech.glide.load.engine.e();

    /* renamed from: e, reason: collision with root package name */
    private final List f6066e = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    private final com.bumptech.glide.util.pool.a f6067f = com.bumptech.glide.util.pool.a.a();

    /* renamed from: i, reason: collision with root package name */
    private final c f6070i = new c();

    /* renamed from: j, reason: collision with root package name */
    private final d f6071j = new d();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface Callback<R> {
        void a(k kVar);

        void c(Resource resource, com.bumptech.glide.load.a aVar, boolean z6);

        void d(DecodeJob decodeJob);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface DiskCacheProvider {
        DiskCache a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f6088a;

        /* renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f6089b;

        /* renamed from: c, reason: collision with root package name */
        static final /* synthetic */ int[] f6090c;

        static {
            int[] iArr = new int[com.bumptech.glide.load.c.values().length];
            f6090c = iArr;
            try {
                iArr[com.bumptech.glide.load.c.SOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f6090c[com.bumptech.glide.load.c.TRANSFORMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[f.values().length];
            f6089b = iArr2;
            try {
                iArr2[f.RESOURCE_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f6089b[f.DATA_CACHE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f6089b[f.SOURCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f6089b[f.FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f6089b[f.INITIALIZE.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr3 = new int[e.values().length];
            f6088a = iArr3;
            try {
                iArr3[e.INITIALIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f6088a[e.SWITCH_TO_SOURCE_SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f6088a[e.DECODE_DATA.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public final class b implements DecodePath.DecodeCallback {

        /* renamed from: a, reason: collision with root package name */
        private final com.bumptech.glide.load.a f6091a;

        b(com.bumptech.glide.load.a aVar) {
            this.f6091a = aVar;
        }

        @Override // com.bumptech.glide.load.engine.DecodePath.DecodeCallback
        public Resource a(Resource resource) {
            return DecodeJob.this.v(this.f6091a, resource);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a, reason: collision with root package name */
        private Key f6093a;

        /* renamed from: b, reason: collision with root package name */
        private ResourceEncoder f6094b;

        /* renamed from: c, reason: collision with root package name */
        private n f6095c;

        c() {
        }

        void a() {
            this.f6093a = null;
            this.f6094b = null;
            this.f6095c = null;
        }

        void b(DiskCacheProvider diskCacheProvider, com.bumptech.glide.load.e eVar) {
            b1.a.a("DecodeJob.encode");
            try {
                diskCacheProvider.a().a(this.f6093a, new com.bumptech.glide.load.engine.d(this.f6094b, this.f6095c, eVar));
            } finally {
                this.f6095c.h();
                b1.a.e();
            }
        }

        boolean c() {
            if (this.f6095c != null) {
                return true;
            }
            return false;
        }

        void d(Key key, ResourceEncoder resourceEncoder, n nVar) {
            this.f6093a = key;
            this.f6094b = resourceEncoder;
            this.f6095c = nVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a, reason: collision with root package name */
        private boolean f6096a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f6097b;

        /* renamed from: c, reason: collision with root package name */
        private boolean f6098c;

        d() {
        }

        private boolean a(boolean z6) {
            if ((this.f6098c || z6 || this.f6097b) && this.f6096a) {
                return true;
            }
            return false;
        }

        synchronized boolean b() {
            this.f6097b = true;
            return a(false);
        }

        synchronized boolean c() {
            this.f6098c = true;
            return a(false);
        }

        synchronized boolean d(boolean z6) {
            this.f6096a = true;
            return a(z6);
        }

        synchronized void e() {
            this.f6097b = false;
            this.f6096a = false;
            this.f6098c = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public enum e {
        INITIALIZE,
        SWITCH_TO_SOURCE_SERVICE,
        DECODE_DATA
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public enum f {
        INITIALIZE,
        RESOURCE_CACHE,
        DATA_CACHE,
        SOURCE,
        ENCODE,
        FINISHED
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DecodeJob(DiskCacheProvider diskCacheProvider, Pools$Pool pools$Pool) {
        this.f6068g = diskCacheProvider;
        this.f6069h = pools$Pool;
    }

    private void A() {
        this.B = Thread.currentThread();
        this.f6084w = a1.f.b();
        boolean z6 = false;
        while (!this.J && this.H != null && !(z6 = this.H.b())) {
            this.f6082u = k(this.f6082u);
            this.H = j();
            if (this.f6082u == f.SOURCE) {
                y(e.SWITCH_TO_SOURCE_SERVICE);
                return;
            }
        }
        if ((this.f6082u == f.FINISHED || this.J) && !z6) {
            s();
        }
    }

    private Resource B(Object obj, com.bumptech.glide.load.a aVar, m mVar) {
        com.bumptech.glide.load.e l6 = l(aVar);
        DataRewinder l7 = this.f6072k.i().l(obj);
        try {
            return mVar.a(l7, l6, this.f6076o, this.f6077p, new b(aVar));
        } finally {
            l7.b();
        }
    }

    private void C() {
        int i6 = a.f6088a[this.f6083v.ordinal()];
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 == 3) {
                    i();
                    return;
                }
                throw new IllegalStateException("Unrecognized run reason: " + this.f6083v);
            }
            A();
            return;
        }
        this.f6082u = k(f.INITIALIZE);
        this.H = j();
        A();
    }

    private void D() {
        Throwable th;
        this.f6067f.c();
        if (this.I) {
            if (this.f6066e.isEmpty()) {
                th = null;
            } else {
                List list = this.f6066e;
                th = (Throwable) list.get(list.size() - 1);
            }
            throw new IllegalStateException("Already notified", th);
        }
        this.I = true;
    }

    private Resource g(DataFetcher dataFetcher, Object obj, com.bumptech.glide.load.a aVar) {
        if (obj == null) {
            dataFetcher.b();
            return null;
        }
        try {
            long b7 = a1.f.b();
            Resource h6 = h(obj, aVar);
            if (Log.isLoggable("DecodeJob", 2)) {
                o("Decoded result " + h6, b7);
            }
            return h6;
        } finally {
            dataFetcher.b();
        }
    }

    private Resource h(Object obj, com.bumptech.glide.load.a aVar) {
        return B(obj, aVar, this.f6065b.h(obj.getClass()));
    }

    private void i() {
        Supplier supplier;
        if (Log.isLoggable("DecodeJob", 2)) {
            p("Retrieved data", this.f6084w, "data: " + this.E + ", cache key: " + this.C + ", fetcher: " + this.G);
        }
        Resource resource = null;
        if (this.f6087z.a(b.d.class) && (supplier = this.A) != null && supplier.get() != null) {
            try {
                Process.setThreadPriority(Process.myTid(), ((Integer) this.A.get()).intValue());
            } catch (IllegalArgumentException | SecurityException unused) {
                this.A = null;
            }
        }
        try {
            resource = g(this.G, this.E, this.F);
        } catch (k e6) {
            e6.i(this.D, this.F);
            this.f6066e.add(e6);
        }
        if (resource != null) {
            r(resource, this.F, this.K);
        } else {
            A();
        }
    }

    private DataFetcherGenerator j() {
        int i6 = a.f6089b[this.f6082u.ordinal()];
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    if (i6 == 4) {
                        return null;
                    }
                    throw new IllegalStateException("Unrecognized stage: " + this.f6082u);
                }
                return new r(this.f6065b, this);
            }
            return new com.bumptech.glide.load.engine.b(this.f6065b, this);
        }
        return new o(this.f6065b, this);
    }

    private f k(f fVar) {
        int i6 = a.f6089b[fVar.ordinal()];
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3 && i6 != 4) {
                    if (i6 == 5) {
                        if (this.f6078q.b()) {
                            return f.RESOURCE_CACHE;
                        }
                        return k(f.RESOURCE_CACHE);
                    }
                    throw new IllegalArgumentException("Unrecognized stage: " + fVar);
                }
                return f.FINISHED;
            }
            if (this.f6085x) {
                return f.FINISHED;
            }
            return f.SOURCE;
        }
        if (this.f6078q.a()) {
            return f.DATA_CACHE;
        }
        return k(f.DATA_CACHE);
    }

    private com.bumptech.glide.load.e l(com.bumptech.glide.load.a aVar) {
        boolean z6;
        com.bumptech.glide.load.e eVar = this.f6079r;
        if (Build.VERSION.SDK_INT < 26) {
            return eVar;
        }
        if (aVar != com.bumptech.glide.load.a.RESOURCE_DISK_CACHE && !this.f6065b.x()) {
            z6 = false;
        } else {
            z6 = true;
        }
        Option option = Downsampler.f6491j;
        Boolean bool = (Boolean) eVar.c(option);
        if (bool != null && (!bool.booleanValue() || z6)) {
            return eVar;
        }
        com.bumptech.glide.load.e eVar2 = new com.bumptech.glide.load.e();
        eVar2.d(this.f6079r);
        eVar2.e(option, Boolean.valueOf(z6));
        return eVar2;
    }

    private int m() {
        return this.f6074m.ordinal();
    }

    private void o(String str, long j6) {
        p(str, j6, null);
    }

    private void p(String str, long j6, String str2) {
        a1.f.a(j6);
        Objects.toString(this.f6075n);
        if (str2 != null) {
            StringBuilder sb = new StringBuilder();
            sb.append(", ");
            sb.append(str2);
        }
        Thread.currentThread().getName();
    }

    private void q(Resource resource, com.bumptech.glide.load.a aVar, boolean z6) {
        if (this.f6087z.a(b.d.class)) {
            z();
        }
        D();
        this.f6080s.c(resource, aVar, z6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void r(Resource resource, com.bumptech.glide.load.a aVar, boolean z6) {
        n nVar;
        b1.a.a("DecodeJob.notifyEncodeAndRelease");
        try {
            if (resource instanceof Initializable) {
                ((Initializable) resource).a();
            }
            if (this.f6070i.c()) {
                resource = n.f(resource);
                nVar = resource;
            } else {
                nVar = 0;
            }
            q(resource, aVar, z6);
            this.f6082u = f.ENCODE;
            try {
                if (this.f6070i.c()) {
                    this.f6070i.b(this.f6068g, this.f6079r);
                }
                t();
                b1.a.e();
            } finally {
                if (nVar != 0) {
                    nVar.h();
                }
            }
        } catch (Throwable th) {
            b1.a.e();
            throw th;
        }
    }

    private void s() {
        if (this.f6087z.a(b.d.class)) {
            z();
        }
        D();
        this.f6080s.a(new k("Failed to load resource", new ArrayList(this.f6066e)));
        u();
    }

    private void t() {
        if (this.f6071j.b()) {
            x();
        }
    }

    private void u() {
        if (this.f6071j.c()) {
            x();
        }
    }

    private void x() {
        this.f6071j.e();
        this.f6070i.a();
        this.f6065b.a();
        this.I = false;
        this.f6072k = null;
        this.f6073l = null;
        this.f6079r = null;
        this.f6074m = null;
        this.f6075n = null;
        this.f6080s = null;
        this.f6082u = null;
        this.H = null;
        this.B = null;
        this.C = null;
        this.E = null;
        this.F = null;
        this.G = null;
        this.f6084w = 0L;
        this.J = false;
        this.f6086y = null;
        this.f6066e.clear();
        this.f6069h.a(this);
    }

    private void y(e eVar) {
        this.f6083v = eVar;
        this.f6080s.d(this);
    }

    private void z() {
        if (this.f6087z.a(b.d.class)) {
            Supplier supplier = this.A;
            if (supplier != null && supplier.get() != null) {
                try {
                    Process.setThreadPriority(Process.myTid(), 9);
                    return;
                } catch (IllegalArgumentException | SecurityException unused) {
                    this.A = null;
                    return;
                }
            }
            return;
        }
        throw new IllegalStateException("OverrideGlideThreadPriority experiment is not enabled.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean E() {
        f k6 = k(f.INITIALIZE);
        if (k6 != f.RESOURCE_CACHE && k6 != f.DATA_CACHE) {
            return false;
        }
        return true;
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator.FetcherReadyCallback
    public void a(Key key, Exception exc, DataFetcher dataFetcher, com.bumptech.glide.load.a aVar) {
        dataFetcher.b();
        k kVar = new k("Fetching data failed", exc);
        kVar.j(key, aVar, dataFetcher.a());
        this.f6066e.add(kVar);
        if (Thread.currentThread() != this.B) {
            y(e.SWITCH_TO_SOURCE_SERVICE);
        } else {
            A();
        }
    }

    public void b() {
        this.J = true;
        DataFetcherGenerator dataFetcherGenerator = this.H;
        if (dataFetcherGenerator != null) {
            dataFetcherGenerator.cancel();
        }
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator.FetcherReadyCallback
    public void c() {
        y(e.SWITCH_TO_SOURCE_SERVICE);
    }

    @Override // com.bumptech.glide.load.engine.DataFetcherGenerator.FetcherReadyCallback
    public void d(Key key, Object obj, DataFetcher dataFetcher, com.bumptech.glide.load.a aVar, Key key2) {
        this.C = key;
        this.E = obj;
        this.G = dataFetcher;
        this.F = aVar;
        this.D = key2;
        boolean z6 = false;
        if (key != this.f6065b.c().get(0)) {
            z6 = true;
        }
        this.K = z6;
        if (Thread.currentThread() != this.B) {
            y(e.DECODE_DATA);
            return;
        }
        b1.a.a("DecodeJob.decodeFromRetrievedData");
        try {
            i();
        } finally {
            b1.a.e();
        }
    }

    @Override // com.bumptech.glide.util.pool.FactoryPools.Poolable
    public com.bumptech.glide.util.pool.a e() {
        return this.f6067f;
    }

    @Override // java.lang.Comparable
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public int compareTo(DecodeJob decodeJob) {
        int m6 = m() - decodeJob.m();
        if (m6 == 0) {
            return this.f6081t - decodeJob.f6081t;
        }
        return m6;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DecodeJob n(com.bumptech.glide.c cVar, Object obj, i iVar, Key key, int i6, int i7, Class cls, Class cls2, com.bumptech.glide.e eVar, com.bumptech.glide.load.engine.f fVar, Map map, boolean z6, boolean z7, boolean z8, com.bumptech.glide.load.e eVar2, Callback callback, int i8) {
        this.f6065b.v(cVar, obj, key, i6, i7, fVar, cls, cls2, eVar, eVar2, map, z6, z7, this.f6068g);
        this.f6072k = cVar;
        this.f6073l = key;
        this.f6074m = eVar;
        this.f6075n = iVar;
        this.f6076o = i6;
        this.f6077p = i7;
        this.f6078q = fVar;
        this.f6085x = z8;
        this.f6079r = eVar2;
        this.f6080s = callback;
        this.f6081t = i8;
        this.f6083v = e.INITIALIZE;
        this.f6086y = obj;
        this.f6087z = cVar.g();
        this.A = (Supplier) eVar2.c(L);
        return this;
    }

    @Override // java.lang.Runnable
    public void run() {
        b1.a.c("DecodeJob#run(reason=%s, model=%s)", this.f6083v, this.f6086y);
        DataFetcher dataFetcher = this.G;
        try {
            try {
                if (this.J) {
                    s();
                    if (dataFetcher != null) {
                        dataFetcher.b();
                    }
                    b1.a.e();
                    return;
                }
                C();
                if (dataFetcher != null) {
                    dataFetcher.b();
                }
                b1.a.e();
            } catch (Throwable th) {
                if (dataFetcher != null) {
                    dataFetcher.b();
                }
                b1.a.e();
                throw th;
            }
        } catch (com.bumptech.glide.load.engine.a e6) {
            throw e6;
        } catch (Throwable th2) {
            if (Log.isLoggable("DecodeJob", 3)) {
                Objects.toString(this.f6082u);
            }
            if (this.f6082u != f.ENCODE) {
                this.f6066e.add(th2);
                s();
            }
            if (!this.J) {
                throw th2;
            }
            throw th2;
        }
    }

    Resource v(com.bumptech.glide.load.a aVar, Resource resource) {
        Resource resource2;
        Transformation transformation;
        com.bumptech.glide.load.c cVar;
        Key cVar2;
        Class<?> cls = resource.get().getClass();
        ResourceEncoder resourceEncoder = null;
        if (aVar != com.bumptech.glide.load.a.RESOURCE_DISK_CACHE) {
            Transformation s6 = this.f6065b.s(cls);
            transformation = s6;
            resource2 = s6.b(this.f6072k, resource, this.f6076o, this.f6077p);
        } else {
            resource2 = resource;
            transformation = null;
        }
        if (!resource.equals(resource2)) {
            resource.b();
        }
        if (this.f6065b.w(resource2)) {
            resourceEncoder = this.f6065b.n(resource2);
            cVar = resourceEncoder.b(this.f6079r);
        } else {
            cVar = com.bumptech.glide.load.c.NONE;
        }
        ResourceEncoder resourceEncoder2 = resourceEncoder;
        if (this.f6078q.d(!this.f6065b.y(this.C), aVar, cVar)) {
            if (resourceEncoder2 != null) {
                int i6 = a.f6090c[cVar.ordinal()];
                if (i6 != 1) {
                    if (i6 == 2) {
                        cVar2 = new p(this.f6065b.b(), this.C, this.f6073l, this.f6076o, this.f6077p, transformation, cls, this.f6079r);
                    } else {
                        throw new IllegalArgumentException("Unknown strategy: " + cVar);
                    }
                } else {
                    cVar2 = new com.bumptech.glide.load.engine.c(this.C, this.f6073l);
                }
                n f6 = n.f(resource2);
                this.f6070i.d(cVar2, resourceEncoder2, f6);
                return f6;
            }
            throw new g.d(resource2.get().getClass());
        }
        return resource2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void w(boolean z6) {
        if (this.f6071j.d(z6)) {
            x();
        }
    }
}
