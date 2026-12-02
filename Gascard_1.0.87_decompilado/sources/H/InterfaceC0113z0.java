package H;

import java.util.Set;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: H.z0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC0113z0 extends U {
    @Override // H.U
    default Set a(C0075g c0075g) {
        return x().a(c0075g);
    }

    @Override // H.U
    default Object b(C0075g c0075g) {
        return x().b(c0075g);
    }

    @Override // H.U
    default boolean d(C0075g c0075g) {
        return x().d(c0075g);
    }

    @Override // H.U
    default Set e() {
        return x().e();
    }

    @Override // H.U
    default Object f(C0075g c0075g, T t6) {
        return x().f(c0075g, t6);
    }

    @Override // H.U
    default void g(A.h hVar) {
        x().g(hVar);
    }

    @Override // H.U
    default Object h(C0075g c0075g, Object obj) {
        return x().h(c0075g, obj);
    }

    @Override // H.U
    default T i(C0075g c0075g) {
        return x().i(c0075g);
    }

    U x();
}
