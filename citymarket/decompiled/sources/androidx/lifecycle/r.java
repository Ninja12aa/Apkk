package androidx.lifecycle;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public static final r f3941a = new r();

    /* renamed from: b, reason: collision with root package name */
    private static final Map f3942b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private static final Map f3943c = new HashMap();

    private r() {
    }

    private final f a(Constructor constructor, Object obj) {
        try {
            Object newInstance = constructor.newInstance(obj);
            aa.k.e(newInstance, "{\n            constructo…tance(`object`)\n        }");
            android.support.v4.media.session.b.a(newInstance);
            return null;
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(e10);
        } catch (InstantiationException e11) {
            throw new RuntimeException(e11);
        } catch (InvocationTargetException e12) {
            throw new RuntimeException(e12);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Constructor b(Class cls) {
        try {
            Package r02 = cls.getPackage();
            String canonicalName = cls.getCanonicalName();
            String name = r02 != null ? r02.getName() : "";
            aa.k.e(name, "fullPackage");
            if (name.length() != 0) {
                aa.k.e(canonicalName, AppMeasurementSdk.ConditionalUserProperty.NAME);
                canonicalName = canonicalName.substring(name.length() + 1);
                aa.k.e(canonicalName, "this as java.lang.String).substring(startIndex)");
            }
            aa.k.e(canonicalName, "if (fullPackage.isEmpty(…g(fullPackage.length + 1)");
            String c10 = c(canonicalName);
            if (name.length() != 0) {
                c10 = name + '.' + c10;
            }
            Class<?> cls2 = Class.forName(c10);
            aa.k.d(cls2, "null cannot be cast to non-null type java.lang.Class<out androidx.lifecycle.GeneratedAdapter>");
            Constructor declaredConstructor = cls2.getDeclaredConstructor(cls);
            if (declaredConstructor.isAccessible()) {
                return declaredConstructor;
            }
            declaredConstructor.setAccessible(true);
            return declaredConstructor;
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (NoSuchMethodException e10) {
            throw new RuntimeException(e10);
        }
    }

    public static final String c(String str) {
        String x10;
        aa.k.f(str, "className");
        StringBuilder sb2 = new StringBuilder();
        x10 = ha.q.x(str, ".", "_", false, 4, null);
        sb2.append(x10);
        sb2.append("_LifecycleAdapter");
        return sb2.toString();
    }

    private final int d(Class cls) {
        Map map = f3942b;
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int g10 = g(cls);
        map.put(cls, Integer.valueOf(g10));
        return g10;
    }

    private final boolean e(Class cls) {
        return cls != null && n.class.isAssignableFrom(cls);
    }

    public static final m f(Object obj) {
        aa.k.f(obj, "object");
        boolean z10 = obj instanceof m;
        boolean z11 = obj instanceof d;
        if (z10 && z11) {
            return new DefaultLifecycleObserverAdapter((d) obj, (m) obj);
        }
        if (z11) {
            return new DefaultLifecycleObserverAdapter((d) obj, null);
        }
        if (z10) {
            return (m) obj;
        }
        Class<?> cls = obj.getClass();
        r rVar = f3941a;
        if (rVar.d(cls) != 2) {
            return new ReflectiveGenericLifecycleObserver(obj);
        }
        Object obj2 = f3943c.get(cls);
        aa.k.c(obj2);
        List list = (List) obj2;
        if (list.size() == 1) {
            rVar.a((Constructor) list.get(0), obj);
            return new SingleGeneratedAdapterObserver(null);
        }
        int size = list.size();
        f[] fVarArr = new f[size];
        for (int i10 = 0; i10 < size; i10++) {
            f3941a.a((Constructor) list.get(i10), obj);
            fVarArr[i10] = null;
        }
        return new CompositeGeneratedAdaptersObserver(fVarArr);
    }

    private final int g(Class cls) {
        ArrayList arrayList;
        if (cls.getCanonicalName() == null) {
            return 1;
        }
        Constructor b10 = b(cls);
        if (b10 != null) {
            f3943c.put(cls, o9.n.d(b10));
            return 2;
        }
        if (b.f3868c.d(cls)) {
            return 1;
        }
        Class superclass = cls.getSuperclass();
        if (e(superclass)) {
            aa.k.e(superclass, "superclass");
            if (d(superclass) == 1) {
                return 1;
            }
            Object obj = f3943c.get(superclass);
            aa.k.c(obj);
            arrayList = new ArrayList((Collection) obj);
        } else {
            arrayList = null;
        }
        Class<?>[] interfaces = cls.getInterfaces();
        aa.k.e(interfaces, "klass.interfaces");
        for (Class<?> cls2 : interfaces) {
            if (e(cls2)) {
                aa.k.e(cls2, "intrface");
                if (d(cls2) == 1) {
                    return 1;
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                Object obj2 = f3943c.get(cls2);
                aa.k.c(obj2);
                arrayList.addAll((Collection) obj2);
            }
        }
        if (arrayList == null) {
            return 1;
        }
        f3943c.put(cls, arrayList);
        return 2;
    }
}
