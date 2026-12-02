package O2;

import H.AbstractC0089n;
import H.C0091o;
import java.util.ArrayList;
import java.util.Iterator;
import u.C1739C;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.b8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0173b8 {
    public static void a(AbstractC0089n abstractC0089n, ArrayList arrayList) {
        if (abstractC0089n instanceof C0091o) {
            Iterator it = ((C0091o) abstractC0089n).f1357a.iterator();
            while (it.hasNext()) {
                a((AbstractC0089n) it.next(), arrayList);
            }
        } else if (abstractC0089n instanceof u.O) {
            arrayList.add(((u.O) abstractC0089n).f13145a);
        } else {
            arrayList.add(new C1739C(abstractC0089n));
        }
    }
}
