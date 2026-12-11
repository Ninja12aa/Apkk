package K3;

import F2.C;
import java.util.ArrayDeque;
import java.util.Deque;

/* loaded from: classes.dex */
public final /* synthetic */ class o implements Runnable {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f2303S;

    /* renamed from: T, reason: collision with root package name */
    public final /* synthetic */ Runnable f2304T;

    public /* synthetic */ o(Runnable runnable, int i5) {
        this.f2303S = i5;
        this.f2304T = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f2303S) {
            case 0:
                Deque deque = (Deque) i.f2287T.get();
                C.h(deque);
                Runnable runnable = this.f2304T;
                deque.add(runnable);
                if (deque.size() <= 1) {
                    do {
                        runnable.run();
                        deque.removeFirst();
                        runnable = (Runnable) deque.peekFirst();
                    } while (runnable != null);
                }
                break;
            default:
                i.f2287T.set(new ArrayDeque());
                this.f2304T.run();
                break;
        }
    }
}
