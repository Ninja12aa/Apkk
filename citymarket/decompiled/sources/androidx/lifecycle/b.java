package androidx.lifecycle;

import androidx.lifecycle.i;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
final class b {

    /* renamed from: c, reason: collision with root package name */
    static b f3868c = new b();

    /* renamed from: a, reason: collision with root package name */
    private final Map f3869a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private final Map f3870b = new HashMap();

    static class a {

        /* renamed from: a, reason: collision with root package name */
        final Map f3871a = new HashMap();

        /* renamed from: b, reason: collision with root package name */
        final Map f3872b;

        a(Map map) {
            this.f3872b = map;
            for (Map.Entry entry : map.entrySet()) {
                i.a aVar = (i.a) entry.getValue();
                List list = (List) this.f3871a.get(aVar);
                if (list == null) {
                    list = new ArrayList();
                    this.f3871a.put(aVar, list);
                }
                list.add((C0057b) entry.getKey());
            }
        }

        private static void b(List list, o oVar, i.a aVar, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((C0057b) list.get(size)).a(oVar, aVar, obj);
                }
            }
        }

        void a(o oVar, i.a aVar, Object obj) {
            b((List) this.f3871a.get(aVar), oVar, aVar, obj);
            b((List) this.f3871a.get(i.a.ON_ANY), oVar, aVar, obj);
        }
    }

    /* renamed from: androidx.lifecycle.b$b, reason: collision with other inner class name */
    static final class C0057b {

        /* renamed from: a, reason: collision with root package name */
        final int f3873a;

        /* renamed from: b, reason: collision with root package name */
        final Method f3874b;

        C0057b(int i10, Method method) {
            this.f3873a = i10;
            this.f3874b = method;
            method.setAccessible(true);
        }

        void a(o oVar, i.a aVar, Object obj) {
            try {
                int i10 = this.f3873a;
                if (i10 == 0) {
                    this.f3874b.invoke(obj, new Object[0]);
                } else if (i10 == 1) {
                    this.f3874b.invoke(obj, oVar);
                } else {
                    if (i10 != 2) {
                        return;
                    }
                    this.f3874b.invoke(obj, oVar, aVar);
                }
            } catch (IllegalAccessException e10) {
                throw new RuntimeException(e10);
            } catch (InvocationTargetException e11) {
                throw new RuntimeException("Failed to call observer method", e11.getCause());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0057b)) {
                return false;
            }
            C0057b c0057b = (C0057b) obj;
            return this.f3873a == c0057b.f3873a && this.f3874b.getName().equals(c0057b.f3874b.getName());
        }

        public int hashCode() {
            return (this.f3873a * 31) + this.f3874b.getName().hashCode();
        }
    }

    b() {
    }

    private a a(Class cls, Method[] methodArr) {
        int i10;
        a c10;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        if (superclass != null && (c10 = c(superclass)) != null) {
            hashMap.putAll(c10.f3872b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry entry : c(cls2).f3872b.entrySet()) {
                e(hashMap, (C0057b) entry.getKey(), (i.a) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = b(cls);
        }
        boolean z10 = false;
        for (Method method : methodArr) {
            v vVar = (v) method.getAnnotation(v.class);
            if (vVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i10 = 0;
                } else {
                    if (!o.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i10 = 1;
                }
                i.a value = vVar.value();
                if (parameterTypes.length > 1) {
                    if (!i.a.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (value != i.a.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i10 = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                e(hashMap, new C0057b(i10, method), value, cls);
                z10 = true;
            }
        }
        a aVar = new a(hashMap);
        this.f3869a.put(cls, aVar);
        this.f3870b.put(cls, Boolean.valueOf(z10));
        return aVar;
    }

    private Method[] b(Class cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e10) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e10);
        }
    }

    private void e(Map map, C0057b c0057b, i.a aVar, Class cls) {
        i.a aVar2 = (i.a) map.get(c0057b);
        if (aVar2 == null || aVar == aVar2) {
            if (aVar2 == null) {
                map.put(c0057b, aVar);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + c0057b.f3874b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + aVar2 + ", new value " + aVar);
    }

    a c(Class cls) {
        a aVar = (a) this.f3869a.get(cls);
        return aVar != null ? aVar : a(cls, null);
    }

    boolean d(Class cls) {
        Boolean bool = (Boolean) this.f3870b.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        Method[] b10 = b(cls);
        for (Method method : b10) {
            if (((v) method.getAnnotation(v.class)) != null) {
                a(cls, b10);
                return true;
            }
        }
        this.f3870b.put(cls, Boolean.FALSE);
        return false;
    }
}
