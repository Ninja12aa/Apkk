package kotlin.jvm.internal;

import java.util.HashMap;
import java.util.Map;
import u7.AbstractC1330t;
import x7.InterfaceC1492a;

/* loaded from: classes.dex */
public abstract class v {
    public static Map a(HashMap hashMap) {
        if (!(hashMap instanceof J7.a)) {
            return hashMap;
        }
        d(hashMap, "kotlin.collections.MutableMap");
        throw null;
    }

    public static void b(int i9, Object obj) {
        if (obj == null || c(i9, obj)) {
            return;
        }
        d(obj, "kotlin.jvm.functions.Function" + i9);
        throw null;
    }

    public static boolean c(int i9, Object obj) {
        if (obj instanceof InterfaceC1492a) {
            if ((obj instanceof g ? ((g) obj).getArity() : obj instanceof I7.a ? 0 : obj instanceof I7.l ? 1 : obj instanceof I7.p ? 2 : obj instanceof I7.q ? 3 : -1) == i9) {
                return true;
            }
        }
        return false;
    }

    public static void d(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException(AbstractC1330t.d(obj == null ? "null" : obj.getClass().getName(), " cannot be cast to ", str));
        k.i(classCastException, v.class.getName());
        throw classCastException;
    }
}
