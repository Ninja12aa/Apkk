package y7;

import android.os.Looper;
import android.view.View;
import android.view.WindowManager;

/* loaded from: classes3.dex */
public abstract class a {
    public static synchronized void a(WindowManager windowManager, View view, WindowManager.LayoutParams layoutParams) {
        synchronized (a.class) {
            if (windowManager == null || view == null || layoutParams == null) {
                return;
            }
            if (Looper.myLooper() != Looper.getMainLooper()) {
                return;
            }
            if (!b(view)) {
                try {
                    windowManager.addView(view, layoutParams);
                } catch (Exception unused) {
                }
            }
        }
    }

    public static boolean b(View view) {
        return view.isAttachedToWindow();
    }

    public static synchronized void c(WindowManager windowManager, View view) {
        synchronized (a.class) {
            if (windowManager == null || view == null) {
                return;
            }
            if (Looper.myLooper() != Looper.getMainLooper()) {
                return;
            }
            if (b(view)) {
                try {
                    windowManager.removeView(view);
                } catch (Exception unused) {
                }
            } else {
                try {
                    windowManager.removeView(view);
                } catch (Exception unused2) {
                }
            }
        }
    }
}
