package x5;

import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CancellableContinuation;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class p {
    public static final Object a(Object obj, Function1 function1) {
        Throwable b7 = g5.l.b(obj);
        if (b7 == null) {
            if (function1 != null) {
                return new m(obj, function1);
            }
            return obj;
        }
        return new l(b7, false, 2, null);
    }

    public static final Object b(Object obj, CancellableContinuation cancellableContinuation) {
        Throwable b7 = g5.l.b(obj);
        if (b7 == null) {
            return obj;
        }
        return new l(b7, false, 2, null);
    }

    public static /* synthetic */ Object c(Object obj, Function1 function1, int i6, Object obj2) {
        if ((i6 & 1) != 0) {
            function1 = null;
        }
        return a(obj, function1);
    }
}
