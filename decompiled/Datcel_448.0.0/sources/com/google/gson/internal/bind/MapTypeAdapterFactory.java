package com.google.gson.internal.bind;

import com.google.gson.internal.k;
import com.google.gson.l;
import com.google.gson.m;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/* loaded from: classes.dex */
public final class MapTypeAdapterFactory implements m {

    /* renamed from: a, reason: collision with root package name */
    public final b5.m f11130a;

    public final class Adapter<K, V> extends l {

        /* renamed from: a, reason: collision with root package name */
        public final l f11131a;

        /* renamed from: b, reason: collision with root package name */
        public final l f11132b;

        /* renamed from: c, reason: collision with root package name */
        public final k f11133c;

        public Adapter(com.google.gson.a aVar, Type type, l lVar, Type type2, l lVar2, k kVar) {
            this.f11131a = new TypeAdapterRuntimeTypeWrapper(aVar, lVar, type);
            this.f11132b = new TypeAdapterRuntimeTypeWrapper(aVar, lVar2, type2);
            this.f11133c = kVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.gson.l
        public final Object b(U5.b bVar) {
            int x8 = bVar.x();
            if (x8 == 9) {
                bVar.t();
                return null;
            }
            Map map = (Map) this.f11133c.k();
            l lVar = this.f11132b;
            l lVar2 = this.f11131a;
            if (x8 == 1) {
                bVar.a();
                while (bVar.k()) {
                    bVar.a();
                    Object b9 = ((TypeAdapterRuntimeTypeWrapper) lVar2).f11159b.b(bVar);
                    if (map.put(b9, ((TypeAdapterRuntimeTypeWrapper) lVar).f11159b.b(bVar)) != null) {
                        throw new com.google.gson.k("duplicate key: " + b9);
                    }
                    bVar.e();
                }
                bVar.e();
                return map;
            }
            bVar.b();
            while (bVar.k()) {
                U5.a.f6810a.getClass();
                U5.a.a(bVar);
                Object b10 = ((TypeAdapterRuntimeTypeWrapper) lVar2).f11159b.b(bVar);
                if (map.put(b10, ((TypeAdapterRuntimeTypeWrapper) lVar).f11159b.b(bVar)) != null) {
                    throw new com.google.gson.k("duplicate key: " + b10);
                }
            }
            bVar.f();
            return map;
        }

        @Override // com.google.gson.l
        public final void c(U5.c cVar, Object obj) {
            Map map = (Map) obj;
            if (map == null) {
                cVar.i();
                return;
            }
            MapTypeAdapterFactory.this.getClass();
            l lVar = this.f11132b;
            cVar.c();
            for (Map.Entry<K, V> entry : map.entrySet()) {
                cVar.g(String.valueOf(entry.getKey()));
                lVar.c(cVar, entry.getValue());
            }
            cVar.f();
        }
    }

    public MapTypeAdapterFactory(b5.m mVar) {
        this.f11130a = mVar;
    }

    @Override // com.google.gson.m
    public final l create(com.google.gson.a aVar, T5.a aVar2) {
        Type[] actualTypeArguments;
        Type g2 = aVar2.g();
        Class f9 = aVar2.f();
        if (!Map.class.isAssignableFrom(f9)) {
            return null;
        }
        if (g2 == Properties.class) {
            actualTypeArguments = new Type[]{String.class, String.class};
        } else {
            if (g2 instanceof WildcardType) {
                g2 = ((WildcardType) g2).getUpperBounds()[0];
            }
            com.google.gson.internal.d.b(Map.class.isAssignableFrom(f9));
            Type i9 = com.google.gson.internal.d.i(g2, f9, com.google.gson.internal.d.f(g2, f9, Map.class), new HashMap());
            actualTypeArguments = i9 instanceof ParameterizedType ? ((ParameterizedType) i9).getActualTypeArguments() : new Type[]{Object.class, Object.class};
        }
        Type type = actualTypeArguments[0];
        return new Adapter(aVar, actualTypeArguments[0], (type == Boolean.TYPE || type == Boolean.class) ? h.f11203c : aVar.c(T5.a.c(type)), actualTypeArguments[1], aVar.c(T5.a.c(actualTypeArguments[1])), this.f11130a.N(aVar2));
    }
}
