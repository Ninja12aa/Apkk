package n;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import f1.AbstractC1318a;
import h0.AbstractC1437h;
import h0.C1436g;
import h0.C1440k;
import i0.AbstractC1450a;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import mx.kelder.R;

/* loaded from: classes.dex */
public final class k0 {

    /* renamed from: g, reason: collision with root package name */
    public static k0 f11170g;

    /* renamed from: a, reason: collision with root package name */
    public WeakHashMap f11172a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakHashMap f11173b = new WeakHashMap(0);

    /* renamed from: c, reason: collision with root package name */
    public TypedValue f11174c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f11175d;

    /* renamed from: e, reason: collision with root package name */
    public u.o0 f11176e;

    /* renamed from: f, reason: collision with root package name */
    public static final PorterDuff.Mode f11169f = PorterDuff.Mode.SRC_IN;

    /* renamed from: h, reason: collision with root package name */
    public static final j0 f11171h = new j0(6);

    public static synchronized k0 b() {
        k0 k0Var;
        synchronized (k0.class) {
            try {
                if (f11170g == null) {
                    f11170g = new k0();
                }
                k0Var = f11170g;
            } catch (Throwable th) {
                throw th;
            }
        }
        return k0Var;
    }

    public static synchronized PorterDuffColorFilter e(int i5, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        synchronized (k0.class) {
            j0 j0Var = f11171h;
            j0Var.getClass();
            int i6 = (31 + i5) * 31;
            porterDuffColorFilter = (PorterDuffColorFilter) j0Var.b(Integer.valueOf(mode.hashCode() + i6));
            if (porterDuffColorFilter == null) {
                porterDuffColorFilter = new PorterDuffColorFilter(i5, mode);
            }
        }
        return porterDuffColorFilter;
    }

    public final Drawable a(Context context, int i5) {
        Drawable drawable;
        if (this.f11174c == null) {
            this.f11174c = new TypedValue();
        }
        TypedValue typedValue = this.f11174c;
        context.getResources().getValue(i5, typedValue, true);
        long j = (typedValue.assetCookie << 32) | typedValue.data;
        synchronized (this) {
            C1436g c1436g = (C1436g) this.f11173b.get(context);
            drawable = null;
            if (c1436g != null) {
                WeakReference weakReference = (WeakReference) c1436g.e(j);
                if (weakReference != null) {
                    Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
                    if (constantState != null) {
                        drawable = constantState.newDrawable(context.getResources());
                    } else {
                        int b2 = AbstractC1450a.b(c1436g.f9886T, c1436g.f9888V, j);
                        if (b2 >= 0) {
                            Object[] objArr = c1436g.f9887U;
                            Object obj = objArr[b2];
                            Object obj2 = AbstractC1437h.f9889a;
                            if (obj != obj2) {
                                objArr[b2] = obj2;
                                c1436g.f9885S = true;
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
        if (this.f11176e != null) {
            if (i5 == R.drawable.abc_cab_background_top_material) {
                layerDrawable = new LayerDrawable(new Drawable[]{c(context, R.drawable.abc_cab_background_internal_bg), c(context, 2131165201)});
            } else if (i5 == R.drawable.abc_ratingbar_material) {
                layerDrawable = u.o0.f(this, context, R.dimen.abc_star_big);
            } else if (i5 == R.drawable.abc_ratingbar_indicator_material) {
                layerDrawable = u.o0.f(this, context, R.dimen.abc_star_medium);
            } else if (i5 == R.drawable.abc_ratingbar_small_material) {
                layerDrawable = u.o0.f(this, context, R.dimen.abc_star_small);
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
                    C1436g c1436g2 = (C1436g) this.f11173b.get(context);
                    if (c1436g2 == null) {
                        c1436g2 = new C1436g();
                        this.f11173b.put(context, c1436g2);
                    }
                    c1436g2.g(j, new WeakReference(constantState2));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return layerDrawable;
    }

    public final synchronized Drawable c(Context context, int i5) {
        return d(context, i5);
    }

    public final synchronized Drawable d(Context context, int i5) {
        Drawable a3;
        try {
            if (!this.f11175d) {
                this.f11175d = true;
                Drawable c6 = c(context, R.drawable.abc_vector_test);
                if (c6 == null || (!(c6 instanceof AbstractC1318a) && !"android.graphics.drawable.VectorDrawable".equals(c6.getClass().getName()))) {
                    this.f11175d = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            a3 = a(context, i5);
            if (a3 == null) {
                a3 = context.getDrawable(i5);
            }
            if (a3 != null) {
                a3 = g(context, i5, a3);
            }
            if (a3 != null) {
                K.a(a3);
            }
        } catch (Throwable th) {
            throw th;
        }
        return a3;
    }

    public final synchronized ColorStateList f(Context context, int i5) {
        ColorStateList colorStateList;
        C1440k c1440k;
        Object obj;
        WeakHashMap weakHashMap = this.f11172a;
        ColorStateList colorStateList2 = null;
        if (weakHashMap == null || (c1440k = (C1440k) weakHashMap.get(context)) == null) {
            colorStateList = null;
        } else {
            int a3 = AbstractC1450a.a(c1440k.f9902U, i5, c1440k.f9900S);
            if (a3 < 0 || (obj = c1440k.f9901T[a3]) == AbstractC1437h.f9890b) {
                obj = null;
            }
            colorStateList = (ColorStateList) obj;
        }
        if (colorStateList == null) {
            u.o0 o0Var = this.f11176e;
            if (o0Var != null) {
                colorStateList2 = o0Var.h(context, i5);
            }
            if (colorStateList2 != null) {
                if (this.f11172a == null) {
                    this.f11172a = new WeakHashMap();
                }
                C1440k c1440k2 = (C1440k) this.f11172a.get(context);
                if (c1440k2 == null) {
                    c1440k2 = new C1440k();
                    this.f11172a.put(context, c1440k2);
                }
                c1440k2.b(i5, colorStateList2);
            }
            colorStateList = colorStateList2;
        }
        return colorStateList;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.drawable.Drawable g(android.content.Context r8, int r9, android.graphics.drawable.Drawable r10) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n.k0.g(android.content.Context, int, android.graphics.drawable.Drawable):android.graphics.drawable.Drawable");
    }
}
