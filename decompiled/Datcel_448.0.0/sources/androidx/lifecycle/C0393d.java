package androidx.lifecycle;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* renamed from: androidx.lifecycle.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0393d {

    /* renamed from: c, reason: collision with root package name */
    public static final C0393d f9096c = new C0393d();

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f9097a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f9098b = new HashMap();

    public static void b(HashMap hashMap, C0392c c0392c, EnumC0402m enumC0402m, Class cls) {
        EnumC0402m enumC0402m2 = (EnumC0402m) hashMap.get(c0392c);
        if (enumC0402m2 == null || enumC0402m == enumC0402m2) {
            if (enumC0402m2 == null) {
                hashMap.put(c0392c, enumC0402m);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + c0392c.f9095b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + enumC0402m2 + ", new value " + enumC0402m);
    }

    public final C0391b a(Class cls, Method[] methodArr) {
        int i9;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = this.f9097a;
        if (superclass != null) {
            C0391b c0391b = (C0391b) hashMap2.get(superclass);
            if (c0391b == null) {
                c0391b = a(superclass, null);
            }
            hashMap.putAll(c0391b.f9093b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            C0391b c0391b2 = (C0391b) hashMap2.get(cls2);
            if (c0391b2 == null) {
                c0391b2 = a(cls2, null);
            }
            for (Map.Entry entry : c0391b2.f9093b.entrySet()) {
                b(hashMap, (C0392c) entry.getKey(), (EnumC0402m) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e9) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e9);
            }
        }
        boolean z8 = false;
        for (Method method : methodArr) {
            D d4 = (D) method.getAnnotation(D.class);
            if (d4 != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i9 = 0;
                } else {
                    if (!InterfaceC0408t.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i9 = 1;
                }
                EnumC0402m value = d4.value();
                if (parameterTypes.length > 1) {
                    if (!EnumC0402m.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (value != EnumC0402m.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i9 = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                b(hashMap, new C0392c(i9, method), value, cls);
                z8 = true;
            }
        }
        C0391b c0391b3 = new C0391b(hashMap);
        hashMap2.put(cls, c0391b3);
        this.f9098b.put(cls, Boolean.valueOf(z8));
        return c0391b3;
    }
}
