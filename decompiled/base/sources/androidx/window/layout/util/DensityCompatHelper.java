package androidx.window.layout.util;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.view.WindowMetrics;

/* compiled from: DensityCompatHelper.kt */
/* loaded from: classes.dex */
public interface DensityCompatHelper {
    public static final Companion Companion = Companion.$$INSTANCE;

    float density(Context context);

    float density(Configuration configuration, WindowMetrics windowMetrics);

    /* compiled from: DensityCompatHelper.kt */
    /* loaded from: classes.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final DensityCompatHelper getInstance() {
            if (Build.VERSION.SDK_INT >= 34) {
                return DensityCompatHelperApi34Impl.INSTANCE;
            }
            return DensityCompatHelperBaseImpl.INSTANCE;
        }
    }
}
