package androidx.lifecycle;

import androidx.lifecycle.e;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
final class b {

    /* renamed from: c, reason: collision with root package name */
    static b f3770c = new b();

    /* renamed from: a, reason: collision with root package name */
    private final Map f3771a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    private final Map f3772b = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        final Map f3773a = new HashMap();

        /* renamed from: b, reason: collision with root package name */
        final Map f3774b;

        a(Map map) {
            this.f3774b = map;
            for (Map.Entry entry : map.entrySet()) {
                e.a aVar = (e.a) entry.getValue();
                List list = (List) this.f3773a.get(aVar);
                if (list == null) {
                    list = new ArrayList();
                    this.f3773a.put(aVar, list);
                }
                list.add((C0043b) entry.getKey());
            }
        }

        private static void b(List list, LifecycleOwner lifecycleOwner, e.a aVar, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((C0043b) list.get(size)).a(lifecycleOwner, aVar, obj);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void a(LifecycleOwner lifecycleOwner, e.a aVar, Object obj) {
            b((List) this.f3773a.get(aVar), lifecycleOwner, aVar, obj);
            b((List) this.f3773a.get(e.a.ON_ANY), lifecycleOwner, aVar, obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: androidx.lifecycle.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0043b {

        /* renamed from: a, reason: collision with root package name */
        final int f3775a;

        /* renamed from: b, reason: collision with root package name */
        final Method f3776b;

        C0043b(int i6, Method method) {
            this.f3775a = i6;
            this.f3776b = method;
            method.setAccessible(true);
        }

        void a(LifecycleOwner lifecycleOwner, e.a aVar, Object obj) {
            try {
                int i6 = this.f3775a;
                if (i6 != 0) {
                    if (i6 != 1) {
                        if (i6 != 2) {
                            return;
                        }
                        this.f3776b.invoke(obj, lifecycleOwner, aVar);
                        return;
                    }
                    this.f3776b.invoke(obj, lifecycleOwner);
                    return;
                }
                this.f3776b.invoke(obj, null);
            } catch (IllegalAccessException e6) {
                throw new RuntimeException(e6);
            } catch (InvocationTargetException e7) {
                throw new RuntimeException("Failed to call observer method", e7.getCause());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0043b)) {
                return false;
            }
            C0043b c0043b = (C0043b) obj;
            if (this.f3775a == c0043b.f3775a && this.f3776b.getName().equals(c0043b.f3776b.getName())) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return (this.f3775a * 31) + this.f3776b.getName().hashCode();
        }
    }

    b() {
    }

    private a a(Class cls, Method[] methodArr) {
        int i6;
        a c7;
        Class superclass = cls.getSuperclass();
        HashMap hashMap = new HashMap();
        if (superclass != null && (c7 = c(superclass)) != null) {
            hashMap.putAll(c7.f3774b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry entry : c(cls2).f3774b.entrySet()) {
                e(hashMap, (C0043b) entry.getKey(), (e.a) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = b(cls);
        }
        boolean z6 = false;
        for (Method method : methodArr) {
            OnLifecycleEvent onLifecycleEvent = (OnLifecycleEvent) method.getAnnotation(OnLifecycleEvent.class);
            if (onLifecycleEvent != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length > 0) {
                    if (LifecycleOwner.class.isAssignableFrom(parameterTypes[0])) {
                        i6 = 1;
                    } else {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                } else {
                    i6 = 0;
                }
                e.a value = onLifecycleEvent.value();
                if (parameterTypes.length > 1) {
                    if (e.a.class.isAssignableFrom(parameterTypes[1])) {
                        if (value == e.a.ON_ANY) {
                            i6 = 2;
                        } else {
                            throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                        }
                    } else {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                }
                if (parameterTypes.length <= 2) {
                    e(hashMap, new C0043b(i6, method), value, cls);
                    z6 = true;
                } else {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
            }
        }
        a aVar = new a(hashMap);
        this.f3771a.put(cls, aVar);
        this.f3772b.put(cls, Boolean.valueOf(z6));
        return aVar;
    }

    private Method[] b(Class cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e6) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e6);
        }
    }

    private void e(Map map, C0043b c0043b, e.a aVar, Class cls) {
        e.a aVar2 = (e.a) map.get(c0043b);
        if (aVar2 != null && aVar != aVar2) {
            throw new IllegalArgumentException("Method " + c0043b.f3776b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + aVar2 + ", new value " + aVar);
        }
        if (aVar2 == null) {
            map.put(c0043b, aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a c(Class cls) {
        a aVar = (a) this.f3771a.get(cls);
        if (aVar != null) {
            return aVar;
        }
        return a(cls, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean d(Class cls) {
        Boolean bool = (Boolean) this.f3772b.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        Method[] b7 = b(cls);
        for (Method method : b7) {
            if (((OnLifecycleEvent) method.getAnnotation(OnLifecycleEvent.class)) != null) {
                a(cls, b7);
                return true;
            }
        }
        this.f3772b.put(cls, Boolean.FALSE);
        return false;
    }
}
