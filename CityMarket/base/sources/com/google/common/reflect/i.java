package com.google.common.reflect;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Types.java */
/* JADX INFO: loaded from: classes.dex */
public class i extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f20974b;

    public i(AtomicReference atomicReference) {
        this.f20974b = atomicReference;
    }

    @Override // com.google.common.reflect.h
    public final void b(Class<?> cls) {
        this.f20974b.set(cls.getComponentType());
    }

    @Override // com.google.common.reflect.h
    public final void c(GenericArrayType genericArrayType) {
        this.f20974b.set(genericArrayType.getGenericComponentType());
    }

    @Override // com.google.common.reflect.h
    public final void e(TypeVariable<?> typeVariable) {
        this.f20974b.set(Types.a(typeVariable.getBounds()));
    }

    @Override // com.google.common.reflect.h
    public final void f(WildcardType wildcardType) {
        this.f20974b.set(Types.a(wildcardType.getUpperBounds()));
    }
}
