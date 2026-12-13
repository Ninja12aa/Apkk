package q;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import com.linn.datcel.R;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import x.AbstractC1430h;
import x.C1429g;
import x.C1433k;
import y.AbstractC1503a;

/* loaded from: classes.dex */
public final class M0 {

    /* renamed from: g, reason: collision with root package name */
    public static M0 f15174g;

    /* renamed from: a, reason: collision with root package name */
    public WeakHashMap f15176a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakHashMap f15177b = new WeakHashMap(0);

    /* renamed from: c, reason: collision with root package name */
    public TypedValue f15178c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f15179d;

    /* renamed from: e, reason: collision with root package name */
    public com.google.crypto.tink.internal.r f15180e;

    /* renamed from: f, reason: collision with root package name */
    public static final PorterDuff.Mode f15173f = PorterDuff.Mode.SRC_IN;

    /* renamed from: h, reason: collision with root package name */
    public static final L0 f15175h = new L0(6);

    public static synchronized M0 b() {
        M0 m02;
        synchronized (M0.class) {
            try {
                if (f15174g == null) {
                    f15174g = new M0();
                }
                m02 = f15174g;
            } catch (Throwable th) {
                throw th;
            }
        }
        return m02;
    }

    public static synchronized PorterDuffColorFilter e(int i9, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        synchronized (M0.class) {
            L0 l02 = f15175h;
            l02.getClass();
            int i10 = (31 + i9) * 31;
            porterDuffColorFilter = (PorterDuffColorFilter) l02.get(Integer.valueOf(mode.hashCode() + i10));
            if (porterDuffColorFilter == null) {
                porterDuffColorFilter = new PorterDuffColorFilter(i9, mode);
            }
        }
        return porterDuffColorFilter;
    }

