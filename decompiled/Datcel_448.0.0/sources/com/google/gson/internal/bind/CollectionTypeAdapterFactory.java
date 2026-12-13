package com.google.gson.internal.bind;

import com.google.gson.internal.k;
import com.google.gson.l;
import com.google.gson.m;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class CollectionTypeAdapterFactory implements m {

    /* renamed from: a, reason: collision with root package name */
    public final b5.m f11124a;

    public static final class Adapter<E> extends l {

        /* renamed from: a, reason: collision with root package name */
        public final l f11125a;

        /* renamed from: b, reason: collision with root package name */
        public final k f11126b;

        public Adapter(com.google.gson.a aVar, Type type, l lVar, k kVar) {
            this.f11125a = new TypeAdapterRuntimeTypeWrapper(aVar, lVar, type);
            this.f11126b = kVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.gson.l
        public final Object b(U5.b bVar) {
            if (bVar.x() == 9) {
                bVar.t();
                return null;
            }
            Collection collection = (Collection) this.f11126b.k();
            bVar.a();
            while (bVar.k()) {
                collection.add(((TypeAdapterRuntimeTypeWrapper) this.f11125a).f11159b.b(bVar));
            }
            bVar.e();
            return collection;
        }

        @Override // com.google.gson.l
        public final void c(U5.c cVar, Object obj) {
            Collection collection = (Collection) obj;
            if (collection == null) {
                cVar.i();
                return;
            }
            cVar.b();
            Iterator<E> it = collection.iterator();
            while (it.hasNext()) {
                this.f11125a.c(cVar, it.next());
            }
            cVar.e();
        }
    }

    public CollectionTypeAdapterFactory(b5.m mVar) {
        this.f11124a = mVar;
    }

    @Override // com.google.gson.m
    public final l create(com.google.gson.a aVar, T5.a aVar2) {
        Type g2 = aVar2.g();
        Class f9 = aVar2.f();
        if (!Collection.class.isAssignableFrom(f9)) {
            return null;
        }
        if (g2 instanceof WildcardType) {
            g2 = ((WildcardType) g2).getUpperBounds()[0];
        }
        com.google.gson.internal.d.b(Collection.class.isAssignableFrom(f9));
        Type i9 = com.google.gson.internal.d.i(g2, f9, com.google.gson.internal.d.f(g2, f9, Collection.class), new HashMap());
        Class cls = i9 instanceof ParameterizedType ? ((ParameterizedType) i9).getActualTypeArguments()[0] : Object.class;
        return new Adapter(aVar, cls, aVar.c(T5.a.c(cls)), this.f11124a.N(aVar2));
    }
}
