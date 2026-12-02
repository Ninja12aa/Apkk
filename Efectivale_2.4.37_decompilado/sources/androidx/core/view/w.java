package androidx.core.view;

import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class w {

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class a {
        @DoNotInline
        static void a(@NonNull Window window, boolean z6) {
            int i6;
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            if (z6) {
                i6 = systemUiVisibility & (-1793);
            } else {
                i6 = systemUiVisibility | 1792;
            }
            decorView.setSystemUiVisibility(i6);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    static class b {
        @DoNotInline
        static void a(@NonNull Window window, boolean z6) {
            window.setDecorFitsSystemWindows(z6);
        }
    }

    public static WindowInsetsControllerCompat a(Window window, View view) {
        return new WindowInsetsControllerCompat(window, view);
    }

    public static void b(Window window, boolean z6) {
        if (Build.VERSION.SDK_INT >= 30) {
            b.a(window, z6);
        } else {
            a.a(window, z6);
        }
    }
}
