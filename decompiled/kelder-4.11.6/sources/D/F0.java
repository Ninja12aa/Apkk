package D;

import java.util.Set;

/* loaded from: classes.dex */
public interface F0 extends S {
    @Override // D.S
    default Set a(C0073c c0073c) {
        return n().a(c0073c);
    }

    @Override // D.S
    default Q b(C0073c c0073c) {
        return n().b(c0073c);
    }

    @Override // D.S
    default Set c() {
        return n().c();
    }

    @Override // D.S
    default void d(A.f fVar) {
        n().d(fVar);
    }

    @Override // D.S
    default Object e(C0073c c0073c, Q q2) {
        return n().e(c0073c, q2);
    }

    @Override // D.S
    default Object f(C0073c c0073c) {
        return n().f(c0073c);
    }

    @Override // D.S
    default Object g(C0073c c0073c, Object obj) {
        return n().g(c0073c, obj);
    }

    @Override // D.S
    default boolean h(C0073c c0073c) {
        return n().h(c0073c);
    }

    S n();
}
