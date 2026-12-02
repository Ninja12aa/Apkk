package androidx.lifecycle;

import O2.U7;
import android.app.Application;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;
import t5.AbstractC1728g;
import t5.AbstractC1730i;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class U {

    /* renamed from: a, reason: collision with root package name */
    public static final List f6027a = AbstractC1730i.d(Application.class, M.class);

    /* renamed from: b, reason: collision with root package name */
    public static final List f6028b = U7.a(M.class);

    public static final Constructor a(Class cls, List list) {
        G5.i.f("signature", list);
        Constructor<?>[] constructors = cls.getConstructors();
        G5.i.e("modelClass.constructors", constructors);
        for (Constructor<?> constructor : constructors) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            G5.i.e("constructor.parameterTypes", parameterTypes);
            List j = AbstractC1728g.j(parameterTypes);
            if (list.equals(j)) {
                return constructor;
            }
            if (list.size() == j.size() && j.containsAll(list)) {
                throw new UnsupportedOperationException("Class " + cls.getSimpleName() + " must have parameters in the proper order: " + list);
            }
        }
        return null;
    }

    public static final V b(Class cls, Constructor constructor, Object... objArr) {
        try {
            return (V) constructor.newInstance(Arrays.copyOf(objArr, objArr.length));
        } catch (IllegalAccessException e5) {
            throw new RuntimeException("Failed to access " + cls, e5);
        } catch (InstantiationException e6) {
            throw new RuntimeException("A " + cls + " cannot be instantiated.", e6);
        } catch (InvocationTargetException e7) {
            throw new RuntimeException("An exception happened in constructor of " + cls, e7.getCause());
        }
    }
}
