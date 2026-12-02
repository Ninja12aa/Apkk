package m5;

import java.lang.reflect.Method;
import kotlin.collections.g;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class a {

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: m5.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    private static final class C0153a {

        /* renamed from: a, reason: collision with root package name */
        public static final C0153a f13692a = new C0153a();

        /* renamed from: b, reason: collision with root package name */
        public static final Method f13693b;

        /* renamed from: c, reason: collision with root package name */
        public static final Method f13694c;

        static {
            Method method;
            Method method2;
            Method[] methods = Throwable.class.getMethods();
            h.c(methods);
            int length = methods.length;
            int i6 = 0;
            int i7 = 0;
            while (true) {
                method = null;
                if (i7 < length) {
                    method2 = methods[i7];
                    if (h.a(method2.getName(), "addSuppressed")) {
                        Class<?>[] parameterTypes = method2.getParameterTypes();
                        h.e(parameterTypes, "getParameterTypes(...)");
                        if (h.a(g.w(parameterTypes), Throwable.class)) {
                            break;
                        }
                    }
                    i7++;
                } else {
                    method2 = null;
                    break;
                }
            }
            f13693b = method2;
            int length2 = methods.length;
            while (true) {
                if (i6 >= length2) {
                    break;
                }
                Method method3 = methods[i6];
                if (h.a(method3.getName(), "getSuppressed")) {
                    method = method3;
                    break;
                }
                i6++;
            }
            f13694c = method;
        }

        private C0153a() {
        }
    }

    public void a(Throwable th, Throwable th2) {
        h.f(th, "cause");
        h.f(th2, "exception");
        Method method = C0153a.f13693b;
        if (method != null) {
            method.invoke(th, th2);
        }
    }

    public t5.c b() {
        return new t5.b();
    }
}
