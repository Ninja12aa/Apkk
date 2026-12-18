package kotlin.collections;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class n {
    public static List a(List list) {
        s5.h.f(list, "builder");
        return ((i5.a) list).n();
    }

    public static final Object[] b(Object[] objArr, boolean z6) {
        s5.h.f(objArr, "<this>");
        if (z6 && s5.h.a(objArr.getClass(), Object[].class)) {
            return objArr;
        }
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length, Object[].class);
        s5.h.e(copyOf, "copyOf(...)");
        return copyOf;
    }

    public static List c() {
        return new i5.a(0, 1, null);
    }

    public static List d(Object obj) {
        List singletonList = Collections.singletonList(obj);
        s5.h.e(singletonList, "singletonList(...)");
        return singletonList;
    }

    public static Object[] e(int i6, Object[] objArr) {
        s5.h.f(objArr, "array");
        if (i6 < objArr.length) {
            objArr[i6] = null;
        }
        return objArr;
    }
}
