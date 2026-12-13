package T5;

import com.google.gson.internal.b;
import com.google.gson.internal.d;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public class a<T> {

    /* renamed from: a, reason: collision with root package name */
    private final Class<? super T> f6519a;

    /* renamed from: b, reason: collision with root package name */
    private final Type f6520b;

    /* renamed from: c, reason: collision with root package name */
    private final int f6521c;

    public a() {
        Type h9 = h();
        this.f6520b = h9;
        this.f6519a = d.g(h9);
        this.f6521c = h9.hashCode();
    }

    private static AssertionError a(Type type, Class<?>... clsArr) {
        StringBuilder sb = new StringBuilder("Unexpected type. Expected one of: ");
        for (Class<?> cls : clsArr) {
            sb.append(cls.getName());
            sb.append(", ");
        }
        sb.append("but got: ");
        sb.append(type.getClass().getName());
        sb.append(", for type token: ");
        sb.append(type.toString());
        sb.append('.');
        return new AssertionError(sb.toString());
    }

    public static <T> a<T> b(Class<T> cls) {
        return new a<>(cls);
    }

    public static a<?> c(Type type) {
        return new a<>(type);
    }

    public static a<?> d(Type type) {
        return new a<>(new com.google.gson.internal.a(type));
    }

    public static a<?> e(Type type, Type... typeArr) {
        Objects.requireNonNull(type);
        Objects.requireNonNull(typeArr);
        if (!(type instanceof Class)) {
            throw new IllegalArgumentException("rawType must be of type Class, but was " + type);
        }
        Class cls = (Class) type;
        TypeVariable<Class<T>>[] typeParameters = cls.getTypeParameters();
        int length = typeParameters.length;
        int length2 = typeArr.length;
        if (length2 != length) {
            throw new IllegalArgumentException(cls.getName() + " requires " + length + " type arguments, but got " + length2);
        }
        for (int i9 = 0; i9 < length; i9++) {
            Type type2 = typeArr[i9];
            Class<?> g2 = d.g(type2);
            TypeVariable<Class<T>> typeVariable = typeParameters[i9];
            for (Type type3 : typeVariable.getBounds()) {
                if (!d.g(type3).isAssignableFrom(g2)) {
                    throw new IllegalArgumentException("Type argument " + type2 + " does not satisfy bounds for type variable " + typeVariable + " declared by " + type);
                }
            }
        }
        return new a<>(new b(null, type, typeArr));
    }

    private Type h() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (genericSuperclass instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) genericSuperclass;
            if (parameterizedType.getRawType() == a.class) {
                return d.a(parameterizedType.getActualTypeArguments()[0]);
            }
        } else if (genericSuperclass == a.class) {
            throw new IllegalStateException("TypeToken must be created with a type argument: new TypeToken<...>() {}; When using code shrinkers (ProGuard, R8, ...) make sure that generic signatures are preserved.");
        }
        throw new IllegalStateException("Must only create direct subclasses of TypeToken");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r1v9 */
    private static boolean l(Type type, GenericArrayType genericArrayType) {
        Type genericComponentType = genericArrayType.getGenericComponentType();
        if (!(genericComponentType instanceof ParameterizedType)) {
            return true;
        }
        if (type instanceof GenericArrayType) {
            type = ((GenericArrayType) type).getGenericComponentType();
        } else if (type instanceof Class) {
            type = (Class) type;
            while (type.isArray()) {
                type = type.getComponentType();
            }
        }
        return m(type, (ParameterizedType) genericComponentType, new HashMap());
    }

    private static boolean m(Type type, ParameterizedType parameterizedType, Map<String, Type> map) {
        if (type == null) {
            return false;
        }
        if (parameterizedType.equals(type)) {
            return true;
        }
        Class g2 = d.g(type);
        ParameterizedType parameterizedType2 = type instanceof ParameterizedType ? (ParameterizedType) type : null;
        if (parameterizedType2 != null) {
            Type[] actualTypeArguments = parameterizedType2.getActualTypeArguments();
            TypeVariable<Class<T>>[] typeParameters = g2.getTypeParameters();
            for (int i9 = 0; i9 < actualTypeArguments.length; i9++) {
                Type type2 = actualTypeArguments[i9];
                TypeVariable<Class<T>> typeVariable = typeParameters[i9];
                while (type2 instanceof TypeVariable) {
                    type2 = map.get(((TypeVariable) type2).getName());
                }
                map.put(typeVariable.getName(), type2);
            }
            if (o(parameterizedType2, parameterizedType, map)) {
                return true;
            }
        }
        for (Type type3 : g2.getGenericInterfaces()) {
            if (m(type3, parameterizedType, new HashMap(map))) {
                return true;
            }
        }
        return m(g2.getGenericSuperclass(), parameterizedType, new HashMap(map));
    }

    private static boolean n(Type type, Type type2, Map<String, Type> map) {
        if (type2.equals(type)) {
            return true;
        }
        return (type instanceof TypeVariable) && type2.equals(map.get(((TypeVariable) type).getName()));
    }

    private static boolean o(ParameterizedType parameterizedType, ParameterizedType parameterizedType2, Map<String, Type> map) {
        if (!parameterizedType.getRawType().equals(parameterizedType2.getRawType())) {
            return false;
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        Type[] actualTypeArguments2 = parameterizedType2.getActualTypeArguments();
        for (int i9 = 0; i9 < actualTypeArguments.length; i9++) {
            if (!n(actualTypeArguments[i9], actualTypeArguments2[i9], map)) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof a) && d.d(this.f6520b, ((a) obj).f6520b);
    }

    public final Class<? super T> f() {
        return this.f6519a;
    }

    public final Type g() {
        return this.f6520b;
    }

    public final int hashCode() {
        return this.f6521c;
    }

    @Deprecated
    public boolean i(a<?> aVar) {
        return k(aVar.g());
    }

    @Deprecated
    public boolean j(Class<?> cls) {
        return k(cls);
    }

    @Deprecated
    public boolean k(Type type) {
        if (type == null) {
            return false;
        }
        if (this.f6520b.equals(type)) {
            return true;
        }
        Type type2 = this.f6520b;
        if (type2 instanceof Class) {
            return this.f6519a.isAssignableFrom(d.g(type));
        }
        if (type2 instanceof ParameterizedType) {
            return m(type, (ParameterizedType) type2, new HashMap());
        }
        if (type2 instanceof GenericArrayType) {
            return this.f6519a.isAssignableFrom(d.g(type)) && l(type, (GenericArrayType) this.f6520b);
        }
        throw a(type2, Class.class, ParameterizedType.class, GenericArrayType.class);
    }

    public final String toString() {
        return d.j(this.f6520b);
    }

    private a(Type type) {
        Objects.requireNonNull(type);
        Type a2 = d.a(type);
        this.f6520b = a2;
        this.f6519a = d.g(a2);
        this.f6521c = a2.hashCode();
    }
}
