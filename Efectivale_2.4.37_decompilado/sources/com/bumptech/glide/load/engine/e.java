package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.data.DataRewinder;
import com.bumptech.glide.load.engine.DecodeJob;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.load.engine.cache.DiskCache;
import com.bumptech.glide.load.model.ModelLoader;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    private final List f6209a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    private final List f6210b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    private com.bumptech.glide.c f6211c;

    /* renamed from: d, reason: collision with root package name */
    private Object f6212d;

    /* renamed from: e, reason: collision with root package name */
    private int f6213e;

    /* renamed from: f, reason: collision with root package name */
    private int f6214f;

    /* renamed from: g, reason: collision with root package name */
    private Class f6215g;

    /* renamed from: h, reason: collision with root package name */
    private DecodeJob.DiskCacheProvider f6216h;

    /* renamed from: i, reason: collision with root package name */
    private com.bumptech.glide.load.e f6217i;

    /* renamed from: j, reason: collision with root package name */
    private Map f6218j;

    /* renamed from: k, reason: collision with root package name */
    private Class f6219k;

    /* renamed from: l, reason: collision with root package name */
    private boolean f6220l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f6221m;

    /* renamed from: n, reason: collision with root package name */
    private Key f6222n;

    /* renamed from: o, reason: collision with root package name */
    private com.bumptech.glide.e f6223o;

    /* renamed from: p, reason: collision with root package name */
    private f f6224p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f6225q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f6226r;

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        this.f6211c = null;
        this.f6212d = null;
        this.f6222n = null;
        this.f6215g = null;
        this.f6219k = null;
        this.f6217i = null;
        this.f6223o = null;
        this.f6218j = null;
        this.f6224p = null;
        this.f6209a.clear();
        this.f6220l = false;
        this.f6210b.clear();
        this.f6221m = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ArrayPool b() {
        return this.f6211c.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List c() {
        if (!this.f6221m) {
            this.f6221m = true;
            this.f6210b.clear();
            List g6 = g();
            int size = g6.size();
            for (int i6 = 0; i6 < size; i6++) {
                ModelLoader.a aVar = (ModelLoader.a) g6.get(i6);
                if (!this.f6210b.contains(aVar.f6405a)) {
                    this.f6210b.add(aVar.f6405a);
                }
                for (int i7 = 0; i7 < aVar.f6406b.size(); i7++) {
                    if (!this.f6210b.contains(aVar.f6406b.get(i7))) {
                        this.f6210b.add((Key) aVar.f6406b.get(i7));
                    }
                }
            }
        }
        return this.f6210b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DiskCache d() {
        return this.f6216h.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f e() {
        return this.f6224p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int f() {
        return this.f6214f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List g() {
        if (!this.f6220l) {
            this.f6220l = true;
            this.f6209a.clear();
            List i6 = this.f6211c.i().i(this.f6212d);
            int size = i6.size();
            for (int i7 = 0; i7 < size; i7++) {
                ModelLoader.a b7 = ((ModelLoader) i6.get(i7)).b(this.f6212d, this.f6213e, this.f6214f, this.f6217i);
                if (b7 != null) {
                    this.f6209a.add(b7);
                }
            }
        }
        return this.f6209a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public m h(Class cls) {
        return this.f6211c.i().h(cls, this.f6215g, this.f6219k);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Class i() {
        return this.f6212d.getClass();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List j(File file) {
        return this.f6211c.i().i(file);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.bumptech.glide.load.e k() {
        return this.f6217i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public com.bumptech.glide.e l() {
        return this.f6223o;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List m() {
        return this.f6211c.i().j(this.f6212d.getClass(), this.f6215g, this.f6219k);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public ResourceEncoder n(Resource resource) {
        return this.f6211c.i().k(resource);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DataRewinder o(Object obj) {
        return this.f6211c.i().l(obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Key p() {
        return this.f6222n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Encoder q(Object obj) {
        return this.f6211c.i().m(obj);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Class r() {
        return this.f6219k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Transformation s(Class cls) {
        Transformation transformation = (Transformation) this.f6218j.get(cls);
        if (transformation == null) {
            Iterator it = this.f6218j.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    transformation = (Transformation) entry.getValue();
                    break;
                }
            }
        }
        if (transformation == null) {
            if (this.f6218j.isEmpty() && this.f6225q) {
                throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
            }
            return r0.e.c();
        }
        return transformation;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int t() {
        return this.f6213e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean u(Class cls) {
        if (h(cls) != null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void v(com.bumptech.glide.c cVar, Object obj, Key key, int i6, int i7, f fVar, Class cls, Class cls2, com.bumptech.glide.e eVar, com.bumptech.glide.load.e eVar2, Map map, boolean z6, boolean z7, DecodeJob.DiskCacheProvider diskCacheProvider) {
        this.f6211c = cVar;
        this.f6212d = obj;
        this.f6222n = key;
        this.f6213e = i6;
        this.f6214f = i7;
        this.f6224p = fVar;
        this.f6215g = cls;
        this.f6216h = diskCacheProvider;
        this.f6219k = cls2;
        this.f6223o = eVar;
        this.f6217i = eVar2;
        this.f6218j = map;
        this.f6225q = z6;
        this.f6226r = z7;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean w(Resource resource) {
        return this.f6211c.i().n(resource);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean x() {
        return this.f6226r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean y(Key key) {
        List g6 = g();
        int size = g6.size();
        for (int i6 = 0; i6 < size; i6++) {
            if (((ModelLoader.a) g6.get(i6)).f6405a.equals(key)) {
                return true;
            }
        }
        return false;
    }
}
