package com.google.common.reflect;

import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: compiled from: TypeResolver.java */
/* JADX INFO: loaded from: classes.dex */
public class e extends d.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TypeVariable f20969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d.b f20970c;

    public e(d.b bVar, TypeVariable typeVariable, d.b bVar2) {
        this.f20969b = typeVariable;
        this.f20970c = bVar2;
    }

    @Override // com.google.common.reflect.d.b
    public final Type a(TypeVariable typeVariable, e eVar) {
        return typeVariable.getGenericDeclaration().equals(this.f20969b.getGenericDeclaration()) ? typeVariable : this.f20970c.a(typeVariable, eVar);
    }
}
