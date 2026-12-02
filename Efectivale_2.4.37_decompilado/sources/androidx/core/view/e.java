package androidx.core.view;

import android.graphics.Rect;
import android.view.Gravity;
import androidx.annotation.DoNotInline;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class e {

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class a {
        @DoNotInline
        static void a(int i6, int i7, int i8, Rect rect, int i9, int i10, Rect rect2, int i11) {
            Gravity.apply(i6, i7, i8, rect, i9, i10, rect2, i11);
        }

        @DoNotInline
        static void b(int i6, int i7, int i8, Rect rect, Rect rect2, int i9) {
            Gravity.apply(i6, i7, i8, rect, rect2, i9);
        }

        @DoNotInline
        static void c(int i6, Rect rect, Rect rect2, int i7) {
            Gravity.applyDisplay(i6, rect, rect2, i7);
        }
    }

    public static void a(int i6, int i7, int i8, Rect rect, Rect rect2, int i9) {
        a.b(i6, i7, i8, rect, rect2, i9);
    }

    public static int b(int i6, int i7) {
        return Gravity.getAbsoluteGravity(i6, i7);
    }
}
