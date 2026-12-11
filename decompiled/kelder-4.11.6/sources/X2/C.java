package X2;

import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

/* loaded from: classes.dex */
public abstract class C {
    public static HashSet a(Object... objArr) {
        HashSet hashSet = new HashSet(G4.v.c(objArr.length));
        G4.j.j(objArr, hashSet);
        return hashSet;
    }

    public static Set b(Object... objArr) {
        int length = objArr.length;
        if (length == 0) {
            return G4.u.f1731S;
        }
        if (length != 1) {
            LinkedHashSet linkedHashSet = new LinkedHashSet(G4.v.c(objArr.length));
            G4.j.j(objArr, linkedHashSet);
            return linkedHashSet;
        }
        Set singleton = Collections.singleton(objArr[0]);
        kotlin.jvm.internal.l.e(singleton, "singleton(...)");
        return singleton;
    }
}
