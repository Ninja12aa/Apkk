package N2;

import D3.c;
import E2.e;
import L2.b;
import java.lang.Thread;
import kotlin.jvm.internal.k;
import z5.C1563d;

/* loaded from: classes.dex */
public final class a implements Thread.UncaughtExceptionHandler {

    /* renamed from: b, reason: collision with root package name */
    public static final C1563d f4699b = new C1563d(12);

    /* renamed from: c, reason: collision with root package name */
    public static a f4700c;

    /* renamed from: a, reason: collision with root package name */
    public final Thread.UncaughtExceptionHandler f4701a;

    public a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f4701a = uncaughtExceptionHandler;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread t5, Throwable e9) {
        k.f(t5, "t");
        k.f(e9, "e");
        Throwable th = null;
        Throwable th2 = e9;
        loop0: while (true) {
            if (th2 == null || th2 == th) {
                break;
            }
            StackTraceElement[] stackTrace = th2.getStackTrace();
            k.e(stackTrace, "t.stackTrace");
            for (StackTraceElement element : stackTrace) {
                k.e(element, "element");
                if (e.t(element)) {
                    D2.e.l(e9);
                    c.j(e9, b.f4314d).b();
                    break loop0;
                }
            }
            th = th2;
            th2 = th2.getCause();
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f4701a;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(t5, e9);
        }
    }
}
