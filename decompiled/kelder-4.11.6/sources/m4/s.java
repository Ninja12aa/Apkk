package m4;

import java.lang.Thread;
import l4.C1561c;

/* loaded from: classes.dex */
public final class s implements Thread.UncaughtExceptionHandler {
    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        l.a(3, t.f10997a, th);
        C1561c c1561c = C1561c.f10722a;
    }
}
