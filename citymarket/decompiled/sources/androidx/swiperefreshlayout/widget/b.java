package androidx.swiperefreshlayout.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.core.util.h;
import com.medallia.digital.mobilesdk.j3;

/* loaded from: classes.dex */
public class b extends Drawable implements Animatable {

    /* renamed from: g, reason: collision with root package name */
    private static final Interpolator f4588g = new LinearInterpolator();

    /* renamed from: h, reason: collision with root package name */
    private static final Interpolator f4589h = new g0.b();

    /* renamed from: i, reason: collision with root package name */
    private static final int[] f4590i = {-16777216};

    /* renamed from: a, reason: collision with root package name */
    private final c f4591a;

    /* renamed from: b, reason: collision with root package name */
    private float f4592b;

    /* renamed from: c, reason: collision with root package name */
    private Resources f4593c;

    /* renamed from: d, reason: collision with root package name */
    private Animator f4594d;

    /* renamed from: e, reason: collision with root package name */
    float f4595e;

    /* renamed from: f, reason: collision with root package name */
    boolean f4596f;

    class a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f4597a;

        a(c cVar) {
            this.f4597a = cVar;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            b.this.n(floatValue, this.f4597a);
            b.this.b(floatValue, this.f4597a, false);
            b.this.invalidateSelf();
        }
    }

    /* renamed from: androidx.swiperefreshlayout.widget.b$b, reason: collision with other inner class name */
    class C0077b implements Animator.AnimatorListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f4599a;

        C0077b(c cVar) {
            this.f4599a = cVar;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            b.this.b(1.0f, this.f4599a, true);
            this.f4599a.A();
            this.f4599a.l();
            b bVar = b.this;
            if (!bVar.f4596f) {
                bVar.f4595e += 1.0f;
                return;
            }
            bVar.f4596f = false;
            animator.cancel();
            animator.setDuration(1332L);
            animator.start();
            this.f4599a.x(false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            b.this.f4595e = 0.0f;
        }
    }

    private static class c {

        /* renamed from: a, reason: collision with root package name */
        final RectF f4601a = new RectF();

        /* renamed from: b, reason: collision with root package name */
        final Paint f4602b;

        /* renamed from: c, reason: collision with root package name */
        final Paint f4603c;

        /* renamed from: d, reason: collision with root package name */
        final Paint f4604d;

        /* renamed from: e, reason: collision with root package name */
        float f4605e;

        /* renamed from: f, reason: collision with root package name */
        float f4606f;

        /* renamed from: g, reason: collision with root package name */
        float f4607g;

        /* renamed from: h, reason: collision with root package name */
        float f4608h;

        /* renamed from: i, reason: collision with root package name */
        int[] f4609i;

        /* renamed from: j, reason: collision with root package name */
        int f4610j;

        /* renamed from: k, reason: collision with root package name */
        float f4611k;

        /* renamed from: l, reason: collision with root package name */
        float f4612l;

        /* renamed from: m, reason: collision with root package name */
        float f4613m;

        /* renamed from: n, reason: collision with root package name */
        boolean f4614n;

        /* renamed from: o, reason: collision with root package name */
        Path f4615o;

        /* renamed from: p, reason: collision with root package name */
        float f4616p;

        /* renamed from: q, reason: collision with root package name */
        float f4617q;

        /* renamed from: r, reason: collision with root package name */
        int f4618r;

        /* renamed from: s, reason: collision with root package name */
        int f4619s;

        /* renamed from: t, reason: collision with root package name */
        int f4620t;

        /* renamed from: u, reason: collision with root package name */
        int f4621u;

        c() {
            Paint paint = new Paint();
            this.f4602b = paint;
            Paint paint2 = new Paint();
            this.f4603c = paint2;
            Paint paint3 = new Paint();
            this.f4604d = paint3;
            this.f4605e = 0.0f;
            this.f4606f = 0.0f;
            this.f4607g = 0.0f;
            this.f4608h = 5.0f;
            this.f4616p = 1.0f;
            this.f4620t = j3.f23711c;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
            paint3.setColor(0);
        }

        void A() {
            this.f4611k = this.f4605e;
            this.f4612l = this.f4606f;
            this.f4613m = this.f4607g;
        }

        void a(Canvas canvas, Rect rect) {
            RectF rectF = this.f4601a;
            float f10 = this.f4617q;
            float f11 = (this.f4608h / 2.0f) + f10;
            if (f10 <= 0.0f) {
                f11 = (Math.min(rect.width(), rect.height()) / 2.0f) - Math.max((this.f4618r * this.f4616p) / 2.0f, this.f4608h / 2.0f);
            }
            rectF.set(rect.centerX() - f11, rect.centerY() - f11, rect.centerX() + f11, rect.centerY() + f11);
            float f12 = this.f4605e;
            float f13 = this.f4607g;
            float f14 = (f12 + f13) * 360.0f;
            float f15 = ((this.f4606f + f13) * 360.0f) - f14;
            this.f4602b.setColor(this.f4621u);
            this.f4602b.setAlpha(this.f4620t);
            float f16 = this.f4608h / 2.0f;
            rectF.inset(f16, f16);
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, this.f4604d);
            float f17 = -f16;
            rectF.inset(f17, f17);
            canvas.drawArc(rectF, f14, f15, false, this.f4602b);
            b(canvas, f14, f15, rectF);
        }

        void b(Canvas canvas, float f10, float f11, RectF rectF) {
            if (this.f4614n) {
                Path path = this.f4615o;
                if (path == null) {
                    Path path2 = new Path();
                    this.f4615o = path2;
                    path2.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                float min = Math.min(rectF.width(), rectF.height()) / 2.0f;
                float f12 = (this.f4618r * this.f4616p) / 2.0f;
                this.f4615o.moveTo(0.0f, 0.0f);
                this.f4615o.lineTo(this.f4618r * this.f4616p, 0.0f);
                Path path3 = this.f4615o;
                float f13 = this.f4618r;
                float f14 = this.f4616p;
                path3.lineTo((f13 * f14) / 2.0f, this.f4619s * f14);
                this.f4615o.offset((min + rectF.centerX()) - f12, rectF.centerY() + (this.f4608h / 2.0f));
                this.f4615o.close();
                this.f4603c.setColor(this.f4621u);
                this.f4603c.setAlpha(this.f4620t);
                canvas.save();
                canvas.rotate(f10 + f11, rectF.centerX(), rectF.centerY());
                canvas.drawPath(this.f4615o, this.f4603c);
                canvas.restore();
            }
        }

        int c() {
            return this.f4620t;
        }

        float d() {
            return this.f4606f;
        }

        int e() {
            return this.f4609i[f()];
        }

        int f() {
            return (this.f4610j + 1) % this.f4609i.length;
        }

        float g() {
            return this.f4605e;
        }

        int h() {
            return this.f4609i[this.f4610j];
        }

        float i() {
            return this.f4612l;
        }

        float j() {
            return this.f4613m;
        }

        float k() {
            return this.f4611k;
        }

        void l() {
            t(f());
        }

        void m() {
            this.f4611k = 0.0f;
            this.f4612l = 0.0f;
            this.f4613m = 0.0f;
            y(0.0f);
            v(0.0f);
            w(0.0f);
        }

        void n(int i10) {
            this.f4620t = i10;
        }

        void o(float f10, float f11) {
            this.f4618r = (int) f10;
            this.f4619s = (int) f11;
        }

        void p(float f10) {
            if (f10 != this.f4616p) {
                this.f4616p = f10;
            }
        }

        void q(float f10) {
            this.f4617q = f10;
        }

        void r(int i10) {
            this.f4621u = i10;
        }

        void s(ColorFilter colorFilter) {
            this.f4602b.setColorFilter(colorFilter);
        }

        void t(int i10) {
            this.f4610j = i10;
            this.f4621u = this.f4609i[i10];
        }

        void u(int[] iArr) {
            this.f4609i = iArr;
            t(0);
        }

        void v(float f10) {
            this.f4606f = f10;
        }

        void w(float f10) {
            this.f4607g = f10;
        }

        void x(boolean z10) {
            if (this.f4614n != z10) {
                this.f4614n = z10;
            }
        }

        void y(float f10) {
            this.f4605e = f10;
        }

        void z(float f10) {
            this.f4608h = f10;
            this.f4602b.setStrokeWidth(f10);
        }
    }

    public b(Context context) {
        this.f4593c = ((Context) h.g(context)).getResources();
        c cVar = new c();
        this.f4591a = cVar;
        cVar.u(f4590i);
        k(2.5f);
        m();
    }

    private void a(float f10, c cVar) {
        n(f10, cVar);
        float floor = (float) (Math.floor(cVar.j() / 0.8f) + 1.0d);
        cVar.y(cVar.k() + (((cVar.i() - 0.01f) - cVar.k()) * f10));
        cVar.v(cVar.i());
        cVar.w(cVar.j() + ((floor - cVar.j()) * f10));
    }

    private int c(float f10, int i10, int i11) {
        return ((((i10 >> 24) & j3.f23711c) + ((int) ((((i11 >> 24) & j3.f23711c) - r0) * f10))) << 24) | ((((i10 >> 16) & j3.f23711c) + ((int) ((((i11 >> 16) & j3.f23711c) - r1) * f10))) << 16) | ((((i10 >> 8) & j3.f23711c) + ((int) ((((i11 >> 8) & j3.f23711c) - r2) * f10))) << 8) | ((i10 & j3.f23711c) + ((int) (f10 * ((i11 & j3.f23711c) - r8))));
    }

    private void h(float f10) {
        this.f4592b = f10;
    }

    private void i(float f10, float f11, float f12, float f13) {
        c cVar = this.f4591a;
        float f14 = this.f4593c.getDisplayMetrics().density;
        cVar.z(f11 * f14);
        cVar.q(f10 * f14);
        cVar.t(0);
        cVar.o(f12 * f14, f13 * f14);
    }

    private void m() {
        c cVar = this.f4591a;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new a(cVar));
        ofFloat.setRepeatCount(-1);
        ofFloat.setRepeatMode(1);
        ofFloat.setInterpolator(f4588g);
        ofFloat.addListener(new C0077b(cVar));
        this.f4594d = ofFloat;
    }

    void b(float f10, c cVar, boolean z10) {
        float interpolation;
        float f11;
        if (this.f4596f) {
            a(f10, cVar);
            return;
        }
        if (f10 != 1.0f || z10) {
            float j10 = cVar.j();
            if (f10 < 0.5f) {
                interpolation = cVar.k();
                f11 = (f4589h.getInterpolation(f10 / 0.5f) * 0.79f) + 0.01f + interpolation;
            } else {
                float k10 = cVar.k() + 0.79f;
                interpolation = k10 - (((1.0f - f4589h.getInterpolation((f10 - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                f11 = k10;
            }
            float f12 = j10 + (0.20999998f * f10);
            float f13 = (f10 + this.f4595e) * 216.0f;
            cVar.y(interpolation);
            cVar.v(f11);
            cVar.w(f12);
            h(f13);
        }
    }

    public void d(boolean z10) {
        this.f4591a.x(z10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.f4592b, bounds.exactCenterX(), bounds.exactCenterY());
        this.f4591a.a(canvas, bounds);
        canvas.restore();
    }

    public void e(float f10) {
        this.f4591a.p(f10);
        invalidateSelf();
    }

    public void f(int... iArr) {
        this.f4591a.u(iArr);
        this.f4591a.t(0);
        invalidateSelf();
    }

    public void g(float f10) {
        this.f4591a.w(f10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f4591a.c();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f4594d.isRunning();
    }

    public void j(float f10, float f11) {
        this.f4591a.y(f10);
        this.f4591a.v(f11);
        invalidateSelf();
    }

    public void k(float f10) {
        this.f4591a.z(f10);
        invalidateSelf();
    }

    public void l(int i10) {
        float f10;
        float f11;
        float f12;
        float f13;
        if (i10 == 0) {
            f10 = 12.0f;
            f11 = 6.0f;
            f12 = 11.0f;
            f13 = 3.0f;
        } else {
            f10 = 10.0f;
            f11 = 5.0f;
            f12 = 7.5f;
            f13 = 2.5f;
        }
        i(f12, f13, f10, f11);
        invalidateSelf();
    }

    void n(float f10, c cVar) {
        cVar.r(f10 > 0.75f ? c((f10 - 0.75f) / 0.25f, cVar.h(), cVar.e()) : cVar.h());
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.f4591a.n(i10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f4591a.s(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        Animator animator;
        long j10;
        this.f4594d.cancel();
        this.f4591a.A();
        if (this.f4591a.d() != this.f4591a.g()) {
            this.f4596f = true;
            animator = this.f4594d;
            j10 = 666;
        } else {
            this.f4591a.t(0);
            this.f4591a.m();
            animator = this.f4594d;
            j10 = 1332;
        }
        animator.setDuration(j10);
        this.f4594d.start();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f4594d.cancel();
        h(0.0f);
        this.f4591a.x(false);
        this.f4591a.t(0);
        this.f4591a.m();
        invalidateSelf();
    }
}
