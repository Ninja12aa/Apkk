package k4;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Properties;
import okhttp3.internal.url._UrlKt;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    static final Type[] f13221a = new Type[0];

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class a implements GenericArrayType, Serializable {

        /* renamed from: b, reason: collision with root package name */
        private final Type f13222b;

        public a(Type type) {
            this.f13222b = b.b(type);
        }

        public boolean equals(Object obj) {
            if ((obj instanceof GenericArrayType) && b.f(this, (GenericArrayType) obj)) {
                return true;
            }
            return false;
        }

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            return this.f13222b;
        }

        public int hashCode() {
            return this.f13222b.hashCode();
        }

        public String toString() {
            return b.u(this.f13222b) + _UrlKt.PATH_SEGMENT_ENCODE_SET_URI;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: k4.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0143b implements ParameterizedType, Serializable {

        /* renamed from: b, reason: collision with root package name */
        private final Type f13223b;

        /* renamed from: e, reason: collision with root package name */
        private final Type f13224e;

        /* renamed from: f, reason: collision with root package name */
        private final Type[] f13225f;

        public C0143b(Type type, Type type2, Type... typeArr) {
            Type b7;
            boolean z6;
            if (type2 instanceof Class) {
                Class cls = (Class) type2;
                boolean z7 = true;
                if (!Modifier.isStatic(cls.getModifiers()) && cls.getEnclosingClass() != null) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                if (type == null && !z6) {
                    z7 = false;
                }
                k4.a.a(z7);
            }
            if (type == null) {
                b7 = null;
            } else {
                b7 = b.b(type);
            }
            this.f13223b = b7;
            this.f13224e = b.b(type2);
            Type[] typeArr2 = (Type[]) typeArr.clone();
            this.f13225f = typeArr2;
            int length = typeArr2.length;
            for (int i6 = 0; i6 < length; i6++) {
                k4.a.b(this.f13225f[i6]);
                b.c(this.f13225f[i6]);
                Type[] typeArr3 = this.f13225f;
                typeArr3[i6] = b.b(typeArr3[i6]);
            }
        }

        public boolean equals(Object obj) {
            if ((obj instanceof ParameterizedType) && b.f(this, (ParameterizedType) obj)) {
                return true;
            }
            return false;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return (Type[]) this.f13225f.clone();
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return this.f13223b;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f13224e;
        }

        public int hashCode() {
            return (Arrays.hashCode(this.f13225f) ^ this.f13224e.hashCode()) ^ b.m(this.f13223b);
        }

        public String toString() {
            int length = this.f13225f.length;
            if (length == 0) {
                return b.u(this.f13224e);
            }
            StringBuilder sb = new StringBuilder((length + 1) * 30);
            sb.append(b.u(this.f13224e));
            sb.append("<");
            sb.append(b.u(this.f13225f[0]));
            for (int i6 = 1; i6 < length; i6++) {
                sb.append(", ");
                sb.append(b.u(this.f13225f[i6]));
            }
            sb.append(">");
            return sb.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static final class c implements WildcardType, Serializable {

        /* renamed from: b, reason: collision with root package name */
        private final Type f13226b;

        /* renamed from: e, reason: collision with root package name */
        private final Type f13227e;

        public c(Type[] typeArr, Type[] typeArr2) {
            boolean z6;
            boolean z7;
            if (typeArr2.length <= 1) {
                z6 = true;
            } else {
                z6 = false;
            }
            k4.a.a(z6);
            if (typeArr.length == 1) {
                z7 = true;
            } else {
                z7 = false;
            }
            k4.a.a(z7);
            if (typeArr2.length == 1) {
                k4.a.b(typeArr2[0]);
                b.c(typeArr2[0]);
                k4.a.a(typeArr[0] == Object.class);
                this.f13227e = b.b(typeArr2[0]);
                this.f13226b = Object.class;
                return;
            }
            k4.a.b(typeArr[0]);
            b.c(typeArr[0]);
            this.f13227e = null;
            this.f13226b = b.b(typeArr[0]);
        }

        public boolean equals(Object obj) {
            if ((obj instanceof WildcardType) && b.f(this, (WildcardType) obj)) {
                return true;
            }
            return false;
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            Type type = this.f13227e;
            if (type != null) {
                return new Type[]{type};
            }
            return b.f13221a;
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            return new Type[]{this.f13226b};
        }

        public int hashCode() {
            int i6;
            Type type = this.f13227e;
            if (type != null) {
                i6 = type.hashCode() + 31;
            } else {
                i6 = 1;
            }
            return i6 ^ (this.f13226b.hashCode() + 31);
        }

        public String toString() {
            if (this.f13227e != null) {
                return "? super " + b.u(this.f13227e);
            }
            if (this.f13226b == Object.class) {
                return "?";
            }
            return "? extends " + b.u(this.f13226b);
        }
    }

    public static GenericArrayType a(Type type) {
        return new a(type);
    }

    public static Type b(Type type) {
        if (type instanceof Class) {
            Class cls = (Class) type;
            if (cls.isArray()) {
                return new a(b(cls.getComponentType()));
            }
            return cls;
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            return new C0143b(parameterizedType.getOwnerType(), parameterizedType.getRawType(), parameterizedType.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            return new a(((GenericArrayType) type).getGenericComponentType());
        }
        if (type instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType) type;
            return new c(wildcardType.getUpperBounds(), wildcardType.getLowerBounds());
        }
        return type;
    }

    static void c(Type type) {
        boolean z6;
        if ((type instanceof Class) && ((Class) type).isPrimitive()) {
            z6 = false;
        } else {
            z6 = true;
        }
        k4.a.a(z6);
    }

    private static Class d(TypeVariable typeVariable) {
        GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
        if (genericDeclaration instanceof Class) {
            return (Class) genericDeclaration;
        }
        return null;
    }

    static boolean e(Object obj, Object obj2) {
        if (obj != obj2) {
            if (obj == null || !obj.equals(obj2)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean f(Type type, Type type2) {
        if (type == type2) {
            return true;
        }
        if (type instanceof Class) {
            return type.equals(type2);
        }
        if (type instanceof ParameterizedType) {
            if (!(type2 instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            ParameterizedType parameterizedType2 = (ParameterizedType) type2;
            if (e(parameterizedType.getOwnerType(), parameterizedType2.getOwnerType()) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments())) {
                return true;
            }
            return false;
        }
        if (type instanceof GenericArrayType) {
            if (!(type2 instanceof GenericArrayType)) {
                return false;
            }
            return f(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
        }
        if (type instanceof WildcardType) {
            if (!(type2 instanceof WildcardType)) {
                return false;
            }
            WildcardType wildcardType = (WildcardType) type;
            WildcardType wildcardType2 = (WildcardType) type2;
            if (Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) && Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds())) {
                return true;
            }
            return false;
        }
        if (!(type instanceof TypeVariable) || !(type2 instanceof TypeVariable)) {
            return false;
        }
        TypeVariable typeVariable = (TypeVariable) type;
        TypeVariable typeVariable2 = (TypeVariable) type2;
        if (typeVariable.getGenericDeclaration() == typeVariable2.getGenericDeclaration() && typeVariable.getName().equals(typeVariable2.getName())) {
            return true;
        }
        return false;
    }

    public static Type g(Type type) {
        if (type instanceof GenericArrayType) {
            return ((GenericArrayType) type).getGenericComponentType();
        }
        return ((Class) type).getComponentType();
    }

    public static Type h(Type type, Class cls) {
        Type l6 = l(type, cls, Collection.class);
        if (l6 instanceof WildcardType) {
            l6 = ((WildcardType) l6).getUpperBounds()[0];
        }
        if (l6 instanceof ParameterizedType) {
            return ((ParameterizedType) l6).getActualTypeArguments()[0];
        }
        return Object.class;
    }

    static Type i(Type type, Class cls, Class cls2) {
        if (cls2 == cls) {
            return type;
        }
        if (cls2.isInterface()) {
            Class<?>[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            for (int i6 = 0; i6 < length; i6++) {
                Class<?> cls3 = interfaces[i6];
                if (cls3 == cls2) {
                    return cls.getGenericInterfaces()[i6];
                }
                if (cls2.isAssignableFrom(cls3)) {
                    return i(cls.getGenericInterfaces()[i6], interfaces[i6], cls2);
                }
            }
        }
        if (!cls.isInterface()) {
            while (cls != Object.class) {
                Class<?> superclass = cls.getSuperclass();
                if (superclass == cls2) {
                    return cls.getGenericSuperclass();
                }
                if (cls2.isAssignableFrom(superclass)) {
                    return i(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    public static Type[] j(Type type, Class cls) {
        if (type == Properties.class) {
            return new Type[]{String.class, String.class};
        }
        Type l6 = l(type, cls, Map.class);
        if (l6 instanceof ParameterizedType) {
            return ((ParameterizedType) l6).getActualTypeArguments();
        }
        return new Type[]{Object.class, Object.class};
    }

    public static Class k(Type type) {
        String name;
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            k4.a.a(rawType instanceof Class);
            return (Class) rawType;
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance((Class<?>) k(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            return k(((WildcardType) type).getUpperBounds()[0]);
        }
        if (type == null) {
            name = "null";
        } else {
            name = type.getClass().getName();
        }
        throw new IllegalArgumentException("Expected a Class, ParameterizedType, or GenericArrayType, but <" + type + "> is of type " + name);
    }

    static Type l(Type type, Class cls, Class cls2) {
        if (type instanceof WildcardType) {
            type = ((WildcardType) type).getUpperBounds()[0];
        }
        k4.a.a(cls2.isAssignableFrom(cls));
        return p(type, cls, i(type, cls, cls2));
    }

    static int m(Object obj) {
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    private static int n(Object[] objArr, Object obj) {
        int length = objArr.length;
        for (int i6 = 0; i6 < length; i6++) {
            if (obj.equals(objArr[i6])) {
                return i6;
            }
        }
        throw new NoSuchElementException();
    }

    public static ParameterizedType o(Type type, Type type2, Type... typeArr) {
        return new C0143b(type, type2, typeArr);
    }

    public static Type p(Type type, Class cls, Type type2) {
        return q(type, cls, type2, new HashMap());
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x00dc, code lost:
    
        if (r0 == null) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x00de, code lost:
    
        r12.put(r0, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x00e1, code lost:
    
        return r11;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v10, types: [java.lang.reflect.Type, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v11, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.reflect.ParameterizedType] */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.reflect.GenericArrayType] */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Type q(Type type, Class cls, Type type2, Map map) {
        Type o6;
        TypeVariable typeVariable = null;
        while (true) {
            if (type2 instanceof TypeVariable) {
                TypeVariable typeVariable2 = type2;
                Type type3 = (Type) map.get(typeVariable2);
                Class cls2 = Void.TYPE;
                if (type3 != null) {
                    if (type3 == cls2) {
                        return type2;
                    }
                    return type3;
                }
                map.put(typeVariable2, cls2);
                if (typeVariable == null) {
                    typeVariable = typeVariable2;
                }
                type2 = r(type, cls, typeVariable2);
                if (type2 == typeVariable2) {
                    break;
                }
            } else {
                if (type2 instanceof Class) {
                    Class cls3 = type2;
                    if (cls3.isArray()) {
                        Class<?> componentType = cls3.getComponentType();
                        Type q6 = q(type, cls, componentType, map);
                        if (e(componentType, q6)) {
                            type2 = cls3;
                        } else {
                            o6 = a(q6);
                            type2 = o6;
                        }
                    }
                }
                if (type2 instanceof GenericArrayType) {
                    type2 = (GenericArrayType) type2;
                    Type genericComponentType = type2.getGenericComponentType();
                    Type q7 = q(type, cls, genericComponentType, map);
                    if (!e(genericComponentType, q7)) {
                        o6 = a(q7);
                        type2 = o6;
                    }
                } else {
                    if (type2 instanceof ParameterizedType) {
                        type2 = (ParameterizedType) type2;
                        Type ownerType = type2.getOwnerType();
                        Type q8 = q(type, cls, ownerType, map);
                        boolean z6 = !e(q8, ownerType);
                        Type[] actualTypeArguments = type2.getActualTypeArguments();
                        int length = actualTypeArguments.length;
                        for (int i6 = 0; i6 < length; i6++) {
                            Type q9 = q(type, cls, actualTypeArguments[i6], map);
                            if (!e(q9, actualTypeArguments[i6])) {
                                if (!z6) {
                                    actualTypeArguments = (Type[]) actualTypeArguments.clone();
                                    z6 = true;
                                }
                                actualTypeArguments[i6] = q9;
                            }
                        }
                        if (z6) {
                            o6 = o(q8, type2.getRawType(), actualTypeArguments);
                            type2 = o6;
                        }
                    } else if (type2 instanceof WildcardType) {
                        type2 = (WildcardType) type2;
                        Type[] lowerBounds = type2.getLowerBounds();
                        Type[] upperBounds = type2.getUpperBounds();
                        if (lowerBounds.length == 1) {
                            Type q10 = q(type, cls, lowerBounds[0], map);
                            if (q10 != lowerBounds[0]) {
                                type2 = t(q10);
                            }
                        } else if (upperBounds.length == 1) {
                            Type q11 = q(type, cls, upperBounds[0], map);
                            if (q11 != upperBounds[0]) {
                                type2 = s(q11);
                            }
                        }
                    }
                }
            }
        }
    }

    static Type r(Type type, Class cls, TypeVariable typeVariable) {
        Class d6 = d(typeVariable);
        if (d6 != null) {
            Type i6 = i(type, cls, d6);
            if (i6 instanceof ParameterizedType) {
                return ((ParameterizedType) i6).getActualTypeArguments()[n(d6.getTypeParameters(), typeVariable)];
            }
        }
        return typeVariable;
    }

    public static WildcardType s(Type type) {
        Type[] typeArr;
        if (type instanceof WildcardType) {
            typeArr = ((WildcardType) type).getUpperBounds();
        } else {
            typeArr = new Type[]{type};
        }
        return new c(typeArr, f13221a);
    }

    public static WildcardType t(Type type) {
        Type[] typeArr;
        if (type instanceof WildcardType) {
            typeArr = ((WildcardType) type).getLowerBounds();
        } else {
            typeArr = new Type[]{type};
        }
        return new c(new Type[]{Object.class}, typeArr);
    }

    public static String u(Type type) {
        if (type instanceof Class) {
            return ((Class) type).getName();
        }
        return type.toString();
    }
}
