package O2;

import android.os.Handler;
import android.os.Looper;
import m0.AbstractC1394c;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class M0 {
    public static void a() {
        AbstractC1394c.f("Not in application's main thread", b());
    }

    public static boolean b() {
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return true;
        }
        return false;
    }

    public static void c(Runnable runnable) {
        if (b()) {
            runnable.run();
        } else {
            AbstractC1394c.f("Unable to post to main thread", new Handler(Looper.getMainLooper()).post(runnable));
        }
    }
}
