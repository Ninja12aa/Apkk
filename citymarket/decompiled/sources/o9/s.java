package o9;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* loaded from: classes3.dex */
abstract class s extends r {
    public static void q(List list) {
        aa.k.f(list, "<this>");
        if (list.size() > 1) {
            Collections.sort(list);
        }
    }

    public static final void r(List list, Comparator comparator) {
        aa.k.f(list, "<this>");
        aa.k.f(comparator, "comparator");
        if (list.size() > 1) {
            Collections.sort(list, comparator);
        }
    }
}
