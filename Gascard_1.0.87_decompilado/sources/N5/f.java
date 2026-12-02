package N5;

import O2.U7;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import t5.p;

/* loaded from: classes.dex */
public abstract class f extends g {
    public static List a(e eVar) {
        Iterator it = eVar.iterator();
        if (!it.hasNext()) {
            return p.f13078H;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return U7.a(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
