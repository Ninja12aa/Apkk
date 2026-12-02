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
import androidx.appcompat.widget.ResourceManagerInternal;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: b, reason: collision with root package name */
    private static final PorterDuff.Mode f1529b = PorterDuff.Mode.SRC_IN;

    /* renamed from: c, reason: collision with root package name */
    private static j f1530c;

    /* renamed from: a, reason: collision with root package name */
    private ResourceManagerInternal f1531a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a implements ResourceManagerInternal.ResourceManagerHooks {

        /* renamed from: a, reason: collision with root package name */
        private final int[] f1532a = {c.e.R, c.e.P, c.e.f5472a};

        /* renamed from: b, reason: collision with root package name */
        private final int[] f1533b = {c.e.f5486o, c.e.B, c.e.f5491t, c.e.f5487p, c.e.f5488q, c.e.f5490s, c.e.f5489r};

        /* renamed from: c, reason: collision with root package name */
        private final int[] f1534c = {c.e.O, c.e.Q, c.e.f5482k, c.e.K, c.e.L, c.e.M, c.e.N};

        /* renamed from: d, reason: collision with root package name */
        private final int[] f1535d = {c.e.f5494w, c.e.f5480i, c.e.f5493v};

        /* renamed from: e, reason: collision with root package name */
        private final int[] f1536e = {c.e.J, c.e.S};

        /* renamed from: f, reason: collision with root package name */
        private final int[] f1537f = {c.e.f5474c, c.e.f5478g, c.e.f5475d, c.e.f5479h};

        a() {
        }

        private boolean f(int[] iArr, int i6) {
            for (int i7 : iArr) {
                if (i7 == i6) {
                    return true;
                }
            }
            return false;
        }

        private ColorStateList g(Context context) {
            return h(context, 0);
        }

        private ColorStateList h(Context context, int i6) {
            int c7 = l0.c(context, c.a.f5443t);
            return new ColorStateList(new int[][]{l0.f1565b, l0.f1568e, l0.f1566c, l0.f1572i}, new int[]{l0.b(context, c.a.f5441r), androidx.core.graphics.a.f(c7, i6), androidx.core.graphics.a.f(c7, i6), i6});
        }

        private ColorStateList i(Context context) {
            return h(context, l0.c(context, c.a.f5440q));
        }

        private ColorStateList j(Context context) {
            return h(context, l0.c(context, c.a.f5441r));
        }

        private ColorStateList k(Context context) {
            int[][] iArr = new int[3];
            int[] iArr2 = new int[3];
            int i6 = c.a.f5446w;
            ColorStateList e6 = l0.e(context, i6);
            if (e6 != null && e6.isStateful()) {
                int[] iArr3 = l0.f1565b;
                iArr[0] = iArr3;
                iArr2[0] = e6.getColorForState(iArr3, 0);
                iArr[1] = l0.f1569f;
                iArr2[1] = l0.c(context, c.a.f5442s);
                iArr[2] = l0.f1572i;
                iArr2[2] = e6.getDefaultColor();
            } else {
                iArr[0] = l0.f1565b;
                iArr2[0] = l0.b(context, i6);
                iArr[1] = l0.f1569f;
                iArr2[1] = l0.c(context, c.a.f5442s);
                iArr[2] = l0.f1572i;
                iArr2[2] = l0.c(context, i6);
            }
            return new ColorStateList(iArr, iArr2);
        }

        private LayerDrawable l(ResourceManagerInternal resourceManagerInternal, Context context, int i6) {
            BitmapDrawable bitmapDrawable;
            BitmapDrawable bitmapDrawable2;
            BitmapDrawable bitmapDrawable3;
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(i6);
            Drawable j6 = resourceManagerInternal.j(context, c.e.F);
            Drawable j7 = resourceManagerInternal.j(context, c.e.G);
            if ((j6 instanceof BitmapDrawable) && j6.getIntrinsicWidth() == dimensionPixelSize && j6.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable = (BitmapDrawable) j6;
                bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
            } else {
                Bitmap createBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                j6.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                j6.draw(canvas);
                bitmapDrawable = new BitmapDrawable(createBitmap);
                bitmapDrawable2 = new BitmapDrawable(createBitmap);
            }
            bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
            if ((j7 instanceof BitmapDrawable) && j7.getIntrinsicWidth() == dimensionPixelSize && j7.getIntrinsicHeight() == dimensionPixelSize) {
                bitmapDrawable3 = (BitmapDrawable) j7;
            } else {
                Bitmap createBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
                Canvas canvas2 = new Canvas(createBitmap2);
                j7.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
                j7.draw(canvas2);
                bitmapDrawable3 = new BitmapDrawable(createBitmap2);
            }
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
            layerDrawable.setId(0, R.id.background);
            layerDrawable.setId(1, R.id.secondaryProgress);
            layerDrawable.setId(2, R.id.progress);
            return layerDrawable;
        }

        private void m(Drawable drawable, int i6, PorterDuff.Mode mode) {
            if (c0.a(drawable)) {
                drawable = drawable.mutate();
            }
            if (mode == null) {
                mode = j.f1529b;
            }
            drawable.setColorFilter(j.e(i6, mode));
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x006b A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0050  */
        @Override // androidx.appcompat.widget.ResourceManagerInternal.ResourceManagerHooks
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean a(Context context, int i6, Drawable drawable) {
            PorterDuff.Mode mode;
            int i7;
            boolean z6;
            int round;
            PorterDuff.Mode mode2 = j.f1529b;
            if (f(this.f1532a, i6)) {
                i7 = c.a.f5444u;
            } else if (f(this.f1534c, i6)) {
                i7 = c.a.f5442s;
            } else {
                if (f(this.f1535d, i6)) {
                    mode2 = PorterDuff.Mode.MULTIPLY;
                } else {
                    if (i6 == c.e.f5492u) {
                        round = Math.round(40.8f);
                        i7 = 16842800;
                        mode = mode2;
                        z6 = true;
                        if (z6) {
                            return false;
                        }
                        if (c0.a(drawable)) {
                            drawable = drawable.mutate();
                        }
                        drawable.setColorFilter(j.e(l0.c(context, i7), mode));
                        if (round != -1) {
                            drawable.setAlpha(round);
                        }
                        return true;
                    }
                    if (i6 != c.e.f5483l) {
                        mode = mode2;
                        i7 = 0;
                        z6 = false;
                        round = -1;
                        if (z6) {
                        }
                    }
                }
                mode = mode2;
                round = -1;
                i7 = 16842801;
                z6 = true;
                if (z6) {
                }
            }
            mode = mode2;
            z6 = true;
            round = -1;
            if (z6) {
            }
        }

        @Override // androidx.appcompat.widget.ResourceManagerInternal.ResourceManagerHooks
        public PorterDuff.Mode b(int i6) {
            if (i6 == c.e.H) {
                return PorterDuff.Mode.MULTIPLY;
            }
            return null;
        }

        @Override // androidx.appcompat.widget.ResourceManagerInternal.ResourceManagerHooks
        public Drawable c(ResourceManagerInternal resourceManagerInternal, Context context, int i6) {
            if (i6 == c.e.f5481j) {
                return new LayerDrawable(new Drawable[]{resourceManagerInternal.j(context, c.e.f5480i), resourceManagerInternal.j(context, c.e.f5482k)});
            }
            if (i6 == c.e.f5496y) {
                return l(resourceManagerInternal, context, c.d.f5465g);
            }
            if (i6 == c.e.f5495x) {
                return l(resourceManagerInternal, context, c.d.f5466h);
            }
            if (i6 == c.e.f5497z) {
                return l(resourceManagerInternal, context, c.d.f5467i);
            }
            return null;
        }

        @Override // androidx.appcompat.widget.ResourceManagerInternal.ResourceManagerHooks
        public ColorStateList d(Context context, int i6) {
            if (i6 == c.e.f5484m) {
                return d.a.a(context, c.c.f5455e);
            }
            if (i6 == c.e.I) {
                return d.a.a(context, c.c.f5458h);
            }
            if (i6 == c.e.H) {
                return k(context);
            }
            if (i6 == c.e.f5477f) {
                return j(context);
            }
            if (i6 == c.e.f5473b) {
                return g(context);
            }
            if (i6 == c.e.f5476e) {
                return i(context);
            }
            if (i6 != c.e.D && i6 != c.e.E) {
                if (f(this.f1533b, i6)) {
                    return l0.e(context, c.a.f5444u);
                }
                if (f(this.f1536e, i6)) {
                    return d.a.a(context, c.c.f5454d);
                }
                if (f(this.f1537f, i6)) {
                    return d.a.a(context, c.c.f5453c);
                }
                if (i6 == c.e.A) {
                    return d.a.a(context, c.c.f5456f);
                }
                return null;
            }
            return d.a.a(context, c.c.f5457g);
        }

        @Override // androidx.appcompat.widget.ResourceManagerInternal.ResourceManagerHooks
        public boolean e(Context context, int i6, Drawable drawable) {
            if (i6 == c.e.C) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable findDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.background);
                int i7 = c.a.f5444u;
                m(findDrawableByLayerId, l0.c(context, i7), j.f1529b);
                m(layerDrawable.findDrawableByLayerId(R.id.secondaryProgress), l0.c(context, i7), j.f1529b);
                m(layerDrawable.findDrawableByLayerId(R.id.progress), l0.c(context, c.a.f5442s), j.f1529b);
                return true;
            }
            if (i6 != c.e.f5496y && i6 != c.e.f5495x && i6 != c.e.f5497z) {
                return false;
            }
            LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
            m(layerDrawable2.findDrawableByLayerId(R.id.background), l0.b(context, c.a.f5444u), j.f1529b);
            Drawable findDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(R.id.secondaryProgress);
            int i8 = c.a.f5442s;
            m(findDrawableByLayerId2, l0.c(context, i8), j.f1529b);
            m(layerDrawable2.findDrawableByLayerId(R.id.progress), l0.c(context, i8), j.f1529b);
            return true;
        }
    }

    public static synchronized j b() {
        j jVar;
        synchronized (j.class) {
            try {
                if (f1530c == null) {
                    h();
                }
                jVar = f1530c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return jVar;
    }

    public static synchronized PorterDuffColorFilter e(int i6, PorterDuff.Mode mode) {
        PorterDuffColorFilter l6;
        synchronized (j.class) {
            l6 = ResourceManagerInternal.l(i6, mode);
        }
        return l6;
    }

    public static synchronized void h() {
        synchronized (j.class) {
            if (f1530c == null) {
                j jVar = new j();
                f1530c = jVar;
                jVar.f1531a = ResourceManagerInternal.h();
                f1530c.f1531a.u(new a());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void i(Drawable drawable, n0 n0Var, int[] iArr) {
        ResourceManagerInternal.w(drawable, n0Var, iArr);
    }

    public synchronized Drawable c(Context context, int i6) {
        return this.f1531a.j(context, i6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized Drawable d(Context context, int i6, boolean z6) {
        return this.f1531a.k(context, i6, z6);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized ColorStateList f(Context context, int i6) {
        return this.f1531a.m(context, i6);
    }

    public synchronized void g(Context context) {
        this.f1531a.s(context);
    }
}
