package L5;

import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f4337a;

    /* renamed from: b, reason: collision with root package name */
    public final c f4338b;

    public b(Set set, c cVar) {
        this.f4337a = b(set);
        this.f4338b = cVar;
    }

    public static String b(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            sb.append(aVar.f4335a);
            sb.append('/');
            sb.append(aVar.f4336b);
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    public final String a() {
        Set unmodifiableSet;
        Set unmodifiableSet2;
        c cVar = this.f4338b;
        synchronized (((HashSet) cVar.f4340a)) {
            unmodifiableSet = Collections.unmodifiableSet((HashSet) cVar.f4340a);
        }
        boolean isEmpty = unmodifiableSet.isEmpty();
        String str = this.f4337a;
        if (isEmpty) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(' ');
        synchronized (((HashSet) cVar.f4340a)) {
            unmodifiableSet2 = Collections.unmodifiableSet((HashSet) cVar.f4340a);
        }
        sb.append(b(unmodifiableSet2));
        return sb.toString();
    }
}
