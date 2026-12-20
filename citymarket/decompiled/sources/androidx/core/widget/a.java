package androidx.core.widget;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.core.view.k0;

/* loaded from: classes.dex */
public abstract class a implements View.OnTouchListener {

    /* renamed from: r, reason: collision with root package name */
    private static final int f3175r = ViewConfiguration.getTapTimeout();

    /* renamed from: c, reason: collision with root package name */
    final View f3178c;

    /* renamed from: d, reason: collision with root package name */
    private Runnable f3179d;

    /* renamed from: g, reason: collision with root package name */
    private int f3182g;

    /* renamed from: h, reason: collision with root package name */
    private int f3183h;

    /* renamed from: l, reason: collision with root package name */
    private boolean f3187l;

    /* renamed from: m, reason: collision with root package name */
    boolean f3188m;

    /* renamed from: n, reason: collision with root package name */
    boolean f3189n;

    /* renamed from: o, reason: collision with root package name */
    boolean f3190o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f3191p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f3192q;

    /* renamed from: a, reason: collision with root package name */
    final C0042a f3176a = new C0042a();

    /* renamed from: b, reason: collision with root package name */
    private final Interpolator f3177b = new AccelerateInterpolator();

    /* renamed from: e, reason: collision with root package name */
    private float[] f3180e = {0.0f, 0.0f};

    /* renamed from: f, reason: collision with root package name */
    private float[] f3181f = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* renamed from: i, reason: collision with root package name */
    private float[] f3184i = {0.0f, 0.0f};

    /* renamed from: j, reason: collision with root package name */
    private float[] f3185j = {0.0f, 0.0f};

    /* renamed from: k, reason: collision with root package name */
    private float[] f3186k = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* renamed from: androidx.core.widget.a$a, reason: collision with other inner class name */
    private static class C0042a {

        /* renamed from: a, reason: collision with root package name */
        private int f3193a;

        /* renamed from: b, reason: collision with root package name */
        private int f3194b;

        /* renamed from: c, reason: collision with root package name */
        private float f3195c;

        /* renamed from: d, reason: collision with root package name */
        private float f3196d;

        /* renamed from: j, reason: collision with root package name */
        private float f3202j;

        /* renamed from: k, reason: collision with root package name */
        private int f3203k;

        /* renamed from: e, reason: collision with root package name */
        private long f3197e = Long.MIN_VALUE;

        /* renamed from: i, reason: collision with root package name */
        private long f3201i = -1;

        /* renamed from: f, reason: collision with root package name */
        private long f3198f = 0;

        /* renamed from: g, reason: collision with root package name */
        private int f3199g = 0;

        /* renamed from: h, reason: collision with root package name */
        private int f3200h = 0;

        C0042a() {
        }

        private float e(long j10) {
            if (j10 < this.f3197e) {
                return 0.0f;
            }
            long j11 = this.f3201i;
            if (j11 < 0 || j10 < j11) {
                return a.e((j10 - r0) / this.f3193a, 0.0f, 1.0f) * 0.5f;
            }
            float f10 = this.f3202j;
            return (1.0f - f10) + (f10 * a.e((j10 - j11) / this.f3203k, 0.0f, 1.0f));
        }

        private float g(float f10) {
            return ((-4.0f) * f10 * f10) + (f10 * 4.0f);
        }

        public void a() {
            if (this.f3198f == 0) {
                throw new RuntimeException("Cannot compute scroll delta before calling start()");
            }
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            float g10 = g(e(currentAnimationTimeMillis));
            long j10 = currentAnimationTimeMillis - this.f3198f;
            this.f3198f = currentAnimationTimeMillis;
            float f10 = j10 * g10;
            this.f3199g = (int) (this.f3195c * f10);
            this.f3200h = (int) (f10 * this.f3196d);
        }

        public int b() {
            return this.f3199g;
        }

        public int c() {
            return this.f3200h;
        }

        public int d() {
            float f10 = this.f3195c;
            return (int) (f10 / Math.abs(f10));
        }

        public int f() {
            float f10 = this.f3196d;
            return (int) (f10 / Math.abs(f10));
        }

        public boolean h() {
            return this.f3201i > 0 && AnimationUtils.currentAnimationTimeMillis() > this.f3201i + ((long) this.f3203k);
        }

        public void i() {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f3203k = a.f((int) (currentAnimationTimeMillis - this.f3197e), 0, this.f3194b);
            this.f3202j = e(currentAnimationTimeMillis);
            this.f3201i = currentAnimationTimeMillis;
        }

        public void j(int i10) {
            this.f3194b = i10;
        }

        public void k(int i10) {
            this.f3193a = i10;
        }

        public void l(float f10, float f11) {
            this.f3195c = f10;
            this.f3196d = f11;
        }

        public void m() {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f3197e = currentAnimationTimeMillis;
            this.f3201i = -1L;
            this.f3198f = currentAnimationTimeMillis;
            this.f3202j = 0.5f;
            this.f3199g = 0;
            this.f3200h = 0;
        }
    }

