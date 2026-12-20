package p253q;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import androidx.annotation.NonNull;
import com.citymarket.nuevaapp.R;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import p080f0.e;
import p080f0.f;
import p080f0.g;
import p080f0.i;

/* JADX INFO: compiled from: ResourceManagerInternal.java */
/* JADX INFO: loaded from: classes.dex */
public final class T {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static T f34686g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakHashMap<Context, i<ColorStateList>> f34688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakHashMap<Context, e<WeakReference<Drawable.ConstantState>>> f34689b = new WeakHashMap<>(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TypedValue f34690c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f34691d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C3165j.a f34692e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final PorterDuff.Mode f34685f = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f34687h = new a(6);

    /* JADX INFO: compiled from: ResourceManagerInternal.java */
    public static class a extends g<Integer, PorterDuffColorFilter> {
        public a(int i10) {
            super(i10);
        }
    }

    public static synchronized T b() {
        try {
            if (f34686g == null) {
                f34686g = new T();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f34686g;
    }

    public static synchronized PorterDuffColorFilter e(int i10, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterB;
        a aVar = f34687h;
        aVar.getClass();
        int i11 = (31 + i10) * 31;
        porterDuffColorFilterB = aVar.b(Integer.valueOf(mode.hashCode() + i11));
        if (porterDuffColorFilterB == null) {
            porterDuffColorFilterB = new PorterDuffColorFilter(i10, mode);
            aVar.c(Integer.valueOf(mode.hashCode() + i11), porterDuffColorFilterB);
        }
        return porterDuffColorFilterB;
    }

    public final Drawable a(@NonNull Context context, int i10) {
        Drawable drawableNewDrawable;
        WeakReference<Drawable.ConstantState> weakReferenceC;
        if (this.f34690c == null) {
            this.f34690c = new TypedValue();
        }
        TypedValue typedValue = this.f34690c;
        context.getResources().getValue(i10, typedValue, true);
        long j10 = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        synchronized (this) {
            e<WeakReference<Drawable.ConstantState>> eVar = this.f34689b.get(context);
            drawableNewDrawable = null;
            if (eVar != null && (weakReferenceC = eVar.c(j10)) != null) {
                Drawable.ConstantState constantState = weakReferenceC.get();
                if (constantState != null) {
                    drawableNewDrawable = constantState.newDrawable(context.getResources());
                } else {
                    int iB = p095g0.a.b(eVar.f27202b, eVar.f27204d, j10);
                    if (iB >= 0) {
                        Object[] objArr = eVar.f27203c;
                        Object obj = objArr[iB];
                        Object obj2 = f.f27205a;
                        if (obj != obj2) {
                            objArr[iB] = obj2;
                            eVar.f27201a = true;
                        }
                    }
                }
            }
        }
        if (drawableNewDrawable != null) {
            return drawableNewDrawable;
        }
        LayerDrawable layerDrawableC = null;
        if (this.f34692e != null) {
            if (i10 == R.drawable.abc_cab_background_top_material) {
                layerDrawableC = new LayerDrawable(new Drawable[]{c(context, R.drawable.abc_cab_background_internal_bg), c(context, 2131230783)});
            } else if (i10 == R.drawable.abc_ratingbar_material) {
                layerDrawableC = C3165j.a.c(this, context, R.dimen.abc_star_big);
            } else if (i10 == R.drawable.abc_ratingbar_indicator_material) {
                layerDrawableC = C3165j.a.c(this, context, R.dimen.abc_star_medium);
            } else if (i10 == R.drawable.abc_ratingbar_small_material) {
                layerDrawableC = C3165j.a.c(this, context, R.dimen.abc_star_small);
            }
        }
        if (layerDrawableC != null) {
            layerDrawableC.setChangingConfigurations(typedValue.changingConfigurations);
            synchronized (this) {
                try {
                    Drawable.ConstantState constantState2 = layerDrawableC.getConstantState();
                    if (constantState2 != null) {
                        e<WeakReference<Drawable.ConstantState>> eVar2 = this.f34689b.get(context);
                        if (eVar2 == null) {
                            eVar2 = new e<>();
                            this.f34689b.put(context, eVar2);
                        }
                        eVar2.f(j10, new WeakReference<>(constantState2));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return layerDrawableC;
    }

    public final synchronized Drawable c(@NonNull Context context, int i10) {
        return d(context, i10, false);
    }

    public final synchronized Drawable d(@NonNull Context context, int i10, boolean z10) {
        Drawable drawableA;
        try {
            if (!this.f34691d) {
                this.f34691d = true;
                Drawable drawableC = c(context, R.drawable.abc_vector_test);
                if (drawableC == null || (!(drawableC instanceof p398z1.g) && !"android.graphics.drawable.VectorDrawable".equals(drawableC.getClass().getName()))) {
                    this.f34691d = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            drawableA = a(context, i10);
            if (drawableA == null) {
                drawableA = p270r0.a.C0448a.b(context, i10);
            }
            if (drawableA != null) {
                drawableA = g(context, i10, z10, drawableA);
            }
            if (drawableA != null) {
                J.a(drawableA);
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableA;
    }

    public final synchronized ColorStateList f(@NonNull Context context, int i10) {
        ColorStateList colorStateListC;
        i<ColorStateList> iVar;
        WeakHashMap<Context, i<ColorStateList>> weakHashMap = this.f34688a;
        ColorStateList colorStateListD = null;
        colorStateListC = (weakHashMap == null || (iVar = weakHashMap.get(context)) == null) ? null : iVar.c(i10);
        if (colorStateListC == null) {
            C3165j.a aVar = this.f34692e;
            if (aVar != null) {
                colorStateListD = aVar.d(context, i10);
            }
            if (colorStateListD != null) {
                if (this.f34688a == null) {
                    this.f34688a = new WeakHashMap<>();
                }
                i<ColorStateList> iVar2 = this.f34688a.get(context);
                if (iVar2 == null) {
                    iVar2 = new i<>();
                    this.f34688a.put(context, iVar2);
                }
                iVar2.a(i10, colorStateListD);
            }
            colorStateListC = colorStateListD;
        }
        return colorStateListC;
    }

    public final Drawable g(@NonNull Context context, int i10, boolean z10, @NonNull Drawable drawable) {
        ColorStateList colorStateListF = f(context, i10);
        PorterDuff.Mode mode = null;
        if (colorStateListF != null) {
            Drawable drawableMutate = drawable.mutate();
            p334v0.a.C0478a.h(drawableMutate, colorStateListF);
            if (this.f34692e != null && i10 == R.drawable.abc_switch_thumb_material) {
                mode = PorterDuff.Mode.MULTIPLY;
            }
            if (mode == null) {
                return drawableMutate;
            }
            p334v0.a.C0478a.i(drawableMutate, mode);
            return drawableMutate;
        }
        if (this.f34692e != null) {
            if (i10 == R.drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.background);
                int iC = Y.c(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode2 = C3165j.f34788b;
                C3165j.a.e(drawableFindDrawableByLayerId, iC, mode2);
                C3165j.a.e(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), Y.c(context, R.attr.colorControlNormal), mode2);
                C3165j.a.e(layerDrawable.findDrawableByLayerId(android.R.id.progress), Y.c(context, R.attr.colorControlActivated), mode2);
                return drawable;
            }
            if (i10 == R.drawable.abc_ratingbar_material || i10 == R.drawable.abc_ratingbar_indicator_material || i10 == R.drawable.abc_ratingbar_small_material) {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(android.R.id.background);
                int iB = Y.b(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode3 = C3165j.f34788b;
                C3165j.a.e(drawableFindDrawableByLayerId2, iB, mode3);
                C3165j.a.e(layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress), Y.c(context, R.attr.colorControlActivated), mode3);
                C3165j.a.e(layerDrawable2.findDrawableByLayerId(android.R.id.progress), Y.c(context, R.attr.colorControlActivated), mode3);
                return drawable;
            }
        }
        if (h(context, i10, drawable) || !z10) {
            return drawable;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0051  */
    /* JADX WARN: Code duplicated, block: B:26:0x0062  */
    /* JADX WARN: Code duplicated, block: B:30:? A[RETURN, SYNTHETIC] */
    public final boolean h(@NonNull Context context, int i10, @NonNull Drawable drawable) {
        int i11;
        boolean z10;
        int iRound;
        Drawable drawableMutate;
        C3165j.a aVar = this.f34692e;
        if (aVar == null) {
            return false;
        }
        PorterDuff.Mode mode = C3165j.f34788b;
        if (C3165j.a.a(aVar.f34791a, i10)) {
            i11 = R.attr.colorControlNormal;
        } else if (C3165j.a.a(aVar.f34793c, i10)) {
            i11 = R.attr.colorControlActivated;
        } else {
            if (!C3165j.a.a(aVar.f34794d, i10)) {
                if (i10 == 2131230803) {
                    z10 = true;
                    iRound = Math.round(40.8f);
                    i11 = 16842800;
                } else {
                    if (i10 != R.drawable.abc_dialog_material_background) {
                        i11 = 0;
                        z10 = false;
                    }
                    iRound = -1;
                }
                if (z10) {
                    return false;
                }
                drawableMutate = drawable.mutate();
                drawableMutate.setColorFilter(C3165j.c(Y.c(context, i11), mode));
                if (iRound != -1) {
                    drawableMutate.setAlpha(iRound);
                }
                return true;
            }
            mode = PorterDuff.Mode.MULTIPLY;
            i11 = 16842801;
        }
        z10 = true;
        iRound = -1;
        if (z10) {
            return false;
        }
        drawableMutate = drawable.mutate();
        drawableMutate.setColorFilter(C3165j.c(Y.c(context, i11), mode));
        if (iRound != -1) {
            drawableMutate.setAlpha(iRound);
        }
        return true;
    }
}
