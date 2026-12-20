package com.google.common.reflect;

import com.google.common.collect.AbstractC2397v;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;

/* JADX INFO: compiled from: TypeToken.java */
/* JADX INFO: loaded from: classes.dex */
public class g extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC2397v.a f20972b;

    public g(TypeToken typeToken, AbstractC2397v.a aVar) {
        this.f20972b = aVar;
    }

    @Override // com.google.common.reflect.h
    public final void b(Class<?> cls) {
        this.f20972b.d(cls);
    }

    @Override // com.google.common.reflect.h
    public final void c(GenericArrayType genericArrayType) {
        Class<? super T> clsB = new TypeToken.a(genericArrayType.getGenericComponentType()).b();
        com.google.common.base.i iVar = Types.f20948a;
        this.f20972b.d(Array.newInstance(clsB, 0).getClass());
    }

    @Override // com.google.common.reflect.h
    public final void d(ParameterizedType parameterizedType) {
        this.f20972b.d((Class) parameterizedType.getRawType());
    }

    @Override // com.google.common.reflect.h
    public final void e(TypeVariable<?> typeVariable) {
        a(typeVariable.getBounds());
    }

    @Override // com.google.common.reflect.h
    public final void f(WildcardType wildcardType) {
        a(wildcardType.getUpperBounds());
    }
}
