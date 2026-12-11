package kotlin.jvm.internal;

import java.util.Map;

/* loaded from: classes.dex */
public abstract class y {
    public static Map a(Object obj) {
        if ((obj instanceof S4.a) && !(obj instanceof S4.c)) {
            d(obj, "kotlin.collections.MutableMap");
            throw null;
        }
        try {
            return (Map) obj;
        } catch (ClassCastException e6) {
            l.i(e6, y.class.getName());
            throw e6;
        }
    }

    public static void b(int i5, Object obj) {
        if (obj == null || c(i5, obj)) {
            return;
        }
        d(obj, "kotlin.jvm.functions.Function" + i5);
        throw null;
    }

    public static boolean c(int i5, Object obj) {
        if (obj instanceof F4.a) {
            if ((obj instanceof h ? ((h) obj).getArity() : obj instanceof R4.a ? 0 : obj instanceof R4.l ? 1 : obj instanceof R4.p ? 2 : obj instanceof R4.q ? 3 : -1) == i5) {
                return true;
            }
        }
        return false;
    }

    public static void d(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException((obj == null ? "null" : obj.getClass().getName()) + " cannot be cast to " + str);
        l.i(classCastException, y.class.getName());
        throw classCastException;
    }
}
