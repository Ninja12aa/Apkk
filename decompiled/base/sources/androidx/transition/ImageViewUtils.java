package androidx.transition;

import android.graphics.Matrix;
import android.widget.ImageView;

/* loaded from: classes.dex */
abstract class ImageViewUtils {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static void animateTransform(ImageView imageView, Matrix matrix) {
        Api29Impl.animateTransform(imageView, matrix);
    }

    /* loaded from: classes.dex */
    static class Api29Impl {
        static void animateTransform(ImageView imageView, Matrix matrix) {
            imageView.animateTransform(matrix);
        }
    }
}
