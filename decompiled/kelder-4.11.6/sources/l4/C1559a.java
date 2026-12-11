package l4;

import java.lang.Thread;
import m4.l;

/* renamed from: l4.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1559a implements Thread.UncaughtExceptionHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Thread.UncaughtExceptionHandler f10711a;

    public C1559a(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f10711a = uncaughtExceptionHandler;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        c4.a aVar = l.f10983a;
        if (th != null) {
            Throwable th2 = null;
            Throwable th3 = th;
            loop0: while (true) {
                if (th3 == null || th3 == th2) {
                    break;
                }
                StackTraceElement[] stackTrace = th3.getStackTrace();
                if (stackTrace != null) {
                    for (StackTraceElement stackTraceElement : stackTrace) {
                        if (stackTraceElement.getClassName().startsWith("com.tiktok")) {
                            C1561c c1561c = C1561c.f10722a;
                            l.a(3, "l4.c", th);
                            break loop0;
                        }
                    }
                }
                th2 = th3;
                th3 = th3.getCause();
            }
        }
        C1561c c1561c2 = C1561c.f10722a;
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f10711a;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }
}
