package u9;

import aa.k;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public class a {

    /* renamed from: u9.a$a, reason: collision with other inner class name */
    private static final class C0296a {

        /* renamed from: a, reason: collision with root package name */
        public static final C0296a f34530a = new C0296a();

        /* renamed from: b, reason: collision with root package name */
        public static final Method f34531b;

        /* renamed from: c, reason: collision with root package name */
        public static final Method f34532c;

        static {
            Method method;
            Method method2;
            Object t10;
            Method[] methods = Throwable.class.getMethods();
            k.e(methods, "throwableMethods");
            int length = methods.length;
            int i10 = 0;
            int i11 = 0;
            while (true) {
                method = null;
                if (i11 >= length) {
                    method2 = null;
                    break;
                }
                method2 = methods[i11];
                if (k.a(method2.getName(), "addSuppressed")) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    k.e(parameterTypes, "it.parameterTypes");
                    t10 = o9.k.t(parameterTypes);
                    if (k.a(t10, Throwable.class)) {
                        break;
                    }
                }
                i11++;
            }
            f34531b = method2;
            int length2 = methods.length;
            while (true) {
                if (i10 >= length2) {
                    break;
                }
                Method method3 = methods[i10];
                if (k.a(method3.getName(), "getSuppressed")) {
                    method = method3;
                    break;
                }
                i10++;
            }
            f34532c = method;
        }

        private C0296a() {
        }
    }

    public void a(Throwable th, Throwable th2) {
        k.f(th, "cause");
        k.f(th2, "exception");
        Method method = C0296a.f34531b;
        if (method != null) {
            method.invoke(th, th2);
        }
    }

    public ca.c b() {
        return new ca.b();
    }
}
