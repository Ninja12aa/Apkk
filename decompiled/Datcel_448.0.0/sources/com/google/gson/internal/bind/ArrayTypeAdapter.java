package com.google.gson.internal.bind;

import com.google.gson.l;
import com.google.gson.m;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ArrayTypeAdapter<E> extends l {

    /* renamed from: c, reason: collision with root package name */
    public static final m f11121c = new m() { // from class: com.google.gson.internal.bind.ArrayTypeAdapter.1
        @Override // com.google.gson.m
        public final l create(com.google.gson.a aVar, T5.a aVar2) {
            Type g2 = aVar2.g();
            boolean z8 = g2 instanceof GenericArrayType;
            if (!z8 && (!(g2 instanceof Class) || !((Class) g2).isArray())) {
                return null;
            }
            Type genericComponentType = z8 ? ((GenericArrayType) g2).getGenericComponentType() : ((Class) g2).getComponentType();
            return new ArrayTypeAdapter(aVar, aVar.c(T5.a.c(genericComponentType)), com.google.gson.internal.d.g(genericComponentType));
        }
    };

    /* renamed from: a, reason: collision with root package name */
    public final Class f11122a;

    /* renamed from: b, reason: collision with root package name */
    public final l f11123b;

    public ArrayTypeAdapter(com.google.gson.a aVar, l lVar, Class cls) {
        this.f11123b = new TypeAdapterRuntimeTypeWrapper(aVar, lVar, cls);
        this.f11122a = cls;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.gson.l
    public final Object b(U5.b bVar) {
        if (bVar.x() == 9) {
            bVar.t();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        bVar.a();
        while (bVar.k()) {
            arrayList.add(((TypeAdapterRuntimeTypeWrapper) this.f11123b).f11159b.b(bVar));
        }
        bVar.e();
        int size = arrayList.size();
        Class cls = this.f11122a;
        if (!cls.isPrimitive()) {
            return arrayList.toArray((Object[]) Array.newInstance((Class<?>) cls, size));
        }
        Object newInstance = Array.newInstance((Class<?>) cls, size);
        for (int i9 = 0; i9 < size; i9++) {
            Array.set(newInstance, i9, arrayList.get(i9));
        }
        return newInstance;
    }

    @Override // com.google.gson.l
    public final void c(U5.c cVar, Object obj) {
        if (obj == null) {
            cVar.i();
            return;
        }
        cVar.b();
        int length = Array.getLength(obj);
        for (int i9 = 0; i9 < length; i9++) {
            this.f11123b.c(cVar, Array.get(obj, i9));
        }
        cVar.e();
    }
}
