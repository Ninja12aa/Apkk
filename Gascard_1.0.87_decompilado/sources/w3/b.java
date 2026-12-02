package w3;

import java.util.Set;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public interface b {
    default Object a(Class cls) {
        return f(r.a(cls));
    }

    H3.a c(r rVar);

    default H3.a d(Class cls) {
        return g(r.a(cls));
    }

    default Set e(r rVar) {
        return (Set) c(rVar).get();
    }

    default Object f(r rVar) {
        H3.a g6 = g(rVar);
        if (g6 == null) {
            return null;
        }
        return g6.get();
    }

    H3.a g(r rVar);
}
