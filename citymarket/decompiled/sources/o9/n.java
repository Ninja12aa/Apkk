package o9;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public abstract class n {
    public static List a(List list) {
        aa.k.f(list, "builder");
        return ((p9.a) list).y();
    }

    public static final Object[] b(Object[] objArr, boolean z10) {
        aa.k.f(objArr, "<this>");
        if (z10 && aa.k.a(objArr.getClass(), Object[].class)) {
            return objArr;
        }
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length, Object[].class);
        aa.k.e(copyOf, "copyOf(this, this.size, Array<Any?>::class.java)");
        return copyOf;
    }

    public static List c() {
        return new p9.a();
    }

    public static List d(Object obj) {
        List singletonList = Collections.singletonList(obj);
        aa.k.e(singletonList, "singletonList(element)");
        return singletonList;
    }
}
