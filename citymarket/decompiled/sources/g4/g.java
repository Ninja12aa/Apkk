package g4;

import android.view.View;
import k3.w;

/* loaded from: classes.dex */
public abstract class g {
    public static void a(View view, w wVar) {
        k3.n r12 = wVar.r1();
        if (r12 == null || r12.Q1() == null) {
            return;
        }
        view.setFocusable(false);
        view.setFocusableInTouchMode(false);
    }
}
