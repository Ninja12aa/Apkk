package O2;

import android.os.Build;
import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.m7, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0282m7 {
    public static void a(Window window, boolean z3) {
        int i6;
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 35) {
            I.d.h(window, z3);
            return;
        }
        if (i7 >= 30) {
            I.d.g(window, z3);
            return;
        }
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        if (z3) {
            i6 = systemUiVisibility & (-1793);
        } else {
            i6 = systemUiVisibility | 1792;
        }
        decorView.setSystemUiVisibility(i6);
    }
}
