package h5;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;

/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static final List f9921a;

    static {
        try {
            Iterator it = Arrays.asList(new d5.b()).iterator();
            kotlin.jvm.internal.l.f(it, "<this>");
            f9921a = Z4.f.a(new Z4.a(new Z4.h(it)));
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
