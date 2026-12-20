package i8;

import aa.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import o9.p;
import o9.w;
import z9.l;

/* loaded from: classes3.dex */
public abstract class d {
    public static final a a(List list, l lVar) {
        Set X;
        Object obj;
        k.g(list, "availableCameras");
        k.g(lVar, "lensPositionSelector");
        List list2 = list;
        ArrayList arrayList = new ArrayList(p.p(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((a) it.next()).e().c());
        }
        X = w.X(arrayList);
        c8.c cVar = (c8.c) lVar.j(X);
        Iterator it2 = list2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            obj = it2.next();
            if (k.a(((a) obj).e().c(), cVar)) {
                break;
            }
        }
        return (a) obj;
    }
}
