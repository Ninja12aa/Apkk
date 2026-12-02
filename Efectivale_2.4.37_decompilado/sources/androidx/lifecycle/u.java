package androidx.lifecycle;

import android.app.Application;
import com.onesignal.outcomes.data.OutcomeEventsTable;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class u {

    /* renamed from: a, reason: collision with root package name */
    private static final List f3840a = kotlin.collections.m.m(Application.class, p.class);

    /* renamed from: b, reason: collision with root package name */
    private static final List f3841b = kotlin.collections.m.d(p.class);

    public static final Constructor c(Class cls, List list) {
        s5.h.f(cls, "modelClass");
        s5.h.f(list, "signature");
        Constructor<?>[] constructors = cls.getConstructors();
        s5.h.e(constructors, "modelClass.constructors");
        for (Constructor<?> constructor : constructors) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            s5.h.e(parameterTypes, "constructor.parameterTypes");
            List y6 = kotlin.collections.g.y(parameterTypes);
            if (s5.h.a(list, y6)) {
                s5.h.d(constructor, "null cannot be cast to non-null type java.lang.reflect.Constructor<T of androidx.lifecycle.SavedStateViewModelFactoryKt.findMatchingConstructor>");
                return constructor;
            }
            if (list.size() == y6.size() && y6.containsAll(list)) {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + list);
            }
        }
        return null;
    }

    public static final w d(Class cls, Constructor constructor, Object... objArr) {
        s5.h.f(cls, "modelClass");
        s5.h.f(constructor, "constructor");
        s5.h.f(objArr, OutcomeEventsTable.COLUMN_NAME_PARAMS);
        try {
            return (w) constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e6) {
            throw new RuntimeException("Failed to access " + cls, e6);
        } catch (InstantiationException e7) {
            throw new RuntimeException("A " + cls + " cannot be instantiated.", e7);
        } catch (InvocationTargetException e8) {
            throw new RuntimeException("An exception happened in constructor of " + cls, e8.getCause());
        }
    }
}
