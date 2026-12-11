package r3;

import sun.misc.Unsafe;

/* renamed from: r3.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1709m {
    public static /* synthetic */ boolean a(Unsafe unsafe, r rVar, long j, C1703g c1703g, C1703g c1703g2) {
        while (!unsafe.compareAndSwapObject(rVar, j, c1703g, c1703g2)) {
            if (unsafe.getObject(rVar, j) != c1703g) {
                return false;
            }
        }
        return true;
    }
}
