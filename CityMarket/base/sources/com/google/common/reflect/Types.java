package com.google.common.reflect;

import com.google.common.base.l;
import com.google.common.base.o;
import com.google.common.base.r;
import com.google.common.base.s;
import com.google.common.collect.AbstractC2395t;
import com.google.common.collect.AbstractC2396u;
import com.google.common.collect.AbstractIterator;
import com.google.common.collect.B;
import com.google.common.collect.C;
import com.google.common.collect.S;
import com.google.common.collect.V;
import com.google.common.collect.W;
import java.io.Serializable;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.security.AccessControlException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public final class Types {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.google.common.base.i f20948a;

    public enum ClassOwnership {
        OWNED_BY_ENCLOSING_CLASS { // from class: com.google.common.reflect.Types.ClassOwnership.1
            @Override // com.google.common.reflect.Types.ClassOwnership
            public Class<?> getOwnerType(Class<?> cls) {
                return cls.getEnclosingClass();
            }
        },
        LOCAL_CLASS_HAS_NO_OWNER { // from class: com.google.common.reflect.Types.ClassOwnership.2
            @Override // com.google.common.reflect.Types.ClassOwnership
            public Class<?> getOwnerType(Class<?> cls) {
                if (cls.isLocalClass()) {
                    return null;
                }
                return cls.getEnclosingClass();
            }
        };

        static final ClassOwnership JVM_BEHAVIOR = detectJvmBehavior();

        public class a<T> {
        }

        public class b extends a<String> {
        }

        /* synthetic */ ClassOwnership(i iVar) {
            this();
        }

        private static ClassOwnership detectJvmBehavior() {
            new b();
            ParameterizedType parameterizedType = (ParameterizedType) b.class.getGenericSuperclass();
            Objects.requireNonNull(parameterizedType);
            ParameterizedType parameterizedType2 = parameterizedType;
            for (ClassOwnership classOwnership : values()) {
                if (classOwnership.getOwnerType(a.class) == parameterizedType2.getOwnerType()) {
                    return classOwnership;
                }
            }
            throw new AssertionError();
        }

        public abstract Class<?> getOwnerType(Class<?> cls);
    }

    public static final class GenericArrayTypeImpl implements GenericArrayType, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Type f20949a;

        public GenericArrayTypeImpl(Type type) {
            this.f20949a = JavaVersion.CURRENT.usedInGenericType(type);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof GenericArrayType)) {
                return false;
            }
            return l.a(this.f20949a, ((GenericArrayType) obj).getGenericComponentType());
        }

        @Override // java.lang.reflect.GenericArrayType
        public final Type getGenericComponentType() {
            return this.f20949a;
        }

        public final int hashCode() {
            return this.f20949a.hashCode();
        }

        public final String toString() {
            com.google.common.base.i iVar = Types.f20948a;
            Type type = this.f20949a;
            return String.valueOf(type instanceof Class ? ((Class) type).getName() : type.toString()).concat(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.google.common.reflect.Types$JavaVersion, still in use, count: 1, list:
      (r0v0 com.google.common.reflect.Types$JavaVersion) from 0x0063: SPUT (r0v0 com.google.common.reflect.Types$JavaVersion) com.google.common.reflect.Types.JavaVersion.CURRENT com.google.common.reflect.Types$JavaVersion
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static abstract class JavaVersion {
        JAVA6 { // from class: com.google.common.reflect.Types.JavaVersion.1
            @Override // com.google.common.reflect.Types.JavaVersion
            public GenericArrayType newArrayType(Type type) {
                return new GenericArrayTypeImpl(type);
            }

            @Override // com.google.common.reflect.Types.JavaVersion
            public Type usedInGenericType(Type type) {
                type.getClass();
                if (!(type instanceof Class)) {
                    return type;
                }
                Class cls = (Class) type;
                return cls.isArray() ? new GenericArrayTypeImpl(cls.getComponentType()) : type;
            }
        },
        JAVA7 { // from class: com.google.common.reflect.Types.JavaVersion.2
            @Override // com.google.common.reflect.Types.JavaVersion
            public Type newArrayType(Type type) {
                if (!(type instanceof Class)) {
                    return new GenericArrayTypeImpl(type);
                }
                com.google.common.base.i iVar = Types.f20948a;
                return Array.newInstance((Class<?>) type, 0).getClass();
            }

            @Override // com.google.common.reflect.Types.JavaVersion
            public Type usedInGenericType(Type type) {
                type.getClass();
                return type;
            }
        },
        JAVA8 { // from class: com.google.common.reflect.Types.JavaVersion.3
            @Override // com.google.common.reflect.Types.JavaVersion
            public Type newArrayType(Type type) {
                return JavaVersion.JAVA7.newArrayType(type);
            }

            @Override // com.google.common.reflect.Types.JavaVersion
            public String typeName(Type type) {
                try {
                    return (String) Type.class.getMethod("getTypeName", null).invoke(type, null);
                } catch (IllegalAccessException e10) {
                    throw new RuntimeException(e10);
                } catch (NoSuchMethodException unused) {
                    throw new AssertionError("Type.getTypeName should be available in Java 8");
                } catch (InvocationTargetException e11) {
                    throw new RuntimeException(e11);
                }
            }

            @Override // com.google.common.reflect.Types.JavaVersion
            public Type usedInGenericType(Type type) {
                return JavaVersion.JAVA7.usedInGenericType(type);
            }
        },
        JAVA9 { // from class: com.google.common.reflect.Types.JavaVersion.4
            @Override // com.google.common.reflect.Types.JavaVersion
            public boolean jdkTypeDuplicatesOwnerName() {
                return false;
            }

            @Override // com.google.common.reflect.Types.JavaVersion
            public Type newArrayType(Type type) {
                return JavaVersion.JAVA8.newArrayType(type);
            }

            @Override // com.google.common.reflect.Types.JavaVersion
            public String typeName(Type type) {
                return JavaVersion.JAVA8.typeName(type);
            }

            @Override // com.google.common.reflect.Types.JavaVersion
            public Type usedInGenericType(Type type) {
                return JavaVersion.JAVA8.usedInGenericType(type);
            }
        };

        static final JavaVersion CURRENT;

        public class a extends com.google.common.reflect.b<Map.Entry<String, int[][]>> {
        }

        public class b extends com.google.common.reflect.b<int[]> {
        }

        static {
            if (AnnotatedElement.class.isAssignableFrom(TypeVariable.class)) {
                if (new a().a().toString().contains("java.util.Map.java.util.Map")) {
                    CURRENT = javaVersion;
                    return;
                } else {
                    CURRENT = javaVersion;
                    return;
                }
            }
            if (new b().a() instanceof Class) {
                CURRENT = javaVersion;
            } else {
                CURRENT = javaVersion;
            }
        }

        private JavaVersion(String str, int i10) {
            super(str, i10);
        }

        public /* synthetic */ JavaVersion(String str, int i10, i iVar) {
            this(str, i10);
        }

        public static JavaVersion valueOf(String str) {
            return (JavaVersion) Enum.valueOf(JavaVersion.class, str);
        }

        public static JavaVersion[] values() {
            return (JavaVersion[]) $VALUES.clone();
        }

        public boolean jdkTypeDuplicatesOwnerName() {
            return true;
        }

        public abstract Type newArrayType(Type type);

        public String typeName(Type type) {
            com.google.common.base.i iVar = Types.f20948a;
            return type instanceof Class ? ((Class) type).getName() : type.toString();
        }

        public final AbstractC2395t<Type> usedInGenericType(Type[] typeArr) {
            AbstractC2395t.b bVar = AbstractC2395t.f20876b;
            AbstractC2395t.a aVar = new AbstractC2395t.a();
            for (Type type : typeArr) {
                aVar.e(usedInGenericType(type));
            }
            return aVar.f();
        }

        public abstract Type usedInGenericType(Type type);
    }

    public static final class ParameterizedTypeImpl implements ParameterizedType, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Type f20950a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AbstractC2395t<Type> f20951b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Class<?> f20952c;

        public ParameterizedTypeImpl(Type type, Class<?> cls, Type[] typeArr) {
            cls.getClass();
            o.e(typeArr.length == cls.getTypeParameters().length);
            Types.b(typeArr, "type parameter");
            this.f20950a = type;
            this.f20952c = cls;
            this.f20951b = JavaVersion.CURRENT.usedInGenericType(typeArr);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) obj;
            if (!this.f20952c.equals(parameterizedType.getRawType())) {
                return false;
            }
            if (!l.a(this.f20950a, parameterizedType.getOwnerType())) {
                return false;
            }
            com.google.common.base.i iVar = Types.f20948a;
            return Arrays.equals((Type[]) this.f20951b.toArray(new Type[0]), parameterizedType.getActualTypeArguments());
        }

        @Override // java.lang.reflect.ParameterizedType
        public final Type[] getActualTypeArguments() {
            com.google.common.base.i iVar = Types.f20948a;
            return (Type[]) this.f20951b.toArray(new Type[0]);
        }

        @Override // java.lang.reflect.ParameterizedType
        public final Type getOwnerType() {
            return this.f20950a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public final Type getRawType() {
            return this.f20952c;
        }

        public final int hashCode() {
            Type type = this.f20950a;
            return ((type == null ? 0 : type.hashCode()) ^ this.f20951b.hashCode()) ^ this.f20952c.hashCode();
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder();
            Type type = this.f20950a;
            if (type != null) {
                JavaVersion javaVersion = JavaVersion.CURRENT;
                if (javaVersion.jdkTypeDuplicatesOwnerName()) {
                    sb2.append(javaVersion.typeName(type));
                    sb2.append('.');
                }
            }
            sb2.append(this.f20952c.getName());
            sb2.append('<');
            com.google.common.base.i iVar = Types.f20948a;
            final JavaVersion javaVersion2 = JavaVersion.CURRENT;
            Objects.requireNonNull(javaVersion2);
            com.google.common.base.g gVar = new com.google.common.base.g() { // from class: com.google.common.reflect.j
                @Override // com.google.common.base.g
                public final Object apply(Object obj) {
                    return javaVersion2.typeName((Type) obj);
                }
            };
            AbstractC2395t<Type> abstractC2395t = this.f20951b;
            abstractC2395t.getClass();
            C c10 = new C(abstractC2395t, gVar);
            iVar.getClass();
            Iterator<Object> it = c10.iterator();
            StringBuilder sb3 = new StringBuilder();
            iVar.a(sb3, it);
            sb2.append(sb3.toString());
            sb2.append('>');
            return sb2.toString();
        }
    }

    public static final class WildcardTypeImpl implements WildcardType, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AbstractC2395t<Type> f20953a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final AbstractC2395t<Type> f20954b;

        public WildcardTypeImpl(Type[] typeArr, Type[] typeArr2) {
            Types.b(typeArr, "lower bound for wildcard");
            Types.b(typeArr2, "upper bound for wildcard");
            JavaVersion javaVersion = JavaVersion.CURRENT;
            this.f20953a = javaVersion.usedInGenericType(typeArr);
            this.f20954b = javaVersion.usedInGenericType(typeArr2);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof WildcardType)) {
                return false;
            }
            WildcardType wildcardType = (WildcardType) obj;
            if (this.f20953a.equals(Arrays.asList(wildcardType.getLowerBounds()))) {
                return this.f20954b.equals(Arrays.asList(wildcardType.getUpperBounds()));
            }
            return false;
        }

        @Override // java.lang.reflect.WildcardType
        public final Type[] getLowerBounds() {
            com.google.common.base.i iVar = Types.f20948a;
            return (Type[]) this.f20953a.toArray(new Type[0]);
        }

        @Override // java.lang.reflect.WildcardType
        public final Type[] getUpperBounds() {
            com.google.common.base.i iVar = Types.f20948a;
            return (Type[]) this.f20954b.toArray(new Type[0]);
        }

        public final int hashCode() {
            return this.f20953a.hashCode() ^ this.f20954b.hashCode();
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("?");
            AbstractC2395t.b bVarListIterator = this.f20953a.listIterator(0);
            while (bVarListIterator.hasNext()) {
                Type type = (Type) bVarListIterator.next();
                sb2.append(" super ");
                sb2.append(JavaVersion.CURRENT.typeName(type));
            }
            com.google.common.base.i iVar = Types.f20948a;
            s sVar = new s(new r(Object.class));
            AbstractC2395t<Type> abstractC2395t = this.f20954b;
            abstractC2395t.getClass();
            Iterator<Object> it = new B(abstractC2395t, sVar).iterator();
            while (true) {
                AbstractIterator abstractIterator = (AbstractIterator) it;
                if (!abstractIterator.hasNext()) {
                    return sb2.toString();
                }
                Type type2 = (Type) abstractIterator.next();
                sb2.append(" extends ");
                sb2.append(JavaVersion.CURRENT.typeName(type2));
            }
        }
    }

    public static final class a<X> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final boolean f20955a = !a.class.getTypeParameters()[0].equals(Types.d(a.class, "X", new Type[0]));
    }

    public static final class b<D extends GenericDeclaration> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final D f20956a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f20957b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final V f20958c;

        public b(D d10, String str, Type[] typeArr) {
            V vI;
            Types.b(typeArr, "bound for type variable");
            d10.getClass();
            this.f20956a = d10;
            str.getClass();
            this.f20957b = str;
            AbstractC2395t.b bVar = AbstractC2395t.f20876b;
            if (typeArr.length == 0) {
                vI = V.f20803e;
            } else {
                Object[] objArr = (Object[]) typeArr.clone();
                S.a(objArr.length, objArr);
                vI = AbstractC2395t.i(objArr.length, objArr);
            }
            this.f20958c = vI;
        }

        public final boolean equals(Object obj) {
            boolean z10 = a.f20955a;
            D d10 = this.f20956a;
            String str = this.f20957b;
            if (!z10) {
                if (!(obj instanceof TypeVariable)) {
                    return false;
                }
                TypeVariable typeVariable = (TypeVariable) obj;
                return str.equals(typeVariable.getName()) && d10.equals(typeVariable.getGenericDeclaration());
            }
            if (obj == null || !Proxy.isProxyClass(obj.getClass()) || !(Proxy.getInvocationHandler(obj) instanceof c)) {
                return false;
            }
            b<?> bVar = ((c) Proxy.getInvocationHandler(obj)).f20960a;
            return str.equals(bVar.f20957b) && d10.equals(bVar.f20956a) && this.f20958c.equals(bVar.f20958c);
        }

        public final int hashCode() {
            return this.f20956a.hashCode() ^ this.f20957b.hashCode();
        }

        public final String toString() {
            return this.f20957b;
        }
    }

    public static final class c implements InvocationHandler {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final W f20959b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b<?> f20960a;

        static {
            AbstractC2396u.a aVar = new AbstractC2396u.a();
            for (Method method : b.class.getMethods()) {
                if (method.getDeclaringClass().equals(b.class)) {
                    try {
                        method.setAccessible(true);
                    } catch (AccessControlException unused) {
                    }
                    aVar.b(method.getName(), method);
                }
            }
            f20959b = aVar.a(false);
        }

        public c(b<?> bVar) {
            this.f20960a = bVar;
        }

        @Override // java.lang.reflect.InvocationHandler
        public final Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            String name = method.getName();
            Method method2 = (Method) f20959b.get(name);
            if (method2 == null) {
                throw new UnsupportedOperationException(name);
            }
            try {
                return method2.invoke(this.f20960a, objArr);
            } catch (InvocationTargetException e10) {
                throw e10.getCause();
            }
        }
    }

    static {
        com.google.common.base.j jVarB = com.google.common.base.j.b(", ");
        f20948a = new com.google.common.base.i(jVarB, jVarB, "null");
    }

    private Types() {
    }

    public static Type a(Type[] typeArr) {
        for (Type type : typeArr) {
            type.getClass();
            AtomicReference atomicReference = new AtomicReference();
            new i(atomicReference).a(type);
            Type type2 = (Type) atomicReference.get();
            if (type2 != null) {
                if (type2 instanceof Class) {
                    Class cls = (Class) type2;
                    if (cls.isPrimitive()) {
                        return cls;
                    }
                }
                return new WildcardTypeImpl(new Type[0], new Type[]{type2});
            }
        }
        return null;
    }

    public static void b(Type[] typeArr, String str) {
        for (Type type : typeArr) {
            if (type instanceof Class) {
                Class cls = (Class) type;
                o.f(!cls.isPrimitive(), "Primitive type '%s' used as %s", cls, str);
            }
        }
    }

    public static Type c(Type type) {
        if (!(type instanceof WildcardType)) {
            return JavaVersion.CURRENT.newArrayType(type);
        }
        WildcardType wildcardType = (WildcardType) type;
        Type[] lowerBounds = wildcardType.getLowerBounds();
        o.d("Wildcard cannot have more than one lower bounds.", lowerBounds.length <= 1);
        if (lowerBounds.length == 1) {
            return new WildcardTypeImpl(new Type[]{c(lowerBounds[0])}, new Type[]{Object.class});
        }
        Type[] upperBounds = wildcardType.getUpperBounds();
        o.d("Wildcard should have only one upper bound.", upperBounds.length == 1);
        return new WildcardTypeImpl(new Type[0], new Type[]{c(upperBounds[0])});
    }

    public static <D extends GenericDeclaration> TypeVariable<D> d(D d10, String str, Type... typeArr) {
        if (typeArr.length == 0) {
            typeArr = new Type[]{Object.class};
        }
        c cVar = new c(new b(d10, str, typeArr));
        o.c(TypeVariable.class, TypeVariable.class.isInterface(), "%s is not an interface");
        return (TypeVariable) TypeVariable.class.cast(Proxy.newProxyInstance(TypeVariable.class.getClassLoader(), new Class[]{TypeVariable.class}, cVar));
    }
}
