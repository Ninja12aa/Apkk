package androidx.lifecycle;

import a1.C0355g;
import android.app.Application;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;
import o0.C1021b;

/* loaded from: classes.dex */
public final class W extends Y {

    /* renamed from: c, reason: collision with root package name */
    public static W f9087c;

    /* renamed from: d, reason: collision with root package name */
    public static final C0355g f9088d = new C0355g(3);

    /* renamed from: b, reason: collision with root package name */
    public final Application f9089b;

    public W(Application application) {
        this.f9089b = application;
    }

    @Override // androidx.lifecycle.Y, androidx.lifecycle.X
    public final V a(Class cls) {
        Application application = this.f9089b;
        if (application != null) {
            return d(cls, application);
        }
        throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
    }

    @Override // androidx.lifecycle.Y, androidx.lifecycle.X
    public final V b(Class cls, C1021b c1021b) {
        if (this.f9089b != null) {
            return a(cls);
        }
        Application application = (Application) ((LinkedHashMap) c1021b.f10757a).get(f9088d);
        if (application != null) {
            return d(cls, application);
        }
        if (AbstractC0390a.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
        }
        return t2.c.h(cls);
    }

    public final V d(Class cls, Application application) {
        if (!AbstractC0390a.class.isAssignableFrom(cls)) {
            return t2.c.h(cls);
        }
        try {
            V v9 = (V) cls.getConstructor(Application.class).newInstance(application);
            kotlin.jvm.internal.k.e(v9, "{\n                try {\n…          }\n            }");
            return v9;
        } catch (IllegalAccessException e9) {
            throw new RuntimeException("Cannot create an instance of " + cls, e9);
        } catch (InstantiationException e10) {
            throw new RuntimeException("Cannot create an instance of " + cls, e10);
        } catch (NoSuchMethodException e11) {
            throw new RuntimeException("Cannot create an instance of " + cls, e11);
        } catch (InvocationTargetException e12) {
            throw new RuntimeException("Cannot create an instance of " + cls, e12);
        }
    }
}
