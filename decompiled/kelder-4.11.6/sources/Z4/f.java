package Z4;

import G4.l;
import G4.s;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public abstract class f extends g {
    public static List a(e eVar) {
        Iterator it = eVar.iterator();
        if (!it.hasNext()) {
            return s.f1729S;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return l.e(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
