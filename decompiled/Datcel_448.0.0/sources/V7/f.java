package V7;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;

/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final List f7123a;

    static {
        try {
            Iterator it = Arrays.asList(new R7.b()).iterator();
            kotlin.jvm.internal.k.f(it, "<this>");
            f7123a = O7.g.L(new O7.a(new O7.h(it, 1)));
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
