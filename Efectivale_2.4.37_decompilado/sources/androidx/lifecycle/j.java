package androidx.lifecycle;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public static final j f3800a = new j();

    /* renamed from: b, reason: collision with root package name */
    private static final Map f3801b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private static final Map f3802c = new HashMap();

    private j() {
    }

    private final GeneratedAdapter a(Constructor constructor, Object obj) {
        try {
            Object newInstance = constructor.newInstance(obj);
            s5.h.e(newInstance, "{\n            constructo…tance(`object`)\n        }");
            return (GeneratedAdapter) newInstance;
        } catch (IllegalAccessException e6) {
            throw new RuntimeException(e6);
        } catch (InstantiationException e7) {
            throw new RuntimeException(e7);
        } catch (InvocationTargetException e8) {
            throw new RuntimeException(e8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Constructor b(Class cls) {
        String str;
        try {
            Package r02 = cls.getPackage();
            String canonicalName = cls.getCanonicalName();
            if (r02 != null) {
                str = r02.getName();
            } else {
                str = "";
            }
            s5.h.e(str, "fullPackage");
            if (str.length() != 0) {
                s5.h.e(canonicalName, "name");
                canonicalName = canonicalName.substring(str.length() + 1);
                s5.h.e(canonicalName, "this as java.lang.String).substring(startIndex)");
            }
            s5.h.e(canonicalName, "if (fullPackage.isEmpty(…g(fullPackage.length + 1)");
            String c7 = c(canonicalName);
            if (str.length() != 0) {
                c7 = str + '.' + c7;
            }
            Class<?> cls2 = Class.forName(c7);
            s5.h.d(cls2, "null cannot be cast to non-null type java.lang.Class<out androidx.lifecycle.GeneratedAdapter>");
            Constructor declaredConstructor = cls2.getDeclaredConstructor(cls);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
            }
            return declaredConstructor;
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (NoSuchMethodException e6) {
            throw new RuntimeException(e6);
        }
    }

    public static final String c(String str) {
        s5.h.f(str, "className");
        return kotlin.text.l.y(str, ".", "_", false, 4, null) + "_LifecycleAdapter";
    }

    private final int d(Class cls) {
        Map map = f3801b;
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int g6 = g(cls);
        map.put(cls, Integer.valueOf(g6));
        return g6;
    }

    private final boolean e(Class cls) {
        if (cls != null && LifecycleObserver.class.isAssignableFrom(cls)) {
            return true;
        }
        return false;
    }

    public static final LifecycleEventObserver f(Object obj) {
        s5.h.f(obj, "object");
        boolean z6 = obj instanceof LifecycleEventObserver;
        boolean z7 = obj instanceof DefaultLifecycleObserver;
        if (z6 && z7) {
            return new DefaultLifecycleObserverAdapter((DefaultLifecycleObserver) obj, (LifecycleEventObserver) obj);
        }
        if (z7) {
            return new DefaultLifecycleObserverAdapter((DefaultLifecycleObserver) obj, null);
        }
        if (z6) {
            return (LifecycleEventObserver) obj;
        }
        Class<?> cls = obj.getClass();
        j jVar = f3800a;
        if (jVar.d(cls) == 2) {
            Object obj2 = f3802c.get(cls);
            s5.h.c(obj2);
            List list = (List) obj2;
            if (list.size() == 1) {
                return new SingleGeneratedAdapterObserver(jVar.a((Constructor) list.get(0), obj));
            }
            int size = list.size();
            GeneratedAdapter[] generatedAdapterArr = new GeneratedAdapter[size];
            for (int i6 = 0; i6 < size; i6++) {
                generatedAdapterArr[i6] = f3800a.a((Constructor) list.get(i6), obj);
            }
            return new CompositeGeneratedAdaptersObserver(generatedAdapterArr);
        }
        return new ReflectiveGenericLifecycleObserver(obj);
    }

    private final int g(Class cls) {
        ArrayList arrayList;
        if (cls.getCanonicalName() == null) {
            return 1;
        }
        Constructor b7 = b(cls);
        if (b7 != null) {
            f3802c.put(cls, kotlin.collections.m.d(b7));
            return 2;
        }
        if (b.f3770c.d(cls)) {
            return 1;
        }
        Class superclass = cls.getSuperclass();
        if (e(superclass)) {
            s5.h.e(superclass, "superclass");
            if (d(superclass) == 1) {
                return 1;
            }
            Object obj = f3802c.get(superclass);
            s5.h.c(obj);
            arrayList = new ArrayList((Collection) obj);
        } else {
            arrayList = null;
        }
        Class<?>[] interfaces = cls.getInterfaces();
        s5.h.e(interfaces, "klass.interfaces");
        for (Class<?> cls2 : interfaces) {
            if (e(cls2)) {
                s5.h.e(cls2, "intrface");
                if (d(cls2) == 1) {
                    return 1;
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                Object obj2 = f3802c.get(cls2);
                s5.h.c(obj2);
                arrayList.addAll((Collection) obj2);
            }
        }
        if (arrayList == null) {
            return 1;
        }
        f3802c.put(cls, arrayList);
        return 2;
    }
}
