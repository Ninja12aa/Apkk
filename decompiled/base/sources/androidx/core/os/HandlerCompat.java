package androidx.core.os;

import android.os.Handler;

/* loaded from: classes.dex */
public abstract class HandlerCompat {
    public static boolean postDelayed(Handler handler, Runnable runnable, Object obj, long j) {
        return Api28Impl.postDelayed(handler, runnable, obj, j);
    }

    /* loaded from: classes.dex */
    private static class Api28Impl {
        public static boolean postDelayed(Handler handler, Runnable runnable, Object obj, long j) {
            return handler.postDelayed(runnable, obj, j);
        }
    }
}
