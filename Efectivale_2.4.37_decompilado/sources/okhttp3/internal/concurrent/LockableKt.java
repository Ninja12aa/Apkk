package okhttp3.internal.concurrent;

import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import okhttp3.internal._UtilJvmKt;
import org.jetbrains.annotations.NotNull;
import s5.g;
import s5.h;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
@Metadata
/* loaded from: classes.dex */
public final class LockableKt {
    public static final void assertLockHeld(@NotNull Lockable lockable) {
        h.f(lockable, "<this>");
        if (_UtilJvmKt.assertionsEnabled && !Thread.holdsLock(lockable)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST hold lock on " + lockable);
        }
    }

    public static final void assertLockNotHeld(@NotNull Lockable lockable) {
        h.f(lockable, "<this>");
        if (_UtilJvmKt.assertionsEnabled && Thread.holdsLock(lockable)) {
            throw new AssertionError("Thread " + Thread.currentThread().getName() + " MUST NOT hold lock on " + lockable);
        }
    }

    public static final void awaitNanos(@NotNull Lockable lockable, long j6) {
        h.f(lockable, "<this>");
        long j7 = j6 / 1000000;
        long j8 = j6 - (1000000 * j7);
        if (j7 <= 0 && j6 <= 0) {
            return;
        }
        lockable.wait(j7, (int) j8);
    }

    public static final void notify(@NotNull Lockable lockable) {
        h.f(lockable, "<this>");
        lockable.notify();
    }

    public static final void notifyAll(@NotNull Lockable lockable) {
        h.f(lockable, "<this>");
        lockable.notifyAll();
    }

    public static final void wait(@NotNull Lockable lockable) {
        h.f(lockable, "<this>");
        lockable.wait();
    }

    public static final <T> T withLock(@NotNull Lockable lockable, @NotNull Function0<? extends T> function0) {
        T t6;
        h.f(lockable, "<this>");
        h.f(function0, "action");
        synchronized (lockable) {
            try {
                t6 = (T) function0.invoke();
                g.b(1);
            } catch (Throwable th) {
                g.b(1);
                g.a(1);
                throw th;
            }
        }
        g.a(1);
        return t6;
    }
}
