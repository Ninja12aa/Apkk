package o9;

import java.util.Set;

/* loaded from: classes3.dex */
abstract class k0 extends j0 {
    public static Set b() {
        return a0.f32162a;
    }

    public static final Set c(Set set) {
        Set b10;
        aa.k.f(set, "<this>");
        int size = set.size();
        if (size != 0) {
            return size != 1 ? set : j0.a(set.iterator().next());
        }
        b10 = b();
        return b10;
    }
}
