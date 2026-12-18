package androidx.appcompat.app;

import java.util.LinkedHashSet;
import java.util.Locale;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
abstract class q {
    private static androidx.core.os.g a(androidx.core.os.g gVar, androidx.core.os.g gVar2) {
        Locale d6;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (int i6 = 0; i6 < gVar.g() + gVar2.g(); i6++) {
            if (i6 < gVar.g()) {
                d6 = gVar.d(i6);
            } else {
                d6 = gVar2.d(i6 - gVar.g());
            }
            if (d6 != null) {
                linkedHashSet.add(d6);
            }
        }
        return androidx.core.os.g.a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static androidx.core.os.g b(androidx.core.os.g gVar, androidx.core.os.g gVar2) {
        if (gVar != null && !gVar.f()) {
            return a(gVar, gVar2);
        }
        return androidx.core.os.g.e();
    }
}
