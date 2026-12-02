package androidx.lifecycle;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: androidx.lifecycle.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0706d {

    /* renamed from: c, reason: collision with root package name */
    public static final C0706d f6042c = new C0706d();

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f6043a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f6044b = new HashMap();

    public static void b(HashMap hashMap, C0705c c0705c, EnumC0716n enumC0716n, Class cls) {
        EnumC0716n enumC0716n2 = (EnumC0716n) hashMap.get(c0705c);
        if (enumC0716n2 != null && enumC0716n != enumC0716n2) {
            throw new IllegalArgumentException("Method " + c0705c.f6041b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + enumC0716n2 + ", new value " + enumC0716n);
        }
        if (enumC0716n2 == null) {
            hashMap.put(c0705c, enumC0716n);
        }
    }

    public final C0704b a(Class cls, Method[] methodArr) {
        int i6;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = this.f6043a;
        if (superclass != null) {
            C0704b c0704b = (C0704b) hashMap2.get(superclass);
            if (c0704b == null) {
                c0704b = a(superclass, null);
            }
            hashMap.putAll(c0704b.f6039b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            C0704b c0704b2 = (C0704b) hashMap2.get(cls2);
            if (c0704b2 == null) {
                c0704b2 = a(cls2, null);
            }
            for (Map.Entry entry : c0704b2.f6039b.entrySet()) {
                b(hashMap, (C0705c) entry.getKey(), (EnumC0716n) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e5) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e5);
            }
        }
        boolean z3 = false;
        for (Method method : methodArr) {
            F f2 = (F) method.getAnnotation(F.class);
            if (f2 != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length > 0) {
                    if (InterfaceC0722u.class.isAssignableFrom(parameterTypes[0])) {
                        i6 = 1;
                    } else {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                } else {
                    i6 = 0;
                }
                EnumC0716n value = f2.value();
                if (parameterTypes.length > 1) {
                    if (EnumC0716n.class.isAssignableFrom(parameterTypes[1])) {
                        if (value == EnumC0716n.ON_ANY) {
                            i6 = 2;
                        } else {
                            throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                        }
                    } else {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                }
                if (parameterTypes.length <= 2) {
                    b(hashMap, new C0705c(i6, method), value, cls);
                    z3 = true;
                } else {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
            }
        }
        C0704b c0704b3 = new C0704b(hashMap);
        hashMap2.put(cls, c0704b3);
        this.f6044b.put(cls, Boolean.valueOf(z3));
        return c0704b3;
    }
}
