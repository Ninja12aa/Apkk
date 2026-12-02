package Q5;

import G5.i;
import O2.J7;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import s5.C1679g;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class d {
    private static volatile Choreographer choreographer;

    static {
        Object a6;
        try {
            a6 = new c(a(Looper.getMainLooper()), false);
        } catch (Throwable th) {
            a6 = J7.a(th);
        }
        if (a6 instanceof C1679g) {
            a6 = null;
        }
    }

    public static final Handler a(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            Object invoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
            i.d("null cannot be cast to non-null type android.os.Handler", invoke);
            return (Handler) invoke;
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (NoSuchMethodException unused) {
            return new Handler(looper);
        }
    }
}
