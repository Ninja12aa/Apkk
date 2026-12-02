package butterknife;

import android.app.Activity;
import android.view.View;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class ButterKnife {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f5404a = false;

    /* renamed from: b, reason: collision with root package name */
    static final Map f5405b = new LinkedHashMap();

    private ButterKnife() {
        throw new AssertionError("No instances.");
    }

    public static Unbinder a(Activity activity) {
        return b(activity, activity.getWindow().getDecorView());
    }

    public static Unbinder b(Object obj, View view) {
        Constructor c7 = c(obj.getClass());
        if (c7 == null) {
            return Unbinder.f5422a;
        }
        try {
            return (Unbinder) c7.newInstance(obj, view);
        } catch (IllegalAccessException e6) {
            throw new RuntimeException("Unable to invoke " + c7, e6);
        } catch (InstantiationException e7) {
            throw new RuntimeException("Unable to invoke " + c7, e7);
        } catch (InvocationTargetException e8) {
            Throwable cause = e8.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (cause instanceof Error) {
                    throw ((Error) cause);
                }
                throw new RuntimeException("Unable to create binding instance.", cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static Constructor c(Class cls) {
        Constructor c7;
        Map map = f5405b;
        Constructor constructor = (Constructor) map.get(cls);
        if (constructor == null && !map.containsKey(cls)) {
            String name = cls.getName();
            if (!name.startsWith("android.") && !name.startsWith("java.") && !name.startsWith("androidx.")) {
                try {
                    c7 = cls.getClassLoader().loadClass(name + "_ViewBinding").getConstructor(cls, View.class);
                } catch (ClassNotFoundException unused) {
                    if (f5404a) {
                        cls.getSuperclass().getName();
                    }
                    c7 = c(cls.getSuperclass());
                } catch (NoSuchMethodException e6) {
                    throw new RuntimeException("Unable to find binding constructor for " + name, e6);
                }
                f5405b.put(cls, c7);
                return c7;
            }
            return null;
        }
        return constructor;
    }
}
