package o;

import B.ThreadFactoryC0029q;
import O2.AbstractC0312p7;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import c0.AbstractC0747F;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b extends AbstractC0312p7 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f12165a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final ExecutorService f12166b = Executors.newFixedThreadPool(4, new ThreadFactoryC0029q(2));

    /* renamed from: c, reason: collision with root package name */
    public volatile Handler f12167c;

    public static Handler a(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return AbstractC0747F.c(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException unused) {
            return new Handler(looper);
        } catch (InvocationTargetException unused2) {
            return new Handler(looper);
        }
    }
}
