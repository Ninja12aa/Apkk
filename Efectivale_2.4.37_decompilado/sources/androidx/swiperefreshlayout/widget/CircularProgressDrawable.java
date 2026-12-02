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
import androidx.annotation.RestrictTo;
import androidx.core.util.f;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class CircularProgressDrawable extends Drawable implements Animatable {

    /* renamed from: j, reason: collision with root package name */
    private static final Interpolator f4467j = new LinearInterpolator();

    /* renamed from: k, reason: collision with root package name */
    private static final Interpolator f4468k = new w.b();

    /* renamed from: l, reason: collision with root package name */
    private static final int[] f4469l = {-16777216};

    /* renamed from: b, reason: collision with root package name */
    private final c f4470b;

    /* renamed from: e, reason: collision with root package name */
    private float f4471e;

    /* renamed from: f, reason: collision with root package name */
    private Resources f4472f;

    /* renamed from: g, reason: collision with root package name */
    private Animator f4473g;

    /* renamed from: h, reason: collision with root package name */
    float f4474h;

    /* renamed from: i, reason: collision with root package name */
    boolean f4475i;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes.dex */
    public @interface ProgressDrawableSize {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a implements ValueAnimator.AnimatorUpdateListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f4476a;

        a(c cVar) {
            this.f4476a = cVar;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            CircularProgressDrawable.this.n(floatValue, this.f4476a);
            CircularProgressDrawable.this.b(floatValue, this.f4476a, false);
            CircularProgressDrawable.this.invalidateSelf();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a, reason: collision with root package name */
        final RectF f4480a = new RectF();

        /* renamed from: b, reason: collision with root package name */
        final Paint f4481b;

        /* renamed from: c, reason: collision with root package name */
        final Paint f4482c;

        /* renamed from: d, reason: collision with root package name */
        final Paint f4483d;

        /* renamed from: e, reason: collision with root package name */
        float f4484e;

        /* renamed from: f, reason: collision with root package name */
        float f4485f;

        /* renamed from: g, reason: collision with root package name */
        float f4486g;

        /* renamed from: h, reason: collision with root package name */
        float f4487h;

        /* renamed from: i, reason: collision with root package name */
        int[] f4488i;

        /* renamed from: j, reason: collision with root package name */
        int f4489j;

        /* renamed from: k, reason: collision with root package name */
        float f4490k;

        /* renamed from: l, reason: collision with root package name */
        float f4491l;

        /* renamed from: m, reason: collision with root package name */
        float f4492m;

        /* renamed from: n, reason: collision with root package name */
        boolean f4493n;

        /* renamed from: o, reason: collision with root package name */
        Path f4494o;

        /* renamed from: p, reason: collision with root package name */
        float f4495p;

        /* renamed from: q, reason: collision with root package name */
        float f4496q;

        /* renamed from: r, reason: collision with root package name */
        int f4497r;

        /* renamed from: s, reason: collision with root package name */
        int f4498s;

        /* renamed from: t, reason: collision with root package name */
        int f4499t;

        /* renamed from: u, reason: collision with root package name */
        int f4500u;

        c() {
            Paint paint = new Paint();
            this.f4481b = paint;
            Paint paint2 = new Paint();
            this.f4482c = paint2;
            Paint paint3 = new Paint();
            this.f4483d = paint3;
            this.f4484e = 0.0f;
            this.f4485f = 0.0f;
            this.f4486g = 0.0f;
            this.f4487h = 5.0f;
            this.f4495p = 1.0f;
            this.f4499t = 255;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
            paint3.setColor(0);
        }

        void A() {
            this.f4490k = this.f4484e;
            this.f4491l = this.f4485f;
            this.f4492m = this.f4486g;
        }

        void a(Canvas canvas, Rect rect) {
            RectF rectF = this.f4480a;
            float f6 = this.f4496q;
            float f7 = (this.f4487h / 2.0f) + f6;
            if (f6 <= 0.0f) {
                f7 = (Math.min(rect.width(), rect.height()) / 2.0f) - Math.max((this.f4497r * this.f4495p) / 2.0f, this.f4487h / 2.0f);
            }
            rectF.set(rect.centerX() - f7, rect.centerY() - f7, rect.centerX() + f7, rect.centerY() + f7);
            float f8 = this.f4484e;
            float f9 = this.f4486g;
            float f10 = (f8 + f9) * 360.0f;
            float f11 = ((this.f4485f + f9) * 360.0f) - f10;
            this.f4481b.setColor(this.f4500u);
            this.f4481b.setAlpha(this.f4499t);
            float f12 = this.f4487h / 2.0f;
            rectF.inset(f12, f12);
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, this.f4483d);
            float f13 = -f12;
            rectF.inset(f13, f13);
            canvas.drawArc(rectF, f10, f11, false, this.f4481b);
            b(canvas, f10, f11, rectF);
        }

        void b(Canvas canvas, float f6, float f7, RectF rectF) {
            if (this.f4493n) {
                Path path = this.f4494o;
                if (path == null) {
                    Path path2 = new Path();
                    this.f4494o = path2;
                    path2.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                float min = Math.min(rectF.width(), rectF.height()) / 2.0f;
                float f8 = (this.f4497r * this.f4495p) / 2.0f;
                this.f4494o.moveTo(0.0f, 0.0f);
                this.f4494o.lineTo(this.f4497r * this.f4495p, 0.0f);
                Path path3 = this.f4494o;
                float f9 = this.f4497r;
                float f10 = this.f4495p;
                path3.lineTo((f9 * f10) / 2.0f, this.f4498s * f10);
                this.f4494o.offset((min + rectF.centerX()) - f8, rectF.centerY() + (this.f4487h / 2.0f));
                this.f4494o.close();
                this.f4482c.setColor(this.f4500u);
                this.f4482c.setAlpha(this.f4499t);
                canvas.save();
                canvas.rotate(f6 + f7, rectF.centerX(), rectF.centerY());
                canvas.drawPath(this.f4494o, this.f4482c);
                canvas.restore();
            }
        }

        int c() {
            return this.f4499t;
        }

        float d() {
            return this.f4485f;
        }

        int e() {
            return this.f4488i[f()];
        }

        int f() {
            return (this.f4489j + 1) % this.f4488i.length;
        }

        float g() {
            return this.f4484e;
        }

        int h() {
            return this.f4488i[this.f4489j];
        }

        float i() {
            return this.f4491l;
        }

        float j() {
            return this.f4492m;
        }

        float k() {
            return this.f4490k;
        }

        void l() {
            t(f());
        }

        void m() {
            this.f4490k = 0.0f;
            this.f4491l = 0.0f;
            this.f4492m = 0.0f;
            y(0.0f);
            v(0.0f);
            w(0.0f);
        }

        void n(int i6) {
            this.f4499t = i6;
        }

        void o(float f6, float f7) {
            this.f4497r = (int) f6;
            this.f4498s = (int) f7;
        }

        void p(float f6) {
            if (f6 != this.f4495p) {
                this.f4495p = f6;
            }
        }

        void q(float f6) {
            this.f4496q = f6;
        }

        void r(int i6) {
            this.f4500u = i6;
        }

        void s(ColorFilter colorFilter) {
            this.f4481b.setColorFilter(colorFilter);
        }

        void t(int i6) {
            this.f4489j = i6;
            this.f4500u = this.f4488i[i6];
        }

        void u(int[] iArr) {
            this.f4488i = iArr;
            t(0);
        }

        void v(float f6) {
            this.f4485f = f6;
        }

        void w(float f6) {
            this.f4486g = f6;
        }

        void x(boolean z6) {
            if (this.f4493n != z6) {
                this.f4493n = z6;
            }
        }

        void y(float f6) {
            this.f4484e = f6;
        }

        void z(float f6) {
            this.f4487h = f6;
            this.f4481b.setStrokeWidth(f6);
        }
    }

    public CircularProgressDrawable(Context context) {
        this.f4472f = ((Context) f.f(context)).getResources();
        c cVar = new c();
        this.f4470b = cVar;
        cVar.u(f4469l);
        k(2.5f);
        m();
    }

    private void a(float f6, c cVar) {
        n(f6, cVar);
        float floor = (float) (Math.floor(cVar.j() / 0.8f) + 1.0d);
        cVar.y(cVar.k() + (((cVar.i() - 0.01f) - cVar.k()) * f6));
        cVar.v(cVar.i());
        cVar.w(cVar.j() + ((floor - cVar.j()) * f6));
    }

    private int c(float f6, int i6, int i7) {
        return ((((i6 >> 24) & 255) + ((int) ((((i7 >> 24) & 255) - r0) * f6))) << 24) | ((((i6 >> 16) & 255) + ((int) ((((i7 >> 16) & 255) - r1) * f6))) << 16) | ((((i6 >> 8) & 255) + ((int) ((((i7 >> 8) & 255) - r2) * f6))) << 8) | ((i6 & 255) + ((int) (f6 * ((i7 & 255) - r8))));
    }

    private void h(float f6) {
        this.f4471e = f6;
    }

    private void i(float f6, float f7, float f8, float f9) {
        c cVar = this.f4470b;
        float f10 = this.f4472f.getDisplayMetrics().density;
        cVar.z(f7 * f10);
        cVar.q(f6 * f10);
        cVar.t(0);
        cVar.o(f8 * f10, f9 * f10);
    }

    private void m() {
        c cVar = this.f4470b;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new a(cVar));
        ofFloat.setRepeatCount(-1);
        ofFloat.setRepeatMode(1);
        ofFloat.setInterpolator(f4467j);
        ofFloat.addListener(new b(cVar));
        this.f4473g = ofFloat;
    }

    void b(float f6, c cVar, boolean z6) {
        float interpolation;
        float f7;
        if (this.f4475i) {
            a(f6, cVar);
            return;
        }
        if (f6 == 1.0f && !z6) {
            return;
        }
        float j6 = cVar.j();
        if (f6 < 0.5f) {
            interpolation = cVar.k();
            f7 = (f4468k.getInterpolation(f6 / 0.5f) * 0.79f) + 0.01f + interpolation;
        } else {
            float k6 = cVar.k() + 0.79f;
            interpolation = k6 - (((1.0f - f4468k.getInterpolation((f6 - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
            f7 = k6;
        }
        float f8 = j6 + (0.20999998f * f6);
        float f9 = (f6 + this.f4474h) * 216.0f;
        cVar.y(interpolation);
        cVar.v(f7);
        cVar.w(f8);
        h(f9);
    }

    public void d(boolean z6) {
        this.f4470b.x(z6);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.f4471e, bounds.exactCenterX(), bounds.exactCenterY());
        this.f4470b.a(canvas, bounds);
        canvas.restore();
    }

    public void e(float f6) {
        this.f4470b.p(f6);
        invalidateSelf();
    }

    public void f(int... iArr) {
        this.f4470b.u(iArr);
        this.f4470b.t(0);
        invalidateSelf();
    }

    public void g(float f6) {
        this.f4470b.w(f6);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f4470b.c();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f4473g.isRunning();
    }

    public void j(float f6, float f7) {
        this.f4470b.y(f6);
        this.f4470b.v(f7);
        invalidateSelf();
    }

    public void k(float f6) {
        this.f4470b.z(f6);
        invalidateSelf();
    }

    public void l(int i6) {
        if (i6 == 0) {
            i(11.0f, 3.0f, 12.0f, 6.0f);
        } else {
            i(7.5f, 2.5f, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    void n(float f6, c cVar) {
        if (f6 > 0.75f) {
            cVar.r(c((f6 - 0.75f) / 0.25f, cVar.h(), cVar.e()));
        } else {
            cVar.r(cVar.h());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i6) {
        this.f4470b.n(i6);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f4470b.s(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.f4473g.cancel();
        this.f4470b.A();
        if (this.f4470b.d() != this.f4470b.g()) {
            this.f4475i = true;
            this.f4473g.setDuration(666L);
            this.f4473g.start();
        } else {
            this.f4470b.t(0);
            this.f4470b.m();
            this.f4473g.setDuration(1332L);
            this.f4473g.start();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.f4473g.cancel();
        h(0.0f);
        this.f4470b.x(false);
        this.f4470b.t(0);
        this.f4470b.m();
        invalidateSelf();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class b implements Animator.AnimatorListener {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ c f4478a;

        b(c cVar) {
            this.f4478a = cVar;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            CircularProgressDrawable.this.b(1.0f, this.f4478a, true);
            this.f4478a.A();
            this.f4478a.l();
            CircularProgressDrawable circularProgressDrawable = CircularProgressDrawable.this;
            if (circularProgressDrawable.f4475i) {
                circularProgressDrawable.f4475i = false;
                animator.cancel();
                animator.setDuration(1332L);
                animator.start();
                this.f4478a.x(false);
                return;
            }
            circularProgressDrawable.f4474h += 1.0f;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            CircularProgressDrawable.this.f4474h = 0.0f;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }
    }
}
