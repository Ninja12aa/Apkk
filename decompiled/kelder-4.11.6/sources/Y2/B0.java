package Y2;

import D.AbstractC0097o;
import D.C0099p;
import java.util.ArrayList;
import java.util.Iterator;
import u.C1752D;
import u.C1758a0;

/* loaded from: classes.dex */
public abstract class B0 {
    public static void a(AbstractC0097o abstractC0097o, ArrayList arrayList) {
        if (abstractC0097o instanceof C0099p) {
            Iterator it = ((C0099p) abstractC0097o).f1154a.iterator();
            while (it.hasNext()) {
                a((AbstractC0097o) it.next(), arrayList);
            }
        } else if (abstractC0097o instanceof C1758a0) {
            arrayList.add(((C1758a0) abstractC0097o).f11925a);
        } else {
            arrayList.add(new C1752D(abstractC0097o));
        }
    }
}
