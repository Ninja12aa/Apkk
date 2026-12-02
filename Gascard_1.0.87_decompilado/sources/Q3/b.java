package Q3;

import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f3863a;

    /* renamed from: b, reason: collision with root package name */
    public final c f3864b;

    public b(Set set, c cVar) {
        this.f3863a = b(set);
        this.f3864b = cVar;
    }

    public static String b(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            sb.append(aVar.f3861a);
            sb.append('/');
            sb.append(aVar.f3862b);
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    public final String a() {
        Set unmodifiableSet;
        Set unmodifiableSet2;
        String str = this.f3863a;
        c cVar = this.f3864b;
        synchronized (((HashSet) cVar.f3867L)) {
            unmodifiableSet = Collections.unmodifiableSet((HashSet) cVar.f3867L);
        }
        if (unmodifiableSet.isEmpty()) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(' ');
        synchronized (((HashSet) cVar.f3867L)) {
            unmodifiableSet2 = Collections.unmodifiableSet((HashSet) cVar.f3867L);
        }
        sb.append(b(unmodifiableSet2));
        return sb.toString();
    }
}
