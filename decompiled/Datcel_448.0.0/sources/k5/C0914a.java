package k5;

import U4.e;
import b5.d;
import b5.h;
import b5.k;
import b5.n;
import b5.q;
import j5.AbstractC0876n;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.Locale;

/* renamed from: k5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0914a {

    /* renamed from: a, reason: collision with root package name */
    public final Class f13698a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f13699b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f13700c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f13701d;

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f13702e;

    public C0914a(Class cls) {
        this.f13698a = cls;
        cls.isAnnotationPresent(q.class);
        cls.isAnnotationPresent(k.class);
        this.f13699b = new HashMap();
        this.f13701d = new HashMap();
        this.f13700c = new HashMap();
        this.f13702e = new HashMap();
        try {
            cls.getDeclaredConstructor(new Class[0]).setAccessible(true);
        } catch (NoSuchMethodException unused) {
        }
        Method[] methods = cls.getMethods();
        int length = methods.length;
        int i9 = 0;
        while (true) {
            Class cls2 = Void.TYPE;
            if (i9 >= length) {
                for (Field field : cls.getFields()) {
                    if (!field.getDeclaringClass().equals(Object.class) && Modifier.isPublic(field.getModifiers()) && !Modifier.isStatic(field.getModifiers()) && !Modifier.isTransient(field.getModifiers()) && !field.isAnnotationPresent(h.class)) {
                        String b9 = b(field);
                        a(b9 == null ? field.getName() : b9);
                    }
                }
                HashMap hashMap = new HashMap();
                Class cls3 = cls;
                do {
                    for (Method method : cls3.getDeclaredMethods()) {
                        if (method.getName().startsWith("set") && !method.getDeclaringClass().equals(Object.class) && !Modifier.isStatic(method.getModifiers()) && method.getReturnType().equals(cls2) && method.getParameterTypes().length == 1 && !method.isAnnotationPresent(h.class)) {
                            String d4 = d(method);
                            String str = (String) this.f13699b.get(d4.toLowerCase(Locale.US));
                            if (str == null) {
                                continue;
                            } else {
                                if (!str.equals(d4)) {
                                    throw new d("Found setter with invalid case-sensitive name: " + method.getName());
                                }
                                if (method.isBridge()) {
                                    hashMap.put(d4, method);
                                } else {
                                    Method method2 = (Method) this.f13701d.get(d4);
                                    Method method3 = (Method) hashMap.get(d4);
                                    if (method2 == null) {
                                        method.setAccessible(true);
                                        this.f13701d.put(d4, method);
                                    } else if (!c(method, method2) && (method3 == null || !c(method, method3))) {
                                        throw new d("Found a conflicting setters with name: " + method.getName() + " (conflicts with " + method2.getName() + " defined on " + method2.getDeclaringClass().getName() + ")");
                                    }
                                }
                            }
                        }
                    }
                    for (Field field2 : cls3.getDeclaredFields()) {
                        String b10 = b(field2);
                        b10 = b10 == null ? field2.getName() : b10;
                        if (this.f13699b.containsKey(b10.toLowerCase(Locale.US)) && !this.f13702e.containsKey(b10)) {
                            field2.setAccessible(true);
                            this.f13702e.put(b10, field2);
                        }
                    }
                    cls3 = cls3.getSuperclass();
                    if (cls3 == null) {
                        break;
                    }
                } while (!cls3.equals(Object.class));
                if (this.f13699b.isEmpty()) {
                    throw new d("No properties to serialize found on class ".concat(cls.getName()));
                }
                return;
            }
            Method method4 = methods[i9];
            if ((method4.getName().startsWith("get") || method4.getName().startsWith("is")) && !method4.getDeclaringClass().equals(Object.class) && Modifier.isPublic(method4.getModifiers()) && !Modifier.isStatic(method4.getModifiers()) && !method4.getReturnType().equals(cls2) && method4.getParameterTypes().length == 0 && !method4.isBridge() && !method4.isAnnotationPresent(h.class)) {
                String d7 = d(method4);
                a(d7);
                method4.setAccessible(true);
                if (this.f13700c.containsKey(d7)) {
                    throw new d("Found conflicting getters for name: " + method4.getName());
                }
                this.f13700c.put(d7, method4);
            }
            i9++;
        }
    }

    public static String b(AccessibleObject accessibleObject) {
        if (accessibleObject.isAnnotationPresent(n.class)) {
            return ((n) accessibleObject.getAnnotation(n.class)).value();
        }
        return null;
    }

    public static boolean c(Method method, Method method2) {
        AbstractC0876n.b("Expected override from a base class", method.getDeclaringClass().isAssignableFrom(method2.getDeclaringClass()));
        Class<?> returnType = method.getReturnType();
        Class cls = Void.TYPE;
        AbstractC0876n.b("Expected void return type", returnType.equals(cls));
        AbstractC0876n.b("Expected void return type", method2.getReturnType().equals(cls));
        Class<?>[] parameterTypes = method.getParameterTypes();
        Class<?>[] parameterTypes2 = method2.getParameterTypes();
        AbstractC0876n.b("Expected exactly one parameter", parameterTypes.length == 1);
        AbstractC0876n.b("Expected exactly one parameter", parameterTypes2.length == 1);
        return method.getName().equals(method2.getName()) && parameterTypes[0].equals(parameterTypes2[0]);
    }

    public static String d(Method method) {
        String b9 = b(method);
        if (b9 != null) {
            return b9;
        }
        String name = method.getName();
        String[] strArr = {"get", "set", "is"};
        String str = null;
        for (int i9 = 0; i9 < 3; i9++) {
            String str2 = strArr[i9];
            if (name.startsWith(str2)) {
                str = str2;
            }
        }
        if (str == null) {
            throw new IllegalArgumentException(e.h("Unknown Bean prefix for method: ", name));
        }
        char[] charArray = name.substring(str.length()).toCharArray();
        for (int i10 = 0; i10 < charArray.length && Character.isUpperCase(charArray[i10]); i10++) {
            charArray[i10] = Character.toLowerCase(charArray[i10]);
        }
        return new String(charArray);
    }

    public final void a(String str) {
        Locale locale = Locale.US;
        String str2 = (String) this.f13699b.put(str.toLowerCase(locale), str);
        if (str2 == null || str.equals(str2)) {
            return;
        }
        throw new d("Found two getters or fields with conflicting case sensitivity for property: " + str.toLowerCase(locale));
    }
}
