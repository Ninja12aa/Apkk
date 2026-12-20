package androidx.test.internal.util;

import androidx.test.internal.platform.ServiceLoaderWrapper;
import androidx.test.internal.platform.ThreadChecker;
import java.util.List;

/* loaded from: classes.dex */
public abstract class Checks {

    /* renamed from: a, reason: collision with root package name */
    private static final ThreadChecker f4666a;

    static {
        ThreadChecker threadChecker;
        List a10 = ServiceLoaderWrapper.a(ThreadChecker.class);
        if (a10.isEmpty()) {
            threadChecker = new ThreadChecker() { // from class: androidx.test.internal.util.Checks.1
            };
        } else {
            if (a10.size() != 1) {
                throw new IllegalStateException(String.format("Found more than one %s implementations.", ThreadChecker.class.getName()));
            }
            threadChecker = (ThreadChecker) a10.get(0);
        }
        f4666a = threadChecker;
    }

    public static Object a(Object obj) {
        obj.getClass();
        return obj;
    }
}
