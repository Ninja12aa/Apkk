package w1;

import android.view.Choreographer;

/* loaded from: classes.dex */
public class i extends c implements Choreographer.FrameCallback {

    /* renamed from: l, reason: collision with root package name */
    private k1.i f35385l;

    /* renamed from: d, reason: collision with root package name */
    private float f35377d = 1.0f;

    /* renamed from: e, reason: collision with root package name */
    private boolean f35378e = false;

    /* renamed from: f, reason: collision with root package name */
    private long f35379f = 0;

    /* renamed from: g, reason: collision with root package name */
    private float f35380g = 0.0f;

    /* renamed from: h, reason: collision with root package name */
    private float f35381h = 0.0f;

    /* renamed from: i, reason: collision with root package name */
    private int f35382i = 0;

    /* renamed from: j, reason: collision with root package name */
    private float f35383j = -2.1474836E9f;

    /* renamed from: k, reason: collision with root package name */
    private float f35384k = 2.1474836E9f;

    /* renamed from: m, reason: collision with root package name */
    protected boolean f35386m = false;

    /* renamed from: n, reason: collision with root package name */
    private boolean f35387n = false;

    private void E() {
        if (this.f35385l == null) {
            return;
        }
        float f10 = this.f35381h;
        if (f10 < this.f35383j || f10 > this.f35384k) {
            throw new IllegalStateException(String.format("Frame must be [%f,%f]. It is %f", Float.valueOf(this.f35383j), Float.valueOf(this.f35384k), Float.valueOf(this.f35381h)));
        }
    }

    private float l() {
        k1.i iVar = this.f35385l;
        if (iVar == null) {
            return Float.MAX_VALUE;
        }
        return (1.0E9f / iVar.i()) / Math.abs(this.f35377d);
    }

    private boolean p() {
        return o() < 0.0f;
    }

    public void A(float f10, float f11) {
        if (f10 > f11) {
            throw new IllegalArgumentException(String.format("minFrame (%s) must be <= maxFrame (%s)", Float.valueOf(f10), Float.valueOf(f11)));
        }
        k1.i iVar = this.f35385l;
        float p10 = iVar == null ? -3.4028235E38f : iVar.p();
        k1.i iVar2 = this.f35385l;
        float f12 = iVar2 == null ? Float.MAX_VALUE : iVar2.f();
        float b10 = k.b(f10, p10, f12);
        float b11 = k.b(f11, p10, f12);
        if (b10 == this.f35383j && b11 == this.f35384k) {
            return;
        }
        this.f35383j = b10;
        this.f35384k = b11;
        y((int) k.b(this.f35381h, b10, b11));
    }

    public void B(int i10) {
        A(i10, (int) this.f35384k);
    }

    public void C(float f10) {
        this.f35377d = f10;
    }

    public void D(boolean z10) {
        this.f35387n = z10;
    }

