package h;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.util.SparseArray;
import com.medallia.digital.mobilesdk.j3;

/* loaded from: classes.dex */
public abstract class b extends Drawable implements Drawable.Callback {

    /* renamed from: a, reason: collision with root package name */
    private d f28270a;

    /* renamed from: b, reason: collision with root package name */
    private Rect f28271b;

    /* renamed from: c, reason: collision with root package name */
    private Drawable f28272c;

    /* renamed from: d, reason: collision with root package name */
    private Drawable f28273d;

    /* renamed from: f, reason: collision with root package name */
    private boolean f28275f;

    /* renamed from: h, reason: collision with root package name */
    private boolean f28277h;

    /* renamed from: i, reason: collision with root package name */
    private Runnable f28278i;

    /* renamed from: j, reason: collision with root package name */
    private long f28279j;

    /* renamed from: k, reason: collision with root package name */
    private long f28280k;

    /* renamed from: l, reason: collision with root package name */
    private c f28281l;

    /* renamed from: e, reason: collision with root package name */
    private int f28274e = j3.f23711c;

    /* renamed from: g, reason: collision with root package name */
    private int f28276g = -1;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.a(true);
            b.this.invalidateSelf();
        }
    }

    /* renamed from: h.b$b, reason: collision with other inner class name */
    private static class C0221b {
        public static boolean a(Drawable.ConstantState constantState) {
            return constantState.canApplyTheme();
        }

        public static void b(Drawable drawable, Outline outline) {
            drawable.getOutline(outline);
        }

        public static Resources c(Resources.Theme theme) {
            return theme.getResources();
        }
    }

    static class c implements Drawable.Callback {

        /* renamed from: a, reason: collision with root package name */
        private Drawable.Callback f28283a;

        c() {
        }

        public Drawable.Callback a() {
            Drawable.Callback callback = this.f28283a;
            this.f28283a = null;
            return callback;
        }

        public c b(Drawable.Callback callback) {
            this.f28283a = callback;
            return this;
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
            Drawable.Callback callback = this.f28283a;
            if (callback != null) {
                callback.scheduleDrawable(drawable, runnable, j10);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            Drawable.Callback callback = this.f28283a;
            if (callback != null) {
                callback.unscheduleDrawable(drawable, runnable);
            }
        }
    }

    static abstract class d extends Drawable.ConstantState {
        int A;
        int B;
        boolean C;
        ColorFilter D;
        boolean E;
        ColorStateList F;
        PorterDuff.Mode G;
        boolean H;
        boolean I;

        /* renamed from: a, reason: collision with root package name */
        final b f28284a;

        /* renamed from: b, reason: collision with root package name */
        Resources f28285b;

        /* renamed from: c, reason: collision with root package name */
        int f28286c;

        /* renamed from: d, reason: collision with root package name */
        int f28287d;

        /* renamed from: e, reason: collision with root package name */
        int f28288e;

        /* renamed from: f, reason: collision with root package name */
        SparseArray f28289f;

        /* renamed from: g, reason: collision with root package name */
        Drawable[] f28290g;

        /* renamed from: h, reason: collision with root package name */
        int f28291h;

        /* renamed from: i, reason: collision with root package name */
        boolean f28292i;

        /* renamed from: j, reason: collision with root package name */
        boolean f28293j;

        /* renamed from: k, reason: collision with root package name */
        Rect f28294k;

        /* renamed from: l, reason: collision with root package name */
        boolean f28295l;

        /* renamed from: m, reason: collision with root package name */
        boolean f28296m;

        /* renamed from: n, reason: collision with root package name */
        int f28297n;

        /* renamed from: o, reason: collision with root package name */
        int f28298o;

        /* renamed from: p, reason: collision with root package name */
        int f28299p;

        /* renamed from: q, reason: collision with root package name */
        int f28300q;

        /* renamed from: r, reason: collision with root package name */
        boolean f28301r;

        /* renamed from: s, reason: collision with root package name */
        int f28302s;

        /* renamed from: t, reason: collision with root package name */
        boolean f28303t;

        /* renamed from: u, reason: collision with root package name */
        boolean f28304u;

        /* renamed from: v, reason: collision with root package name */
        boolean f28305v;

        /* renamed from: w, reason: collision with root package name */
        boolean f28306w;

        /* renamed from: x, reason: collision with root package name */
        boolean f28307x;

        /* renamed from: y, reason: collision with root package name */
        boolean f28308y;

        /* renamed from: z, reason: collision with root package name */
        int f28309z;

        d(d dVar, b bVar, Resources resources) {
            this.f28292i = false;
            this.f28295l = false;
            this.f28307x = true;
            this.A = 0;
            this.B = 0;
            this.f28284a = bVar;
            this.f28285b = resources != null ? resources : dVar != null ? dVar.f28285b : null;
            int f10 = b.f(resources, dVar != null ? dVar.f28286c : 0);
            this.f28286c = f10;
            if (dVar == null) {
                this.f28290g = new Drawable[10];
                this.f28291h = 0;
                return;
            }
            this.f28287d = dVar.f28287d;
            this.f28288e = dVar.f28288e;
            this.f28305v = true;
            this.f28306w = true;
            this.f28292i = dVar.f28292i;
            this.f28295l = dVar.f28295l;
            this.f28307x = dVar.f28307x;
            this.f28308y = dVar.f28308y;
            this.f28309z = dVar.f28309z;
            this.A = dVar.A;
            this.B = dVar.B;
            this.C = dVar.C;
            this.D = dVar.D;
            this.E = dVar.E;
            this.F = dVar.F;
            this.G = dVar.G;
            this.H = dVar.H;
            this.I = dVar.I;
            if (dVar.f28286c == f10) {
                if (dVar.f28293j) {
                    this.f28294k = dVar.f28294k != null ? new Rect(dVar.f28294k) : null;
                    this.f28293j = true;
                }
                if (dVar.f28296m) {
                    this.f28297n = dVar.f28297n;
                    this.f28298o = dVar.f28298o;
                    this.f28299p = dVar.f28299p;
                    this.f28300q = dVar.f28300q;
                    this.f28296m = true;
                }
            }
            if (dVar.f28301r) {
                this.f28302s = dVar.f28302s;
                this.f28301r = true;
            }
            if (dVar.f28303t) {
                this.f28304u = dVar.f28304u;
                this.f28303t = true;
            }
            Drawable[] drawableArr = dVar.f28290g;
            this.f28290g = new Drawable[drawableArr.length];
            this.f28291h = dVar.f28291h;
            SparseArray sparseArray = dVar.f28289f;
            this.f28289f = sparseArray != null ? sparseArray.clone() : new SparseArray(this.f28291h);
            int i10 = this.f28291h;
            for (int i11 = 0; i11 < i10; i11++) {
                Drawable drawable = drawableArr[i11];
                if (drawable != null) {
                    Drawable.ConstantState constantState = drawable.getConstantState();
                    if (constantState != null) {
                        this.f28289f.put(i11, constantState);
                    } else {
                        this.f28290g[i11] = drawableArr[i11];
                    }
                }
            }
        }

        private void e() {
            SparseArray sparseArray = this.f28289f;
            if (sparseArray != null) {
                int size = sparseArray.size();
                for (int i10 = 0; i10 < size; i10++) {
                    this.f28290g[this.f28289f.keyAt(i10)] = s(((Drawable.ConstantState) this.f28289f.valueAt(i10)).newDrawable(this.f28285b));
                }
                this.f28289f = null;
            }
        }

        private Drawable s(Drawable drawable) {
            if (Build.VERSION.SDK_INT >= 23) {
                androidx.core.graphics.drawable.a.m(drawable, this.f28309z);
            }
            Drawable mutate = drawable.mutate();
            mutate.setCallback(this.f28284a);
            return mutate;
        }

        public final int a(Drawable drawable) {
            int i10 = this.f28291h;
            if (i10 >= this.f28290g.length) {
                o(i10, i10 + 10);
            }
            drawable.mutate();
            drawable.setVisible(false, true);
            drawable.setCallback(this.f28284a);
            this.f28290g[i10] = drawable;
            this.f28291h++;
            this.f28288e = drawable.getChangingConfigurations() | this.f28288e;
            p();
            this.f28294k = null;
            this.f28293j = false;
            this.f28296m = false;
            this.f28305v = false;
            return i10;
        }

        final void b(Resources.Theme theme) {
            if (theme != null) {
                e();
                int i10 = this.f28291h;
                Drawable[] drawableArr = this.f28290g;
                for (int i11 = 0; i11 < i10; i11++) {
                    Drawable drawable = drawableArr[i11];
                    if (drawable != null && androidx.core.graphics.drawable.a.b(drawable)) {
                        androidx.core.graphics.drawable.a.a(drawableArr[i11], theme);
                        this.f28288e |= drawableArr[i11].getChangingConfigurations();
                    }
                }
                y(C0221b.c(theme));
            }
        }

        public boolean c() {
            if (this.f28305v) {
                return this.f28306w;
            }
            e();
            this.f28305v = true;
            int i10 = this.f28291h;
            Drawable[] drawableArr = this.f28290g;
            for (int i11 = 0; i11 < i10; i11++) {
                if (drawableArr[i11].getConstantState() == null) {
                    this.f28306w = false;
                    return false;
                }
            }
            this.f28306w = true;
            return true;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            int i10 = this.f28291h;
            Drawable[] drawableArr = this.f28290g;
            for (int i11 = 0; i11 < i10; i11++) {
                Drawable drawable = drawableArr[i11];
                if (drawable == null) {
                    Drawable.ConstantState constantState = (Drawable.ConstantState) this.f28289f.get(i11);
                    if (constantState != null && C0221b.a(constantState)) {
                        return true;
                    }
                } else if (androidx.core.graphics.drawable.a.b(drawable)) {
                    return true;
                }
            }
            return false;
        }

        protected void d() {
            this.f28296m = true;
            e();
            int i10 = this.f28291h;
            Drawable[] drawableArr = this.f28290g;
            this.f28298o = -1;
            this.f28297n = -1;
            this.f28300q = 0;
            this.f28299p = 0;
            for (int i11 = 0; i11 < i10; i11++) {
                Drawable drawable = drawableArr[i11];
                int intrinsicWidth = drawable.getIntrinsicWidth();
                if (intrinsicWidth > this.f28297n) {
                    this.f28297n = intrinsicWidth;
                }
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicHeight > this.f28298o) {
                    this.f28298o = intrinsicHeight;
                }
                int minimumWidth = drawable.getMinimumWidth();
                if (minimumWidth > this.f28299p) {
                    this.f28299p = minimumWidth;
                }
                int minimumHeight = drawable.getMinimumHeight();
                if (minimumHeight > this.f28300q) {
                    this.f28300q = minimumHeight;
                }
            }
        }

        final int f() {
            return this.f28290g.length;
        }

        public final Drawable g(int i10) {
            int indexOfKey;
            Drawable drawable = this.f28290g[i10];
            if (drawable != null) {
                return drawable;
            }
            SparseArray sparseArray = this.f28289f;
            if (sparseArray == null || (indexOfKey = sparseArray.indexOfKey(i10)) < 0) {
                return null;
            }
            Drawable s10 = s(((Drawable.ConstantState) this.f28289f.valueAt(indexOfKey)).newDrawable(this.f28285b));
            this.f28290g[i10] = s10;
            this.f28289f.removeAt(indexOfKey);
            if (this.f28289f.size() == 0) {
                this.f28289f = null;
            }
            return s10;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f28287d | this.f28288e;
        }

        public final int h() {
            return this.f28291h;
        }

        public final int i() {
            if (!this.f28296m) {
                d();
            }
            return this.f28298o;
        }

        public final int j() {
            if (!this.f28296m) {
                d();
            }
            return this.f28300q;
        }

        public final int k() {
            if (!this.f28296m) {
                d();
            }
            return this.f28299p;
        }

        public final Rect l() {
            Rect rect = null;
            if (this.f28292i) {
                return null;
            }
            Rect rect2 = this.f28294k;
            if (rect2 != null || this.f28293j) {
                return rect2;
            }
            e();
            Rect rect3 = new Rect();
            int i10 = this.f28291h;
            Drawable[] drawableArr = this.f28290g;
            for (int i11 = 0; i11 < i10; i11++) {
                if (drawableArr[i11].getPadding(rect3)) {
                    if (rect == null) {
                        rect = new Rect(0, 0, 0, 0);
                    }
                    int i12 = rect3.left;
                    if (i12 > rect.left) {
                        rect.left = i12;
                    }
                    int i13 = rect3.top;
                    if (i13 > rect.top) {
                        rect.top = i13;
                    }
                    int i14 = rect3.right;
                    if (i14 > rect.right) {
                        rect.right = i14;
                    }
                    int i15 = rect3.bottom;
                    if (i15 > rect.bottom) {
                        rect.bottom = i15;
                    }
                }
            }
            this.f28293j = true;
            this.f28294k = rect;
            return rect;
        }

        public final int m() {
            if (!this.f28296m) {
                d();
            }
            return this.f28297n;
        }

        public final int n() {
            if (this.f28301r) {
                return this.f28302s;
            }
            e();
            int i10 = this.f28291h;
            Drawable[] drawableArr = this.f28290g;
            int opacity = i10 > 0 ? drawableArr[0].getOpacity() : -2;
            for (int i11 = 1; i11 < i10; i11++) {
                opacity = Drawable.resolveOpacity(opacity, drawableArr[i11].getOpacity());
            }
            this.f28302s = opacity;
            this.f28301r = true;
            return opacity;
        }

        public void o(int i10, int i11) {
            Drawable[] drawableArr = new Drawable[i11];
            Drawable[] drawableArr2 = this.f28290g;
            if (drawableArr2 != null) {
                System.arraycopy(drawableArr2, 0, drawableArr, 0, i10);
            }
            this.f28290g = drawableArr;
        }

        void p() {
            this.f28301r = false;
            this.f28303t = false;
        }

        public final boolean q() {
            return this.f28295l;
        }

        abstract void r();

        public final void t(boolean z10) {
            this.f28295l = z10;
        }

        public final void u(int i10) {
            this.A = i10;
        }

        public final void v(int i10) {
            this.B = i10;
        }

        final boolean w(int i10, int i11) {
            int i12 = this.f28291h;
            Drawable[] drawableArr = this.f28290g;
            boolean z10 = false;
            for (int i13 = 0; i13 < i12; i13++) {
                Drawable drawable = drawableArr[i13];
                if (drawable != null) {
                    boolean m10 = Build.VERSION.SDK_INT >= 23 ? androidx.core.graphics.drawable.a.m(drawable, i10) : false;
                    if (i13 == i11) {
                        z10 = m10;
                    }
                }
            }
            this.f28309z = i10;
            return z10;
        }

        public final void x(boolean z10) {
            this.f28292i = z10;
        }

        final void y(Resources resources) {
            if (resources != null) {
                this.f28285b = resources;
                int f10 = b.f(resources, this.f28286c);
                int i10 = this.f28286c;
                this.f28286c = f10;
                if (i10 != f10) {
                    this.f28296m = false;
                    this.f28293j = false;
                }
            }
        }
    }

    private void d(Drawable drawable) {
        if (this.f28281l == null) {
            this.f28281l = new c();
        }
        drawable.setCallback(this.f28281l.b(drawable.getCallback()));
        try {
            if (this.f28270a.A <= 0 && this.f28275f) {
                drawable.setAlpha(this.f28274e);
            }
            d dVar = this.f28270a;
            if (dVar.E) {
                drawable.setColorFilter(dVar.D);
            } else {
                if (dVar.H) {
                    androidx.core.graphics.drawable.a.o(drawable, dVar.F);
                }
                d dVar2 = this.f28270a;
                if (dVar2.I) {
                    androidx.core.graphics.drawable.a.p(drawable, dVar2.G);
                }
            }
            drawable.setVisible(isVisible(), true);
            drawable.setDither(this.f28270a.f28307x);
            drawable.setState(getState());
            drawable.setLevel(getLevel());
            drawable.setBounds(getBounds());
            if (Build.VERSION.SDK_INT >= 23) {
                androidx.core.graphics.drawable.a.m(drawable, androidx.core.graphics.drawable.a.f(this));
            }
            androidx.core.graphics.drawable.a.j(drawable, this.f28270a.C);
            Rect rect = this.f28271b;
            if (rect != null) {
                androidx.core.graphics.drawable.a.l(drawable, rect.left, rect.top, rect.right, rect.bottom);
            }
            drawable.setCallback(this.f28281l.a());
        } catch (Throwable th) {
            drawable.setCallback(this.f28281l.a());
            throw th;
        }
    }

    private boolean e() {
        return isAutoMirrored() && androidx.core.graphics.drawable.a.f(this) == 1;
    }

    static int f(Resources resources, int i10) {
        if (resources != null) {
            i10 = resources.getDisplayMetrics().densityDpi;
        }
        if (i10 == 0) {
            return 160;
        }
        return i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0066 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void a(boolean z10) {
        boolean z11;
        Drawable drawable;
        boolean z12 = true;
        this.f28275f = true;
        long uptimeMillis = SystemClock.uptimeMillis();
        Drawable drawable2 = this.f28272c;
        if (drawable2 != null) {
            long j10 = this.f28279j;
            if (j10 != 0) {
                if (j10 <= uptimeMillis) {
                    drawable2.setAlpha(this.f28274e);
                } else {
                    drawable2.setAlpha(((255 - (((int) ((j10 - uptimeMillis) * 255)) / this.f28270a.A)) * this.f28274e) / j3.f23711c);
                    z11 = true;
                    drawable = this.f28273d;
                    if (drawable != null) {
                        long j11 = this.f28280k;
                        if (j11 != 0) {
                            if (j11 > uptimeMillis) {
                                drawable.setAlpha(((((int) ((j11 - uptimeMillis) * 255)) / this.f28270a.B) * this.f28274e) / j3.f23711c);
                                if (z10 && z12) {
                                    scheduleSelf(this.f28278i, uptimeMillis + 16);
                                    return;
                                }
                                return;
                            }
                            drawable.setVisible(false, false);
                            this.f28273d = null;
                        }
                        z12 = z11;
                        if (z10) {
                            return;
                        } else {
                            return;
                        }
                    }
                    this.f28280k = 0L;
                    z12 = z11;
                    if (z10) {
                    }
                }
            }
            z11 = false;
            drawable = this.f28273d;
            if (drawable != null) {
            }
            this.f28280k = 0L;
            z12 = z11;
            if (z10) {
            }
        }
        this.f28279j = 0L;
        z11 = false;
        drawable = this.f28273d;
        if (drawable != null) {
        }
        this.f28280k = 0L;
        z12 = z11;
        if (z10) {
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        this.f28270a.b(theme);
    }

    abstract d b();

    int c() {
        return this.f28276g;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        return this.f28270a.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f28272c;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        Drawable drawable2 = this.f28273d;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    boolean g(int i10) {
        Runnable runnable;
        if (i10 == this.f28276g) {
            return false;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        if (this.f28270a.B > 0) {
            Drawable drawable = this.f28273d;
            if (drawable != null) {
                drawable.setVisible(false, false);
            }
            Drawable drawable2 = this.f28272c;
            if (drawable2 != null) {
                this.f28273d = drawable2;
                this.f28280k = this.f28270a.B + uptimeMillis;
            } else {
                this.f28273d = null;
                this.f28280k = 0L;
            }
        } else {
            Drawable drawable3 = this.f28272c;
            if (drawable3 != null) {
                drawable3.setVisible(false, false);
            }
        }
        if (i10 >= 0) {
            d dVar = this.f28270a;
            if (i10 < dVar.f28291h) {
                Drawable g10 = dVar.g(i10);
                this.f28272c = g10;
                this.f28276g = i10;
                if (g10 != null) {
                    int i11 = this.f28270a.A;
                    if (i11 > 0) {
                        this.f28279j = uptimeMillis + i11;
                    }
                    d(g10);
                }
                if (this.f28279j == 0 || this.f28280k != 0) {
                    runnable = this.f28278i;
                    if (runnable != null) {
                        this.f28278i = new a();
                    } else {
                        unscheduleSelf(runnable);
                    }
                    a(true);
                }
                invalidateSelf();
                return true;
            }
        }
        this.f28272c = null;
        this.f28276g = -1;
        if (this.f28279j == 0) {
        }
        runnable = this.f28278i;
        if (runnable != null) {
        }
        a(true);
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f28274e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.f28270a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (!this.f28270a.c()) {
            return null;
        }
        this.f28270a.f28287d = getChangingConfigurations();
        return this.f28270a;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.f28272c;
    }

    @Override // android.graphics.drawable.Drawable
    public void getHotspotBounds(Rect rect) {
        Rect rect2 = this.f28271b;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            super.getHotspotBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.f28270a.q()) {
            return this.f28270a.i();
        }
        Drawable drawable = this.f28272c;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.f28270a.q()) {
            return this.f28270a.m();
        }
        Drawable drawable = this.f28272c;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        if (this.f28270a.q()) {
            return this.f28270a.j();
        }
        Drawable drawable = this.f28272c;
        if (drawable != null) {
            return drawable.getMinimumHeight();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        if (this.f28270a.q()) {
            return this.f28270a.k();
        }
        Drawable drawable = this.f28272c;
        if (drawable != null) {
            return drawable.getMinimumWidth();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f28272c;
        if (drawable == null || !drawable.isVisible()) {
            return -2;
        }
        return this.f28270a.n();
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Drawable drawable = this.f28272c;
        if (drawable != null) {
            C0221b.b(drawable, outline);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        boolean padding;
        Rect l10 = this.f28270a.l();
        if (l10 != null) {
            rect.set(l10);
            padding = (l10.right | ((l10.left | l10.top) | l10.bottom)) != 0;
        } else {
            Drawable drawable = this.f28272c;
            padding = drawable != null ? drawable.getPadding(rect) : super.getPadding(rect);
        }
        if (e()) {
            int i10 = rect.left;
            rect.left = rect.right;
            rect.right = i10;
        }
        return padding;
    }

    void h(d dVar) {
        this.f28270a = dVar;
        int i10 = this.f28276g;
        if (i10 >= 0) {
            Drawable g10 = dVar.g(i10);
            this.f28272c = g10;
            if (g10 != null) {
                d(g10);
            }
        }
        this.f28273d = null;
    }

    final void i(Resources resources) {
        this.f28270a.y(resources);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        d dVar = this.f28270a;
        if (dVar != null) {
            dVar.p();
        }
        if (drawable != this.f28272c || getCallback() == null) {
            return;
        }
        getCallback().invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return this.f28270a.C;
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        boolean z10;
        Drawable drawable = this.f28273d;
        boolean z11 = true;
        if (drawable != null) {
            drawable.jumpToCurrentState();
            this.f28273d = null;
            z10 = true;
        } else {
            z10 = false;
        }
        Drawable drawable2 = this.f28272c;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
            if (this.f28275f) {
                this.f28272c.setAlpha(this.f28274e);
            }
        }
        if (this.f28280k != 0) {
            this.f28280k = 0L;
        } else {
            z11 = z10;
        }
        if (this.f28279j != 0) {
            this.f28279j = 0L;
        } else if (!z11) {
            return;
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f28277h && super.mutate() == this) {
            d b10 = b();
            b10.r();
            h(b10);
            this.f28277h = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f28273d;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.f28272c;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i10) {
        return this.f28270a.w(i10, c());
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i10) {
        Drawable drawable = this.f28273d;
        if (drawable != null) {
            return drawable.setLevel(i10);
        }
        Drawable drawable2 = this.f28272c;
        if (drawable2 != null) {
            return drawable2.setLevel(i10);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j10) {
        if (drawable != this.f28272c || getCallback() == null) {
            return;
        }
        getCallback().scheduleDrawable(this, runnable, j10);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        if (this.f28275f && this.f28274e == i10) {
            return;
        }
        this.f28275f = true;
        this.f28274e = i10;
        Drawable drawable = this.f28272c;
        if (drawable != null) {
            if (this.f28279j == 0) {
                drawable.setAlpha(i10);
            } else {
                a(false);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z10) {
        d dVar = this.f28270a;
        if (dVar.C != z10) {
            dVar.C = z10;
            Drawable drawable = this.f28272c;
            if (drawable != null) {
                androidx.core.graphics.drawable.a.j(drawable, z10);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        d dVar = this.f28270a;
        dVar.E = true;
        if (dVar.D != colorFilter) {
            dVar.D = colorFilter;
            Drawable drawable = this.f28272c;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z10) {
        d dVar = this.f28270a;
        if (dVar.f28307x != z10) {
            dVar.f28307x = z10;
            Drawable drawable = this.f28272c;
            if (drawable != null) {
                drawable.setDither(z10);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f10, float f11) {
        Drawable drawable = this.f28272c;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.k(drawable, f10, f11);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int i10, int i11, int i12, int i13) {
        Rect rect = this.f28271b;
        if (rect == null) {
            this.f28271b = new Rect(i10, i11, i12, i13);
        } else {
            rect.set(i10, i11, i12, i13);
        }
        Drawable drawable = this.f28272c;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.l(drawable, i10, i11, i12, i13);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i10) {
        setTintList(ColorStateList.valueOf(i10));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        d dVar = this.f28270a;
        dVar.H = true;
        if (dVar.F != colorStateList) {
            dVar.F = colorStateList;
            androidx.core.graphics.drawable.a.o(this.f28272c, colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        d dVar = this.f28270a;
        dVar.I = true;
        if (dVar.G != mode) {
            dVar.G = mode;
            androidx.core.graphics.drawable.a.p(this.f28272c, mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z10, boolean z11) {
        boolean visible = super.setVisible(z10, z11);
        Drawable drawable = this.f28273d;
        if (drawable != null) {
            drawable.setVisible(z10, z11);
        }
        Drawable drawable2 = this.f28272c;
        if (drawable2 != null) {
            drawable2.setVisible(z10, z11);
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        if (drawable != this.f28272c || getCallback() == null) {
            return;
        }
        getCallback().unscheduleDrawable(this, runnable);
    }
}
