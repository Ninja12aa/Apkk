package com.bumptech.glide.load.model;

import androidx.core.util.Pools$Pool;
import com.bumptech.glide.g;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private final i f6443a;

    /* renamed from: b, reason: collision with root package name */
    private final a f6444b;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private final Map f6445a = new HashMap();

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
        /* renamed from: com.bumptech.glide.load.model.g$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0080a {

            /* renamed from: a, reason: collision with root package name */
            final List f6446a;

            public C0080a(List list) {
                this.f6446a = list;
            }
        }

        a() {
        }

        public void a() {
            this.f6445a.clear();
        }

        public List b(Class cls) {
            C0080a c0080a = (C0080a) this.f6445a.get(cls);
            if (c0080a == null) {
                return null;
            }
            return c0080a.f6446a;
        }

        public void c(Class cls, List list) {
            if (((C0080a) this.f6445a.put(cls, new C0080a(list))) == null) {
                return;
            }
            throw new IllegalStateException("Already cached loaders for model: " + cls);
        }
    }

    public g(Pools$Pool pools$Pool) {
        this(new i(pools$Pool));
    }

    private static Class b(Object obj) {
        return obj.getClass();
    }

    private synchronized List e(Class cls) {
        List b7;
        b7 = this.f6444b.b(cls);
        if (b7 == null) {
            b7 = DesugarCollections.unmodifiableList(this.f6443a.e(cls));
            this.f6444b.c(cls, b7);
        }
        return b7;
    }

    public synchronized void a(Class cls, Class cls2, ModelLoaderFactory modelLoaderFactory) {
        this.f6443a.b(cls, cls2, modelLoaderFactory);
        this.f6444b.a();
    }

    public synchronized List c(Class cls) {
        return this.f6443a.g(cls);
    }

    public List d(Object obj) {
        List e6 = e(b(obj));
        if (!e6.isEmpty()) {
            int size = e6.size();
            List list = Collections.EMPTY_LIST;
            boolean z6 = true;
            for (int i6 = 0; i6 < size; i6++) {
                ModelLoader modelLoader = (ModelLoader) e6.get(i6);
                if (modelLoader.a(obj)) {
                    if (z6) {
                        list = new ArrayList(size - i6);
                        z6 = false;
                    }
                    list.add(modelLoader);
                }
            }
            if (!list.isEmpty()) {
                return list;
            }
            throw new g.c(obj, e6);
        }
        throw new g.c(obj);
    }

    private g(i iVar) {
        this.f6444b = new a();
        this.f6443a = iVar;
    }
}
