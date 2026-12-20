package p253q;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;

/* JADX INFO: renamed from: q.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AppCompatDrawableManager.java */
/* JADX INFO: loaded from: classes.dex */
public final class C3165j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final PorterDuff.Mode f34788b = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static C3165j f34789c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public T f34790a;

    /* JADX INFO: renamed from: q.j$a */
    /* JADX INFO: compiled from: AppCompatDrawableManager.java */
    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int[] f34791a = {2131230842, 2131230840, 2131230766};

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f34792b = {2131230790, R.drawable.abc_seekbar_tick_mark_material, R.drawable.abc_ic_menu_share_mtrl_alpha, R.drawable.abc_ic_menu_copy_mtrl_am_alpha, R.drawable.abc_ic_menu_cut_mtrl_alpha, R.drawable.abc_ic_menu_selectall_mtrl_alpha, R.drawable.abc_ic_menu_paste_mtrl_am_alpha};

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int[] f34793c = {2131230839, 2131230841, 2131230783, R.drawable.abc_text_cursor_material, 2131230836, 2131230837, 2131230838};

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int[] f34794d = {2131230815, R.drawable.abc_cab_background_internal_bg, 2131230814};

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int[] f34795e = {R.drawable.abc_tab_indicator_material, R.drawable.abc_textfield_search_material};

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int[] f34796f = {R.drawable.abc_btn_check_material, R.drawable.abc_btn_radio_material, R.drawable.abc_btn_check_material_anim, R.drawable.abc_btn_radio_material_anim};

        public static boolean a(int[] iArr, int i10) {
            for (int i11 : iArr) {
                if (i11 == i10) {
                    return true;
                }
            }
            return false;
        }

        public static ColorStateList b(@NonNull Context context, int i10) {
            int iC = Y.c(context, R.attr.colorControlHighlight);
            int iB = Y.b(context, R.attr.colorButtonNormal);
            int[] iArr = Y.f34724b;
            int[] iArr2 = Y.f34726d;
            int iB2 = p318u0.a.b(iC, i10);
            return new ColorStateList(new int[][]{iArr, iArr2, Y.f34725c, Y.f34728f}, new int[]{iB, iB2, p318u0.a.b(iC, i10), i10});
        }

        public static LayerDrawable c(@NonNull T t10, @NonNull Context context, int i10) {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i10);
            Drawable drawableC = t10.c(context, R.drawable.abc_star_black_48dp);
            Drawable drawableC2 = t10.c(context, R.drawable.abc_star_half_black_48dp);
            if ((drawableC instanceof BitmapDrawable) && drawableC.getIntrinsicWidth() == dimensionPixelSize && drawableC.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable = (BitmapDrawable) drawableC;
                bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
            } else {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawableC.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableC.draw(canvas);
                bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
                bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
            }
            bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
            if ((drawableC2 instanceof BitmapDrawable) && drawableC2.getIntrinsicWidth() == dimensionPixelSize && drawableC2.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) drawableC2;
            } else {
                Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                drawableC2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                drawableC2.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
            layerDrawable.setId(0, android.R.id.background);
            layerDrawable.setId(1, android.R.id.secondaryProgress);
            layerDrawable.setId(2, android.R.id.progress);
            return layerDrawable;
        }

        public static void e(Drawable drawable, int i10, PorterDuff.Mode mode) {
            Drawable drawableMutate = drawable.mutate();
            if (mode == null) {
                mode = C3165j.f34788b;
            }
            drawableMutate.setColorFilter(C3165j.c(i10, mode));
        }

        public final ColorStateList d(@NonNull Context context, int i10) {
            if (i10 == R.drawable.abc_edit_text_material) {
                return p270r0.a.b(context, R.color.abc_tint_edittext);
            }
            if (i10 == 2131230832) {
                return p270r0.a.b(context, R.color.abc_tint_switch_track);
            }
            if (i10 != R.drawable.abc_switch_thumb_material) {
                if (i10 == R.drawable.abc_btn_default_mtrl_shape) {
                    return b(context, Y.c(context, R.attr.colorButtonNormal));
                }
                if (i10 == R.drawable.abc_btn_borderless_material) {
                    return b(context, 0);
                }
                if (i10 == R.drawable.abc_btn_colored_material) {
                    return b(context, Y.c(context, R.attr.colorAccent));
                }
                if (i10 == 2131230827 || i10 == R.drawable.abc_spinner_textfield_background_material) {
                    return p270r0.a.b(context, R.color.abc_tint_spinner);
                }
                if (a(this.f34792b, i10)) {
                    return Y.d(context, R.attr.colorControlNormal);
                }
                if (a(this.f34795e, i10)) {
                    return p270r0.a.b(context, R.color.abc_tint_default);
                }
                if (a(this.f34796f, i10)) {
                    return p270r0.a.b(context, R.color.abc_tint_btn_checkable);
                }
                if (i10 == R.drawable.abc_seekbar_thumb_material) {
                    return p270r0.a.b(context, R.color.abc_tint_seek_thumb);
                }
                return null;
            }
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            ColorStateList colorStateListD = Y.d(context, R.attr.colorSwitchThumbNormal);
            if (colorStateListD == null || !colorStateListD.isStateful()) {
                iArr[0] = Y.f34724b;
                iArr2[0] = Y.b(context, R.attr.colorSwitchThumbNormal);
                iArr[1] = Y.f34727e;
                iArr2[1] = Y.c(context, R.attr.colorControlActivated);
                iArr[2] = Y.f34728f;
                iArr2[2] = Y.c(context, R.attr.colorSwitchThumbNormal);
            } else {
                int[] iArr3 = Y.f34724b;
                iArr[0] = iArr3;
                iArr2[0] = colorStateListD.getColorForState(iArr3, 0);
                iArr[1] = Y.f34727e;
                iArr2[1] = Y.c(context, R.attr.colorControlActivated);
                iArr[2] = Y.f34728f;
                iArr2[2] = colorStateListD.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }
    }

    public static synchronized C3165j a() {
        try {
            if (f34789c == null) {
                d();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f34789c;
    }

    public static synchronized PorterDuffColorFilter c(int i10, PorterDuff.Mode mode) {
        return T.e(i10, mode);
    }

    public static synchronized void d() {
        if (f34789c == null) {
            C3165j c3165j = new C3165j();
            f34789c = c3165j;
            c3165j.f34790a = T.b();
            T t10 = f34789c.f34790a;
            a aVar = new a();
            synchronized (t10) {
                t10.f34692e = aVar;
            }
        }
    }

    public static void e(Drawable drawable, b0 b0Var, int[] iArr) {
        PorterDuff.Mode mode = T.f34685f;
        int[] state = drawable.getState();
        if (drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z10 = b0Var.f34747d;
        if (!z10 && !b0Var.f34746c) {
            drawable.clearColorFilter();
            return;
        }
        PorterDuffColorFilter porterDuffColorFilterE = null;
        ColorStateList colorStateList = z10 ? b0Var.f34744a : null;
        PorterDuff.Mode mode2 = b0Var.f34746c ? b0Var.f34745b : T.f34685f;
        if (colorStateList != null && mode2 != null) {
            porterDuffColorFilterE = T.e(colorStateList.getColorForState(iArr, 0), mode2);
        }
        drawable.setColorFilter(porterDuffColorFilterE);
    }

    public final synchronized Drawable b(@NonNull Context context, int i10) {
        return this.f34790a.c(context, i10);
    }
}
