package kotlin.collections;

import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class k0 extends j0 {
    public static Set b() {
        return a0.f13317b;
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
