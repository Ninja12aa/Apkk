package o4;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: b, reason: collision with root package name */
    public static final Object f12198b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public static e f12199c;

    /* renamed from: a, reason: collision with root package name */
    public final I2.e f12200a;

    /* JADX WARN: Type inference failed for: r0v0, types: [I2.e, android.os.Handler] */
    public e(Looper looper) {
        ?? handler = new Handler(looper);
        Looper.getMainLooper();
        this.f12200a = handler;
    }

    public static e a() {
        e eVar;
        synchronized (f12198b) {
            try {
                if (f12199c == null) {
                    HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                    handlerThread.start();
                    f12199c = new e(handlerThread.getLooper());
                }
                eVar = f12199c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVar;
    }

    public static b3.o b(Callable callable) {
        b3.j jVar = new b3.j();
        l.zza.execute(new K.h(callable, 8, jVar));
        return jVar.f6233a;
    }
}
