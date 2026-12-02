package kotlin.collections;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class t extends s {
    public static boolean A(Iterable iterable, Function1 function1) {
        s5.h.f(iterable, "<this>");
        s5.h.f(function1, "predicate");
        return y(iterable, function1, false);
    }

    public static boolean w(Collection collection, Iterable iterable) {
        s5.h.f(collection, "<this>");
        s5.h.f(iterable, "elements");
        if (iterable instanceof Collection) {
            return collection.addAll((Collection) iterable);
        }
        Iterator it = iterable.iterator();
        boolean z6 = false;
        while (it.hasNext()) {
            if (collection.add(it.next())) {
                z6 = true;
            }
        }
        return z6;
    }

    public static boolean x(Collection collection, Object[] objArr) {
        s5.h.f(collection, "<this>");
        s5.h.f(objArr, "elements");
        return collection.addAll(j.c(objArr));
    }

    private static final boolean y(Iterable iterable, Function1 function1, boolean z6) {
        Iterator it = iterable.iterator();
        boolean z7 = false;
        while (it.hasNext()) {
            if (((Boolean) function1.invoke(it.next())).booleanValue() == z6) {
                it.remove();
                z7 = true;
            }
        }
        return z7;
    }

    public static Object z(List list) {
        s5.h.f(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.remove(o.l(list));
    }
}
