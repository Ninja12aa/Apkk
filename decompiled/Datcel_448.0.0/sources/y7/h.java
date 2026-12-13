package y7;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import r2.AbstractC1198l;

/* loaded from: classes.dex */
public abstract class h extends AbstractC1198l {
    public static ArrayList H(Object... elements) {
        kotlin.jvm.internal.k.f(elements, "elements");
        return elements.length == 0 ? new ArrayList() : new ArrayList(new C1548d(elements, true));
    }

    public static M7.f I(Collection collection) {
        kotlin.jvm.internal.k.f(collection, "<this>");
        return new M7.f(0, collection.size() - 1, 1);
    }

    public static int J(List list) {
        kotlin.jvm.internal.k.f(list, "<this>");
        return list.size() - 1;
    }

    public static List K(Object... elements) {
        kotlin.jvm.internal.k.f(elements, "elements");
        return elements.length > 0 ? f.y(elements) : o.f17859a;
    }
}
