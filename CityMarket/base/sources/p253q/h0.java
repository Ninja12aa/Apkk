package p253q;

import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import androidx.annotation.NonNull;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: ViewUtils.java */
/* JADX INFO: loaded from: classes.dex */
public class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f34779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Method f34780b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f34781c;

    /* JADX INFO: compiled from: ViewUtils.java */
    public static class a {
        private a() {
        }

        public static void a(@NonNull View view, @NonNull Rect rect, @NonNull Rect rect2) {
            Insets systemWindowInsets = view.computeSystemWindowInsets(new WindowInsets.Builder().setSystemWindowInsets(Insets.of(rect)).build(), rect2).getSystemWindowInsets();
            rect.set(systemWindowInsets.left, systemWindowInsets.top, systemWindowInsets.right, systemWindowInsets.bottom);
        }
    }

    static {
        f34781c = Build.VERSION.SDK_INT >= 27;
    }

    private h0() {
    }
}
