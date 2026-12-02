package a1;

import G5.i;
import T0.b;
import W0.k;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.WindowInsets;
import android.view.WindowManager;
import n0.T;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: a1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0659a {

    /* renamed from: a, reason: collision with root package name */
    public static final C0659a f5391a = new Object();

    public static Rect a(Activity activity) {
        Rect bounds = ((WindowManager) activity.getSystemService(WindowManager.class)).getCurrentWindowMetrics().getBounds();
        i.e("wm.currentWindowMetrics.bounds", bounds);
        return bounds;
    }

    public static k c(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService(WindowManager.class);
        T c6 = T.c(null, windowManager.getCurrentWindowMetrics().getWindowInsets());
        Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
        i.e("wm.currentWindowMetrics.bounds", bounds);
        return new k(new b(bounds), c6);
    }

    public static Rect d(Activity activity) {
        Rect bounds = ((WindowManager) activity.getSystemService(WindowManager.class)).getMaximumWindowMetrics().getBounds();
        i.e("wm.maximumWindowMetrics.bounds", bounds);
        return bounds;
    }

    public final T b(Context context) {
        i.f("context", context);
        WindowInsets windowInsets = ((WindowManager) context.getSystemService(WindowManager.class)).getCurrentWindowMetrics().getWindowInsets();
        i.e("context.getSystemService…indowMetrics.windowInsets", windowInsets);
        return T.c(null, windowInsets);
    }
}
