package n0;

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: n0.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1472t {
    public static T a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        T c6 = T.c(null, rootWindowInsets);
        P p6 = c6.f12062a;
        p6.p(c6);
        p6.d(view.getRootView());
        return c6;
    }
}
