package C5;

import B2.v;
import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes.dex */
public final /* synthetic */ class b implements B5.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1118a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1119b;

    public /* synthetic */ b(Object obj, int i9) {
        this.f1118a = i9;
        this.f1119b = obj;
    }

    @Override // B5.b
    public final Object get() {
        switch (this.f1118a) {
            case 0:
                return new D5.c((Q4.i) this.f1119b);
            case 1:
                String str = (String) this.f1119b;
                try {
                    Class<?> cls = Class.forName(str);
                    if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                        return (ComponentRegistrar) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    }
                    throw new Z4.k("Class " + str + " is not an instance of com.google.firebase.components.ComponentRegistrar");
                } catch (ClassNotFoundException unused) {
                    Log.w("ComponentDiscovery", "Class " + str + " is not an found.");
                    return null;
                } catch (IllegalAccessException e9) {
                    throw new Z4.k(v.k("Could not instantiate ", str, "."), e9);
                } catch (InstantiationException e10) {
                    throw new Z4.k(v.k("Could not instantiate ", str, "."), e10);
                } catch (NoSuchMethodException e11) {
                    throw new Z4.k(U4.e.h("Could not instantiate ", str), e11);
                } catch (InvocationTargetException e12) {
                    throw new Z4.k(U4.e.h("Could not instantiate ", str), e12);
                }
            default:
                return (ComponentRegistrar) this.f1119b;
        }
    }
}
