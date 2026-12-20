package O7;

import B.l;
import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.lang.reflect.InvocationTargetException;
import p261q7.m;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements N7.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5525b;

    public /* synthetic */ c(Object obj, int i10) {
        this.f5524a = i10;
        this.f5525b = obj;
    }

    @Override // N7.b
    public final Object get() {
        Object obj = this.f5525b;
        switch (this.f5524a) {
            case 0:
                Object obj2 = com.google.firebase.installations.a.f22153m;
                return new Q7.a((p183l7.f) obj);
            default:
                String str = (String) obj;
                try {
                    Class<?> cls = Class.forName(str);
                    if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                        return (ComponentRegistrar) cls.getDeclaredConstructor(null).newInstance(null);
                    }
                    throw new m("Class " + str + " is not an instance of com.google.firebase.components.ComponentRegistrar");
                } catch (ClassNotFoundException unused) {
                    Log.w("ComponentDiscovery", "Class " + str + " was not found.");
                    return null;
                } catch (IllegalAccessException e10) {
                    throw new m(android.support.v4.media.session.c.k("Could not instantiate ", str, "."), e10);
                } catch (InstantiationException e11) {
                    throw new m(android.support.v4.media.session.c.k("Could not instantiate ", str, "."), e11);
                } catch (NoSuchMethodException e12) {
                    throw new m(l.k("Could not instantiate ", str), e12);
                } catch (InvocationTargetException e13) {
                    throw new m(l.k("Could not instantiate ", str), e13);
                }
        }
    }
}