    public final Drawable a(Context context, int i9) {
        Drawable drawable;
        if (this.f15178c == null) {
            this.f15178c = new TypedValue();
        }
        TypedValue typedValue = this.f15178c;
        context.getResources().getValue(i9, typedValue, true);
        long j9 = (typedValue.assetCookie << 32) | typedValue.data;
        synchronized (this) {
            C1429g c1429g = (C1429g) this.f15177b.get(context);
            drawable = null;
            if (c1429g != null) {
                WeakReference weakReference = (WeakReference) c1429g.b(j9);
                if (weakReference != null) {
                    Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
                    if (constantState != null) {
                        drawable = constantState.newDrawable(context.getResources());
                    } else {
                        int b9 = AbstractC1503a.b(c1429g.f17357b, c1429g.f17359d, j9);
                        if (b9 >= 0) {
                            Object[] objArr = c1429g.f17358c;
                            Object obj = objArr[b9];
                            Object obj2 = AbstractC1430h.f17360a;
                            if (obj != obj2) {
                                objArr[b9] = obj2;
                                c1429g.f17356a = true;
                            }
                        }
                    }
                }
            }
        }
        if (drawable != null) {
            return drawable;
        }
        LayerDrawable layerDrawable = null;
        if (this.f15180e != null) {
            if (i9 == R.drawable.abc_cab_background_top_material) {
                layerDrawable = new LayerDrawable(new Drawable[]{c(context, R.drawable.abc_cab_background_internal_bg), c(context, 2131230777)});
            } else if (i9 == R.drawable.abc_ratingbar_material) {
                layerDrawable = com.google.crypto.tink.internal.r.i(this, context, R.dimen.abc_star_big);
            } else if (i9 == R.drawable.abc_ratingbar_indicator_material) {
                layerDrawable = com.google.crypto.tink.internal.r.i(this, context, R.dimen.abc_star_medium);
            } else if (i9 == R.drawable.abc_ratingbar_small_material) {
                layerDrawable = com.google.crypto.tink.internal.r.i(this, context, R.dimen.abc_star_small);
            }
        }
        if (layerDrawable == null) {
            return layerDrawable;
        }
        layerDrawable.setChangingConfigurations(typedValue.changingConfigurations);
        synchronized (this) {
            try {
                Drawable.ConstantState constantState2 = layerDrawable.getConstantState();
                if (constantState2 != null) {
                    C1429g c1429g2 = (C1429g) this.f15177b.get(context);
                    if (c1429g2 == null) {
                        c1429g2 = new C1429g();
                        this.f15177b.put(context, c1429g2);
                    }
                    c1429g2.d(new WeakReference(constantState2), j9);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return layerDrawable;
    }

    public final synchronized Drawable c(Context context, int i9) {
        return d(context, i9, false);
    }

    public final synchronized Drawable d(Context context, int i9, boolean z8) {
        Drawable a2;
        try {
            if (!this.f15179d) {
                this.f15179d = true;
                Drawable c3 = c(context, R.drawable.abc_vector_test);
                if (c3 == null || (!(c3 instanceof T1.p) && !"android.graphics.drawable.VectorDrawable".equals(c3.getClass().getName()))) {
                    this.f15179d = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            a2 = a(context, i9);
            if (a2 == null) {
                a2 = context.getDrawable(i9);
            }
            if (a2 != null) {
                a2 = g(context, i9, z8, a2);
            }
            if (a2 != null) {
                AbstractC1125m0.a(a2);
            }
        } catch (Throwable th) {
            throw th;
        }
        return a2;
    }

    public final synchronized ColorStateList f(Context context, int i9) {
        ColorStateList colorStateList;
        C1433k c1433k;
        WeakHashMap weakHashMap = this.f15176a;
        ColorStateList colorStateList2 = null;
        colorStateList = (weakHashMap == null || (c1433k = (C1433k) weakHashMap.get(context)) == null) ? null : (ColorStateList) c1433k.b(i9);
        if (colorStateList == null) {
            com.google.crypto.tink.internal.r rVar = this.f15180e;
            if (rVar != null) {
                colorStateList2 = rVar.j(context, i9);
            }
            if (colorStateList2 != null) {
                if (this.f15176a == null) {
                    this.f15176a = new WeakHashMap();
                }
                C1433k c1433k2 = (C1433k) this.f15176a.get(context);
                if (c1433k2 == null) {
                    c1433k2 = new C1433k();
                    this.f15176a.put(context, c1433k2);
                }
                c1433k2.a(i9, colorStateList2);
            }
            colorStateList = colorStateList2;
        }
        return colorStateList;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00eb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Drawable g(Context context, int i9, boolean z8, Drawable drawable) {
        int i10;
        boolean z9;
        int round;
        ColorStateList f9 = f(context, i9);
        PorterDuff.Mode mode = null;
        if (f9 != null) {
            Drawable mutate = drawable.mutate();
            mutate.setTintList(f9);
            if (this.f15180e != null && i9 == R.drawable.abc_switch_thumb_material) {
                mode = PorterDuff.Mode.MULTIPLY;
            }
            if (mode != null) {
                mutate.setTintMode(mode);
            }
            return mutate;
        }
        if (this.f15180e != null) {
            if (i9 == R.drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable findDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.background);
                int c3 = R0.c(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode2 = C1137t.f15375b;
                com.google.crypto.tink.internal.r.m(findDrawableByLayerId, c3, mode2);
                com.google.crypto.tink.internal.r.m(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), R0.c(context, R.attr.colorControlNormal), mode2);
                com.google.crypto.tink.internal.r.m(layerDrawable.findDrawableByLayerId(android.R.id.progress), R0.c(context, R.attr.colorControlActivated), mode2);
                return drawable;
            }
            if (i9 == R.drawable.abc_ratingbar_material || i9 == R.drawable.abc_ratingbar_indicator_material || i9 == R.drawable.abc_ratingbar_small_material) {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                Drawable findDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(android.R.id.background);
                int b9 = R0.b(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode3 = C1137t.f15375b;
                com.google.crypto.tink.internal.r.m(findDrawableByLayerId2, b9, mode3);
                com.google.crypto.tink.internal.r.m(layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress), R0.c(context, R.attr.colorControlActivated), mode3);
                com.google.crypto.tink.internal.r.m(layerDrawable2.findDrawableByLayerId(android.R.id.progress), R0.c(context, R.attr.colorControlActivated), mode3);
                return drawable;
            }
        }
        com.google.crypto.tink.internal.r rVar = this.f15180e;
        boolean z10 = false;
        if (rVar != null) {
            PorterDuff.Mode mode4 = C1137t.f15375b;
            if (com.google.crypto.tink.internal.r.c((int[]) rVar.f10776a, i9)) {
                i10 = R.attr.colorControlNormal;
            } else if (com.google.crypto.tink.internal.r.c((int[]) rVar.f10778c, i9)) {
                i10 = R.attr.colorControlActivated;
            } else {
                if (com.google.crypto.tink.internal.r.c((int[]) rVar.f10779d, i9)) {
                    mode4 = PorterDuff.Mode.MULTIPLY;
                } else if (i9 == 2131230797) {
                    round = Math.round(40.8f);
                    i10 = 16842800;
                    z9 = true;
                    if (z9) {
                        Drawable mutate2 = drawable.mutate();
                        mutate2.setColorFilter(C1137t.c(R0.c(context, i10), mode4));
                        if (round != -1) {
                            mutate2.setAlpha(round);
                        }
                        z10 = true;
                    }
                } else if (i9 != R.drawable.abc_dialog_material_background) {
                    i10 = 0;
                    z9 = false;
                    round = -1;
                    if (z9) {
                    }
                }
                i10 = 16842801;
            }
            z9 = true;
            round = -1;
            if (z9) {
            }
        }
        if (z10 || !z8) {
            return drawable;
        }
        return null;
    }
}
