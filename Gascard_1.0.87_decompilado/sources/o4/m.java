package o4;

import java.util.ArrayDeque;
import java.util.Deque;
import v2.v;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final /* synthetic */ class m implements Runnable {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f12215H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ Runnable f12216L;

    public /* synthetic */ m(Runnable runnable, int i6) {
        this.f12215H = i6;
        this.f12216L = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f12215H) {
            case 0:
                Deque deque = (Deque) g.f12204L.get();
                v.g(deque);
                Runnable runnable = this.f12216L;
                deque.add(runnable);
                if (deque.size() > 1) {
                    return;
                }
                do {
                    runnable.run();
                    deque.removeFirst();
                    runnable = (Runnable) deque.peekFirst();
                } while (runnable != null);
                return;
            default:
                g.f12204L.set(new ArrayDeque());
                this.f12216L.run();
                return;
        }
    }
}
