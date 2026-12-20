package B1;

import B.l;
import C1.h;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: WebViewFeature.java */
/* JADX INFO: loaded from: classes.dex */
public class d {
    private d() {
    }

    public static boolean a(String str) {
        C1.a.d dVar = h.f954a;
        Set<C1.c> setUnmodifiableSet = Collections.unmodifiableSet(C1.a.f947c);
        HashSet hashSet = new HashSet();
        for (C1.c cVar : setUnmodifiableSet) {
            if (cVar.a().equals(str)) {
                hashSet.add(cVar);
            }
        }
        if (hashSet.isEmpty()) {
            throw new RuntimeException(l.k("Unknown feature ", str));
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((C1.c) it.next()).isSupported()) {
                return true;
            }
        }
        return false;
    }
}
