package B0;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class X implements V {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Y f439a;

    public X(Y y2) {
        this.f439a = y2;
    }

    @Override // B0.V
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        Y y2 = this.f439a;
        ArrayList arrayList3 = y2.f466m;
        ArrayList arrayList4 = y2.f458d;
        C0038a c0038a = (C0038a) arrayList4.get(arrayList4.size() - 1);
        y2.f462h = c0038a;
        Iterator it = c0038a.f488a.iterator();
        while (it.hasNext()) {
            C c6 = ((g0) it.next()).f562b;
            if (c6 != null) {
                c6.f374f0 = true;
            }
        }
        boolean S2 = y2.S(arrayList, arrayList2, -1, 0);
        if (!arrayList3.isEmpty() && arrayList.size() > 0) {
            ((Boolean) arrayList2.get(arrayList.size() - 1)).getClass();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                linkedHashSet.addAll(Y.F((C0038a) it2.next()));
            }
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                if (it3.next() == null) {
                    Iterator it4 = linkedHashSet.iterator();
                    if (it4.hasNext()) {
                        throw null;
                    }
                } else {
                    throw new ClassCastException();
                }
            }
        }
        return S2;
    }
}
