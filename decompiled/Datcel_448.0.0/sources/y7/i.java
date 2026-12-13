package y7;

import java.util.Collection;

/* loaded from: classes.dex */
public abstract class i extends h {
    public static int L(Iterable iterable) {
        kotlin.jvm.internal.k.f(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).size();
        }
        return 10;
    }
}
