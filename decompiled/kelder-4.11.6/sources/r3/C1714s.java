package r3;

import X2.E4;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: r3.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1714s extends AbstractRunnableC1716u {
    @Override // r3.AbstractRunnableC1716u
    public final Object q(Object obj, Object obj2) {
        InterfaceC1721z interfaceC1721z = (InterfaceC1721z) obj;
        ListenableFuture apply = interfaceC1721z.apply(obj2);
        E4.e(apply, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", interfaceC1721z);
        return apply;
    }

    @Override // r3.AbstractRunnableC1716u
    public final void r(Object obj) {
        o((ListenableFuture) obj);
    }
}
