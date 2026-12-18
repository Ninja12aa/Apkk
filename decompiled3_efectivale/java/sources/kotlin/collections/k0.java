package kotlin.collections;

import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class k0 extends j0 {
    public static Set b() {
        return a0.f13314b;
    }

    public static final Set c(Set set) {
        s5.h.f(set, "<this>");
        int size = set.size();
        if (size != 0) {
            if (size != 1) {
                return set;
            }
            return j0.a(set.iterator().next());
        }
        return b();
    }
}
