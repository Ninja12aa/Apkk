package n;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;
import mx.kelder.R;

/* renamed from: n.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1611o {

    /* renamed from: b, reason: collision with root package name */
    public static final PorterDuff.Mode f11195b = PorterDuff.Mode.SRC_IN;

    /* renamed from: c, reason: collision with root package name */
    public static C1611o f11196c;

    /* renamed from: a, reason: collision with root package name */
    public k0 f11197a;

    public static synchronized void b() {
        synchronized (C1611o.class) {
            if (f11196c == null) {
                C1611o c1611o = new C1611o();
                f11196c = c1611o;
                c1611o.f11197a = k0.b();
                k0 k0Var = f11196c.f11197a;
                u.o0 o0Var = new u.o0();
                o0Var.f12061a = new int[]{2131165260, 2131165258, 2131165184};
                o0Var.f12062b = new int[]{2131165208, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};
                o0Var.f12063c = new int[]{2131165257, 2131165259, 2131165201, R.drawable.abc_text_cursor_material, 2131165254, 2131165255, 2131165256};
                o0Var.f12064d = new int[]{2131165233, R.drawable.abc_cab_background_internal_bg, 2131165232};
                o0Var.f12065e = new int[]{R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};
                o0Var.f12066f = new int[]{R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};
                synchronized (k0Var) {
                    k0Var.f11176e = o0Var;
                }
            }
        }
    }

    public static void c(Drawable drawable, H1.E e6, int[] iArr) {
        PorterDuff.Mode mode = k0.f11169f;
        int[] state = drawable.getState();
        if (drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z2 = e6.f1832b;
        if (!z2 && !e6.f1831a) {
            drawable.clearColorFilter();
            return;
        }
        PorterDuffColorFilter porterDuffColorFilter = null;
        ColorStateList colorStateList = z2 ? (ColorStateList) e6.f1833c : null;
        PorterDuff.Mode mode2 = e6.f1831a ? (PorterDuff.Mode) e6.f1834d : k0.f11169f;
        if (colorStateList != null && mode2 != null) {
            porterDuffColorFilter = k0.e(colorStateList.getColorForState(iArr, 0), mode2);
        }
        drawable.setColorFilter(porterDuffColorFilter);
    }

    public final synchronized Drawable a(Context context, int i5) {
        return this.f11197a.c(context, i5);
    }
}
