package x8;

import android.graphics.Rect;
import android.view.ViewGroup;
import java.util.Iterator;
import n9.u;
import o9.b0;

/* loaded from: classes3.dex */
public abstract class c {
    private static final void b(m8.f fVar, ViewGroup viewGroup) {
        float max = Math.max(viewGroup.getMeasuredWidth() / fVar.f31249a, viewGroup.getMeasuredHeight() / fVar.f31250b);
        int i10 = (int) (fVar.f31249a * max);
        int i11 = (int) (fVar.f31250b * max);
        int max2 = Math.max(0, i10 - viewGroup.getMeasuredWidth());
        int max3 = Math.max(0, i11 - viewGroup.getMeasuredHeight());
        d(viewGroup, new Rect((-max2) / 2, (-max3) / 2, i10 - (max2 / 2), i11 - (max3 / 2)));
    }

    private static final void c(m8.f fVar, ViewGroup viewGroup) {
        float min = Math.min(viewGroup.getMeasuredWidth() / fVar.f31249a, viewGroup.getMeasuredHeight() / fVar.f31250b);
        int i10 = (int) (fVar.f31249a * min);
        int i11 = (int) (fVar.f31250b * min);
        int max = Math.max(0, viewGroup.getMeasuredWidth() - i10) / 2;
        int max2 = Math.max(0, viewGroup.getMeasuredHeight() - i11) / 2;
        d(viewGroup, new Rect(max, max2, i10 + max, i11 + max2));
    }

    private static final void d(ViewGroup viewGroup, Rect rect) {
        ea.d i10;
        i10 = ea.g.i(0, viewGroup.getChildCount());
        Iterator it = i10.iterator();
        while (it.hasNext()) {
            viewGroup.getChildAt(((b0) it).a()).layout(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u e(ViewGroup viewGroup, m8.f fVar, m8.g gVar) {
        if (gVar == null) {
            return null;
        }
        int i10 = b.f36140a[gVar.ordinal()];
        if (i10 != 1) {
            if (i10 != 2 || fVar == null) {
                return null;
            }
            b(fVar, viewGroup);
        } else {
            if (fVar == null) {
                return null;
            }
            c(fVar, viewGroup);
        }
        return u.f31761a;
    }
}
