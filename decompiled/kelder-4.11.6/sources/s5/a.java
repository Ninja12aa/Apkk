package s5;

import X2.AbstractC0323t;
import a5.o;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final int f11753a;

    static {
        Object a3;
        try {
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            l.e(property, "getProperty(...)");
            a3 = o.q(property);
        } catch (Throwable th) {
            a3 = AbstractC0323t.a(th);
        }
        if (a3 instanceof F4.i) {
            a3 = null;
        }
        Integer num = (Integer) a3;
        f11753a = num != null ? num.intValue() : 2097152;
    }
}