    private class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = a.this;
            if (aVar.f3190o) {
                if (aVar.f3188m) {
                    aVar.f3188m = false;
                    aVar.f3176a.m();
                }
                C0042a c0042a = a.this.f3176a;
                if (c0042a.h() || !a.this.u()) {
                    a.this.f3190o = false;
                    return;
                }
                a aVar2 = a.this;
                if (aVar2.f3189n) {
                    aVar2.f3189n = false;
                    aVar2.c();
                }
                c0042a.a();
                a.this.j(c0042a.b(), c0042a.c());
                k0.k0(a.this.f3178c, this);
            }
        }
    }

    public a(View view) {
        this.f3178c = view;
        float f10 = Resources.getSystem().getDisplayMetrics().density;
        float f11 = (int) ((1575.0f * f10) + 0.5f);
        o(f11, f11);
        float f12 = (int) ((f10 * 315.0f) + 0.5f);
        p(f12, f12);
        l(1);
        n(Float.MAX_VALUE, Float.MAX_VALUE);
        s(0.2f, 0.2f);
        t(1.0f, 1.0f);
        k(f3175r);
        r(500);
        q(500);
    }

    private float d(int i10, float f10, float f11, float f12) {
        float h10 = h(this.f3180e[i10], f11, this.f3181f[i10], f10);
        if (h10 == 0.0f) {
            return 0.0f;
        }
        float f13 = this.f3184i[i10];
        float f14 = this.f3185j[i10];
        float f15 = this.f3186k[i10];
        float f16 = f13 * f12;
        return h10 > 0.0f ? e(h10 * f16, f14, f15) : -e((-h10) * f16, f14, f15);
    }

    static float e(float f10, float f11, float f12) {
        return f10 > f12 ? f12 : f10 < f11 ? f11 : f10;
    }

    static int f(int i10, int i11, int i12) {
        return i10 > i12 ? i12 : i10 < i11 ? i11 : i10;
    }

    private float g(float f10, float f11) {
        if (f11 == 0.0f) {
            return 0.0f;
        }
        int i10 = this.f3182g;
        if (i10 == 0 || i10 == 1) {
            if (f10 < f11) {
                if (f10 >= 0.0f) {
                    return 1.0f - (f10 / f11);
                }
                if (this.f3190o && i10 == 1) {
                    return 1.0f;
                }
            }
        } else if (i10 == 2 && f10 < 0.0f) {
            return f10 / (-f11);
        }
        return 0.0f;
    }

    private float h(float f10, float f11, float f12, float f13) {
        float interpolation;
        float e10 = e(f10 * f11, 0.0f, f12);
        float g10 = g(f11 - f13, e10) - g(f13, e10);
        if (g10 < 0.0f) {
            interpolation = -this.f3177b.getInterpolation(-g10);
        } else {
            if (g10 <= 0.0f) {
                return 0.0f;
            }
            interpolation = this.f3177b.getInterpolation(g10);
        }
        return e(interpolation, -1.0f, 1.0f);
    }

    private void i() {
        if (this.f3188m) {
            this.f3190o = false;
        } else {
            this.f3176a.i();
        }
    }

    private void v() {
        int i10;
        if (this.f3179d == null) {
            this.f3179d = new b();
        }
        this.f3190o = true;
        this.f3188m = true;
        if (this.f3187l || (i10 = this.f3183h) <= 0) {
            this.f3179d.run();
        } else {
            k0.l0(this.f3178c, this.f3179d, i10);
        }
        this.f3187l = true;
    }

    public abstract boolean a(int i10);

    public abstract boolean b(int i10);

    void c() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        this.f3178c.onTouchEvent(obtain);
        obtain.recycle();
    }

    public abstract void j(int i10, int i11);

    public a k(int i10) {
        this.f3183h = i10;
        return this;
    }

    public a l(int i10) {
        this.f3182g = i10;
        return this;
    }

    public a m(boolean z10) {
        if (this.f3191p && !z10) {
            i();
        }
        this.f3191p = z10;
        return this;
    }

    public a n(float f10, float f11) {
        float[] fArr = this.f3181f;
        fArr[0] = f10;
        fArr[1] = f11;
        return this;
    }

    public a o(float f10, float f11) {
        float[] fArr = this.f3186k;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0013, code lost:
    
        if (r0 != 3) goto L20;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.f3191p) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                }
            }
            i();
            return this.f3192q && this.f3190o;
        }
        this.f3189n = true;
        this.f3187l = false;
        this.f3176a.l(d(0, motionEvent.getX(), view.getWidth(), this.f3178c.getWidth()), d(1, motionEvent.getY(), view.getHeight(), this.f3178c.getHeight()));
        if (!this.f3190o && u()) {
            v();
        }
        if (this.f3192q) {
            return false;
        }
    }

    public a p(float f10, float f11) {
        float[] fArr = this.f3185j;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    public a q(int i10) {
        this.f3176a.j(i10);
        return this;
    }

    public a r(int i10) {
        this.f3176a.k(i10);
        return this;
    }

    public a s(float f10, float f11) {
        float[] fArr = this.f3180e;
        fArr[0] = f10;
        fArr[1] = f11;
        return this;
    }

    public a t(float f10, float f11) {
        float[] fArr = this.f3184i;
        fArr[0] = f10 / 1000.0f;
        fArr[1] = f11 / 1000.0f;
        return this;
    }

    boolean u() {
        C0042a c0042a = this.f3176a;
        int f10 = c0042a.f();
        int d10 = c0042a.d();
        return (f10 != 0 && b(f10)) || (d10 != 0 && a(d10));
    }
}
