package androidx.window.layout.util;

import android.app.Activity;
import android.graphics.Rect;
import android.os.Build;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BoundsHelper.kt */
/* loaded from: classes.dex */
public interface BoundsHelper {
    public static final Companion Companion = Companion.$$INSTANCE;

    Rect currentWindowBounds(Activity activity);

    /* compiled from: BoundsHelper.kt */
    /* loaded from: classes.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final String TAG;

        private Companion() {
        }

        static {
            String simpleName = BoundsHelper.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            TAG = simpleName;
        }

        public final String getTAG() {
            return TAG;
        }

        public final BoundsHelper getInstance() {
            if (Build.VERSION.SDK_INT >= 30) {
                return BoundsHelperApi30Impl.INSTANCE;
            }
            return BoundsHelperApi29Impl.INSTANCE;
        }
    }
}
