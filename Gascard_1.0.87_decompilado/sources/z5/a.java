package z5;

import G5.i;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final Method f14218a;

    static {
        Method method;
        Method[] methods = Throwable.class.getMethods();
        i.c(methods);
        int length = methods.length;
        int i6 = 0;
        while (true) {
            method = null;
            Class<?> cls = null;
            if (i6 >= length) {
                break;
            }
            Method method2 = methods[i6];
            if (i.a(method2.getName(), "addSuppressed")) {
                Class<?>[] parameterTypes = method2.getParameterTypes();
                i.e("getParameterTypes(...)", parameterTypes);
                if (parameterTypes.length == 1) {
                    cls = parameterTypes[0];
                }
                if (i.a(cls, Throwable.class)) {
                    method = method2;
                    break;
                }
            }
            i6++;
        }
        f14218a = method;
        int length2 = methods.length;
        for (int i7 = 0; i7 < length2 && !i.a(methods[i7].getName(), "getSuppressed"); i7++) {
        }
    }
}
