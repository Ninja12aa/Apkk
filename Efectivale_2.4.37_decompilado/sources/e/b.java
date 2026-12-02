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

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class b extends Drawable implements Drawable.Callback {

    /* renamed from: b, reason: collision with root package name */
    private d f11646b;

    /* renamed from: e, reason: collision with root package name */
    private Rect f11647e;

    /* renamed from: f, reason: collision with root package name */
    private Drawable f11648f;

    /* renamed from: g, reason: collision with root package name */
    private Drawable f11649g;

    /* renamed from: i, reason: collision with root package name */
    private boolean f11651i;

    /* renamed from: k, reason: collision with root package name */
    private boolean f11653k;

    /* renamed from: l, reason: collision with root package name */
    private Runnable f11654l;

    /* renamed from: m, reason: collision with root package name */
    private long f11655m;

    /* renamed from: n, reason: collision with root package name */
    private long f11656n;

    /* renamed from: o, reason: collision with root package name */
    private c f11657o;

    /* renamed from: h, reason: collision with root package name */
    private int f11650h = 255;

    /* renamed from: j, reason: collision with root package name */
    private int f11652j = -1;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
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
        final b f11660a;

        /* renamed from: b, reason: collision with root package name */
        Resources f11661b;

        /* renamed from: c, reason: collision with root package name */
        int f11662c;

        /* renamed from: d, reason: collision with root package name */
        int f11663d;

        /* renamed from: e, reason: collision with root package name */
        int f11664e;

        /* renamed from: f, reason: collision with root package name */
        SparseArray f11665f;

        /* renamed from: g, reason: collision with root package name */
        Drawable[] f11666g;

        /* renamed from: h, reason: collision with root package name */
        int f11667h;

        /* renamed from: i, reason: collision with root package name */
        boolean f11668i;

        /* renamed from: j, reason: collision with root package name */
        boolean f11669j;

        /* renamed from: k, reason: collision with root package name */
        Rect f11670k;

        /* renamed from: l, reason: collision with root package name */
        boolean f11671l;

        /* renamed from: m, reason: collision with root package name */
        boolean f11672m;

        /* renamed from: n, reason: collision with root package name */
        int f11673n;

        /* renamed from: o, reason: collision with root package name */
        int f11674o;

        /* renamed from: p, reason: collision with root package name */
        int f11675p;

        /* renamed from: q, reason: collision with root package name */
        int f11676q;

        /* renamed from: r, reason: collision with root package name */
        boolean f11677r;

        /* renamed from: s, reason: collision with root package name */
        int f11678s;

        /* renamed from: t, reason: collision with root package name */
        boolean f11679t;

        /* renamed from: u, reason: collision with root package name */
        boolean f11680u;

        /* renamed from: v, reason: collision with root package name */
        boolean f11681v;

        /* renamed from: w, reason: collision with root package name */
        boolean f11682w;

        /* renamed from: x, reason: collision with root package name */
        boolean f11683x;

        /* renamed from: y, reason: collision with root package name */
        boolean f11684y;

        /* renamed from: z, reason: collision with root package name */
        int f11685z;

        /* JADX INFO: Access modifiers changed from: package-private */
        public d(d dVar, b bVar, Resources resources) {
            Resources resources2;
            int i6;
            this.f11668i = false;
            this.f11671l = false;
            this.f11683x = true;
            this.A = 0;
            this.B = 0;
            this.f11660a = bVar;
            if (resources != null) {
                resources2 = resources;
            } else if (dVar != null) {
                resources2 = dVar.f11661b;
            } else {
                resources2 = null;
            }
            this.f11661b = resources2;
            if (dVar != null) {
                i6 = dVar.f11662c;
            } else {
                i6 = 0;
            }
            int f6 = b.f(resources, i6);
            this.f11662c = f6;
            if (dVar != null) {
                this.f11663d = dVar.f11663d;
                this.f11664e = dVar.f11664e;
                this.f11681v = true;
                this.f11682w = true;
                this.f11668i = dVar.f11668i;
                this.f11671l = dVar.f11671l;
                this.f11683x = dVar.f11683x;
                this.f11684y = dVar.f11684y;
                this.f11685z = dVar.f11685z;
                this.A = dVar.A;
                this.B = dVar.B;
                this.C = dVar.C;
                this.D = dVar.D;
                this.E = dVar.E;
                this.F = dVar.F;
                this.G = dVar.G;
                this.H = dVar.H;
                this.I = dVar.I;
                if (dVar.f11662c == f6) {
                    if (dVar.f11669j) {
                        this.f11670k = dVar.f11670k != null ? new Rect(dVar.f11670k) : null;
                        this.f11669j = true;
                    }
                    if (dVar.f11672m) {
                        this.f11673n = dVar.f11673n;
                        this.f11674o = dVar.f11674o;
                        this.f11675p = dVar.f11675p;
                        this.f11676q = dVar.f11676q;
                        this.f11672m = true;
                    }
                }
                if (dVar.f11677r) {
                    this.f11678s = dVar.f11678s;
                    this.f11677r = true;
                }
                if (dVar.f11679t) {
                    this.f11680u = dVar.f11680u;
                    this.f11679t = true;
                }
                Drawable[] drawableArr = dVar.f11666g;
                this.f11666g = new Drawable[drawableArr.length];
                this.f11667h = dVar.f11667h;
                SparseArray sparseArray = dVar.f11665f;
                if (sparseArray != null) {
                    this.f11665f = sparseArray.clone();
                } else {
                    this.f11665f = new SparseArray(this.f11667h);
                }
                int i7 = this.f11667h;
                for (int i8 = 0; i8 < i7; i8++) {
                    Drawable drawable = drawableArr[i8];
                    if (drawable != null) {
                        Drawable.ConstantState constantState = drawable.getConstantState();
                        if (constantState != null) {
                            this.f11665f.put(i8, constantState);
                        } else {
                            this.f11666g[i8] = drawableArr[i8];
                        }
                    }
                }
                return;
            }
            this.f11666g = new Drawable[10];
            this.f11667h = 0;
        }

        private void e() {
            SparseArray sparseArray = this.f11665f;
            if (sparseArray != null) {
                int size = sparseArray.size();
                for (int i6 = 0; i6 < size; i6++) {
                    this.f11666g[this.f11665f.keyAt(i6)] = s(((Drawable.ConstantState) this.f11665f.valueAt(i6)).newDrawable(this.f11661b));
                }
                this.f11665f = null;
            }
        }

        private Drawable s(Drawable drawable) {
            androidx.core.graphics.drawable.a.m(drawable, this.f11685z);
            Drawable mutate = drawable.mutate();
            mutate.setCallback(this.f11660a);
            return mutate;
        }

        public final int a(Drawable drawable) {
            int i6 = this.f11667h;
            if (i6 >= this.f11666g.length) {
                o(i6, i6 + 10);
            }
            drawable.mutate();
            drawable.setVisible(false, true);
            drawable.setCallback(this.f11660a);
            this.f11666g[i6] = drawable;
            this.f11667h++;
            this.f11664e = drawable.getChangingConfigurations() | this.f11664e;
            p();
            this.f11670k = null;
            this.f11669j = false;
            this.f11672m = false;
            this.f11681v = false;
            return i6;
        }

        final void b(Resources.Theme theme) {
            if (theme != null) {
                e();
                int i6 = this.f11667h;
                Drawable[] drawableArr = this.f11666g;
                for (int i7 = 0; i7 < i6; i7++) {
                    Drawable drawable = drawableArr[i7];
                    if (drawable != null && androidx.core.graphics.drawable.a.b(drawable)) {
                        androidx.core.graphics.drawable.a.a(drawableArr[i7], theme);
                        this.f11664e |= drawableArr[i7].getChangingConfigurations();
                    }
                }
                y(C0132b.c(theme));
            }
        }

        public boolean c() {
            if (this.f11681v) {
                return this.f11682w;
            }
            e();
            this.f11681v = true;
            int i6 = this.f11667h;
            Drawable[] drawableArr = this.f11666g;
            for (int i7 = 0; i7 < i6; i7++) {
                if (drawableArr[i7].getConstantState() == null) {
                    this.f11682w = false;
                    return false;
                }
            }
            this.f11682w = true;
            return true;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            int i6 = this.f11667h;
            Drawable[] drawableArr = this.f11666g;
            for (int i7 = 0; i7 < i6; i7++) {
                Drawable drawable = drawableArr[i7];
                if (drawable != null) {
                    if (androidx.core.graphics.drawable.a.b(drawable)) {
                        return true;
                    }
                } else {
                    Drawable.ConstantState constantState = (Drawable.ConstantState) this.f11665f.get(i7);
                    if (constantState != null && C0132b.a(constantState)) {
                        return true;
                    }
                }
            }
            return false;
        }

        protected void d() {
            this.f11672m = true;
            e();
            int i6 = this.f11667h;
            Drawable[] drawableArr = this.f11666g;
            this.f11674o = -1;
            this.f11673n = -1;
            this.f11676q = 0;
            this.f11675p = 0;
            for (int i7 = 0; i7 < i6; i7++) {
                Drawable drawable = drawableArr[i7];
                int intrinsicWidth = drawable.getIntrinsicWidth();
                if (intrinsicWidth > this.f11673n) {
                    this.f11673n = intrinsicWidth;
                }
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicHeight > this.f11674o) {
                    this.f11674o = intrinsicHeight;
                }
                int minimumWidth = drawable.getMinimumWidth();
                if (minimumWidth > this.f11675p) {
                    this.f11675p = minimumWidth;
                }
                int minimumHeight = drawable.getMinimumHeight();
                if (minimumHeight > this.f11676q) {
                    this.f11676q = minimumHeight;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final int f() {
            return this.f11666g.length;
        }

        public final Drawable g(int i6) {
            int indexOfKey;
            Drawable drawable = this.f11666g[i6];
            if (drawable != null) {
                return drawable;
            }
            SparseArray sparseArray = this.f11665f;
            if (sparseArray == null || (indexOfKey = sparseArray.indexOfKey(i6)) < 0) {
                return null;
            }
            Drawable s6 = s(((Drawable.ConstantState) this.f11665f.valueAt(indexOfKey)).newDrawable(this.f11661b));
            this.f11666g[i6] = s6;
            this.f11665f.removeAt(indexOfKey);
            if (this.f11665f.size() == 0) {
                this.f11665f = null;
            }
            return s6;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f11663d | this.f11664e;
        }

        public final int h() {
            return this.f11667h;
        }

        public final int i() {
            if (!this.f11672m) {
                d();
            }
            return this.f11674o;
        }

        public final int j() {
            if (!this.f11672m) {
                d();
            }
            return this.f11676q;
        }

        public final int k() {
            if (!this.f11672m) {
                d();
            }
            return this.f11675p;
        }

        public final Rect l() {
            Rect rect = null;
            if (this.f11668i) {
                return null;
            }
            Rect rect2 = this.f11670k;
            if (rect2 == null && !this.f11669j) {
                e();
                Rect rect3 = new Rect();
                int i6 = this.f11667h;
                Drawable[] drawableArr = this.f11666g;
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
                this.f11669j = true;
                this.f11670k = rect;
                return rect;
            }
            return rect2;
        }

        public final int m() {
            if (!this.f11672m) {
                d();
            }
            return this.f11673n;
        }

        public final int n() {
            int i6;
            if (this.f11677r) {
                return this.f11678s;
            }
            e();
            int i7 = this.f11667h;
            Drawable[] drawableArr = this.f11666g;
            if (i7 > 0) {
                i6 = drawableArr[0].getOpacity();
            } else {
                i6 = -2;
            }
            for (int i8 = 1; i8 < i7; i8++) {
                i6 = Drawable.resolveOpacity(i6, drawableArr[i8].getOpacity());
            }
            this.f11678s = i6;
            this.f11677r = true;
            return i6;
        }

        public void o(int i6, int i7) {
            Drawable[] drawableArr = new Drawable[i7];
            Drawable[] drawableArr2 = this.f11666g;
            if (drawableArr2 != null) {
                System.arraycopy(drawableArr2, 0, drawableArr, 0, i6);
            }
            this.f11666g = drawableArr;
        }

        void p() {
            this.f11677r = false;
            this.f11679t = false;
        }

        public final boolean q() {
            return this.f11671l;
        }

        abstract void r();

        public final void t(boolean z6) {
            this.f11671l = z6;
        }

        public final void u(int i6) {
            this.A = i6;
        }

        public final void v(int i6) {
            this.B = i6;
        }

        final boolean w(int i6, int i7) {
            int i8 = this.f11667h;
            Drawable[] drawableArr = this.f11666g;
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
            this.f11685z = i6;
            return z6;
        }

        public final void x(boolean z6) {
            this.f11668i = z6;
        }

        final void y(Resources resources) {
            if (resources != null) {
                this.f11661b = resources;
                int f6 = b.f(resources, this.f11662c);
                int i6 = this.f11662c;
                this.f11662c = f6;
                if (i6 != f6) {
                    this.f11672m = false;
                    this.f11669j = false;
                }
            }
        }
    }

    private void d(Drawable drawable) {
        if (this.f11657o == null) {
            this.f11657o = new c();
        }
        drawable.setCallback(this.f11657o.b(drawable.getCallback()));
        try {
            if (this.f11646b.A <= 0 && this.f11651i) {
                drawable.setAlpha(this.f11650h);
            }
            d dVar = this.f11646b;
            if (dVar.E) {
                drawable.setColorFilter(dVar.D);
            } else {
                if (dVar.H) {
                    androidx.core.graphics.drawable.a.o(drawable, dVar.F);
                }
                d dVar2 = this.f11646b;
                if (dVar2.I) {
                    androidx.core.graphics.drawable.a.p(drawable, dVar2.G);
                }
            }
            drawable.setVisible(isVisible(), true);
            drawable.setDither(this.f11646b.f11683x);
            drawable.setState(getState());
            drawable.setLevel(getLevel());
            drawable.setBounds(getBounds());
            androidx.core.graphics.drawable.a.m(drawable, androidx.core.graphics.drawable.a.f(this));
            androidx.core.graphics.drawable.a.j(drawable, this.f11646b.C);
            Rect rect = this.f11647e;
            if (rect != null) {
                androidx.core.graphics.drawable.a.l(drawable, rect.left, rect.top, rect.right, rect.bottom);
            }
            drawable.setCallback(this.f11657o.a());
        } catch (Throwable th) {
            drawable.setCallback(this.f11657o.a());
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
        this.f11651i = true;
        long uptimeMillis = SystemClock.uptimeMillis();
        Drawable drawable2 = this.f11648f;
        if (drawable2 != null) {
            long j6 = this.f11655m;
            if (j6 != 0) {
                if (j6 <= uptimeMillis) {
                    drawable2.setAlpha(this.f11650h);
                    this.f11655m = 0L;
                } else {
                    drawable2.setAlpha(((255 - (((int) ((j6 - uptimeMillis) * 255)) / this.f11646b.A)) * this.f11650h) / 255);
                    z7 = true;
                    drawable = this.f11649g;
                    if (drawable == null) {
                        long j7 = this.f11656n;
                        if (j7 != 0) {
                            if (j7 <= uptimeMillis) {
                                drawable.setVisible(false, false);
                                this.f11649g = null;
                                this.f11656n = 0L;
                            } else {
                                drawable.setAlpha(((((int) ((j7 - uptimeMillis) * 255)) / this.f11646b.B) * this.f11650h) / 255);
                                if (z6 && z8) {
                                    scheduleSelf(this.f11654l, uptimeMillis + 16);
                                    return;
                                }
                                return;
                            }
                        }
                    } else {
                        this.f11656n = 0L;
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
            this.f11655m = 0L;
        }
        z7 = false;
        drawable = this.f11649g;
        if (drawable == null) {
        }
        z8 = z7;
        if (z6) {
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        this.f11646b.b(theme);
    }

    abstract d b();

    /* JADX INFO: Access modifiers changed from: package-private */
    public int c() {
        return this.f11652j;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        return this.f11646b.canApplyTheme();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f11648f;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        Drawable drawable2 = this.f11649g;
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
        if (i6 == this.f11652j) {
            return false;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        if (this.f11646b.B > 0) {
            Drawable drawable = this.f11649g;
            if (drawable != null) {
                drawable.setVisible(false, false);
            }
            Drawable drawable2 = this.f11648f;
            if (drawable2 != null) {
                this.f11649g = drawable2;
                this.f11656n = this.f11646b.B + uptimeMillis;
            } else {
                this.f11649g = null;
                this.f11656n = 0L;
            }
        } else {
            Drawable drawable3 = this.f11648f;
            if (drawable3 != null) {
                drawable3.setVisible(false, false);
            }
        }
        if (i6 >= 0) {
            d dVar = this.f11646b;
            if (i6 < dVar.f11667h) {
                Drawable g6 = dVar.g(i6);
                this.f11648f = g6;
                this.f11652j = i6;
                if (g6 != null) {
                    int i7 = this.f11646b.A;
                    if (i7 > 0) {
                        this.f11655m = uptimeMillis + i7;
                    }
                    d(g6);
                }
                if (this.f11655m == 0 || this.f11656n != 0) {
                    runnable = this.f11654l;
                    if (runnable != null) {
                        this.f11654l = new a();
                    } else {
                        unscheduleSelf(runnable);
                    }
                    a(true);
                }
                invalidateSelf();
                return true;
            }
        }
        this.f11648f = null;
        this.f11652j = -1;
        if (this.f11655m == 0) {
        }
        runnable = this.f11654l;
        if (runnable != null) {
        }
        a(true);
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f11650h;
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.f11646b.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f11646b.c()) {
            this.f11646b.f11663d = getChangingConfigurations();
            return this.f11646b;
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.f11648f;
    }

    @Override // android.graphics.drawable.Drawable
    public void getHotspotBounds(Rect rect) {
        Rect rect2 = this.f11647e;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            super.getHotspotBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.f11646b.q()) {
            return this.f11646b.i();
        }
        Drawable drawable = this.f11648f;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.f11646b.q()) {
            return this.f11646b.m();
        }
        Drawable drawable = this.f11648f;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        if (this.f11646b.q()) {
            return this.f11646b.j();
        }
        Drawable drawable = this.f11648f;
        if (drawable != null) {
            return drawable.getMinimumHeight();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        if (this.f11646b.q()) {
            return this.f11646b.k();
        }
        Drawable drawable = this.f11648f;
        if (drawable != null) {
            return drawable.getMinimumWidth();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f11648f;
        if (drawable != null && drawable.isVisible()) {
            return this.f11646b.n();
        }
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Drawable drawable = this.f11648f;
        if (drawable != null) {
            C0132b.b(drawable, outline);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        boolean padding;
        Rect l6 = this.f11646b.l();
        if (l6 != null) {
            rect.set(l6);
            if ((l6.right | l6.left | l6.top | l6.bottom) != 0) {
                padding = true;
            } else {
                padding = false;
            }
        } else {
            Drawable drawable = this.f11648f;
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
        this.f11646b = dVar;
        int i6 = this.f11652j;
        if (i6 >= 0) {
            Drawable g6 = dVar.g(i6);
            this.f11648f = g6;
            if (g6 != null) {
                d(g6);
            }
        }
        this.f11649g = null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void i(Resources resources) {
        this.f11646b.y(resources);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        d dVar = this.f11646b;
        if (dVar != null) {
            dVar.p();
        }
        if (drawable == this.f11648f && getCallback() != null) {
            getCallback().invalidateDrawable(this);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return this.f11646b.C;
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        boolean z6;
        Drawable drawable = this.f11649g;
        boolean z7 = true;
        if (drawable != null) {
            drawable.jumpToCurrentState();
            this.f11649g = null;
            z6 = true;
        } else {
            z6 = false;
        }
        Drawable drawable2 = this.f11648f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
            if (this.f11651i) {
                this.f11648f.setAlpha(this.f11650h);
            }
        }
        if (this.f11656n != 0) {
            this.f11656n = 0L;
            z6 = true;
        }
        if (this.f11655m != 0) {
            this.f11655m = 0L;
        } else {
            z7 = z6;
        }
        if (z7) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f11653k && super.mutate() == this) {
            d b7 = b();
            b7.r();
            h(b7);
            this.f11653k = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect rect) {
        Drawable drawable = this.f11649g;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.f11648f;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i6) {
        return this.f11646b.w(i6, c());
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int i6) {
        Drawable drawable = this.f11649g;
        if (drawable != null) {
            return drawable.setLevel(i6);
        }
        Drawable drawable2 = this.f11648f;
        if (drawable2 != null) {
            return drawable2.setLevel(i6);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j6) {
        if (drawable == this.f11648f && getCallback() != null) {
            getCallback().scheduleDrawable(this, runnable, j6);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i6) {
        if (!this.f11651i || this.f11650h != i6) {
            this.f11651i = true;
            this.f11650h = i6;
            Drawable drawable = this.f11648f;
            if (drawable != null) {
                if (this.f11655m == 0) {
                    drawable.setAlpha(i6);
                } else {
                    a(false);
                }
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z6) {
        d dVar = this.f11646b;
        if (dVar.C != z6) {
            dVar.C = z6;
            Drawable drawable = this.f11648f;
            if (drawable != null) {
                androidx.core.graphics.drawable.a.j(drawable, z6);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        d dVar = this.f11646b;
        dVar.E = true;
        if (dVar.D != colorFilter) {
            dVar.D = colorFilter;
            Drawable drawable = this.f11648f;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z6) {
        d dVar = this.f11646b;
        if (dVar.f11683x != z6) {
            dVar.f11683x = z6;
            Drawable drawable = this.f11648f;
            if (drawable != null) {
                drawable.setDither(z6);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f6, float f7) {
        Drawable drawable = this.f11648f;
        if (drawable != null) {
            androidx.core.graphics.drawable.a.k(drawable, f6, f7);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int i6, int i7, int i8, int i9) {
        Rect rect = this.f11647e;
        if (rect == null) {
            this.f11647e = new Rect(i6, i7, i8, i9);
        } else {
            rect.set(i6, i7, i8, i9);
        }
        Drawable drawable = this.f11648f;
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
        d dVar = this.f11646b;
        dVar.H = true;
        if (dVar.F != colorStateList) {
            dVar.F = colorStateList;
            androidx.core.graphics.drawable.a.o(this.f11648f, colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        d dVar = this.f11646b;
        dVar.I = true;
        if (dVar.G != mode) {
            dVar.G = mode;
            androidx.core.graphics.drawable.a.p(this.f11648f, mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z6, boolean z7) {
        boolean visible = super.setVisible(z6, z7);
        Drawable drawable = this.f11649g;
        if (drawable != null) {
            drawable.setVisible(z6, z7);
        }
        Drawable drawable2 = this.f11648f;
        if (drawable2 != null) {
            drawable2.setVisible(z6, z7);
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        if (drawable == this.f11648f && getCallback() != null) {
            getCallback().unscheduleDrawable(this, runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class c implements Drawable.Callback {

        /* renamed from: b, reason: collision with root package name */
        private Drawable.Callback f11659b;

        c() {
        }

        public Drawable.Callback a() {
            Drawable.Callback callback = this.f11659b;
            this.f11659b = null;
            return callback;
        }

        public c b(Drawable.Callback callback) {
            this.f11659b = callback;
            return this;
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j6) {
            Drawable.Callback callback = this.f11659b;
            if (callback != null) {
                callback.scheduleDrawable(drawable, runnable, j6);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            Drawable.Callback callback = this.f11659b;
            if (callback != null) {
                callback.unscheduleDrawable(drawable, runnable);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
        }
    }
}
