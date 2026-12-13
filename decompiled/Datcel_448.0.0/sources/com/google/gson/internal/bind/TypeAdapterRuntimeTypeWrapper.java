package com.google.gson.internal.bind;

import com.google.gson.internal.bind.ReflectiveTypeAdapterFactory;
import com.google.gson.l;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* loaded from: classes.dex */
final class TypeAdapterRuntimeTypeWrapper<T> extends l {

    /* renamed from: a, reason: collision with root package name */
    public final com.google.gson.a f11158a;

    /* renamed from: b, reason: collision with root package name */
    public final l f11159b;

    /* renamed from: c, reason: collision with root package name */
    public final Type f11160c;

    public TypeAdapterRuntimeTypeWrapper(com.google.gson.a aVar, l lVar, Type type) {
        this.f11158a = aVar;
        this.f11159b = lVar;
        this.f11160c = type;
    }

    @Override // com.google.gson.l
    public final Object b(U5.b bVar) {
        return this.f11159b.b(bVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0038, code lost:
    
        if ((r1 instanceof com.google.gson.internal.bind.ReflectiveTypeAdapterFactory.Adapter) == false) goto L26;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.reflect.Type] */
    @Override // com.google.gson.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(U5.c cVar, Object obj) {
        l d4;
        ?? r02 = this.f11160c;
        Class<?> cls = (obj == null || !((r02 instanceof Class) || (r02 instanceof TypeVariable))) ? r02 : obj.getClass();
        l lVar = this.f11159b;
        if (cls != r02) {
            l c3 = this.f11158a.c(T5.a.c(cls));
            if (c3 instanceof ReflectiveTypeAdapterFactory.Adapter) {
                l lVar2 = lVar;
                while ((lVar2 instanceof SerializationDelegatingTypeAdapter) && (d4 = ((SerializationDelegatingTypeAdapter) lVar2).d()) != lVar2) {
                    lVar2 = d4;
                }
            }
            lVar = c3;
        }
        lVar.c(cVar, obj);
    }
}
