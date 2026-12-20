package W7;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: DefaultUserAgentPublisher.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f9158b;

    public b(Set<d> set, c cVar) {
        this.f9157a = b(set);
        this.f9158b = cVar;
    }

    public static String b(Set<d> set) {
        StringBuilder sb2 = new StringBuilder();
        Iterator<d> it = set.iterator();
        while (it.hasNext()) {
            d next = it.next();
            sb2.append(next.a());
            sb2.append('/');
            sb2.append(next.b());
            if (it.hasNext()) {
                sb2.append(' ');
            }
        }
        return sb2.toString();
    }

    @Override // W7.g
    public final String a() {
        Set setUnmodifiableSet;
        Set setUnmodifiableSet2;
        c cVar = this.f9158b;
        synchronized (cVar.f9160a) {
            setUnmodifiableSet = Collections.unmodifiableSet(cVar.f9160a);
        }
        boolean zIsEmpty = setUnmodifiableSet.isEmpty();
        String str = this.f9157a;
        if (zIsEmpty) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(' ');
        synchronized (cVar.f9160a) {
            setUnmodifiableSet2 = Collections.unmodifiableSet(cVar.f9160a);
        }
        sb2.append(b(setUnmodifiableSet2));
        return sb2.toString();
    }
}
