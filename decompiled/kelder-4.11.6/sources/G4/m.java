package G4;

import java.util.Collection;

/* loaded from: classes.dex */
public abstract class m extends l {
    public static int i(Iterable iterable, int i5) {
        kotlin.jvm.internal.l.f(iterable, "<this>");
        return iterable instanceof Collection ? ((Collection) iterable).size() : i5;
    }
}
