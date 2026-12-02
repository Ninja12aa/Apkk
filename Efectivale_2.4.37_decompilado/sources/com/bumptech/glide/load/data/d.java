package com.bumptech.glide.load.data;

import com.bumptech.glide.load.data.DataRewinder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class d {

    /* renamed from: b, reason: collision with root package name */
    private static final DataRewinder.Factory f6023b = new a();

    /* renamed from: a, reason: collision with root package name */
    private final Map f6024a = new HashMap();

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements DataRewinder.Factory {
        a() {
        }

        @Override // com.bumptech.glide.load.data.DataRewinder.Factory
        public Class a() {
            throw new UnsupportedOperationException("Not implemented");
        }

        @Override // com.bumptech.glide.load.data.DataRewinder.Factory
        public DataRewinder b(Object obj) {
            return new b(obj);
        }
    }

    public synchronized DataRewinder a(Object obj) {
        DataRewinder.Factory factory;
        try {
            a1.j.e(obj);
            factory = (DataRewinder.Factory) this.f6024a.get(obj.getClass());
            if (factory == null) {
                Iterator it = this.f6024a.values().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    DataRewinder.Factory factory2 = (DataRewinder.Factory) it.next();
                    if (factory2.a().isAssignableFrom(obj.getClass())) {
                        factory = factory2;
                        break;
                    }
                }
            }
            if (factory == null) {
                factory = f6023b;
            }
        } catch (Throwable th) {
            throw th;
        }
        return factory.b(obj);
    }

    public synchronized void b(DataRewinder.Factory factory) {
        this.f6024a.put(factory.a(), factory);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static final class b implements DataRewinder {

        /* renamed from: a, reason: collision with root package name */
        private final Object f6025a;

        b(Object obj) {
            this.f6025a = obj;
        }

        @Override // com.bumptech.glide.load.data.DataRewinder
        public Object a() {
            return this.f6025a;
        }

        @Override // com.bumptech.glide.load.data.DataRewinder
        public void b() {
        }
    }
}
