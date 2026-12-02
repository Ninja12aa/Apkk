package x5;

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
