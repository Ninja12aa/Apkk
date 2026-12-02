package O2;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0363v extends AbstractC0353u implements Serializable {

    /* renamed from: Q, reason: collision with root package name */
    public final transient A f3082Q;

    /* renamed from: X, reason: collision with root package name */
    public transient int f3083X;

    public C0363v() {
        A a6 = new A();
        if (a6.isEmpty()) {
            this.f3082Q = a6;
            return;
        }
        throw new IllegalArgumentException();
    }

    public final void c() {
        A a6 = this.f3082Q;
        Iterator it = a6.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        a6.clear();
        this.f3083X = 0;
    }

    public final boolean d(Object obj, Object obj2) {
        A a6 = this.f3082Q;
        Collection collection = (Collection) a6.get(obj);
        if (collection == null) {
            ArrayList arrayList = new ArrayList(3);
            if (arrayList.add(obj2)) {
                this.f3083X++;
                a6.put(obj, arrayList);
                return true;
            }
            throw new AssertionError("New Collection violated the Collection spec");
        }
        if (collection.add(obj2)) {
            this.f3083X++;
            return true;
        }
        return false;
    }
}
