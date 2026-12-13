package Z4;

import java.util.Set;

/* loaded from: classes.dex */
public interface b {
    default Object a(Class cls) {
        return f(p.a(cls));
    }

    B5.b b(p pVar);

    B5.b c(p pVar);

    default B5.b d(Class cls) {
        return c(p.a(cls));
    }

    n e(p pVar);

    default Object f(p pVar) {
        B5.b c3 = c(pVar);
        if (c3 == null) {
            return null;
        }
        return c3.get();
    }

    default Set g(p pVar) {
        return (Set) b(pVar).get();
    }

    default n h(Class cls) {
        return e(p.a(cls));
    }
}
