package O2;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class E0 {
    public static a0.m a(List list, J.i iVar, J.c cVar) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(K.i.d(((H.Y) it.next()).c()));
        }
        return AbstractC0161a6.a(new H.Z(AbstractC0161a6.a(new K.e(5000L, new K.m(new ArrayList(arrayList), false, O0.a()), cVar)), iVar, list, 0));
    }
}
