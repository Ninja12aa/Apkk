package O7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import r2.AbstractC1198l;
import y7.o;

/* loaded from: classes.dex */
public abstract class g extends i {
    public static List L(e eVar) {
        kotlin.jvm.internal.k.f(eVar, "<this>");
        Iterator it = eVar.iterator();
        if (!it.hasNext()) {
            return o.f17859a;
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return AbstractC1198l.m(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }
}
