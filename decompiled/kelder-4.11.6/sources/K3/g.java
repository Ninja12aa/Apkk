package K3;

import android.os.HandlerThread;
import android.os.Looper;
import java.util.concurrent.Callable;
import k3.C1498k;
import k3.C1504q;
import r3.I;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: b, reason: collision with root package name */
    public static final Object f2281b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static g f2282c;

    /* renamed from: a, reason: collision with root package name */
    public final R2.f f2283a;

    public g(Looper looper) {
        R2.f fVar = new R2.f(looper);
        Looper.getMainLooper();
        this.f2283a = fVar;
    }

    public static g a() {
        g gVar;
        synchronized (f2281b) {
            try {
                if (f2282c == null) {
                    HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                    handlerThread.start();
                    f2282c = new g(handlerThread.getLooper());
                }
                gVar = f2282c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return gVar;
    }

    public static C1504q b(Callable callable) {
        C1498k c1498k = new C1498k();
        n.f2301S.execute(new I(5, callable, c1498k));
        return c1498k.f10495a;
    }
}
