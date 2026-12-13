package O2;

import D2.e;
import D3.c;
import L2.b;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.jvm.internal.k;
import q2.I;
import q2.s;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final Set f4983a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b, reason: collision with root package name */
    public static boolean f4984b;

    public static final void a(Throwable th, Object o8) {
        k.f(o8, "o");
        if (f4984b) {
            f4983a.add(o8);
            s sVar = s.f15565a;
            if (I.c()) {
                e.l(th);
                c.j(th, b.f4315e).b();
            }
        }
    }

    public static final boolean b(Object o8) {
        k.f(o8, "o");
        return f4983a.contains(o8);
    }
}
