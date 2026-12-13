package com.google.gson.internal.bind;

import com.google.gson.l;
import com.google.gson.m;

/* loaded from: classes.dex */
public final class JsonAdapterAnnotationTypeAdapterFactory implements m {

    /* renamed from: a, reason: collision with root package name */
    public final b5.m f11129a;

    public JsonAdapterAnnotationTypeAdapterFactory(b5.m mVar) {
        this.f11129a = mVar;
    }

    public static l a(b5.m mVar, com.google.gson.a aVar, T5.a aVar2, Q5.a aVar3) {
        l lVar;
        Object k2 = mVar.N(T5.a.b(aVar3.value())).k();
        boolean nullSafe = aVar3.nullSafe();
        if (k2 instanceof l) {
            lVar = (l) k2;
        } else if (k2 instanceof m) {
            lVar = ((m) k2).create(aVar, aVar2);
        } else {
            if (!(k2 instanceof com.google.gson.d)) {
                throw new IllegalArgumentException("Invalid attempt to bind an instance of " + k2.getClass().getName() + " as a @JsonAdapter for " + aVar2.toString() + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
            }
            TreeTypeAdapter treeTypeAdapter = new TreeTypeAdapter(k2 != null ? (com.google.gson.d) k2 : null, aVar, aVar2, null, nullSafe);
            nullSafe = false;
            lVar = treeTypeAdapter;
        }
        return (lVar == null || !nullSafe) ? lVar : lVar.a();
    }

    @Override // com.google.gson.m
    public final l create(com.google.gson.a aVar, T5.a aVar2) {
        Q5.a aVar3 = (Q5.a) aVar2.f().getAnnotation(Q5.a.class);
        if (aVar3 == null) {
            return null;
        }
        return a(this.f11129a, aVar, aVar2, aVar3);
    }
}
