package O2;

import B0.AbstractC0050m;
import android.view.View;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public abstract class U0 {
    public static int a(L0.C c6, AbstractC0050m abstractC0050m, View view, View view2, L0.s sVar, boolean z3) {
        if (sVar.p() != 0 && c6.a() != 0 && view != null && view2 != null) {
            if (z3) {
                return Math.min(abstractC0050m.i(), abstractC0050m.e(view2) - abstractC0050m.f(view));
            }
            ((L0.t) view.getLayoutParams()).getClass();
            throw null;
        }
        return 0;
    }

    public static int b(L0.C c6, AbstractC0050m abstractC0050m, View view, View view2, L0.s sVar, boolean z3) {
        if (sVar.p() != 0 && c6.a() != 0 && view != null && view2 != null) {
            if (!z3) {
                return c6.a();
            }
            abstractC0050m.e(view2);
            abstractC0050m.f(view);
            ((L0.t) view.getLayoutParams()).getClass();
            throw null;
        }
        return 0;
    }
}
