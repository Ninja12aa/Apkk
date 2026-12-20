package x3;

import java.util.ArrayList;

/* loaded from: classes.dex */
public class u extends ArrayList {
    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public Object get(int i10) {
        if (i10 < 0 || i10 >= size()) {
            return null;
        }
        return super.get(i10);
    }
}
