package androidx.appcompat.widget;

import android.R;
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
import androidx.appcompat.widget.a1;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: b, reason: collision with root package name */
    private static final PorterDuff.Mode f1877b = PorterDuff.Mode.SRC_IN;

    /* renamed from: c, reason: collision with root package name */
    private static l f1878c;

    /* renamed from: a, reason: collision with root package name */
    private a1 f1879a;

    class a implements a1.f {

        /* renamed from: a, reason: collision with root package name */
        private final int[] f1880a = {f.e.R, f.e.P, f.e.f27500a};

        /* renamed from: b, reason: collision with root package name */
        private final int[] f1881b = {f.e.f27514o, f.e.B, f.e.f27519t, f.e.f27515p, f.e.f27516q, f.e.f27518s, f.e.f27517r};

        /* renamed from: c, reason: collision with root package name */
        private final int[] f1882c = {f.e.O, f.e.Q, f.e.f27510k, f.e.K, f.e.L, f.e.M, f.e.N};

        /* renamed from: d, reason: collision with root package name */
        private final int[] f1883d = {f.e.f27522w, f.e.f27508i, f.e.f27521v};

        /* renamed from: e, reason: collision with root package name */
        private final int[] f1884e = {f.e.J, f.e.S};

        /* renamed from: f, reason: collision with root package name */
        private final int[] f1885f = {f.e.f27502c, f.e.f27506g, f.e.f27503d, f.e.f27507h};

        a() {
        }

        private boolean f(int[] iArr, int i10) {
            for (int i11 : iArr) {
                if (i11 == i10) {
                    return true;
                }
            }
            return false;
        }

        private ColorStateList g(Context context) {
            return h(context, 0);
        }

        private ColorStateList h(Context context, int i10) {
            int c10 = g1.c(context, f.a.f27472u);
            return new ColorStateList(new int[][]{g1.f1837b, g1.f1840e, g1.f1838c, g1.f1844i}, new int[]{g1.b(context, f.a.f27470s), androidx.core.graphics.d.g(c10, i10), androidx.core.graphics.d.g(c10, i10), i10});
        }

        private ColorStateList i(Context context) {
            return h(context, g1.c(context, f.a.f27469r));
        }

        private ColorStateList j(Context context) {
            return h(context, g1.c(context, f.a.f27470s));
        }

        private ColorStateList k(Context context) {
            int[][] iArr = new int[3][];
            int[] iArr2 = new int[3];
            ColorStateList e10 = g1.e(context, f.a.f27475x);
            if (e10 == null || !e10.isStateful()) {
                iArr[0] = g1.f1837b;
                iArr2[0] = g1.b(context, f.a.f27475x);
                iArr[1] = g1.f1841f;
                iArr2[1] = g1.c(context, f.a.f27471t);
                iArr[2] = g1.f1844i;
                iArr2[2] = g1.c(context, f.a.f27475x);
            } else {
                int[] iArr3 = g1.f1837b;
                iArr[0] = iArr3;
                iArr2[0] = e10.getColorForState(iArr3, 0);
                iArr[1] = g1.f1841f;
                iArr2[1] = g1.c(context, f.a.f27471t);
                iArr[2] = g1.f1844i;
                iArr2[2] = e10.getDefaultColor();
            }
            return new ColorStateList(iArr, iArr2);
        }

        private LayerDrawable l(a1 a1Var, Context context, int i10) {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i10);
            Drawable j10 = a1Var.j(context, f.e.F);
            Drawable j11 = a1Var.j(context, f.e.G);
            if ((j10 instanceof BitmapDrawable) && j10.getIntrinsicWidth() == dimensionPixelSize && j10.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable = (BitmapDrawable) j10;
                bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
            } else {
                Bitmap createBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                j10.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                j10.draw(canvas);
                bitmapDrawable = new BitmapDrawable(createBitmap);
                bitmapDrawable2 = new BitmapDrawable(createBitmap);
            }
            bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
            if ((j11 instanceof BitmapDrawable) && j11.getIntrinsicWidth() == dimensionPixelSize && j11.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) j11;
            } else {
                Bitmap createBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(createBitmap2);
                j11.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                j11.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(createBitmap2);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
            layerDrawable.setId(0, R.id.background);
            layerDrawable.setId(1, R.id.secondaryProgress);
            layerDrawable.setId(2, R.id.progress);
            return layerDrawable;
        }

        private void m(Drawable drawable, int i10, PorterDuff.Mode mode) {
            if (r0.a(drawable)) {
                drawable = drawable.mutate();
            }
            if (mode == null) {
                mode = l.f1877b;
            }
            drawable.setColorFilter(l.e(i10, mode));
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x006d A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0052  */
        @Override // androidx.appcompat.widget.a1.f
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean a(Context context, int i10, Drawable drawable) {
            PorterDuff.Mode mode;
            int i11;
            int i12;
            boolean z10;
            PorterDuff.Mode mode2 = l.f1877b;
            if (f(this.f1880a, i10)) {
                i11 = f.a.f27473v;
            } else if (f(this.f1882c, i10)) {
                i11 = f.a.f27471t;
            } else {
                if (!f(this.f1883d, i10)) {
                    if (i10 == f.e.f27520u) {
                        mode = mode2;
                        z10 = true;
                        i12 = Math.round(40.8f);
                        i11 = R.attr.colorForeground;
                    } else if (i10 != f.e.f27511l) {
                        mode = mode2;
                        i11 = 0;
                        i12 = -1;
                        z10 = false;
                    }
                    if (!z10) {
                        return false;
                    }
                    if (r0.a(drawable)) {
                        drawable = drawable.mutate();
                    }
                    drawable.setColorFilter(l.e(g1.c(context, i11), mode));
                    if (i12 != -1) {
                        drawable.setAlpha(i12);
                    }
                    return true;
                }
                mode2 = PorterDuff.Mode.MULTIPLY;
                mode = mode2;
                i11 = R.attr.colorBackground;
                i12 = -1;
                z10 = true;
                if (!z10) {
                }
            }
            mode = mode2;
            i12 = -1;
            z10 = true;
            if (!z10) {
            }
        }

        @Override // androidx.appcompat.widget.a1.f
        public PorterDuff.Mode b(int i10) {
            if (i10 == f.e.H) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }

        @Override // androidx.appcompat.widget.a1.f
        public Drawable c(a1 a1Var, Context context, int i10) {
            int i11;
            if (i10 == f.e.f27509j) {
                return new LayerDrawable(new Drawable[]{a1Var.j(context, f.e.f27508i), a1Var.j(context, f.e.f27510k)});
            }
            if (i10 == f.e.f27524y) {
                i11 = f.d.f27493g;
            } else if (i10 == f.e.f27523x) {
                i11 = f.d.f27494h;
            } else {
                if (i10 != f.e.f27525z) {
                    return null;
                }
                i11 = f.d.f27495i;
            }
            return l(a1Var, context, i11);
        }

        @Override // androidx.appcompat.widget.a1.f
        public ColorStateList d(Context context, int i10) {
            if (i10 == f.e.f27512m) {
                return g.a.a(context, f.c.f27483e);
            }
            if (i10 == f.e.I) {
                return g.a.a(context, f.c.f27486h);
            }
            if (i10 == f.e.H) {
                return k(context);
            }
            if (i10 == f.e.f27505f) {
                return j(context);
            }
            if (i10 == f.e.f27501b) {
                return g(context);
            }
            if (i10 == f.e.f27504e) {
                return i(context);
            }
            if (i10 == f.e.D || i10 == f.e.E) {
                return g.a.a(context, f.c.f27485g);
            }
            if (f(this.f1881b, i10)) {
                return g1.e(context, f.a.f27473v);
            }
            if (f(this.f1884e, i10)) {
                return g.a.a(context, f.c.f27482d);
            }
            if (f(this.f1885f, i10)) {
                return g.a.a(context, f.c.f27481c);
            }
            if (i10 == f.e.A) {
                return g.a.a(context, f.c.f27484f);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.a1.f
        public boolean e(Context context, int i10, Drawable drawable) {
            LayerDrawable layerDrawable;
            Drawable findDrawableByLayerId;
            int i11;
            if (i10 == f.e.C) {
                layerDrawable = (LayerDrawable) drawable;
                m(layerDrawable.findDrawableByLayerId(R.id.background), g1.c(context, f.a.f27473v), l.f1877b);
                findDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.secondaryProgress);
                i11 = f.a.f27473v;
            } else {
                if (i10 != f.e.f27524y && i10 != f.e.f27523x && i10 != f.e.f27525z) {
                    return false;
                }
                layerDrawable = (LayerDrawable) drawable;
                m(layerDrawable.findDrawableByLayerId(R.id.background), g1.b(context, f.a.f27473v), l.f1877b);
                findDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.secondaryProgress);
                i11 = f.a.f27471t;
            }
            m(findDrawableByLayerId, g1.c(context, i11), l.f1877b);
            m(layerDrawable.findDrawableByLayerId(R.id.progress), g1.c(context, f.a.f27471t), l.f1877b);
            return true;
        }
    }

    public static synchronized l b() {
        l lVar;
        synchronized (l.class) {
            try {
                if (f1878c == null) {
                    h();
                }
                lVar = f1878c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return lVar;
    }

    public static synchronized PorterDuffColorFilter e(int i10, PorterDuff.Mode mode) {
        PorterDuffColorFilter l10;
        synchronized (l.class) {
            l10 = a1.l(i10, mode);
        }
        return l10;
    }

    public static synchronized void h() {
        synchronized (l.class) {
            if (f1878c == null) {
                l lVar = new l();
                f1878c = lVar;
                lVar.f1879a = a1.h();
                f1878c.f1879a.u(new a());
            }
        }
    }

    static void i(Drawable drawable, i1 i1Var, int[] iArr) {
        a1.w(drawable, i1Var, iArr);
    }

    public synchronized Drawable c(Context context, int i10) {
        return this.f1879a.j(context, i10);
    }

    synchronized Drawable d(Context context, int i10, boolean z10) {
        return this.f1879a.k(context, i10, z10);
    }

    synchronized ColorStateList f(Context context, int i10) {
        return this.f1879a.m(context, i10);
    }

    public synchronized void g(Context context) {
        this.f1879a.s(context);
    }
}
