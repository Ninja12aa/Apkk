package t9;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
final class i {

    /* renamed from: a, reason: collision with root package name */
    public static final i f34263a = new i();

    /* renamed from: b, reason: collision with root package name */
    private static final a f34264b = new a(null, null, null);

    /* renamed from: c, reason: collision with root package name */
    private static a f34265c;

    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final Method f34266a;

        /* renamed from: b, reason: collision with root package name */
        public final Method f34267b;

        /* renamed from: c, reason: collision with root package name */
        public final Method f34268c;

        public a(Method method, Method method2, Method method3) {
            this.f34266a = method;
            this.f34267b = method2;
            this.f34268c = method3;
        }
    }

    private i() {
    }

    private final a a(t9.a aVar) {
        try {
            a aVar2 = new a(Class.class.getDeclaredMethod("getModule", new Class[0]), aVar.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", new Class[0]), aVar.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod(AppMeasurementSdk.ConditionalUserProperty.NAME, new Class[0]));
            f34265c = aVar2;
            return aVar2;
        } catch (Exception unused) {
            a aVar3 = f34264b;
            f34265c = aVar3;
            return aVar3;
        }
    }

    public final String b(t9.a aVar) {
        aa.k.f(aVar, "continuation");
        a aVar2 = f34265c;
        if (aVar2 == null) {
            aVar2 = a(aVar);
        }
        if (aVar2 == f34264b) {
            return null;
        }
        Method method = aVar2.f34266a;
        Object invoke = method != null ? method.invoke(aVar.getClass(), new Object[0]) : null;
        if (invoke == null) {
            return null;
        }
        Method method2 = aVar2.f34267b;
        Object invoke2 = method2 != null ? method2.invoke(invoke, new Object[0]) : null;
        if (invoke2 == null) {
            return null;
        }
        Method method3 = aVar2.f34268c;
        Object invoke3 = method3 != null ? method3.invoke(invoke2, new Object[0]) : null;
        if (invoke3 instanceof String) {
            return (String) invoke3;
        }
        return null;
    }
}
