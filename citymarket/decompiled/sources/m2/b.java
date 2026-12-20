package m2;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import i2.t;
import java.util.ArrayList;
import java.util.List;
import p3.j;
import p3.v;

/* loaded from: classes.dex */
public abstract class b {
    public static void a(View view, j jVar) {
        int i10;
        Boolean bool;
        if (jVar == null) {
            b(view, v.f32629s, false, 0);
            return;
        }
        v m22 = jVar.m2();
        if (m22 != null) {
            b(view, m22, jVar.t2(), jVar.Q0().intValue());
            i10 = t.f29115q0;
            bool = Boolean.TRUE;
        } else {
            if (((Boolean) view.getTag(t.f29115q0)) == null) {
                return;
            }
            b(view, v.f32629s, false, 0);
            i10 = t.f29115q0;
            bool = null;
        }
        view.setTag(i10, bool);
    }

    private static void b(View view, v vVar, boolean z10, int i10) {
        if (vVar != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(c(view, vVar));
            animatorSet.setDuration(z10 ? i10 : 0L);
            animatorSet.start();
        }
    }

    private static List c(View view, v vVar) {
        ArrayList arrayList = new ArrayList();
        Float c10 = a.c(view, vVar);
        if (c10 != null) {
            arrayList.add(ObjectAnimator.ofFloat(view, "pivotX", c10.floatValue()));
        }
        Float d10 = a.d(view, vVar);
        if (d10 != null) {
            arrayList.add(ObjectAnimator.ofFloat(view, "pivotY", d10.floatValue()));
        }
        Float l10 = a.l(view, vVar);
        if (l10 != null) {
            arrayList.add(ObjectAnimator.ofFloat(view, "translationX", l10.floatValue()));
        }
        Float m10 = a.m(view, vVar);
        if (m10 != null) {
            arrayList.add(ObjectAnimator.ofFloat(view, "translationY", m10.floatValue()));
        }
        Float h10 = a.h(view, vVar);
        if (h10 != null) {
            arrayList.add(ObjectAnimator.ofFloat(view, "scaleX", h10.floatValue()));
        }
        Float i10 = a.i(view, vVar);
        if (h10 != null) {
            arrayList.add(ObjectAnimator.ofFloat(view, "scaleY", i10.floatValue()));
        }
        arrayList.add(ObjectAnimator.ofFloat(view, "rotation", vVar.c()));
        return arrayList;
    }
}
