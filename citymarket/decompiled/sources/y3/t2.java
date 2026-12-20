package y3;

import android.R;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MenuItem;
import android.widget.TextView;
import com.genexus.android.core.activities.GenexusActivity;

/* loaded from: classes.dex */
public abstract class t2 {
    public static Drawable a(Context context, k3.p pVar) {
        Drawable c10 = c(context, pVar);
        if (c10 != null) {
            c10.setBounds(0, 0, c10.getIntrinsicWidth(), c10.getIntrinsicHeight());
        }
        return c10;
    }

    private static Integer b(GenexusActivity genexusActivity) {
        p3.j h10;
        p3.j c10;
        Integer t10 = (genexusActivity == null || (h10 = u3.g0.f34475t.h(genexusActivity)) == null || (c10 = p3.a.c(h10)) == null) ? null : n5.t.t(c10.c1());
        return (t10 != null || u3.g0.f34475t.j() == null) ? t10 : p3.b.a(u3.g0.f34475t.j());
    }

    private static Drawable c(Context context, k3.p pVar) {
        return d(context, pVar, false);
    }

    private static Drawable d(Context context, k3.p pVar, boolean z10) {
        p3.j themeClass;
        Drawable o10 = u3.g0.f34462g.o(context, pVar.k0());
        if (o10 == null && z10 && (themeClass = pVar.getThemeClass()) != null) {
            o10 = u3.g0.f34462g.o(context, themeClass.W0());
        }
        if (o10 == null) {
            return null;
        }
        StateListDrawable stateListDrawable = new StateListDrawable();
        Drawable o11 = u3.g0.f34462g.o(context, pVar.I());
        Drawable o12 = u3.g0.f34462g.o(context, pVar.H());
        if (o12 != null) {
            stateListDrawable.addState(new int[]{R.attr.state_pressed}, o12);
        }
        if (o11 != null) {
            stateListDrawable.addState(new int[]{-16842910}, o11);
        }
        stateListDrawable.addState(new int[0], o10);
        return stateListDrawable;
    }

    private static Drawable e(Context context, k3.p pVar) {
        return d(context, pVar, true);
    }

    public static void f(Context context, k3.p pVar, int i10, TextView textView) {
        Drawable a10;
        if (i10 == 0 || (a10 = a(context, pVar)) == null) {
            return;
        }
        if (i10 == 17) {
            textView.setBackground(a10);
            return;
        }
        Drawable drawable = i10 == 8388611 ? a10 : null;
        Drawable drawable2 = i10 == 48 ? a10 : null;
        Drawable drawable3 = i10 == 8388613 ? a10 : null;
        if (i10 != 80) {
            a10 = null;
        }
        textView.setCompoundDrawables(drawable, drawable2, drawable3, a10);
    }

    private static void g(Context context, MenuItem menuItem, Drawable drawable, e4.m mVar) {
        if (drawable != null) {
            Integer b10 = b(context instanceof GenexusActivity ? (GenexusActivity) context : null);
            if (b10 != null) {
                drawable = n5.e.a(drawable, b10.intValue());
            }
            if (mVar != null) {
                mVar.p(context, menuItem, drawable);
            } else {
                menuItem.setIcon(drawable);
            }
        }
    }

    public static void h(Context context, MenuItem menuItem, k3.p pVar, e4.m mVar) {
        Drawable e10 = e(context, pVar);
        if (e10 != null) {
            g(context, menuItem, e10, mVar);
        } else {
            i(context, menuItem, pVar.c0());
        }
    }

    public static void i(Context context, MenuItem menuItem, String str) {
        Drawable h10;
        if (x3.v.d(str) && (h10 = u3.g0.f34471p.h(context, str)) != null) {
            g(context, menuItem, h10, null);
        }
    }
}
