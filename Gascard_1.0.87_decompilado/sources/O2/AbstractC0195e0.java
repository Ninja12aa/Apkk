package O2;

import sun.misc.Unsafe;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.e0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0195e0 {
    public static /* synthetic */ boolean a(Unsafe unsafe, AbstractC0185d0 abstractC0185d0, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(abstractC0185d0, j, obj, obj2)) {
            if (unsafe.getObject(abstractC0185d0, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
