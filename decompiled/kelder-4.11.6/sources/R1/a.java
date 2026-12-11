package R1;

import K3.b;
import X2.K2;
import X2.L2;
import X2.M2;
import java.lang.Thread;
import kotlin.jvm.internal.l;

/* loaded from: classes.dex */
public final class a implements Thread.UncaughtExceptionHandler {

    /* renamed from: b, reason: collision with root package name */
    public static final b f2986b = new b(10);

    /* renamed from: c, reason: collision with root package name */
    public static a f2987c;

    /* renamed from: a, reason: collision with root package name */
    public final Thread.UncaughtExceptionHandler f2988a;

    public a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f2988a = uncaughtExceptionHandler;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread t3, Throwable e6) {
        l.f(t3, "t");
        l.f(e6, "e");
        Throwable th = null;
        Throwable th2 = e6;
        loop0: while (true) {
            if (th2 == null || th2 == th) {
                break;
            }
            StackTraceElement[] stackTrace = th2.getStackTrace();
            l.e(stackTrace, "t.stackTrace");
            for (StackTraceElement element : stackTrace) {
                l.e(element, "element");
                if (M2.c(element)) {
                    K2.a(e6);
                    L2.b(e6, P1.a.f2843V).b();
                    break loop0;
                }
            }
            th = th2;
            th2 = th2.getCause();
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f2988a;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(t3, e6);
        }
    }
}
