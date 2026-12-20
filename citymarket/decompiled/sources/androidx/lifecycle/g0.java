package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public abstract class g0 {

    /* renamed from: a, reason: collision with root package name */
    private static final List f3897a;

    /* renamed from: b, reason: collision with root package name */
    private static final List f3898b;

    static {
        List j10;
        j10 = o9.o.j(Application.class, b0.class);
        f3897a = j10;
        f3898b = o9.n.d(b0.class);
    }

    public static final Constructor c(Class cls, List list) {
        List u10;
        aa.k.f(cls, "modelClass");
        aa.k.f(list, "signature");
        Constructor<?>[] constructors = cls.getConstructors();
        aa.k.e(constructors, "modelClass.constructors");
        for (Constructor<?> constructor : constructors) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            aa.k.e(parameterTypes, "constructor.parameterTypes");
            u10 = o9.k.u(parameterTypes);
            if (aa.k.a(list, u10)) {
                aa.k.d(constructor, "null cannot be cast to non-null type java.lang.reflect.Constructor<T of androidx.lifecycle.SavedStateViewModelFactoryKt.findMatchingConstructor>");
                return constructor;
            }
            if (list.size() == u10.size() && u10.containsAll(list)) {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + list);
            }
        }
        return null;
    }

    public static final i0 d(Class cls, Constructor constructor, Object... objArr) {
        aa.k.f(cls, "modelClass");
        aa.k.f(constructor, "constructor");
        aa.k.f(objArr, "params");
        try {
            return (i0) constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Failed to access " + cls, e10);
        } catch (InstantiationException e11) {
            throw new RuntimeException("A " + cls + " cannot be instantiated.", e11);
        } catch (InvocationTargetException e12) {
            throw new RuntimeException("An exception happened in constructor of " + cls, e12.getCause());
        }
    }
}
