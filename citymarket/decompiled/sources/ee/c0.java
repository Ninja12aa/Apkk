package ee;

import java.util.ArrayList;

/* loaded from: classes3.dex */
abstract class c0 extends ArrayList {
    public c0(int i10) {
        super(i10);
    }

    public Object l(Object obj) {
        add(obj);
        return obj;
    }

    public Object m() {
        int size = size();
        if (size <= 0) {
            return null;
        }
        return get(size - 1);
    }

    public Object pop() {
        int size = size();
        if (size <= 0) {
            return null;
        }
        return remove(size - 1);
    }
}
