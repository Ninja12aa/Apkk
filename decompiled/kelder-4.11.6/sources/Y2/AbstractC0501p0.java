package Y2;

import java.util.concurrent.Future;

/* renamed from: Y2.p0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0501p0 {
    public static Object a(Future future) {
        Object obj;
        boolean z2 = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z2 = true;
            } catch (Throwable th) {
                if (z2) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return obj;
    }
}
