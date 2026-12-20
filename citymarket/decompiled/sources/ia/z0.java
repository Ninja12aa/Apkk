package ia;

import java.util.concurrent.locks.LockSupport;

/* loaded from: classes3.dex */
public abstract class z0 extends x0 {
    protected abstract Thread y0();

    protected final void z0() {
        Thread y02 = y0();
        if (Thread.currentThread() != y02) {
            c.a();
            LockSupport.unpark(y02);
        }
    }
}
