package R;

import x4.C1886c;
import x4.f;

/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static volatile e f2974a;

    public static boolean b(a aVar) {
        e eVar;
        if (f2974a != null) {
            eVar = f2974a;
        } else {
            synchronized (e.class) {
                if (f2974a == null) {
                    try {
                        f2974a = new d();
                    } catch (NoClassDefFoundError unused) {
                        B5.a.b("ExtenderVersion", "No versioning extender found. Falling back to default.");
                        f2974a = new c();
                    }
                }
            }
            eVar = f2974a;
        }
        a a3 = eVar.a();
        int i5 = aVar.f2966S;
        int i6 = aVar.f2967T;
        int i7 = a3.f2966S;
        return (i7 == i5 ? Integer.compare(a3.f2967T, i6) : Integer.compare(i7, i5)) >= 0;
    }

    public static void c(Throwable th) {
        if (th == null) {
            B4.b bVar = B4.c.f391a;
            th = new NullPointerException("onError called with a null Throwable.".concat(" Null values are generally not allowed in 3.x operators and sources."));
        } else if (!(th instanceof x4.d) && !(th instanceof IllegalStateException) && !(th instanceof NullPointerException) && !(th instanceof IllegalArgumentException) && !(th instanceof C1886c)) {
            th = new f("The exception could not be delivered to the consumer because it has already canceled/disposed the flow or the exception has nowhere to go to begin with. Further reading: https://github.com/ReactiveX/RxJava/wiki/What's-different-in-2.0#error-handling | " + th, th);
        }
        th.printStackTrace();
        Thread currentThread = Thread.currentThread();
        currentThread.getUncaughtExceptionHandler().uncaughtException(currentThread, th);
    }

    public abstract a a();
}
