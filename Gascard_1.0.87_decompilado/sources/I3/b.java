package I3;

import B.AbstractC0025m0;
import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class b implements H3.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1478a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1479b;

    public /* synthetic */ b(int i6, Object obj) {
        this.f1478a = i6;
        this.f1479b = obj;
    }

    @Override // H3.a
    public final Object get() {
        switch (this.f1478a) {
            case 0:
                return new J3.b((t3.f) this.f1479b);
            case 1:
                String str = (String) this.f1479b;
                try {
                    Class<?> cls = Class.forName(str);
                    if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                        return (ComponentRegistrar) cls.getDeclaredConstructor(null).newInstance(null);
                    }
                    throw new RuntimeException("Class " + str + " is not an instance of com.google.firebase.components.ComponentRegistrar");
                } catch (ClassNotFoundException unused) {
                    Log.w("ComponentDiscovery", "Class " + str + " is not an found.");
                    return null;
                } catch (IllegalAccessException e5) {
                    throw new RuntimeException(AbstractC0025m0.D("Could not instantiate ", str, "."), e5);
                } catch (InstantiationException e6) {
                    throw new RuntimeException(AbstractC0025m0.D("Could not instantiate ", str, "."), e6);
                } catch (NoSuchMethodException e7) {
                    throw new RuntimeException(AbstractC0025m0.C("Could not instantiate ", str), e7);
                } catch (InvocationTargetException e8) {
                    throw new RuntimeException(AbstractC0025m0.C("Could not instantiate ", str), e8);
                }
            default:
                return (ComponentRegistrar) this.f1479b;
        }
    }
}
