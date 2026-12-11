package o;

import B.r;
import Y2.AbstractC0366a0;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import k0.l;

/* renamed from: o.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1658b extends AbstractC0366a0 {

    /* renamed from: a, reason: collision with root package name */
    public final Object f11391a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final ExecutorService f11392b = Executors.newFixedThreadPool(4, new r(3));

    /* renamed from: c, reason: collision with root package name */
    public volatile Handler f11393c;

    public static Handler a(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return l.a(looper);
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
