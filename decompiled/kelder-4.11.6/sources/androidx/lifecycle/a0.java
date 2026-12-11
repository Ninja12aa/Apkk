package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public final class a0 extends c0 {

    /* renamed from: c, reason: collision with root package name */
    public static a0 f6166c;

    /* renamed from: b, reason: collision with root package name */
    public final Application f6167b;

    public a0(Application application) {
        this.f6167b = application;
    }

    @Override // androidx.lifecycle.c0, androidx.lifecycle.b0
    public final Y a(Class cls) {
        Application application = this.f6167b;
        if (application != null) {
            return c(cls, application);
        }
        throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
    }

    @Override // androidx.lifecycle.b0
    public final Y b(Class cls, P0.c cVar) {
        if (this.f6167b != null) {
            return a(cls);
        }
        Application application = (Application) cVar.f2839a.get(Z.f6164a);
        if (application != null) {
            return c(cls, application);
        }
        if (AbstractC0676a.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
        }
        return super.a(cls);
    }

    public final Y c(Class cls, Application application) {
        if (!AbstractC0676a.class.isAssignableFrom(cls)) {
            return super.a(cls);
        }
        try {
            Y y6 = (Y) cls.getConstructor(Application.class).newInstance(application);
            kotlin.jvm.internal.l.e(y6, "{\n                try {\n…          }\n            }");
            return y6;
        } catch (IllegalAccessException e6) {
            throw new RuntimeException("Cannot create an instance of " + cls, e6);
        } catch (InstantiationException e7) {
            throw new RuntimeException("Cannot create an instance of " + cls, e7);
        } catch (NoSuchMethodException e8) {
            throw new RuntimeException("Cannot create an instance of " + cls, e8);
        } catch (InvocationTargetException e9) {
            throw new RuntimeException("Cannot create an instance of " + cls, e9);
        }
    }
}
