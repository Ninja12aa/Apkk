package X2;

import android.view.View;

/* loaded from: classes.dex */
public abstract class G3 {
    public static int a(a1.C c6, K3.e eVar, View view, View view2, a1.t tVar, boolean z2) {
        if (tVar.p() == 0 || c6.a() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (z2) {
            return Math.min(eVar.z(), eVar.v(view2) - eVar.w(view));
        }
        ((a1.u) view.getLayoutParams()).getClass();
        throw null;
    }

    public static int b(a1.C c6, K3.e eVar, View view, View view2, a1.t tVar, boolean z2) {
        if (tVar.p() == 0 || c6.a() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z2) {
            return c6.a();
        }
        eVar.v(view2);
        eVar.w(view);
        ((a1.u) view.getLayoutParams()).getClass();
        throw null;
    }
}
