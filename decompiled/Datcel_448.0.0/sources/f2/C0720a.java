package f2;

import U.q0;
import android.content.Context;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import kotlin.jvm.internal.k;

/* renamed from: f2.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0720a {

    /* renamed from: a, reason: collision with root package name */
    public static final C0720a f11942a = new C0720a();

    public final q0 a(Context context) {
        WindowMetrics currentWindowMetrics;
        WindowInsets windowInsets;
        k.f(context, "context");
        currentWindowMetrics = ((WindowManager) context.getSystemService(WindowManager.class)).getCurrentWindowMetrics();
        windowInsets = currentWindowMetrics.getWindowInsets();
        k.e(windowInsets, "context.getSystemService…indowMetrics.windowInsets");
        return q0.g(null, windowInsets);
    }
}
