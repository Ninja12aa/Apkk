package com.bumptech.glide.load.model;

import androidx.core.util.Pools$Pool;
import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.data.DataFetcher;
import com.bumptech.glide.load.model.ModelLoader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
class h implements ModelLoader {

    /* renamed from: a, reason: collision with root package name */
    private final List f6447a;

    /* renamed from: b, reason: collision with root package name */
    private final Pools$Pool f6448b;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class a implements DataFetcher, DataFetcher.DataCallback {

        /* renamed from: b, reason: collision with root package name */
        private final List f6449b;

        /* renamed from: e, reason: collision with root package name */
        private final Pools$Pool f6450e;

        /* renamed from: f, reason: collision with root package name */
        private int f6451f;

        /* renamed from: g, reason: collision with root package name */
        private com.bumptech.glide.e f6452g;

        /* renamed from: h, reason: collision with root package name */
        private DataFetcher.DataCallback f6453h;

        /* renamed from: i, reason: collision with root package name */
        private List f6454i;

        /* renamed from: j, reason: collision with root package name */
        private boolean f6455j;

        a(List list, Pools$Pool pools$Pool) {
            this.f6450e = pools$Pool;
            a1.j.d(list);
            this.f6449b = list;
            this.f6451f = 0;
        }

        private void g() {
            if (this.f6455j) {
                return;
            }
            if (this.f6451f < this.f6449b.size() - 1) {
                this.f6451f++;
                e(this.f6452g, this.f6453h);
            } else {
                a1.j.e(this.f6454i);
                this.f6453h.c(new com.bumptech.glide.load.engine.k("Fetch failed", new ArrayList(this.f6454i)));
            }
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public Class a() {
            return ((DataFetcher) this.f6449b.get(0)).a();
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public void b() {
            List list = this.f6454i;
            if (list != null) {
                this.f6450e.a(list);
            }
            this.f6454i = null;
            Iterator it = this.f6449b.iterator();
            while (it.hasNext()) {
                ((DataFetcher) it.next()).b();
            }
        }

        @Override // com.bumptech.glide.load.data.DataFetcher.DataCallback
        public void c(Exception exc) {
            ((List) a1.j.e(this.f6454i)).add(exc);
            g();
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public void cancel() {
            this.f6455j = true;
            Iterator it = this.f6449b.iterator();
            while (it.hasNext()) {
                ((DataFetcher) it.next()).cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public com.bumptech.glide.load.a d() {
            return ((DataFetcher) this.f6449b.get(0)).d();
        }

        @Override // com.bumptech.glide.load.data.DataFetcher
        public void e(com.bumptech.glide.e eVar, DataFetcher.DataCallback dataCallback) {
            this.f6452g = eVar;
            this.f6453h = dataCallback;
            this.f6454i = (List) this.f6450e.b();
            ((DataFetcher) this.f6449b.get(this.f6451f)).e(eVar, this);
            if (this.f6455j) {
                cancel();
            }
        }

        @Override // com.bumptech.glide.load.data.DataFetcher.DataCallback
        public void f(Object obj) {
            if (obj != null) {
                this.f6453h.f(obj);
            } else {
                g();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(List list, Pools$Pool pools$Pool) {
        this.f6447a = list;
        this.f6448b = pools$Pool;
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    public boolean a(Object obj) {
        Iterator it = this.f6447a.iterator();
        while (it.hasNext()) {
            if (((ModelLoader) it.next()).a(obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.load.model.ModelLoader
    public ModelLoader.a b(Object obj, int i6, int i7, com.bumptech.glide.load.e eVar) {
        ModelLoader.a b7;
        int size = this.f6447a.size();
        ArrayList arrayList = new ArrayList(size);
        Key key = null;
        for (int i8 = 0; i8 < size; i8++) {
            ModelLoader modelLoader = (ModelLoader) this.f6447a.get(i8);
            if (modelLoader.a(obj) && (b7 = modelLoader.b(obj, i6, i7, eVar)) != null) {
                key = b7.f6405a;
                arrayList.add(b7.f6407c);
            }
        }
        if (arrayList.isEmpty() || key == null) {
            return null;
        }
        return new ModelLoader.a(key, new a(arrayList, this.f6448b));
    }

    public String toString() {
        return "MultiModelLoader{modelLoaders=" + Arrays.toString(this.f6447a.toArray()) + '}';
    }
}
