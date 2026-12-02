package com.bumptech.glide.load.model;

import com.bumptech.glide.load.Key;
import com.bumptech.glide.load.data.DataFetcher;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public interface ModelLoader<Model, Data> {

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final Key f6405a;

        /* renamed from: b, reason: collision with root package name */
        public final List f6406b;

        /* renamed from: c, reason: collision with root package name */
        public final DataFetcher f6407c;

        public a(Key key, DataFetcher dataFetcher) {
            this(key, Collections.EMPTY_LIST, dataFetcher);
        }

        public a(Key key, List list, DataFetcher dataFetcher) {
            this.f6405a = (Key) a1.j.e(key);
            this.f6406b = (List) a1.j.e(list);
            this.f6407c = (DataFetcher) a1.j.e(dataFetcher);
        }
    }

    boolean a(Object obj);

    a b(Object obj, int i6, int i7, com.bumptech.glide.load.e eVar);
}
