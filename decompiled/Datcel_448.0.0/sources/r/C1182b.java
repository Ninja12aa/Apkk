package r;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import j5.ThreadFactoryC0866d;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import r2.AbstractC1195i;

/* renamed from: r.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1182b extends AbstractC1195i {

    /* renamed from: a, reason: collision with root package name */
    public final Object f15653a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final ExecutorService f15654b = Executors.newFixedThreadPool(4, new ThreadFactoryC0866d());

    /* renamed from: c, reason: collision with root package name */
    public volatile Handler f15655c;

    public static Handler y(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return M.b.a(looper);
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
