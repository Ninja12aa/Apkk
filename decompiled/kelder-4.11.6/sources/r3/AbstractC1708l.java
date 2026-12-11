package r3;

import sun.misc.Unsafe;

/* renamed from: r3.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1708l {
    public static /* synthetic */ boolean a(Unsafe unsafe, r rVar, long j, C1713q c1713q, C1713q c1713q2) {
        while (!unsafe.compareAndSwapObject(rVar, j, c1713q, c1713q2)) {
            if (unsafe.getObject(rVar, j) != c1713q) {
                return false;
            }
        }
        return true;
    }
}
