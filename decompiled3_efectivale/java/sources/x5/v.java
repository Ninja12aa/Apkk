package x5;

import g5.l;
import kotlin.coroutines.Continuation;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class v {
    public static final String a(Object obj) {
        return obj.getClass().getSimpleName();
    }

    public static final String b(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final String c(Continuation continuation) {
        Object a7;
        if (continuation instanceof kotlinx.coroutines.internal.b) {
            return continuation.toString();
        }
        try {
            l.a aVar = g5.l.f11905b;
            a7 = g5.l.a(continuation + '@' + b(continuation));
        } catch (Throwable th) {
            l.a aVar2 = g5.l.f11905b;
            a7 = g5.l.a(g5.m.a(th));
        }
        if (g5.l.b(a7) != null) {
            a7 = continuation.getClass().getName() + '@' + b(continuation);
        }
        return (String) a7;
    }
}
