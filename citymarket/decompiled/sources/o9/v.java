package o9;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public abstract class v extends u {
    public static /* synthetic */ Object x(Iterable iterable, Comparator comparator) {
        aa.k.f(iterable, "<this>");
        aa.k.f(comparator, "comparator");
        return w.J(iterable, comparator);
    }

    public static final void y(List list) {
        aa.k.f(list, "<this>");
        Collections.reverse(list);
    }
}
