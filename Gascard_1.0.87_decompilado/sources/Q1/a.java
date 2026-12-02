package Q1;

import F3.f;
import G5.i;
import O1.c;
import O2.AbstractC0196e1;
import O2.AbstractC0206f1;
import O2.AbstractC0216g1;
import java.lang.Thread;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class a implements Thread.UncaughtExceptionHandler {

    /* renamed from: L, reason: collision with root package name */
    public static final f f3851L = new f(7);

    /* renamed from: M, reason: collision with root package name */
    public static a f3852M;

    /* renamed from: H, reason: collision with root package name */
    public final Thread.UncaughtExceptionHandler f3853H;

    public a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f3853H = uncaughtExceptionHandler;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        i.f("t", thread);
        i.f("e", th);
        Throwable th2 = null;
        Throwable th3 = th;
        loop0: while (true) {
            if (th3 == null || th3 == th2) {
                break;
            }
            StackTraceElement[] stackTrace = th3.getStackTrace();
            i.e("t.stackTrace", stackTrace);
            for (StackTraceElement stackTraceElement : stackTrace) {
                i.e("element", stackTraceElement);
                if (AbstractC0216g1.c(stackTraceElement)) {
                    AbstractC0196e1.a(th);
                    AbstractC0206f1.b(th, c.CrashReport).b();
                    break loop0;
                }
            }
            th2 = th3;
            th3 = th3.getCause();
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f3853H;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }
}
