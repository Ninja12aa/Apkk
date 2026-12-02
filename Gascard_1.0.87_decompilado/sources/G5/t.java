package G5;

import B.AbstractC0025m0;
import java.util.HashMap;
import java.util.Map;
import kotlin.Function;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class t {
    public static Map a(HashMap hashMap) {
        if ((hashMap instanceof H5.a) && !(hashMap instanceof H5.d)) {
            d("kotlin.collections.MutableMap", hashMap);
            throw null;
        }
        return hashMap;
    }

    public static void b(int i6, Object obj) {
        if (obj != null && !c(i6, obj)) {
            d("kotlin.jvm.functions.Function" + i6, obj);
            throw null;
        }
    }

    public static boolean c(int i6, Object obj) {
        int i7;
        if (obj instanceof Function) {
            if (obj instanceof f) {
                i7 = ((f) obj).getArity();
            } else if (obj instanceof Function0) {
                i7 = 0;
            } else if (obj instanceof Function1) {
                i7 = 1;
            } else if (obj instanceof Function2) {
                i7 = 2;
            } else if (obj instanceof F5.n) {
                i7 = 3;
            } else if (obj instanceof R4.o) {
                i7 = 4;
            } else {
                i7 = -1;
            }
            if (i7 == i6) {
                return true;
            }
        }
        return false;
    }

    public static void d(String str, Object obj) {
        String name;
        if (obj == null) {
            name = "null";
        } else {
            name = obj.getClass().getName();
        }
        ClassCastException classCastException = new ClassCastException(AbstractC0025m0.m(name, " cannot be cast to ", str));
        i.h(classCastException, t.class.getName());
        throw classCastException;
    }
}
