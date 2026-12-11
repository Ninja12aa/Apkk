package androidx.lifecycle;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* renamed from: androidx.lifecycle.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0679d {

    /* renamed from: c, reason: collision with root package name */
    public static final C0679d f6173c = new C0679d();

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f6174a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f6175b = new HashMap();

    public static void b(HashMap hashMap, C0678c c0678c, EnumC0689n enumC0689n, Class cls) {
        EnumC0689n enumC0689n2 = (EnumC0689n) hashMap.get(c0678c);
        if (enumC0689n2 == null || enumC0689n == enumC0689n2) {
            if (enumC0689n2 == null) {
                hashMap.put(c0678c, enumC0689n);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + c0678c.f6171b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + enumC0689n2 + ", new value " + enumC0689n);
    }

    public final C0677b a(Class cls, Method[] methodArr) {
        int i5;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = this.f6174a;
        if (superclass != null) {
            C0677b c0677b = (C0677b) hashMap2.get(superclass);
            if (c0677b == null) {
                c0677b = a(superclass, null);
            }
            hashMap.putAll(c0677b.f6169b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            C0677b c0677b2 = (C0677b) hashMap2.get(cls2);
            if (c0677b2 == null) {
                c0677b2 = a(cls2, null);
            }
            for (Map.Entry entry : c0677b2.f6169b.entrySet()) {
                b(hashMap, (C0678c) entry.getKey(), (EnumC0689n) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e6) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e6);
            }
        }
        boolean z2 = false;
        for (Method method : methodArr) {
            G g2 = (G) method.getAnnotation(G.class);
            if (g2 != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i5 = 0;
                } else {
                    if (!InterfaceC0695u.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i5 = 1;
                }
                EnumC0689n value = g2.value();
                if (parameterTypes.length > 1) {
                    if (!EnumC0689n.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (value != EnumC0689n.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i5 = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                b(hashMap, new C0678c(i5, method), value, cls);
                z2 = true;
            }
        }
        C0677b c0677b3 = new C0677b(hashMap);
        hashMap2.put(cls, c0677b3);
        this.f6175b.put(cls, Boolean.valueOf(z2));
        return c0677b3;
    }
}
