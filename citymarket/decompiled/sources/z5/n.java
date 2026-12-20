package z5;

import android.animation.ValueAnimator;
import android.os.Handler;
import android.os.Looper;
import android.view.animation.LinearInterpolator;
import u3.g0;
import z5.n;

/* loaded from: classes.dex */
public abstract class n {

    /* renamed from: a, reason: collision with root package name */
    private final Object f36839a;

    /* renamed from: b, reason: collision with root package name */
    private i4.m f36840b;

    /* renamed from: c, reason: collision with root package name */
    private i4.m f36841c;

    /* renamed from: d, reason: collision with root package name */
    private Handler f36842d;

    /* renamed from: e, reason: collision with root package name */
    private ValueAnimator f36843e;

    /* renamed from: f, reason: collision with root package name */
    private int f36844f;

    /* renamed from: g, reason: collision with root package name */
    private int f36845g;

    /* renamed from: h, reason: collision with root package name */
    private final Runnable f36846h = new a();

    /* renamed from: i, reason: collision with root package name */
    private final Runnable f36847i = new Runnable() { // from class: z5.l
        @Override // java.lang.Runnable
        public final void run() {
            n.o(n.this);
        }
    };

    public static final class a implements Runnable {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(n nVar, ValueAnimator valueAnimator) {
            aa.k.f(nVar, "this$0");
            aa.k.f(valueAnimator, "valueAnimatorVar");
            float animatedFraction = valueAnimator.getAnimatedFraction();
            double d10 = animatedFraction;
            i4.m mVar = nVar.f36841c;
            i4.m mVar2 = null;
            if (mVar == null) {
                aa.k.s("endPosition");
                mVar = null;
            }
            double a10 = mVar.a() * d10;
            double d11 = 1 - animatedFraction;
            i4.m mVar3 = nVar.f36840b;
            if (mVar3 == null) {
                aa.k.s("startPosition");
                mVar3 = null;
            }
            double a11 = a10 + (mVar3.a() * d11);
            i4.m mVar4 = nVar.f36841c;
            if (mVar4 == null) {
                aa.k.s("endPosition");
                mVar4 = null;
            }
            double b10 = d10 * mVar4.b();
            i4.m mVar5 = nVar.f36840b;
            if (mVar5 == null) {
                aa.k.s("startPosition");
                mVar5 = null;
            }
            double b11 = b10 + (d11 * mVar5.b());
            nVar.q(b11, a11);
            nVar.p(0.5f, 0.5f);
            i4.m f10 = g0.f34466k.f(b11, a11);
            if (f10 != null) {
                i4.m mVar6 = nVar.f36840b;
                if (mVar6 == null) {
                    aa.k.s("startPosition");
                } else {
                    mVar2 = mVar6;
                }
                nVar.r(nVar.l(mVar2, f10));
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            Handler handler;
            Handler handler2;
            n.this.s(true);
            n nVar = n.this;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            final n nVar2 = n.this;
            ofFloat.setDuration(nVar2.f36844f);
            ofFloat.setInterpolator(new LinearInterpolator());
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: z5.m
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    n.a.b(n.this, valueAnimator);
                }
            });
            nVar.f36843e = ofFloat;
            ValueAnimator valueAnimator = n.this.f36843e;
            if (valueAnimator != null) {
                valueAnimator.start();
            }
            if (n.this.f36845g == 0 && (handler2 = n.this.f36842d) != null) {
                handler2.postDelayed(this, n.this.f36844f);
            }
            if (n.this.f36845g != 2 || (handler = n.this.f36842d) == null) {
                return;
            }
            handler.postDelayed(n.this.f36847i, n.this.f36844f);
        }
    }

    public n(Object obj) {
        this.f36839a = obj;
    }

    private final void k() {
        ValueAnimator valueAnimator;
        Handler handler = this.f36842d;
        if (handler != null) {
            handler.removeCallbacks(this.f36846h);
        }
        if (this.f36845g != 0 || (valueAnimator = this.f36843e) == null) {
            return;
        }
        valueAnimator.cancel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final float l(i4.m mVar, i4.m mVar2) {
        double d10;
        double degrees = Math.toDegrees(Math.atan(Math.abs(mVar.a() - mVar2.a()) / Math.abs(mVar.b() - mVar2.b())));
        if (mVar.b() >= mVar2.b() || mVar.a() >= mVar2.a()) {
            if (mVar.b() >= mVar2.b() && mVar.a() < mVar2.a()) {
                d10 = 90;
                degrees = d10 - degrees;
            } else {
                if (mVar.b() < mVar2.b() || mVar.a() < mVar2.a()) {
                    return (float) ((90 - degrees) + 270);
                }
                d10 = 180;
            }
            degrees += d10;
        }
        return (float) degrees;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(n nVar) {
        aa.k.f(nVar, "this$0");
        nVar.s(false);
    }

    public final Object m() {
        return this.f36839a;
    }

    public abstract i4.m n();

    public abstract void p(float f10, float f11);

    public abstract void q(double d10, double d11);

    public abstract void r(float f10);

    public abstract void s(boolean z10);

    public final void t(i4.m mVar, int i10, int i11) {
        aa.k.f(mVar, "endPositionValue");
        this.f36841c = mVar;
        this.f36844f = i10;
        this.f36845g = i11;
        this.f36840b = n();
        u3.q qVar = g0.f34465j;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Starting Animation - duration ");
        sb2.append(this.f36844f);
        sb2.append(", to ");
        i4.m mVar2 = this.f36841c;
        i4.m mVar3 = null;
        if (mVar2 == null) {
            aa.k.s("endPosition");
            mVar2 = null;
        }
        sb2.append(mVar2);
        sb2.append(", from ");
        i4.m mVar4 = this.f36840b;
        if (mVar4 == null) {
            aa.k.s("startPosition");
            mVar4 = null;
        }
        sb2.append(mVar4);
        qVar.b(sb2.toString());
        i4.m mVar5 = this.f36840b;
        if (mVar5 == null) {
            aa.k.s("startPosition");
        } else {
            mVar3 = mVar5;
        }
        if (aa.k.a(mVar3, mVar)) {
            g0.f34465j.b("Animation cancelled - same position");
            return;
        }
        k();
        Handler handler = new Handler(Looper.getMainLooper());
        this.f36842d = handler;
        handler.post(this.f36846h);
    }
}
