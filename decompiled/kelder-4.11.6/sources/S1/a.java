package S1;

import H1.P;
import H1.w;
import X2.K2;
import X2.L2;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final Set f3038a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b, reason: collision with root package name */
    public static boolean f3039b;

    public static final void a(Object o6, Throwable th) {
        l.f(o6, "o");
        if (f3039b) {
            f3038a.add(o6);
            w wVar = w.f1987a;
            if (P.c()) {
                K2.a(th);
                L2.b(th, P1.a.f2844W).b();
            }
        }
    }

    public static final boolean b(Object o6) {
        l.f(o6, "o");
        return f3038a.contains(o6);
    }
}
