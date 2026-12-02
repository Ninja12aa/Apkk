package n;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import com.github.dart_lang.jni.R;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: n.k0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1430k0 {

    /* renamed from: g, reason: collision with root package name */
    public static C1430k0 f11964g;

    /* renamed from: a, reason: collision with root package name */
    public WeakHashMap f11966a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakHashMap f11967b = new WeakHashMap(0);

    /* renamed from: c, reason: collision with root package name */
    public TypedValue f11968c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f11969d;

    /* renamed from: e, reason: collision with root package name */
    public l3.q f11970e;

    /* renamed from: f, reason: collision with root package name */
    public static final PorterDuff.Mode f11963f = PorterDuff.Mode.SRC_IN;

    /* renamed from: h, reason: collision with root package name */
    public static final C1428j0 f11965h = new Y.j(6);

    public static synchronized C1430k0 b() {
        C1430k0 c1430k0;
        synchronized (C1430k0.class) {
            try {
                if (f11964g == null) {
                    f11964g = new C1430k0();
                }
                c1430k0 = f11964g;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c1430k0;
    }

    public static synchronized PorterDuffColorFilter e(int i6, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        synchronized (C1430k0.class) {
            C1428j0 c1428j0 = f11965h;
            c1428j0.getClass();
            int i7 = (31 + i6) * 31;
            porterDuffColorFilter = (PorterDuffColorFilter) c1428j0.a(Integer.valueOf(mode.hashCode() + i7));
            if (porterDuffColorFilter == null) {
                porterDuffColorFilter = new PorterDuffColorFilter(i6, mode);
            }
        }
        return porterDuffColorFilter;
    }

    public final Drawable a(Context context, int i6) {
        Drawable drawable;
        Object obj;
        if (this.f11968c == null) {
            this.f11968c = new TypedValue();
        }
        TypedValue typedValue = this.f11968c;
        context.getResources().getValue(i6, typedValue, true);
        long j = (typedValue.assetCookie << 32) | typedValue.data;
        synchronized (this) {
            Y.h hVar = (Y.h) this.f11967b.get(context);
            drawable = null;
            if (hVar != null) {
                int b6 = Z.a.b(hVar.f5246L, hVar.f5248Q, j);
                if (b6 < 0 || (obj = hVar.f5247M[b6]) == Y.i.f5249a) {
                    obj = null;
                }
                WeakReference weakReference = (WeakReference) obj;
                if (weakReference != null) {
                    Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
                    if (constantState != null) {
                        drawable = constantState.newDrawable(context.getResources());
                    } else {
                        int b7 = Z.a.b(hVar.f5246L, hVar.f5248Q, j);
                        if (b7 >= 0) {
                            Object[] objArr = hVar.f5247M;
                            Object obj2 = objArr[b7];
                            Object obj3 = Y.i.f5249a;
                            if (obj2 != obj3) {
                                objArr[b7] = obj3;
                                hVar.f5245H = true;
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
        if (this.f11970e != null) {
            if (i6 == R.drawable.abc_cab_background_top_material) {
                layerDrawable = new LayerDrawable(new Drawable[]{c(context, R.drawable.abc_cab_background_internal_bg), c(context, 2131165201)});
            } else if (i6 == R.drawable.abc_ratingbar_material) {
                layerDrawable = l3.q.m(this, context, R.dimen.abc_star_big);
            } else if (i6 == R.drawable.abc_ratingbar_indicator_material) {
                layerDrawable = l3.q.m(this, context, R.dimen.abc_star_medium);
            } else if (i6 == R.drawable.abc_ratingbar_small_material) {
                layerDrawable = l3.q.m(this, context, R.dimen.abc_star_small);
            }
        }
        if (layerDrawable != null) {
            layerDrawable.setChangingConfigurations(typedValue.changingConfigurations);
            synchronized (this) {
                try {
                    Drawable.ConstantState constantState2 = layerDrawable.getConstantState();
                    if (constantState2 != null) {
                        Y.h hVar2 = (Y.h) this.f11967b.get(context);
                        if (hVar2 == null) {
                            hVar2 = new Y.h();
                            this.f11967b.put(context, hVar2);
                        }
                        hVar2.a(j, new WeakReference(constantState2));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return layerDrawable;
        }
        return layerDrawable;
    }

    public final synchronized Drawable c(Context context, int i6) {
        return d(context, i6);
    }

    public final synchronized Drawable d(Context context, int i6) {
        Drawable a6;
        try {
            if (!this.f11969d) {
                this.f11969d = true;
                Drawable c6 = c(context, R.drawable.abc_vector_test);
                if (c6 == null || (!(c6 instanceof Q0.a) && !"android.graphics.drawable.VectorDrawable".equals(c6.getClass().getName()))) {
                    this.f11969d = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            a6 = a(context, i6);
            if (a6 == null) {
                a6 = context.getDrawable(i6);
            }
            if (a6 != null) {
                a6 = g(context, i6, a6);
            }
            if (a6 != null) {
                K.a(a6);
            }
        } catch (Throwable th) {
            throw th;
        }
        return a6;
    }

    public final synchronized ColorStateList f(Context context, int i6) {
        ColorStateList colorStateList;
        Y.l lVar;
        WeakHashMap weakHashMap = this.f11966a;
        ColorStateList colorStateList2 = null;
        if (weakHashMap != null && (lVar = (Y.l) weakHashMap.get(context)) != null) {
            colorStateList = (ColorStateList) lVar.b(i6);
        } else {
            colorStateList = null;
        }
        if (colorStateList == null) {
            l3.q qVar = this.f11970e;
            if (qVar != null) {
                colorStateList2 = qVar.n(context, i6);
            }
            if (colorStateList2 != null) {
                if (this.f11966a == null) {
                    this.f11966a = new WeakHashMap();
                }
                Y.l lVar2 = (Y.l) this.f11966a.get(context);
                if (lVar2 == null) {
                    lVar2 = new Y.l();
                    this.f11966a.put(context, lVar2);
                }
                lVar2.a(i6, colorStateList2);
            }
            colorStateList = colorStateList2;
        }
        return colorStateList;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Drawable g(Context context, int i6, Drawable drawable) {
        int i7;
        int round;
        PorterDuffColorFilter e5;
        ColorStateList f2 = f(context, i6);
        if (f2 != null) {
            Drawable mutate = drawable.mutate();
            mutate.setTintList(f2);
            PorterDuff.Mode mode = null;
            if (this.f11970e != null && i6 == R.drawable.abc_switch_thumb_material) {
                mode = PorterDuff.Mode.MULTIPLY;
            }
            if (mode != null) {
                mutate.setTintMode(mode);
            }
            return mutate;
        }
        if (this.f11970e != null) {
            if (i6 == R.drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable findDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.background);
                int c6 = r0.c(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode2 = C1434o.f11989b;
                l3.q.r(findDrawableByLayerId, c6, mode2);
                l3.q.r(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), r0.c(context, R.attr.colorControlNormal), mode2);
                l3.q.r(layerDrawable.findDrawableByLayerId(android.R.id.progress), r0.c(context, R.attr.colorControlActivated), mode2);
                return drawable;
            }
            if (i6 == R.drawable.abc_ratingbar_material || i6 == R.drawable.abc_ratingbar_indicator_material || i6 == R.drawable.abc_ratingbar_small_material) {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                Drawable findDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(android.R.id.background);
                int b6 = r0.b(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode3 = C1434o.f11989b;
                l3.q.r(findDrawableByLayerId2, b6, mode3);
                l3.q.r(layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress), r0.c(context, R.attr.colorControlActivated), mode3);
                l3.q.r(layerDrawable2.findDrawableByLayerId(android.R.id.progress), r0.c(context, R.attr.colorControlActivated), mode3);
                return drawable;
            }
        }
        l3.q qVar = this.f11970e;
        if (qVar != null) {
            PorterDuff.Mode mode4 = C1434o.f11989b;
            boolean z3 = true;
            if (l3.q.h((int[]) qVar.f11524H, i6)) {
                i7 = R.attr.colorControlNormal;
            } else if (l3.q.h((int[]) qVar.f11526M, i6)) {
                i7 = R.attr.colorControlActivated;
            } else {
                if (l3.q.h((int[]) qVar.f11527Q, i6)) {
                    mode4 = PorterDuff.Mode.MULTIPLY;
                } else if (i6 == 2131165221) {
                    round = Math.round(40.8f);
                    i7 = 16842800;
                    if (z3) {
                        Drawable mutate2 = drawable.mutate();
                        int c7 = r0.c(context, i7);
                        synchronized (C1434o.class) {
                            e5 = e(c7, mode4);
                        }
                        mutate2.setColorFilter(e5);
                        if (round != -1) {
                            mutate2.setAlpha(round);
                        }
                    }
                } else if (i6 != R.drawable.abc_dialog_material_background) {
                    z3 = false;
                    i7 = 0;
                }
                i7 = 16842801;
            }
            round = -1;
            if (z3) {
            }
        }
        return drawable;
    }
}
