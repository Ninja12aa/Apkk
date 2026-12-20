package com.google.common.reflect;

import com.google.common.base.o;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: TypeResolver.java */
/* JADX INFO: loaded from: classes.dex */
public class c extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Map f20963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Type f20964c;

    public c(Map map, Type type) {
        this.f20963b = map;
        this.f20964c = type;
    }

    @Override // com.google.common.reflect.h
    public final void b(Class<?> cls) {
        Type type = this.f20964c;
        if (type instanceof WildcardType) {
            return;
        }
        String strValueOf = String.valueOf(cls);
        String strValueOf2 = String.valueOf(type);
        StringBuilder sb2 = new StringBuilder(strValueOf2.length() + strValueOf.length() + 25);
        sb2.append("No type mapping from ");
        sb2.append(strValueOf);
        sb2.append(" to ");
        sb2.append(strValueOf2);
        throw new IllegalArgumentException(sb2.toString());
    }

    @Override // com.google.common.reflect.h
    public final void c(GenericArrayType genericArrayType) {
        Type type = this.f20964c;
        if (type instanceof WildcardType) {
            return;
        }
        com.google.common.base.i iVar = Types.f20948a;
        type.getClass();
        AtomicReference atomicReference = new AtomicReference();
        new i(atomicReference).a(type);
        Type type2 = (Type) atomicReference.get();
        o.c(type, type2 != null, "%s is not an array type.");
        d.a(genericArrayType.getGenericComponentType(), type2, this.f20963b);
    }

    @Override // com.google.common.reflect.h
    public final void d(ParameterizedType parameterizedType) {
        Type type = this.f20964c;
        if (type instanceof WildcardType) {
            return;
        }
        try {
            ParameterizedType parameterizedType2 = (ParameterizedType) ParameterizedType.class.cast(type);
            Type ownerType = parameterizedType.getOwnerType();
            Map map = this.f20963b;
            if (ownerType != null && parameterizedType2.getOwnerType() != null) {
                d.a(parameterizedType.getOwnerType(), parameterizedType2.getOwnerType(), map);
            }
            o.f(parameterizedType.getRawType().equals(parameterizedType2.getRawType()), "Inconsistent raw type: %s vs. %s", parameterizedType, type);
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            Type[] actualTypeArguments2 = parameterizedType2.getActualTypeArguments();
            o.f(actualTypeArguments.length == actualTypeArguments2.length, "%s not compatible with %s", parameterizedType, parameterizedType2);
            for (int i10 = 0; i10 < actualTypeArguments.length; i10++) {
                d.a(actualTypeArguments[i10], actualTypeArguments2[i10], map);
            }
        } catch (ClassCastException unused) {
            String strValueOf = String.valueOf(type);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 27);
            sb2.append(strValueOf);
            sb2.append(" is not a ParameterizedType");
            throw new IllegalArgumentException(sb2.toString());
        }
    }

    @Override // com.google.common.reflect.h
    public final void e(TypeVariable<?> typeVariable) {
        this.f20963b.put(new d.c(typeVariable), this.f20964c);
    }

    @Override // com.google.common.reflect.h
    public final void f(WildcardType wildcardType) {
        Map map;
        Type type = this.f20964c;
        if (type instanceof WildcardType) {
            WildcardType wildcardType2 = (WildcardType) type;
            Type[] upperBounds = wildcardType.getUpperBounds();
            Type[] upperBounds2 = wildcardType2.getUpperBounds();
            Type[] lowerBounds = wildcardType.getLowerBounds();
            Type[] lowerBounds2 = wildcardType2.getLowerBounds();
            o.f(upperBounds.length == upperBounds2.length && lowerBounds.length == lowerBounds2.length, "Incompatible type: %s vs. %s", wildcardType, type);
            int i10 = 0;
            while (true) {
                int length = upperBounds.length;
                map = this.f20963b;
                if (i10 >= length) {
                    break;
                }
                d.a(upperBounds[i10], upperBounds2[i10], map);
                i10++;
            }
            for (int i11 = 0; i11 < lowerBounds.length; i11++) {
                d.a(lowerBounds[i11], lowerBounds2[i11], map);
            }
        }
    }
}
