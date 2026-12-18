package e;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.SparseArray;

/* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
/* loaded from: classes.dex */
public abstract class b extends Drawable implements Drawable.Callback {

    /* renamed from: b, reason: collision with root package name */
    private d f11643b;

    /* renamed from: e, reason: collision with root package name */
    private Rect f11644e;

    /* renamed from: f, reason: collision with root package name */
    private Drawable f11645f;

    /* renamed from: g, reason: collision with root package name */
    private Drawable f11646g;

    /* renamed from: i, reason: collision with root package name */
    private boolean f11648i;

    /* renamed from: k, reason: collision with root package name */
    private boolean f11650k;

    /* renamed from: l, reason: collision with root package name */
    private Runnable f11651l;

    /* renamed from: m, reason: collision with root package name */
    private long f11652m;

    /* renamed from: n, reason: collision with root package name */
    private long f11653n;

    /* renamed from: o, reason: collision with root package name */
    private c f11654o;

    /* renamed from: h, reason: collision with root package name */
    private int f11647h = 255;

    /* renamed from: j, reason: collision with root package name */
    private int f11649j = -1;

    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.a(true);
            b.this.invalidateSelf();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* renamed from: e.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0132b {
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

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static abstract class d extends Drawable.ConstantState {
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
        final b f11657a;

        /* renamed from: b, reason: collision with root package name */
        Resources f11658b;

        /* renamed from: c, reason: collision with root package name */
        int f11659c;

        /* renamed from: d, reason: collision with root package name */
        int f11660d;

        /* renamed from: e, reason: collision with root package name */
        int f11661e;

        /* renamed from: f, reason: collision with root package name */
        SparseArray f11662f;

        /* renamed from: g, reason: collision with root package name */
        Drawable[] f11663g;

        /* renamed from: h, reason: collision with root package name */
        int f11664h;

        /* renamed from: i, reason: collision with root package name */
        boolean f11665i;

        /* renamed from: j, reason: collision with root package name */
        boolean f11666j;

        /* renamed from: k, reason: collision with root package name */
        Rect f11667k;

        /* renamed from: l, reason: collision with root package name */
        boolean f11668l;

        /* renamed from: m, reason: collision with root package name */
        boolean f11669m;

        /* renamed from: n, reason: collision with root package name */
        int f11670n;

        /* renamed from: o, reason: collision with root package name */
        int f11671o;

        /* renamed from: p, reason: collision with root package name */
        int f11672p;

        /* renamed from: q, reason: collision with root package name */
        int f11673q;

        /* renamed from: r, reason: collision with root package name */
        boolean f11674r;

        /* renamed from: s, reason: collision with root package name */
        int f11675s;

        /* renamed from: t, reason: collision with root package name */
        boolean f11676t;

        /* renamed from: u, reason: collision with root package name */
        boolean f11677u;

        /* renamed from: v, reason: collision with root package name */
        boolean f11678v;

        /* renamed from: w, reason: collision with root package name */
        boolean f11679w;

        /* renamed from: x, reason: collision with root package name */
        boolean f11680x;

        /* renamed from: y, reason: collision with root package name */
        boolean f11681y;

        /* renamed from: z, reason: collision with root package name */
        int f11682z;

        /* JADX INFO: Access modifiers changed from: package-private */
        public d(d dVar, b bVar, Resources resources) {
            Resources resources2;
            int i6;
            this.f11665i = false;
            this.f11668l = false;
            this.f11680x = true;
            this.A = 0;
            this.B = 0;
            this.f11657a = bVar;
            if (resources != null) {
                resources2 = resources;
            } else if (dVar != null) {
                resources2 = dVar.f11658b;
            } else {
                resources2 = null;
            }
            this.f11658b = resources2;
            if (dVar != null) {
                i6 = dVar.f11659c;
            } else {
                i6 = 0;
            }
            int f6 = b.f(resources, i6);
            this.f11659c = f6;
            if (dVar != null) {
                this.f11660d = dVar.f11660d;
                this.f11661e = dVar.f11661e;
                this.f11678v = true;
                this.f11679w = true;
                this.f11665i = dVar.f11665i;
                this.f11668l = dVar.f11668l;
                this.f11680x = dVar.f11680x;
                this.f11681y = dVar.f11681y;
                this.f11682z = dVar.f11682z;
                this.A = dVar.A;
                this.B = dVar.B;
                this.C = dVar.C;
                this.D = dVar.D;
                this.E = dVar.E;
                this.F = dVar.F;
                this.G = dVar.G;
                this.H = dVar.H;
                this.I = dVar.I;
                if (dVar.f11659c == f6) {
                    if (dVar.f11666j) {
                        this.f11667k = dVar.f11667k != null ? new Rect(dVar.f11667k) : null;
                        this.f11666j = true;
                    }
                    if (dVar.f11669m) {
                        this.f11670n = dVar.f11670n;
                        this.f11671o = dVar.f11671o;
                        this.f11672p = dVar.f11672p;
                        this.f11673q = dVar.f11673q;
                        this.f11669m = true;
                    }
                }
                if (dVar.f11674r) {
                    this.f11675s = dVar.f11675s;
                    this.f11674r = true;
                }
                if (dVar.f11676t) {
                    this.f11677u = dVar.f11677u;
                    this.f11676t = true;
                }
                Drawable[] drawableArr = dVar.f11663g;
                this.f11663g = new Drawable[drawableArr.length];
                this.f11664h = dVar.f11664h;
                SparseArray sparseArray = dVar.f11662f;
                if (sparseArray != null) {
                    this.f11662f = sparseArray.clone();
                } else {
                    this.f11662f = new SparseArray(this.f11664h);
                }
                int i7 = this.f11664h;
                for (int i8 = 0; i8 < i7; i8++) {
                    Drawable drawable = drawableArr[i8];
                    if (drawable != null) {
                        Drawable.ConstantState constantState = drawable.getConstantState();
                        if (constantState != null) {
                            this.f11662f.put(i8, constantState);
                        } else {
                            this.f11663g[i8] = drawableArr[i8];
                        }
                    }
                }
                return;
            }
            this.f11663g = new Drawable[10];
            this.f11664h = 0;
        }

        private void e() {
            SparseArray sparseArray = this.f11662f;
            if (sparseArray != null) {
                int size = sparseArray.size();
                for (int i6 = 0; i6 < size; i6++) {
                    this.f11663g[this.f11662f.keyAt(i6)] = s(((Drawable.ConstantState) this.f11662f.valueAt(i6)).newDrawable(this.f11658b));
                }
                this.f11662f = null;
            }
        }

        private Drawable s(Drawable drawable) {
            androidx.core.graphics.drawable.a.m(drawable, this.f11682z);
            Drawable mutate = drawable.mutate();
            mutate.setCallback(this.f11657a);
            return mutate;
        }

        public final int a(Drawable drawable) {
            int i6 = this.f11664h;
            if (i6 >= this.f11663g.length) {
                o(i6, i6 + 10);
            }
            drawable.mutate();
            drawable.setVisible(false, true);
            drawable.setCallback(this.f11657a);
            this.f11663g[i6] = drawable;
            this.f11664h++;
            this.f11661e = drawable.getChangingConfigurations() | this.f11661e;
            p();
            this.f11667k = null;
            this.f11666j = false;
            this.f11669m = false;
            this.f11678v = false;
            return i6;
        }

        final void b(Resources.Theme theme) {
            if (theme != null) {
                e();
                int i6 = this.f11664h;
                Drawable[] drawableArr = this.f11663g;
                for (int i7 = 0; i7 < i6; i7++) {
                    Drawable drawable = drawableArr[i7];
                    if (drawable != null && androidx.core.graphics.drawable.a.b(drawable)) {
                        androidx.core.graphics.drawable.a.a(drawableArr[i7], theme);
                        this.f11661e |= drawableArr[i7].getChangingConfigurations();
                    }
                }
                y(C0132b.c(theme));
            }
        }

        public boolean c() {
            if (this.f11678v) {
                return this.f11679w;
            }
            e();
            this.f11678v = true;
            int i6 = this.f11664h;
            Drawable[] drawableArr = this.f11663g;
            for (int i7 = 0; i7 < i6; i7++) {
                if (drawableArr[i7].getConstantState() == null) {
                    this.f11679w = false;
                    return false;
                }
            }
            this.f11679w = true;
            return true;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            int i6 = this.f11664h;
            Drawable[] drawableArr = this.f11663g;
            for (int i7 = 0; i7 < i6; i7++) {
                Drawable drawable = drawableArr[i7];
                if (drawable != null) {
                    if (androidx.core.graphics.drawable.a.b(drawable)) {
                        return true;
                    }
                } else {
                    Drawable.ConstantState constantState = (Drawable.ConstantState) this.f11662f.get(i7);
                    if (constantState != null && C0132b.a(constantState)) {
                        return true;
                    }
                }
            }
            return false;
        }

        protected void d() {
            this.f11669m = true;
            e();
            int i6 = this.f11664h;
            Drawable[] drawableArr = this.f11663g;
            this.f11671o = -1;
            this.f11670n = -1;
            this.f11673q = 0;
            this.f11672p = 0;
            for (int i7 = 0; i7 < i6; i7++) {
                Drawable drawable = drawableArr[i7];
                int intrinsicWidth = drawable.getIntrinsicWidth();
                if (intrinsicWidth > this.f11670n) {
                    this.f11670n = intrinsicWidth;
                }
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicHeight > this.f11671o) {
                    this.f11671o = intrinsicHeight;
                }
                int minimumWidth = drawable.getMinimumWidth();
                if (minimumWidth > this.f11672p) {
                    this.f11672p = minimumWidth;
                }
                int minimumHeight = drawable.getMinimumHeight();
                if (minimumHeight > this.f11673q) {
                    this.f11673q = minimumHeight;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final int f() {
            return this.f11663g.length;
        }

        public final Drawable g(int i6) {
            int indexOfKey;
            Drawable drawable = this.f11663g[i6];
            if (drawable != null) {
                return drawable;
            }
            SparseArray sparseArray = this.f11662f;
            if (sparseArray == null || (indexOfKey = sparseArray.indexOfKey(i6)) < 0) {
                return null;
            }
            Drawable s6 = s(((Drawable.ConstantState) this.f11662f.valueAt(indexOfKey)).newDrawable(this.f11658b));
            this.f11663g[i6] = s6;
            this.f11662f.removeAt(indexOfKey);
            if (this.f11662f.size() == 0) {
                this.f11662f = null;
            }
            return s6;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f11660d | this.f11661e;
        }

        public final int h() {
            return this.f11664h;
        }

        public final int i() {
            if (!this.f11669m) {
                d();
            }
            return this.f11671o;
        }

        public final int j() {
            if (!this.f11669m) {
                d();
            }
            return this.f11673q;
        }

        public final int k() {
            if (!this.f11669m) {
                d();
            }
            return this.f11672p;
        }

        public final Rect l() {
            Rect rect = null;
            if (this.f11665i) {
                return null;
            }
            Rect rect2 = this.f11667k;
            if (rect2 == null && !this.f11666j) {
                e();
                Rect rect3 = new Rect();
                int i6 = this.f11664h;
                Drawable[] drawableArr = this.f11663g;
                for (int i7 = 0; i7 < i6; i7++) {
                    if (drawableArr[i7].getPadding(rect3)) {
                        if (rect == null) {
                            rect = new Rect(0, 0, 0, 0);
                        }
                        int i8 = rect3.left;
                        if (i8 > rect.left) {
                            rect.left = i8;
                        }
                        int i9 = rect3.top;
                        if (i9 > rect.top) {
                            rect.top = i9;
                        }
                        int i10 = rect3.right;
                        if (i10 > rect.right) {
                            rect.right = i10;
                        }
                        int i11 = rect3.bottom;
                        if (i11 > rect.bottom) {
                            rect.bottom = i11;
                        }
                    }
                }
                this.f11666j = true;
                this.f11667k = rect;
                return rect;
            }
            return rect2;
        }

        public final int m() {
            if (!this.f11669m) {
                d();
            }
            return this.f11670n;
        }

        public final int n() {
            int i6;
            if (this.f11674r) {
                return this.f11675s;
            }
            e();
            int i7 = this.f11664h;
            Drawable[] drawableArr = this.f11663g;
            if (i7 > 0) {
                i6 = drawableArr[0].getOpacity();
            } else {
                i6 = -2;
            }
            for (int i8 = 1; i8 < i7; i8++) {
                i6 = Drawable.resolveOpacity(i6, drawableArr[i8].getOpacity());
            }
            this.f11675s = i6;
            this.f11674r = true;
            return i6;
        }

        public void o(int i6, int i7) {
            Drawable[] drawableArr = new Drawable[i7];
            Drawable[] drawableArr2 = this.f11663g;
            if (drawableArr2 != null) {
                System.arraycopy(drawableArr2, 0, drawableArr, 0, i6);
            }
            this.f11663g = drawableArr;
        }

        void p() {
            this.f11674r = false;
            this.f11676t = false;
        }

        public final boolean q() {
            return this.f11668l;
        }

        abstract void r();

        public final void t(boolean z6) {
            this.f11668l = z6;
        }

        public final void u(int i6) {
            this.A = i6;
        }

        public final void v(int i6) {
            this.B = i6;
        }

        final boolean w(int i6, int i7) {
            int i8 = this.f11664h;
            Drawable[] drawableArr = this.f11663g;
            boolean z6 = false;
            for (int i9 = 0; i9 < i8; i9++) {
                Drawable drawable = drawableArr[i9];
                if (drawable != null) {
                    boolean m6 = androidx.core.graphics.drawable.a.m(drawable, i6);
                    if (i9 == i7) {
                        z6 = m6;
                    }
                }
            }
            this.f11682z = i6;
            return z6;
        }

        public final void x(boolean z6) {
            this.f11665i = z6;
        }

        final void y(Resources resources) {
            if (resources != null) {
                this.f11658b = resources;
                int f6 = b.f(resources, this.f11659c);
                int i6 = this.f11659c;
                this.f11659c = f6;
                if (i6 != f6) {
                    this.f11669m = false;
                    this.f11666j = false;
                }
            }
        }
    }

    private void d(Drawable drawable) {
        if (this.f11654o == null) {
            this.f11654o = new c();
        }
        drawable.setCallback(this.f11654o.b(drawable.getCallback()));
        try {
            if (this.f11643b.A <= 0 && this.f11648i) {
                drawable.setAlpha(this.f11647h);
            }
            d dVar = this.f11643b;
            if (dVar.E) {
                drawable.setColorFilter(dVar.D);
            } else {
                if (dVar.H) {
                    androidx.core.graphics.drawable.a.o(drawable, dVar.F);
                }
                d dVar2 = this.f11643b;
                if (dVar2.I) {
                    androidx.core.graphics.drawable.a.p(drawable, dVar2.G);
                }
            }
            drawable.setVisible(isVisible(), true);
            drawable.setDither(this.f11643b.f11680x);
            drawable.setState(getState());
            drawable.setLevel(getLevel());
            drawable.setBounds(getBounds());
            androidx.core.graphics.drawable.a.m(drawable, androidx.core.graphics.drawable.a.f(this));
            androidx.core.graphics.drawable.a.j(drawable, this.f11643b.C);
            Rect rect = this.f11644e;
            if (rect != null) {
                androidx.core.graphics.drawable.a.l(drawable, rect.left, rect.top, rect.right, rect.bottom);
            }
            drawable.setCallback(this.f11654o.a());
        } catch (Throwable th) {
            drawable.setCallback(this.f11654o.a());
            throw th;
        }
    }

    private boolean e() {
        if (isAutoMirrored() && androidx.core.graphics.drawable.a.f(this) == 1) {
            return true;
        }
        return false;
    }

    static int f(Resources resources, int i6) {
        if (resources != null) {
            i6 = resources.getDisplayMetrics().densityDpi;
        }
        if (i6 == 0) {
            return 160;
        }
        return i6;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0066 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void a(boolean z6) {
        boolean z7;
        Drawable drawable;
        boolean z8 = true;
        this.f11648i = true;
        long uptimeMillis = SystemClock.uptimeMillis();
        Drawable drawable2 = this.f11645f;
        if (drawable2 != null) {
            long j6 = this.f11652m;
            if (j6 != 0) {
                if (j6 <= uptimeMillis) {
                    drawable2.setAlpha(this.f11647h);
                    this.f11652m = 0L;
                } else {
                    drawable2.setAlpha(((255 - (((int) ((j6 - uptimeMillis) * 255)) / this.f11643b.A)) * this.f11647h) / 255);
                    z7 = true;
                    drawable = this.f11646g;
                    if (drawable == null) {
                        long j7 = this.f11653n;
                        if (j7 != 0) {
                            if (j7 <= uptimeMillis) {
                                drawable.setVisible(false, false);
                                this.f11646g = null;
                                this.f11653n = 0L;
                            } else {
                                drawable.setAlpha(((((int) ((j7 - uptimeMillis) * 255)) / this.f11643b.B) * this.f11647h) / 255);
                                if (z6 && z8) {
                                    scheduleSelf(this.f11651l, uptimeMillis + 16);
                                    return;
                                }
                                return;
                            }
                        }
                    } else {
                        this.f11653n = 0L;
                    }
                    z8 = z7;
                    if (z6) {
                        return;
                    } else {
                        return;
                    }
                }
            }
        } else {
            this.f11652m = 0L;
        }
        z7 = false;
        drawable = this.f11646g;
        if (drawable == null) {
        }
        z8 = z7;
        if (z6) {
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        this.f11643b.b(theme);
    }

    abstract d b();

    /* JADX INFO: Access modifiers changed from: package-private */
    public int c() {
        return this.f11649j;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        return this.f11643b.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f11645f;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        Drawable drawable2 = this.f11646g;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean g(int i6) {
        Runnable runnable;
        if (i6 == this.f11649j) {
            return false;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        if (this.f11643b.B > 0) {
            Drawable drawable = this.f11646g;
            if (drawable != null) {
                drawable.setVisible(false, false);
            }
            Drawable drawable2 = this.f11645f;
            if (drawable2 != null) {
                this.f11646g = drawable2;
                this.f11653n = this.f11643b.B + uptimeMillis;
            } else {
                this.f11646g = null;
                this.f11653n = 0L;
            }
        } else {
            Drawable drawable3 = this.f11645f;
            if (drawable3 != null) {
                drawable3.setVisible(false, false);
            }
        }
        if (i6 >= 0) {
            d dVar = this.f11643b;
            if (i6 < dVar.f11664h) {
                Drawable g6 = dVar.g(i6);
                this.f11645f = g6;
                this.f11649j = i6;
                if (g6 != null) {
                    int i7 = this.f11643b.A;
                    if (i7 > 0) {
                        this.f11652m = uptimeMillis + i7;
                    }
                    d(g6);
                }
                if (this.f11652m == 0 || this.f11653n != 0) {
                    runnable = this.f11651l;
                    if (runnable != null) {
                        this.f11651l = new a();
                    } else {
                        unscheduleSelf(runnable);
                    }
                    a(true);
                }
                invalidateSelf();
                return true;
            }
        }
        this.f11645f = null;
        this.f11649j = -1;
        if (this.f11652m == 0) {
        }
        runnable = this.f11651l;
        if (runnable != null) {
        }
        a(true);
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f11647h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.f11643b.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f11643b.c()) {
            this.f11643b.f11660d = getChangingConfigurations();
            return this.f11643b;
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.f11645f;
    }

    @Override // android.graphics.drawable.Drawable
    public void getHotspotBounds(Rect rect) {
        Rect rect2 = this.f11644e;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            super.getHotspotBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.f11643b.q()) {
            return this.f11643b.i();
        }
        Drawable drawable = this.f11645f;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.f11643b.q()) {
            return this.f11643b.m();
        }
        Drawable drawable = this.f11645f;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        if (this.f11643b.q()) {
            return this.f11643b.j();
        }
        Drawable drawable = this.f11645f;
        if (drawable != null) {
            return drawable.getMinimumHeight();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        if (this.f11643b.q()) {
            return this.f11643b.k();
        }
        Drawable drawable = this.f11645f;
        if (drawable != null) {
            return drawable.getMinimumWidth();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f11645f;
        if (drawable != null && drawable.isVisible()) {
            return this.f11643b.n();
        }
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Drawable drawable = this.f11645f;
        if (drawable != null) {
            C0132b.b(drawable, outline);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        boolean padding;
        Rect l6 = this.f11643b.l();
        if (l6 != null) {
            rect.set(l6);
            if ((l6.right | l6.left | l6.top | l6.bottom) != 0) {
                padding = true;
            } else {
                padding = false;
            }
        } else {
            Drawable drawable = this.f11645f;
            if (drawable != null) {
                padding = drawable.getPadding(rect);
            } else {
                padding = super.getPadding(rect);
            }
        }
        if (e()) {
            int i6 = rect.left;
            rect.left = rect.right;
            rect.right = i6;
        }
        return padding;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void h(d dVar) {
        this.f11643b = dVar;
        int i6 = this.f11649j;
        if (i6 >= 0) {
            Drawable g6 = dVar.g(i6);
            this.f11645f = g6;
            if (g6 != null) {
                d(g6);
            }
        }
        this.f11646g = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void i(Resources resources) {
        this.f11643b.y(resources);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        d dVar = this.f11643b;
        if (dVar != null) {
            dVar.p();
        }
        if (drawable == this.f11645f && getCallback() != null) {
            getCallback().invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return this.f11643b.C;
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        boolean z6;
        Drawable drawable = this.f11646g;
        boolean z7 = true;
        if (drawable != null) {
            drawable.jumpToCurrentState();
            this.f11646g = null;
            z6 = true;
        } else {
            z6 = false;
        }
        Drawable drawable2 = this.f11645f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
            if (this.f11648i) {
                this.f11645f.setAlpha(this.f11647h);
            }
        }
        if (this.f11653n != 0) {
            this.f11653n = 0L;
            z6 = true;
        }
        if (this.f11652m != 0) {
            this.f11652m = 0L;
        } else {
            z7 = z6;
        }
        if (z7) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f11650k && super.mutate() == this) {
            d b7 = b();
            b7.r();
            h(b7);
            this.f11650k = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f11646g;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.f11645f;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i6) {
        return this.f11643b.w(i6, c());
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i6) {
        Drawable drawable = this.f11646g;
        if (drawable != null) {
            return drawable.setLevel(i6);
        }
        Drawable drawable2 = this.f11645f;
        if (drawable2 != null) {
            return drawable2.setLevel(i6);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j6) {
        if (drawable == this.f11645f && getCallback() != null) {
            getCallback().scheduleDrawable(this, runnable, j6);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i6) {
        if (!this.f11648i || this.f11647h != i6) {
            this.f11648i = true;
            this.f11647h = i6;
            Drawable drawable = this.f11645f;
            if (drawable != null) {
                if (this.f11652m == 0) {
                    drawable.setAlpha(i6);
                } else {
                    a(false);
                }
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z6) {
        d dVar = this.f11643b;
        if (dVar.C != z6) {
            dVar.C = z6;
            Drawable drawable = this.f11645f;
            if (drawable != null) {
                androidx.core.graphics.drawable.a.j(drawable, z6);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        d dVar = this.f11643b;
        dVar.E = true;
        if (dVar.D != colorFilter) {
            dVar.D = colorFilter;
            Drawable drawable = this.f11645f;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z6) {
        d dVar = this.f11643b;
        if (dVar.f11680x != z6) {
            dVar.f11680x = z6;
            Drawable drawable = this.f11645f;
            if (drawable != null) {
                drawable.setDither(z6);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f6, float f7) {
        Drawable drawable = this.f11645f;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.k(drawable, f6, f7);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int i6, int i7, int i8, int i9) {
        Rect rect = this.f11644e;
        if (rect == null) {
            this.f11644e = new Rect(i6, i7, i8, i9);
        } else {
            rect.set(i6, i7, i8, i9);
        }
        Drawable drawable = this.f11645f;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.l(drawable, i6, i7, i8, i9);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int i6) {
        setTintList(ColorStateList.valueOf(i6));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        d dVar = this.f11643b;
        dVar.H = true;
        if (dVar.F != colorStateList) {
            dVar.F = colorStateList;
            androidx.core.graphics.drawable.a.o(this.f11645f, colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        d dVar = this.f11643b;
        dVar.I = true;
        if (dVar.G != mode) {
            dVar.G = mode;
            androidx.core.graphics.drawable.a.p(this.f11645f, mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z6, boolean z7) {
        boolean visible = super.setVisible(z6, z7);
        Drawable drawable = this.f11646g;
        if (drawable != null) {
            drawable.setVisible(z6, z7);
        }
        Drawable drawable2 = this.f11645f;
        if (drawable2 != null) {
            drawable2.setVisible(z6, z7);
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        if (drawable == this.f11645f && getCallback() != null) {
            getCallback().unscheduleDrawable(this, runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-859d84faaa3514b8cf1e1489871f37366a24b9ff03bc16cd7f9ec80d873fee4f */
    /* loaded from: classes.dex */
    public static class c implements Drawable.Callback {

        /* renamed from: b, reason: collision with root package name */
        private Drawable.Callback f11656b;

        c() {
        }

        public Drawable.Callback a() {
            Drawable.Callback callback = this.f11656b;
            this.f11656b = null;
            return callback;
        }

        public c b(Drawable.Callback callback) {
            this.f11656b = callback;
            return this;
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j6) {
            Drawable.Callback callback = this.f11656b;
            if (callback != null) {
                callback.scheduleDrawable(drawable, runnable, j6);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            Drawable.Callback callback = this.f11656b;
            if (callback != null) {
                callback.unscheduleDrawable(drawable, runnable);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
        }
    }
}
