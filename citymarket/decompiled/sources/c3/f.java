package c3;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import x3.v;

/* loaded from: classes.dex */
class f extends ArrayList {
    f() {
    }

    private String m(EnumSet enumSet) {
        StringBuilder sb2 = new StringBuilder();
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            e eVar = (e) it.next();
            if (enumSet.contains(eVar.a())) {
                sb2.append(eVar.b());
                sb2.append(v.f36072a);
            }
        }
        return sb2.toString();
    }

    public String l() {
        return m(EnumSet.of(d.ERROR));
    }

    public String o() {
        return m(EnumSet.of(d.WARNING));
    }

    public boolean q() {
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            if (((e) it.next()).a() == d.ERROR) {
                return true;
            }
        }
        return false;
    }
}
