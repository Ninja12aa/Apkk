package G4;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public abstract class l {
    public static ArrayList a(Object... elements) {
        kotlin.jvm.internal.l.f(elements, "elements");
        return elements.length == 0 ? new ArrayList() : new ArrayList(new h(elements, true));
    }

    public static H4.c b(H4.c cVar) {
        cVar.j();
        cVar.f2027U = true;
        return cVar.f2026T > 0 ? cVar : H4.c.f2024V;
    }

    public static X4.c c(Collection collection) {
        kotlin.jvm.internal.l.f(collection, "<this>");
        return new X4.c(0, collection.size() - 1, 1);
    }

    public static int d(List list) {
        kotlin.jvm.internal.l.f(list, "<this>");
        return list.size() - 1;
    }

    public static List e(Object obj) {
        List singletonList = Collections.singletonList(obj);
        kotlin.jvm.internal.l.e(singletonList, "singletonList(...)");
        return singletonList;
    }

    public static List f(Object... elements) {
        kotlin.jvm.internal.l.f(elements, "elements");
        return elements.length > 0 ? j.b(elements) : s.f1729S;
    }

    public static ArrayList g(Object... elements) {
        kotlin.jvm.internal.l.f(elements, "elements");
        return elements.length == 0 ? new ArrayList() : new ArrayList(new h(elements, true));
    }

    public static void h() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
