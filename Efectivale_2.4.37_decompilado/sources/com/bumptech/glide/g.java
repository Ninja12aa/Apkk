package com.bumptech.glide;

import androidx.core.util.Pools$Pool;
import com.bumptech.glide.load.Encoder;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.data.DataRewinder;
import com.bumptech.glide.load.engine.DecodePath;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.m;
import com.bumptech.glide.load.model.ModelLoaderFactory;
import com.bumptech.glide.load.resource.transcode.ResourceTranscoder;
import com.bumptech.glide.util.pool.FactoryPools;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private final com.bumptech.glide.load.model.g f5884a;

    /* renamed from: b, reason: collision with root package name */
    private final w0.a f5885b;

    /* renamed from: c, reason: collision with root package name */
    private final w0.e f5886c;

    /* renamed from: d, reason: collision with root package name */
    private final w0.f f5887d;

    /* renamed from: e, reason: collision with root package name */
    private final com.bumptech.glide.load.data.d f5888e;

    /* renamed from: f, reason: collision with root package name */
    private final v0.e f5889f;

    /* renamed from: g, reason: collision with root package name */
    private final w0.b f5890g;

    /* renamed from: h, reason: collision with root package name */
    private final w0.d f5891h = new w0.d();

    /* renamed from: i, reason: collision with root package name */
    private final w0.c f5892i = new w0.c();

    /* renamed from: j, reason: collision with root package name */
    private final Pools$Pool f5893j;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a extends RuntimeException {
        public a(String str) {
            super(str);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class b extends a {
        public b() {
            super("Failed to find image header parser.");
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class c extends a {
        public c(Object obj) {
            super("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }

        public c(Object obj, List list) {
            super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + obj);
        }

        public c(Class cls, Class cls2) {
            super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class d extends a {
        public d(Class cls) {
            super("Failed to find result encoder for resource class: " + cls + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class e extends a {
        public e(Class cls) {
            super("Failed to find source encoder for data class: " + cls);
        }
    }

    public g() {
        Pools$Pool e6 = FactoryPools.e();
        this.f5893j = e6;
        this.f5884a = new com.bumptech.glide.load.model.g(e6);
        this.f5885b = new w0.a();
        this.f5886c = new w0.e();
        this.f5887d = new w0.f();
        this.f5888e = new com.bumptech.glide.load.data.d();
        this.f5889f = new v0.e();
        this.f5890g = new w0.b();
        r(Arrays.asList("Animation", "Bitmap", "BitmapDrawable"));
    }

    private List f(Class cls, Class cls2, Class cls3) {
        ArrayList arrayList = new ArrayList();
        for (Class cls4 : this.f5886c.d(cls, cls2)) {
            for (Class cls5 : this.f5889f.b(cls4, cls3)) {
                arrayList.add(new DecodePath(cls, cls4, cls5, this.f5886c.b(cls, cls4), this.f5889f.a(cls4, cls5), this.f5893j));
            }
        }
        return arrayList;
    }

    public g a(Class cls, Encoder encoder) {
        this.f5885b.a(cls, encoder);
        return this;
    }

    public g b(Class cls, ResourceEncoder resourceEncoder) {
        this.f5887d.a(cls, resourceEncoder);
        return this;
    }

    public g c(Class cls, Class cls2, ResourceDecoder resourceDecoder) {
        e("legacy_append", cls, cls2, resourceDecoder);
        return this;
    }

    public g d(Class cls, Class cls2, ModelLoaderFactory modelLoaderFactory) {
        this.f5884a.a(cls, cls2, modelLoaderFactory);
        return this;
    }

    public g e(String str, Class cls, Class cls2, ResourceDecoder resourceDecoder) {
        this.f5886c.a(str, resourceDecoder, cls, cls2);
        return this;
    }

    public List g() {
        List b7 = this.f5890g.b();
        if (!b7.isEmpty()) {
            return b7;
        }
        throw new b();
    }

    public m h(Class cls, Class cls2, Class cls3) {
        Class cls4;
        Class cls5;
        Class cls6;
        m a7 = this.f5892i.a(cls, cls2, cls3);
        m mVar = null;
        if (this.f5892i.c(a7)) {
            return null;
        }
        if (a7 == null) {
            List f6 = f(cls, cls2, cls3);
            if (f6.isEmpty()) {
                cls4 = cls;
                cls5 = cls2;
                cls6 = cls3;
            } else {
                cls4 = cls;
                cls5 = cls2;
                cls6 = cls3;
                mVar = new m(cls4, cls5, cls6, f6, this.f5893j);
            }
            this.f5892i.d(cls4, cls5, cls6, mVar);
            return mVar;
        }
        return a7;
    }

    public List i(Object obj) {
        return this.f5884a.d(obj);
    }

    public List j(Class cls, Class cls2, Class cls3) {
        List a7 = this.f5891h.a(cls, cls2, cls3);
        if (a7 == null) {
            a7 = new ArrayList();
            Iterator it = this.f5884a.c(cls).iterator();
            while (it.hasNext()) {
                for (Class cls4 : this.f5886c.d((Class) it.next(), cls2)) {
                    if (!this.f5889f.b(cls4, cls3).isEmpty() && !a7.contains(cls4)) {
                        a7.add(cls4);
                    }
                }
            }
            this.f5891h.b(cls, cls2, cls3, DesugarCollections.unmodifiableList(a7));
        }
        return a7;
    }

    public ResourceEncoder k(Resource resource) {
        ResourceEncoder b7 = this.f5887d.b(resource.d());
        if (b7 != null) {
            return b7;
        }
        throw new d(resource.d());
    }

    public DataRewinder l(Object obj) {
        return this.f5888e.a(obj);
    }

    public Encoder m(Object obj) {
        Encoder b7 = this.f5885b.b(obj.getClass());
        if (b7 != null) {
            return b7;
        }
        throw new e(obj.getClass());
    }

    public boolean n(Resource resource) {
        if (this.f5887d.b(resource.d()) != null) {
            return true;
        }
        return false;
    }

    public g o(ImageHeaderParser imageHeaderParser) {
        this.f5890g.a(imageHeaderParser);
        return this;
    }

    public g p(DataRewinder.Factory factory) {
        this.f5888e.b(factory);
        return this;
    }

    public g q(Class cls, Class cls2, ResourceTranscoder resourceTranscoder) {
        this.f5889f.c(cls, cls2, resourceTranscoder);
        return this;
    }

    public final g r(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        arrayList.add("legacy_prepend_all");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        arrayList.add("legacy_append");
        this.f5886c.e(arrayList);
        return this;
    }
}
