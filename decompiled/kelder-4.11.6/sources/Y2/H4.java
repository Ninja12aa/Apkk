package Y2;

import android.os.Build;
import android.view.View;
import android.view.Window;

/* loaded from: classes.dex */
public abstract class H4 {
    public static void a(Window window, boolean z2) {
        int i5 = Build.VERSION.SDK_INT;
        if (i5 >= 35) {
            F.g.h(window, z2);
        } else {
            if (i5 >= 30) {
                F.g.g(window, z2);
                return;
            }
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z2 ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
        }
    }
}
