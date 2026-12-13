package com.dexterous.flutterlocalnotifications;

import androidx.annotation.Keep;
import com.google.gson.i;
import com.google.gson.internal.j;
import com.google.gson.l;
import com.google.gson.m;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

@Keep
/* loaded from: classes.dex */
public final class RuntimeTypeAdapterFactory<T> implements m {
    private final Class<?> baseType;
    private final Map<String, Class<?>> labelToSubtype = new LinkedHashMap();
    private final Map<Class<?>, String> subtypeToLabel = new LinkedHashMap();
    private final String typeFieldName;

    private RuntimeTypeAdapterFactory(Class<?> cls, String str) {
        if (str == null || cls == null) {
            throw null;
        }
        this.baseType = cls;
        this.typeFieldName = str;
    }

    public static <T> RuntimeTypeAdapterFactory<T> of(Class<T> cls, String str) {
        return new RuntimeTypeAdapterFactory<>(cls, str);
    }

    @Override // com.google.gson.m
    public <R> l create(com.google.gson.a aVar, T5.a<R> aVar2) {
        if (aVar2.f() != this.baseType) {
            return null;
        }
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        final LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry<String, Class<?>> entry : this.labelToSubtype.entrySet()) {
            l d4 = aVar.d(this, T5.a.b(entry.getValue()));
            linkedHashMap.put(entry.getKey(), d4);
            linkedHashMap2.put(entry.getValue(), d4);
        }
        return new l() { // from class: com.dexterous.flutterlocalnotifications.RuntimeTypeAdapterFactory.1
            @Override // com.google.gson.l
            public final Object b(U5.b bVar) {
                com.google.gson.e h9 = com.google.gson.internal.d.h(bVar);
                com.google.gson.h k2 = h9.k();
                RuntimeTypeAdapterFactory runtimeTypeAdapterFactory = RuntimeTypeAdapterFactory.this;
                com.google.gson.e eVar = (com.google.gson.e) k2.f11107a.remove(runtimeTypeAdapterFactory.typeFieldName);
                if (eVar == null) {
                    throw new i("cannot deserialize " + runtimeTypeAdapterFactory.baseType + " because it does not define a field named " + runtimeTypeAdapterFactory.typeFieldName);
                }
                String v9 = eVar.v();
                l lVar = (l) linkedHashMap.get(v9);
                if (lVar == null) {
                    throw new i("cannot deserialize " + runtimeTypeAdapterFactory.baseType + " subtype named " + v9 + "; did you forget to register a subtype?");
                }
                try {
                    com.google.gson.internal.bind.c cVar = new com.google.gson.internal.bind.c(com.google.gson.internal.bind.c.f11176G);
                    cVar.f11178C = new Object[32];
                    cVar.f11179D = 0;
                    cVar.f11180E = new String[32];
                    cVar.f11181F = new int[32];
                    cVar.L(h9);
                    return lVar.b(cVar);
                } catch (IOException e9) {
                    throw new com.google.gson.f(e9);
                }
            }

            @Override // com.google.gson.l
            public final void c(U5.c cVar, Object obj) {
                Class<?> cls = obj.getClass();
                RuntimeTypeAdapterFactory runtimeTypeAdapterFactory = RuntimeTypeAdapterFactory.this;
                String str = (String) runtimeTypeAdapterFactory.subtypeToLabel.get(cls);
                l lVar = (l) linkedHashMap2.get(cls);
                if (lVar == null) {
                    throw new i("cannot serialize " + cls.getName() + "; did you forget to register a subtype?");
                }
                lVar.getClass();
                try {
                    com.google.gson.internal.bind.e eVar = new com.google.gson.internal.bind.e();
                    lVar.c(eVar, obj);
                    ArrayList arrayList = eVar.f11185y;
                    if (!arrayList.isEmpty()) {
                        throw new IllegalStateException("Expected one JSON element but was " + arrayList);
                    }
                    com.google.gson.h k2 = eVar.f11184A.k();
                    String str2 = runtimeTypeAdapterFactory.typeFieldName;
                    j jVar = k2.f11107a;
                    if (jVar.containsKey(str2)) {
                        throw new i("cannot serialize " + cls.getName() + " because it already defines a field named " + runtimeTypeAdapterFactory.typeFieldName);
                    }
                    com.google.gson.h hVar = new com.google.gson.h();
                    hVar.w(runtimeTypeAdapterFactory.typeFieldName, new com.google.gson.j(str));
                    Iterator it = ((com.google.gson.internal.h) jVar.entrySet()).iterator();
                    while (((com.google.gson.internal.g) it).hasNext()) {
                        com.google.gson.internal.i b9 = ((com.google.gson.internal.g) it).b();
                        hVar.w((String) b9.getKey(), (com.google.gson.e) b9.getValue());
                    }
                    com.google.gson.internal.bind.h.f11224z.c(cVar, hVar);
                } catch (IOException e9) {
                    throw new com.google.gson.f(e9);
                }
            }
        }.a();
    }

    public RuntimeTypeAdapterFactory<T> registerSubtype(Class<? extends T> cls, String str) {
        if (cls == null || str == null) {
            throw null;
        }
        if (this.subtypeToLabel.containsKey(cls) || this.labelToSubtype.containsKey(str)) {
            throw new IllegalArgumentException("types and labels must be unique");
        }
        this.labelToSubtype.put(str, cls);
        this.subtypeToLabel.put(cls, str);
        return this;
    }

    public static <T> RuntimeTypeAdapterFactory<T> of(Class<T> cls) {
        return new RuntimeTypeAdapterFactory<>(cls, "type");
    }

    public RuntimeTypeAdapterFactory<T> registerSubtype(Class<? extends T> cls) {
        return registerSubtype(cls, cls.getSimpleName());
    }
}
