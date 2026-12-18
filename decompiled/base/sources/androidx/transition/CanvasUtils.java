package androidx.transition;

import android.graphics.Canvas;

/* loaded from: classes.dex */
abstract class CanvasUtils {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void enableZ(Canvas canvas, boolean z) {
        if (z) {
            Api29Impl.enableZ(canvas);
        } else {
            Api29Impl.disableZ(canvas);
        }
    }

    /* loaded from: classes.dex */
    static class Api29Impl {
        static void enableZ(Canvas canvas) {
            canvas.enableZ();
        }

        static void disableZ(Canvas canvas) {
            canvas.disableZ();
        }
    }
}
