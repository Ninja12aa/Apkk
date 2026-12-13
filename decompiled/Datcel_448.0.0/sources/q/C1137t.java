package q;

import Y4.C0327e;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;
import com.linn.datcel.R;

/* renamed from: q.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1137t {

    /* renamed from: b, reason: collision with root package name */
    public static final PorterDuff.Mode f15375b = PorterDuff.Mode.SRC_IN;

    /* renamed from: c, reason: collision with root package name */
    public static C1137t f15376c;

    /* renamed from: a, reason: collision with root package name */
    public M0 f15377a;

    public static synchronized C1137t a() {
        C1137t c1137t;
        synchronized (C1137t.class) {
            try {
                if (f15376c == null) {
                    d();
                }
                c1137t = f15376c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1137t;
    }

    public static synchronized PorterDuffColorFilter c(int i9, PorterDuff.Mode mode) {
        PorterDuffColorFilter e9;
        synchronized (C1137t.class) {
            e9 = M0.e(i9, mode);
        }
        return e9;
    }

    public static synchronized void d() {
        synchronized (C1137t.class) {
            if (f15376c == null) {
                C1137t c1137t = new C1137t();
                f15376c = c1137t;
                c1137t.f15377a = M0.b();
                M0 m02 = f15376c.f15377a;
                com.google.crypto.tink.internal.r rVar = new com.google.crypto.tink.internal.r();
                rVar.f10776a = new int[]{2131230836, 2131230834, 2131230760};
                rVar.f10777b = new int[]{2131230784, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};
                rVar.f10778c = new int[]{2131230833, 2131230835, 2131230777, R.drawable.abc_text_cursor_material, 2131230830, 2131230831, 2131230832};
                rVar.f10779d = new int[]{2131230809, R.drawable.abc_cab_background_internal_bg, 2131230808};
                rVar.f10780e = new int[]{R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};
                rVar.f10781f = new int[]{R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};
                synchronized (m02) {
                    m02.f15180e = rVar;
                }
            }
        }
    }

    public static void e(Drawable drawable, C0327e c0327e, int[] iArr) {
        PorterDuff.Mode mode = M0.f15173f;
        int[] state = drawable.getState();
        if (drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z8 = c0327e.f7962b;
        if (!z8 && !c0327e.f7961a) {
            drawable.clearColorFilter();
            return;
        }
        PorterDuffColorFilter porterDuffColorFilter = null;
        ColorStateList colorStateList = z8 ? (ColorStateList) c0327e.f7963c : null;
        PorterDuff.Mode mode2 = c0327e.f7961a ? (PorterDuff.Mode) c0327e.f7964d : M0.f15173f;
        if (colorStateList != null && mode2 != null) {
            porterDuffColorFilter = M0.e(colorStateList.getColorForState(iArr, 0), mode2);
        }
        drawable.setColorFilter(porterDuffColorFilter);
    }

    public final synchronized Drawable b(Context context, int i9) {
        return this.f15377a.c(context, i9);
    }
}
