package p107gc;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public class N2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Set<String> f27881a = Collections.emptySet();

    public final boolean a(G1 g10) {
        Set<String> set = g10.f27774d;
        if (set == null || set.isEmpty()) {
            return true;
        }
        Set<String> set2 = this.f27881a;
        return set2 != null && set2.containsAll(set);
    }
}
