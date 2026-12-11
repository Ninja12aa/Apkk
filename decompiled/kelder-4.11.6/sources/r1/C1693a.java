package r1;

import android.content.Context;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import kotlin.jvm.internal.l;
import w0.g0;

/* renamed from: r1.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1693a {

    /* renamed from: a, reason: collision with root package name */
    public static final C1693a f11593a = new C1693a();

    public final g0 a(Context context) {
        WindowMetrics currentWindowMetrics;
        WindowInsets windowInsets;
        l.f(context, "context");
        currentWindowMetrics = ((WindowManager) context.getSystemService(WindowManager.class)).getCurrentWindowMetrics();
        windowInsets = currentWindowMetrics.getWindowInsets();
        l.e(windowInsets, "context.getSystemService…indowMetrics.windowInsets");
        return g0.c(windowInsets, null);
    }
}
