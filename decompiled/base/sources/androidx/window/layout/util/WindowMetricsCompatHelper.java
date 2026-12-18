package androidx.window.layout.util;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import androidx.window.layout.WindowMetrics;

/* compiled from: WindowMetricsCompatHelper.kt */
/* loaded from: classes.dex */
public interface WindowMetricsCompatHelper {
    public static final Companion Companion = Companion.$$INSTANCE;

    WindowMetrics currentWindowMetrics(Activity activity, DensityCompatHelper densityCompatHelper);

    WindowMetrics currentWindowMetrics(Context context, DensityCompatHelper densityCompatHelper);

    WindowMetrics translateWindowMetrics(android.view.WindowMetrics windowMetrics, float f);

    /* compiled from: WindowMetricsCompatHelper.kt */
    /* loaded from: classes.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final WindowMetricsCompatHelper getInstance() {
            int i = Build.VERSION.SDK_INT;
            if (i >= 34) {
                return WindowMetricsCompatHelperApi34Impl.INSTANCE;
            }
            if (i >= 30) {
                return WindowMetricsCompatHelperApi30Impl.INSTANCE;
            }
            return WindowMetricsCompatHelperBaseImpl.INSTANCE;
        }
    }
}