    @Override // w1.c
    void a() {
        super.a();
        b(p());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public void cancel() {
        a();
        t();
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j10) {
        s();
        if (this.f35385l == null || !isRunning()) {
            return;
        }
        k1.e.b("LottieValueAnimator#doFrame");
        float l10 = (this.f35379f != 0 ? j10 - r1 : 0L) / l();
        float f10 = this.f35380g;
        if (p()) {
            l10 = -l10;
        }
        float f11 = f10 + l10;
        boolean z10 = !k.d(f11, n(), m());
        float f12 = this.f35380g;
        float b10 = k.b(f11, n(), m());
        this.f35380g = b10;
        if (this.f35387n) {
            b10 = (float) Math.floor(b10);
        }
        this.f35381h = b10;
        this.f35379f = j10;
        if (!this.f35387n || this.f35380g != f12) {
            g();
        }
        if (z10) {
            if (getRepeatCount() == -1 || this.f35382i < getRepeatCount()) {
                d();
                this.f35382i++;
                if (getRepeatMode() == 2) {
                    this.f35378e = !this.f35378e;
                    w();
                } else {
                    float m10 = p() ? m() : n();
                    this.f35380g = m10;
                    this.f35381h = m10;
                }
                this.f35379f = j10;
            } else {
                float n10 = this.f35377d < 0.0f ? n() : m();
                this.f35380g = n10;
                this.f35381h = n10;
                t();
                b(p());
            }
        }
        E();
        k1.e.c("LottieValueAnimator#doFrame");
    }

    @Override // android.animation.ValueAnimator
    public float getAnimatedFraction() {
        float f10;
        float n10;
        if (this.f35385l == null) {
            return 0.0f;
        }
        if (p()) {
            f10 = m();
            n10 = this.f35381h;
        } else {
            f10 = this.f35381h;
            n10 = n();
        }
        return (f10 - n10) / (m() - n());
    }

    @Override // android.animation.ValueAnimator
    public Object getAnimatedValue() {
        return Float.valueOf(j());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public long getDuration() {
        k1.i iVar = this.f35385l;
        if (iVar == null) {
            return 0L;
        }
        return (long) iVar.d();
    }

    public void h() {
        this.f35385l = null;
        this.f35383j = -2.1474836E9f;
        this.f35384k = 2.1474836E9f;
    }

    public void i() {
        t();
        b(p());
    }

    @Override // android.animation.ValueAnimator, android.animation.Animator
    public boolean isRunning() {
        return this.f35386m;
    }

    public float j() {
        k1.i iVar = this.f35385l;
        if (iVar == null) {
            return 0.0f;
        }
        return (this.f35381h - iVar.p()) / (this.f35385l.f() - this.f35385l.p());
    }

    public float k() {
        return this.f35381h;
    }

    public float m() {
        k1.i iVar = this.f35385l;
        if (iVar == null) {
            return 0.0f;
        }
        float f10 = this.f35384k;
        return f10 == 2.1474836E9f ? iVar.f() : f10;
    }

    public float n() {
        k1.i iVar = this.f35385l;
        if (iVar == null) {
            return 0.0f;
        }
        float f10 = this.f35383j;
        return f10 == -2.1474836E9f ? iVar.p() : f10;
    }

    public float o() {
        return this.f35377d;
    }

    public void q() {
        t();
        c();
    }

    public void r() {
        this.f35386m = true;
        f(p());
        y((int) (p() ? m() : n()));
        this.f35379f = 0L;
        this.f35382i = 0;
        s();
    }

    protected void s() {
        if (isRunning()) {
            u(false);
            Choreographer.getInstance().postFrameCallback(this);
        }
    }

    @Override // android.animation.ValueAnimator
    public void setRepeatMode(int i10) {
        super.setRepeatMode(i10);
        if (i10 == 2 || !this.f35378e) {
            return;
        }
        this.f35378e = false;
        w();
    }

    protected void t() {
        u(true);
    }

    protected void u(boolean z10) {
        Choreographer.getInstance().removeFrameCallback(this);
        if (z10) {
            this.f35386m = false;
        }
    }

    public void v() {
        float n10;
        this.f35386m = true;
        s();
        this.f35379f = 0L;
        if (!p() || k() != n()) {
            if (!p() && k() == m()) {
                n10 = n();
            }
            e();
        }
        n10 = m();
        y(n10);
        e();
    }

    public void w() {
        C(-o());
    }

    public void x(k1.i iVar) {
        float p10;
        float f10;
        boolean z10 = this.f35385l == null;
        this.f35385l = iVar;
        if (z10) {
            p10 = Math.max(this.f35383j, iVar.p());
            f10 = Math.min(this.f35384k, iVar.f());
        } else {
            p10 = (int) iVar.p();
            f10 = (int) iVar.f();
        }
        A(p10, f10);
        float f11 = this.f35381h;
        this.f35381h = 0.0f;
        this.f35380g = 0.0f;
        y((int) f11);
        g();
    }

    public void y(float f10) {
        if (this.f35380g == f10) {
            return;
        }
        float b10 = k.b(f10, n(), m());
        this.f35380g = b10;
        if (this.f35387n) {
            b10 = (float) Math.floor(b10);
        }
        this.f35381h = b10;
        this.f35379f = 0L;
        g();
    }

    public void z(float f10) {
        A(this.f35383j, f10);
    }
}
