package H;

import B.InterfaceC0026n;
import d3.InterfaceFutureC0908a;
import java.util.ArrayList;
import java.util.Collection;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public interface E extends InterfaceC0026n, B.K0 {
    @Override // B.InterfaceC0026n
    default C a() {
        return m();
    }

    void f(Collection collection);

    default boolean g() {
        if (a().c() == 0) {
            return true;
        }
        return false;
    }

    void h(ArrayList arrayList);

    default boolean k() {
        return true;
    }

    C m();

    B n();

    default InterfaceC0106w p() {
        return AbstractC0112z.f1382a;
    }

    InterfaceFutureC0908a release();

    default void j() {
    }

    default void b(InterfaceC0106w interfaceC0106w) {
    }

    default void d(boolean z3) {
    }

    default void l(boolean z3) {
    }
}
