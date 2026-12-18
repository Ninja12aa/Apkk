package kotlin.collections;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class j0 {
    public static final Set a(Object obj) {
        Set singleton = Collections.singleton(obj);
        s5.h.e(singleton, "singleton(...)");
        return singleton;
    }
}
