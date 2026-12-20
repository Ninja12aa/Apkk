package com.google.common.reflect;

import com.google.common.base.o;
import com.google.common.base.p;
import com.google.common.collect.AbstractC2397v;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;

/* JADX INFO: loaded from: classes.dex */
public abstract class TypeToken<T> extends b<T> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Type f20947a;

    public enum TypeFilter implements p<TypeToken<?>> {
        IGNORE_TYPE_VARIABLE_OR_WILDCARD { // from class: com.google.common.reflect.TypeToken.TypeFilter.1
            @Override // com.google.common.reflect.TypeToken.TypeFilter, com.google.common.base.p
            public boolean apply(TypeToken<?> typeToken) {
                Type type = typeToken.f20947a;
                return ((type instanceof TypeVariable) || (type instanceof WildcardType)) ? false : true;
            }
        },
        INTERFACE_ONLY { // from class: com.google.common.reflect.TypeToken.TypeFilter.2
            @Override // com.google.common.reflect.TypeToken.TypeFilter, com.google.common.base.p
            public boolean apply(TypeToken<?> typeToken) {
                return typeToken.b().isInterface();
            }
        };

        /* synthetic */ TypeFilter(f fVar) {
            this();
        }

        @Override // com.google.common.base.p
        public abstract /* synthetic */ boolean apply(TypeToken<?> typeToken);
    }

    public static final class a<T> extends TypeToken<T> {
        public a(Type type) {
            super(type, null);
        }
    }

    public TypeToken() {
        Type typeA = a();
        this.f20947a = typeA;
        o.l(typeA, !(typeA instanceof TypeVariable), "Cannot construct a TypeToken for a type variable.\nYou probably meant to call new TypeToken<%s>(getClass()) that can resolve the type variable for you.\nIf you do need to create a TypeToken of a type variable, please use TypeToken.of() instead.");
    }

    public TypeToken(Class<?> cls) {
        Type typeA = a();
        if (typeA instanceof Class) {
            this.f20947a = typeA;
        } else {
            this.f20947a = d.b(cls).c(typeA);
        }
    }

    private TypeToken(Type type) {
        type.getClass();
        this.f20947a = type;
    }

    public /* synthetic */ TypeToken(Type type, f fVar) {
        this(type);
    }

    public final Class<? super T> b() {
        int i10 = AbstractC2397v.f20891c;
        AbstractC2397v.a aVar = new AbstractC2397v.a();
        new g(this, aVar).a(this.f20947a);
        return (Class) aVar.e().iterator().next();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof TypeToken) {
            return this.f20947a.equals(((TypeToken) obj).f20947a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f20947a.hashCode();
    }

    public final String toString() {
        com.google.common.base.i iVar = Types.f20948a;
        Type type = this.f20947a;
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }
}
