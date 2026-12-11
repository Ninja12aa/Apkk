package r3;

import sun.misc.Unsafe;

/* renamed from: r3.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC1710n {
    public static /* synthetic */ boolean a(Unsafe unsafe, r rVar, long j, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(rVar, j, obj, obj2)) {
            if (unsafe.getObject(rVar, j) != obj) {
                return false;
            }
        }
        return true;
    }
}
