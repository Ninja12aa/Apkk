package com.bumptech.glide.load.model;

import androidx.core.util.Pools$Pool;
import com.bumptech.glide.g;
import com.bumptech.glide.load.model.ModelLoader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class i {

    /* renamed from: e, reason: collision with root package name */
    private static final c f6456e = new c();

    /* renamed from: f, reason: collision with root package name */
    private static final ModelLoader f6457f = new a();

    /* renamed from: a, reason: collision with root package name */
    private final List f6458a;

    /* renamed from: b, reason: collision with root package name */
    private final c f6459b;

    /* renamed from: c, reason: collision with root package name */
    private final Set f6460c;

    /* renamed from: d, reason: collision with root package name */
    private final Pools$Pool f6461d;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private static class a implements ModelLoader {
        a() {
        }

        @Override // com.bumptech.glide.load.model.ModelLoader
        public boolean a(Object obj) {
            return false;
        }

        @Override // com.bumptech.glide.load.model.ModelLoader
        public ModelLoader.a b(Object obj, int i6, int i7, com.bumptech.glide.load.e eVar) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private final Class f6462a;

        /* renamed from: b, reason: collision with root package name */
        final Class f6463b;

        /* renamed from: c, reason: collision with root package name */
        final ModelLoaderFactory f6464c;

        public b(Class cls, Class cls2, ModelLoaderFactory modelLoaderFactory) {
            this.f6462a = cls;
            this.f6463b = cls2;
            this.f6464c = modelLoaderFactory;
        }

        public boolean a(Class cls) {
            return this.f6462a.isAssignableFrom(cls);
        }

        public boolean b(Class cls, Class cls2) {
            if (a(cls) && this.f6463b.isAssignableFrom(cls2)) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class c {
        c() {
        }

        public h a(List list, Pools$Pool pools$Pool) {
            return new h(list, pools$Pool);
        }
    }

    public i(Pools$Pool pools$Pool) {
        this(pools$Pool, f6456e);
    }

    private void a(Class cls, Class cls2, ModelLoaderFactory modelLoaderFactory, boolean z6) {
        int i6;
        b bVar = new b(cls, cls2, modelLoaderFactory);
        List list = this.f6458a;
        if (z6) {
            i6 = list.size();
        } else {
            i6 = 0;
        }
        list.add(i6, bVar);
    }

    private ModelLoader c(b bVar) {
        return (ModelLoader) a1.j.e(bVar.f6464c.d(this));
    }

    private static ModelLoader f() {
        return f6457f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized void b(Class cls, Class cls2, ModelLoaderFactory modelLoaderFactory) {
        a(cls, cls2, modelLoaderFactory, true);
    }

    public synchronized ModelLoader d(Class cls, Class cls2) {
        try {
            ArrayList arrayList = new ArrayList();
            boolean z6 = false;
            for (b bVar : this.f6458a) {
                if (this.f6460c.contains(bVar)) {
                    z6 = true;
                } else if (bVar.b(cls, cls2)) {
                    this.f6460c.add(bVar);
                    arrayList.add(c(bVar));
                    this.f6460c.remove(bVar);
                }
            }
            if (arrayList.size() > 1) {
                return this.f6459b.a(arrayList, this.f6461d);
            }
            if (arrayList.size() == 1) {
                return (ModelLoader) arrayList.get(0);
            }
            if (z6) {
                return f();
            }
            throw new g.c(cls, cls2);
        } catch (Throwable th) {
            this.f6460c.clear();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized List e(Class cls) {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (b bVar : this.f6458a) {
                if (!this.f6460c.contains(bVar) && bVar.a(cls)) {
                    this.f6460c.add(bVar);
                    arrayList.add(c(bVar));
                    this.f6460c.remove(bVar);
                }
            }
        } catch (Throwable th) {
            this.f6460c.clear();
            throw th;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized List g(Class cls) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (b bVar : this.f6458a) {
            if (!arrayList.contains(bVar.f6463b) && bVar.a(cls)) {
                arrayList.add(bVar.f6463b);
            }
        }
        return arrayList;
    }

    i(Pools$Pool pools$Pool, c cVar) {
        this.f6458a = new ArrayList();
        this.f6460c = new HashSet();
        this.f6461d = pools$Pool;
        this.f6459b = cVar;
    }
}
