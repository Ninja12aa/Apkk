package be;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
class x1 extends ArrayList {
    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            v1 v1Var = (v1) it.next();
            if (v1Var != null && !v1Var.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    public x1 l() {
        x1 x1Var = new x1();
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            x1Var.o((v1) it.next());
        }
        return x1Var;
    }

    public v1 m(int i10) {
        if (i10 <= size()) {
            return (v1) get(i10 - 1);
        }
        return null;
    }

    public void o(v1 v1Var) {
        int h10 = v1Var.h();
        int size = size();
        for (int i10 = 0; i10 < h10; i10++) {
            if (i10 >= size) {
                add(null);
            }
            int i11 = h10 - 1;
            if (i10 == i11) {
                set(i11, v1Var);
            }
        }
    }

    public v1 q() {
        while (!isEmpty()) {
            v1 v1Var = (v1) remove(0);
            if (!v1Var.isEmpty()) {
                return v1Var;
            }
        }
        return null;
    }
}
