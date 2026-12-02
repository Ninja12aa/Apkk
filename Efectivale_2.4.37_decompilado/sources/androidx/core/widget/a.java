package androidx.core.widget;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.core.view.ViewCompat;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class a implements View.OnTouchListener {

    /* renamed from: u, reason: collision with root package name */
    private static final int f3091u = ViewConfiguration.getTapTimeout();

    /* renamed from: f, reason: collision with root package name */
    final View f3094f;

    /* renamed from: g, reason: collision with root package name */
    private Runnable f3095g;

    /* renamed from: j, reason: collision with root package name */
    private int f3098j;

    /* renamed from: k, reason: collision with root package name */
    private int f3099k;

    /* renamed from: o, reason: collision with root package name */
    private boolean f3103o;

    /* renamed from: p, reason: collision with root package name */
    boolean f3104p;

    /* renamed from: q, reason: collision with root package name */
    boolean f3105q;

    /* renamed from: r, reason: collision with root package name */
    boolean f3106r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f3107s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f3108t;

    /* renamed from: b, reason: collision with root package name */
    final C0031a f3092b = new C0031a();

    /* renamed from: e, reason: collision with root package name */
    private final Interpolator f3093e = new AccelerateInterpolator();

    /* renamed from: h, reason: collision with root package name */
    private float[] f3096h = {0.0f, 0.0f};

    /* renamed from: i, reason: collision with root package name */
    private float[] f3097i = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* renamed from: l, reason: collision with root package name */
    private float[] f3100l = {0.0f, 0.0f};

    /* renamed from: m, reason: collision with root package name */
    private float[] f3101m = {0.0f, 0.0f};

    /* renamed from: n, reason: collision with root package name */
    private float[] f3102n = {Float.MAX_VALUE, Float.MAX_VALUE};

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: androidx.core.widget.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0031a {

        /* renamed from: a, reason: collision with root package name */
        private int f3109a;

        /* renamed from: b, reason: collision with root package name */
        private int f3110b;

        /* renamed from: c, reason: collision with root package name */
        private float f3111c;

        /* renamed from: d, reason: collision with root package name */
        private float f3112d;

        /* renamed from: j, reason: collision with root package name */
        private float f3118j;

        /* renamed from: k, reason: collision with root package name */
        private int f3119k;

        /* renamed from: e, reason: collision with root package name */
        private long f3113e = Long.MIN_VALUE;

        /* renamed from: i, reason: collision with root package name */
        private long f3117i = -1;

        /* renamed from: f, reason: collision with root package name */
        private long f3114f = 0;

        /* renamed from: g, reason: collision with root package name */
        private int f3115g = 0;

        /* renamed from: h, reason: collision with root package name */
        private int f3116h = 0;

        C0031a() {
        }

        private float e(long j6) {
            long j7 = this.f3113e;
            if (j6 < j7) {
                return 0.0f;
            }
            long j8 = this.f3117i;
            if (j8 >= 0 && j6 >= j8) {
                float f6 = this.f3118j;
                return (1.0f - f6) + (f6 * a.e(((float) (j6 - j8)) / this.f3119k, 0.0f, 1.0f));
            }
            return a.e(((float) (j6 - j7)) / this.f3109a, 0.0f, 1.0f) * 0.5f;
        }

        private float g(float f6) {
            return ((-4.0f) * f6 * f6) + (f6 * 4.0f);
        }

        public void a() {
            if (this.f3114f != 0) {
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                float g6 = g(e(currentAnimationTimeMillis));
                long j6 = currentAnimationTimeMillis - this.f3114f;
                this.f3114f = currentAnimationTimeMillis;
                float f6 = ((float) j6) * g6;
                this.f3115g = (int) (this.f3111c * f6);
                this.f3116h = (int) (f6 * this.f3112d);
                return;
            }
            throw new RuntimeException("Cannot compute scroll delta before calling start()");
        }

        public int b() {
            return this.f3115g;
        }

        public int c() {
            return this.f3116h;
        }

        public int d() {
            float f6 = this.f3111c;
            return (int) (f6 / Math.abs(f6));
        }

        public int f() {
            float f6 = this.f3112d;
            return (int) (f6 / Math.abs(f6));
        }

        public boolean h() {
            if (this.f3117i > 0 && AnimationUtils.currentAnimationTimeMillis() > this.f3117i + this.f3119k) {
                return true;
            }
            return false;
        }

        public void i() {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f3119k = a.f((int) (currentAnimationTimeMillis - this.f3113e), 0, this.f3110b);
            this.f3118j = e(currentAnimationTimeMillis);
            this.f3117i = currentAnimationTimeMillis;
        }

        public void j(int i6) {
            this.f3110b = i6;
        }

        public void k(int i6) {
            this.f3109a = i6;
        }

        public void l(float f6, float f7) {
            this.f3111c = f6;
            this.f3112d = f7;
        }

        public void m() {
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            this.f3113e = currentAnimationTimeMillis;
            this.f3117i = -1L;
            this.f3114f = currentAnimationTimeMillis;
            this.f3118j = 0.5f;
            this.f3115g = 0;
            this.f3116h = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a aVar = a.this;
            if (!aVar.f3106r) {
                return;
            }
            if (aVar.f3104p) {
                aVar.f3104p = false;
                aVar.f3092b.m();
            }
            C0031a c0031a = a.this.f3092b;
            if (!c0031a.h() && a.this.u()) {
                a aVar2 = a.this;
                if (aVar2.f3105q) {
                    aVar2.f3105q = false;
                    aVar2.c();
                }
                c0031a.a();
                a.this.j(c0031a.b(), c0031a.c());
                ViewCompat.h0(a.this.f3094f, this);
                return;
            }
            a.this.f3106r = false;
        }
    }

    public a(View view) {
        this.f3094f = view;
        float f6 = Resources.getSystem().getDisplayMetrics().density;
        float f7 = (int) ((1575.0f * f6) + 0.5f);
        o(f7, f7);
        float f8 = (int) ((f6 * 315.0f) + 0.5f);
        p(f8, f8);
        l(1);
        n(Float.MAX_VALUE, Float.MAX_VALUE);
        s(0.2f, 0.2f);
        t(1.0f, 1.0f);
        k(f3091u);
        r(500);
        q(500);
    }

    private float d(int i6, float f6, float f7, float f8) {
        float h6 = h(this.f3096h[i6], f7, this.f3097i[i6], f6);
        if (h6 == 0.0f) {
            return 0.0f;
        }
        float f9 = this.f3100l[i6];
        float f10 = this.f3101m[i6];
        float f11 = this.f3102n[i6];
        float f12 = f9 * f8;
        if (h6 > 0.0f) {
            return e(h6 * f12, f10, f11);
        }
        return -e((-h6) * f12, f10, f11);
    }

    static float e(float f6, float f7, float f8) {
        if (f6 > f8) {
            return f8;
        }
        if (f6 < f7) {
            return f7;
        }
        return f6;
    }

    static int f(int i6, int i7, int i8) {
        if (i6 > i8) {
            return i8;
        }
        if (i6 < i7) {
            return i7;
        }
        return i6;
    }

    private float g(float f6, float f7) {
        if (f7 == 0.0f) {
            return 0.0f;
        }
        int i6 = this.f3098j;
        if (i6 != 0 && i6 != 1) {
            if (i6 == 2 && f6 < 0.0f) {
                return f6 / (-f7);
            }
        } else if (f6 < f7) {
            if (f6 >= 0.0f) {
                return 1.0f - (f6 / f7);
            }
            if (this.f3106r && i6 == 1) {
                return 1.0f;
            }
        }
        return 0.0f;
    }

    private float h(float f6, float f7, float f8, float f9) {
        float interpolation;
        float e6 = e(f6 * f7, 0.0f, f8);
        float g6 = g(f7 - f9, e6) - g(f9, e6);
        if (g6 < 0.0f) {
            interpolation = -this.f3093e.getInterpolation(-g6);
        } else {
            if (g6 <= 0.0f) {
                return 0.0f;
            }
            interpolation = this.f3093e.getInterpolation(g6);
        }
        return e(interpolation, -1.0f, 1.0f);
    }

    private void i() {
        if (this.f3104p) {
            this.f3106r = false;
        } else {
            this.f3092b.i();
        }
    }

    private void v() {
        int i6;
        if (this.f3095g == null) {
            this.f3095g = new b();
        }
        this.f3106r = true;
        this.f3104p = true;
        if (!this.f3103o && (i6 = this.f3099k) > 0) {
            ViewCompat.i0(this.f3094f, this.f3095g, i6);
        } else {
            this.f3095g.run();
        }
        this.f3103o = true;
    }

    public abstract boolean a(int i6);

    public abstract boolean b(int i6);

    void c() {
        long uptimeMillis = SystemClock.uptimeMillis();
        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
        this.f3094f.onTouchEvent(obtain);
        obtain.recycle();
    }

    public abstract void j(int i6, int i7);

    public a k(int i6) {
        this.f3099k = i6;
        return this;
    }

    public a l(int i6) {
        this.f3098j = i6;
        return this;
    }

    public a m(boolean z6) {
        if (this.f3107s && !z6) {
            i();
        }
        this.f3107s = z6;
        return this;
    }

    public a n(float f6, float f7) {
        float[] fArr = this.f3097i;
        fArr[0] = f6;
        fArr[1] = f7;
        return this;
    }

    public a o(float f6, float f7) {
        float[] fArr = this.f3102n;
        fArr[0] = f6 / 1000.0f;
        fArr[1] = f7 / 1000.0f;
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
        if (!this.f3107s) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                }
            }
            i();
            if (this.f3108t || !this.f3106r) {
                return false;
            }
            return true;
        }
        this.f3105q = true;
        this.f3103o = false;
        this.f3092b.l(d(0, motionEvent.getX(), view.getWidth(), this.f3094f.getWidth()), d(1, motionEvent.getY(), view.getHeight(), this.f3094f.getHeight()));
        if (!this.f3106r && u()) {
            v();
        }
        if (this.f3108t) {
        }
        return false;
    }

    public a p(float f6, float f7) {
        float[] fArr = this.f3101m;
        fArr[0] = f6 / 1000.0f;
        fArr[1] = f7 / 1000.0f;
        return this;
    }

    public a q(int i6) {
        this.f3092b.j(i6);
        return this;
    }

    public a r(int i6) {
        this.f3092b.k(i6);
        return this;
    }

    public a s(float f6, float f7) {
        float[] fArr = this.f3096h;
        fArr[0] = f6;
        fArr[1] = f7;
        return this;
    }

    public a t(float f6, float f7) {
        float[] fArr = this.f3100l;
        fArr[0] = f6 / 1000.0f;
        fArr[1] = f7 / 1000.0f;
        return this;
    }

    boolean u() {
        C0031a c0031a = this.f3092b;
        int f6 = c0031a.f();
        int d6 = c0031a.d();
        if (f6 == 0 || !b(f6)) {
            if (d6 != 0 && a(d6)) {
                return true;
            }
            return false;
        }
        return true;
    }
}
