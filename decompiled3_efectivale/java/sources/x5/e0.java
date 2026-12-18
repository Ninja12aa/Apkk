package x5;

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class e0 extends c0 {
    protected abstract Thread E0();

    /* JADX INFO: Access modifiers changed from: protected */
    public final void F0() {
        Thread E0 = E0();
        if (Thread.currentThread() != E0) {
            c.a();
            LockSupport.unpark(E0);
        }
    }
}
