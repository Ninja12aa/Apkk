package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class X extends Z {

    /* renamed from: M, reason: collision with root package name */
    public static X f6034M;

    /* renamed from: L, reason: collision with root package name */
    public final Application f6035L;

    public X(Application application) {
        this.f6035L = application;
    }

    @Override // androidx.lifecycle.Z, androidx.lifecycle.Y
    public final V a(Class cls) {
        Application application = this.f6035L;
        if (application != null) {
            return b(cls, application);
        }
        throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
    }

    public final V b(Class cls, Application application) {
        if (AbstractC0703a.class.isAssignableFrom(cls)) {
            try {
                V v6 = (V) cls.getConstructor(Application.class).newInstance(application);
                G5.i.e("{\n                try {\n…          }\n            }", v6);
                return v6;
            } catch (IllegalAccessException e5) {
                throw new RuntimeException("Cannot create an instance of " + cls, e5);
            } catch (InstantiationException e6) {
                throw new RuntimeException("Cannot create an instance of " + cls, e6);
            } catch (NoSuchMethodException e7) {
                throw new RuntimeException("Cannot create an instance of " + cls, e7);
            } catch (InvocationTargetException e8) {
                throw new RuntimeException("Cannot create an instance of " + cls, e8);
            }
        }
        return super.a(cls);
    }

    @Override // androidx.lifecycle.Y
    public final V o(Class cls, D0.b bVar) {
        if (this.f6035L != null) {
            return a(cls);
        }
        Application application = (Application) ((LinkedHashMap) bVar.f602a).get(W.f6032a);
        if (application != null) {
            return b(cls, application);
        }
        if (!AbstractC0703a.class.isAssignableFrom(cls)) {
            return super.a(cls);
        }
        throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
    }
}
