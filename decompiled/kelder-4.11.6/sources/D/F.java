package D;

import B.InterfaceC0027o;
import java.util.ArrayList;

/* loaded from: classes.dex */
public interface F extends InterfaceC0027o, B.F0 {
    @Override // B.InterfaceC0027o
    default C a() {
        return l();
    }

    @Override // B.InterfaceC0027o
    default D b() {
        return k();
    }

    void f(ArrayList arrayList);

    void g(ArrayList arrayList);

    default boolean i() {
        return true;
    }

    D k();

    C l();

    default InterfaceC0112w m() {
        return AbstractC0118z.f1193a;
    }

    default void d(boolean z2) {
    }

    default void j(boolean z2) {
    }

    default void n(C0116y c0116y) {
    }
}
