package c0;

import android.util.Range;

/* renamed from: c0.C, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public interface InterfaceC0710C {
    default boolean a(int i5, int i6) {
        if (l(i5, i6)) {
            return true;
        }
        return m() && l(i6, i5);
    }

    int c();

    Range d();

    Range e(int i5);

    Range h(int i5);

    int i();

    Range j();

    boolean l(int i5, int i6);

    boolean m();

    Range p();
}
