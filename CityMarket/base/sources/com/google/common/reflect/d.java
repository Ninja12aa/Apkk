package com.google.common.reflect;

import com.google.common.base.o;
import com.google.common.collect.AbstractC2396u;
import com.google.common.collect.W;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: TypeResolver.java */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f20965a;

    /* JADX INFO: compiled from: TypeResolver.java */
    public static final class a extends h {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final HashMap f20966b = new HashMap();

        private a() {
        }

        public static AbstractC2396u g(Class cls) {
            cls.getClass();
            a aVar = new a();
            aVar.a(cls);
            Set setEntrySet = aVar.f20966b.entrySet();
            AbstractC2396u.a aVar2 = new AbstractC2396u.a(setEntrySet != null ? setEntrySet.size() : 4);
            aVar2.c(setEntrySet);
            return aVar2.a(true);
        }

        @Override // com.google.common.reflect.h
        public final void b(Class<?> cls) {
            a(cls.getGenericSuperclass());
            a(cls.getGenericInterfaces());
        }

        @Override // com.google.common.reflect.h
        public final void d(ParameterizedType parameterizedType) {
            Class cls = (Class) parameterizedType.getRawType();
            TypeVariable[] typeParameters = cls.getTypeParameters();
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            o.n(typeParameters.length == actualTypeArguments.length);
            for (int i10 = 0; i10 < typeParameters.length; i10++) {
                c cVar = new c(typeParameters[i10]);
                Type type = actualTypeArguments[i10];
                HashMap map = this.f20966b;
                if (!map.containsKey(cVar)) {
                    Type type2 = type;
                    while (true) {
                        if (type2 == null) {
                            map.put(cVar, type);
                            break;
                        }
                        boolean z10 = type2 instanceof TypeVariable;
                        c cVar2 = null;
                        if (z10 ? cVar.a((TypeVariable) type2) : false) {
                            while (type != null) {
                                type = (Type) map.remove(type instanceof TypeVariable ? new c((TypeVariable) type) : null);
                            }
                            break;
                        } else {
                            if (z10) {
                                cVar2 = new c((TypeVariable) type2);
                            }
                            type2 = (Type) map.get(cVar2);
                        }
                    }
                }
            }
            a(cls);
            a(parameterizedType.getOwnerType());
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

    /* JADX INFO: compiled from: TypeResolver.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AbstractC2396u<c, Type> f20967a;

        public b() {
            this.f20967a = W.f20806g;
        }

        private b(AbstractC2396u<c, Type> abstractC2396u) {
            this.f20967a = abstractC2396u;
        }

        public Type a(TypeVariable typeVariable, e eVar) {
            Type type = this.f20967a.get(new c(typeVariable));
            com.google.common.reflect.c cVar = null;
            if (type != null) {
                return new d(eVar, cVar).c(type);
            }
            Type[] bounds = typeVariable.getBounds();
            if (bounds.length == 0) {
                return typeVariable;
            }
            Type[] typeArrD = new d(eVar, cVar).d(bounds);
            return (Types.a.f20955a && Arrays.equals(bounds, typeArrD)) ? typeVariable : Types.d(typeVariable.getGenericDeclaration(), typeVariable.getName(), typeArrD);
        }

        public final b b(AbstractC2396u abstractC2396u) {
            AbstractC2396u.a aVar = new AbstractC2396u.a();
            aVar.c(this.f20967a.entrySet());
            Iterator it = abstractC2396u.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                c cVar = (c) entry.getKey();
                Type type = (Type) entry.getValue();
                cVar.getClass();
                o.c(cVar, true ^ (type instanceof TypeVariable ? cVar.a((TypeVariable) type) : false), "Type variable %s bound to itself");
                aVar.b(cVar, type);
            }
            return new b(aVar.a(true));
        }
    }

    /* JADX INFO: compiled from: TypeResolver.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TypeVariable<?> f20968a;

        public c(TypeVariable<?> typeVariable) {
            typeVariable.getClass();
            this.f20968a = typeVariable;
        }

        public final boolean a(TypeVariable<?> typeVariable) {
            TypeVariable<?> typeVariable2 = this.f20968a;
            return typeVariable2.getGenericDeclaration().equals(typeVariable.getGenericDeclaration()) && typeVariable2.getName().equals(typeVariable.getName());
        }

        public final boolean equals(Object obj) {
            if (obj instanceof c) {
                return a(((c) obj).f20968a);
            }
            return false;
        }

        public final int hashCode() {
            TypeVariable<?> typeVariable = this.f20968a;
            return Arrays.hashCode(new Object[]{typeVariable.getGenericDeclaration(), typeVariable.getName()});
        }

        public final String toString() {
            return this.f20968a.toString();
        }
    }

    public d() {
        this.f20965a = new b();
    }

    private d(b bVar) {
        this.f20965a = bVar;
    }

    public /* synthetic */ d(b bVar, com.google.common.reflect.c cVar) {
        this(bVar);
    }

    public static void a(Type type, Type type2, Map map) {
        if (type.equals(type2)) {
            return;
        }
        new com.google.common.reflect.c(map, type2).a(type);
    }

    public static d b(Class cls) {
        d dVar = new d();
        return new d(dVar.f20965a.b(a.g(cls)));
    }

    public final Type c(Type type) {
        type.getClass();
        if (type instanceof TypeVariable) {
            TypeVariable typeVariable = (TypeVariable) type;
            b bVar = this.f20965a;
            bVar.getClass();
            return bVar.a(typeVariable, new e(bVar, typeVariable, bVar));
        }
        if (!(type instanceof ParameterizedType)) {
            if (type instanceof GenericArrayType) {
                return Types.c(c(((GenericArrayType) type).getGenericComponentType()));
            }
            if (!(type instanceof WildcardType)) {
                return type;
            }
            WildcardType wildcardType = (WildcardType) type;
            return new Types.WildcardTypeImpl(d(wildcardType.getLowerBounds()), d(wildcardType.getUpperBounds()));
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        Type ownerType = parameterizedType.getOwnerType();
        Type typeC = ownerType == null ? null : c(ownerType);
        Type typeC2 = c(parameterizedType.getRawType());
        Type[] typeArrD = d(parameterizedType.getActualTypeArguments());
        Class<?> cls = (Class) typeC2;
        com.google.common.base.i iVar = Types.f20948a;
        if (typeC == null) {
            return new Types.ParameterizedTypeImpl(Types.ClassOwnership.JVM_BEHAVIOR.getOwnerType(cls), cls, typeArrD);
        }
        o.c(cls, cls.getEnclosingClass() != null, "Owner type for unenclosed %s");
        return new Types.ParameterizedTypeImpl(typeC, cls, typeArrD);
    }

    public final Type[] d(Type[] typeArr) {
        Type[] typeArr2 = new Type[typeArr.length];
        for (int i10 = 0; i10 < typeArr.length; i10++) {
            typeArr2[i10] = c(typeArr[i10]);
        }
        return typeArr2;
    }
}
