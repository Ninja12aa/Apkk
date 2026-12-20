package androidx.core.os;

import android.os.Handler;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes.dex */
public abstract class g {

    private static class a implements Executor {

        /* renamed from: a, reason: collision with root package name */
        private final Handler f2894a;

        a(Handler handler) {
            this.f2894a = (Handler) androidx.core.util.h.g(handler);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (this.f2894a.post((Runnable) androidx.core.util.h.g(runnable))) {
                return;
            }
            throw new RejectedExecutionException(this.f2894a + " is shutting down");
        }
    }

    public static Executor a(Handler handler) {
        return new a(handler);
    }
}
