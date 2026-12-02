package n;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;
import com.github.dart_lang.jni.R;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: n.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1434o {

    /* renamed from: b, reason: collision with root package name */
    public static final PorterDuff.Mode f11989b = PorterDuff.Mode.SRC_IN;

    /* renamed from: c, reason: collision with root package name */
    public static C1434o f11990c;

    /* renamed from: a, reason: collision with root package name */
    public C1430k0 f11991a;

    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object, n.o] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, l3.q] */
    public static synchronized void b() {
        synchronized (C1434o.class) {
            if (f11990c == null) {
                ?? obj = new Object();
                f11990c = obj;
                obj.f11991a = C1430k0.b();
                C1430k0 c1430k0 = f11990c.f11991a;
                ?? obj2 = new Object();
                obj2.f11524H = new int[]{2131165260, 2131165258, 2131165184};
                obj2.f11525L = new int[]{2131165208, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};
                obj2.f11526M = new int[]{2131165257, 2131165259, 2131165201, R.drawable.abc_text_cursor_material, 2131165254, 2131165255, 2131165256};
                obj2.f11527Q = new int[]{2131165233, R.drawable.abc_cab_background_internal_bg, 2131165232};
                obj2.f11528X = new int[]{R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};
                obj2.f11529Y = new int[]{R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};
                synchronized (c1430k0) {
                    c1430k0.f11970e = obj2;
                }
            }
        }
    }

    public static void c(Drawable drawable, t0 t0Var, int[] iArr) {
        ColorStateList colorStateList;
        PorterDuff.Mode mode;
        PorterDuff.Mode mode2 = C1430k0.f11963f;
        int[] state = drawable.getState();
        if (drawable.mutate() == drawable) {
            if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
                drawable.setState(new int[0]);
                drawable.setState(state);
            }
            boolean z3 = t0Var.f12008b;
            if (!z3 && !t0Var.f12007a) {
                drawable.clearColorFilter();
                return;
            }
            PorterDuffColorFilter porterDuffColorFilter = null;
            if (z3) {
                colorStateList = (ColorStateList) t0Var.f12009c;
            } else {
                colorStateList = null;
            }
            if (t0Var.f12007a) {
                mode = (PorterDuff.Mode) t0Var.f12010d;
            } else {
                mode = C1430k0.f11963f;
            }
            if (colorStateList != null && mode != null) {
                porterDuffColorFilter = C1430k0.e(colorStateList.getColorForState(iArr, 0), mode);
            }
            drawable.setColorFilter(porterDuffColorFilter);
            return;
        }
        Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
    }

    public final synchronized Drawable a(Context context, int i6) {
        return this.f11991a.c(context, i6);
    }
}
