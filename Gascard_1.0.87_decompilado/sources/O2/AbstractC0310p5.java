package O2;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.p5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0310p5 {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AbstractC0185d0 abstractC0185d0, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(abstractC0185d0, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(abstractC0185d0) != obj && atomicReferenceFieldUpdater.get(abstractC0185d0) != obj) {
                return false;
            }
        }
        return true;
    }
}
