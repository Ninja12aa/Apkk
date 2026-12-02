package androidx.recyclerview.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class b extends RecyclerView.k implements RecyclerView.OnItemTouchListener {
    private static final int[] D = {R.attr.state_pressed};
    private static final int[] E = new int[0];
    int A;
    private final Runnable B;
    private final RecyclerView.n C;

    /* renamed from: a, reason: collision with root package name */
    private final int f4238a;

    /* renamed from: b, reason: collision with root package name */
    private final int f4239b;

    /* renamed from: c, reason: collision with root package name */
    final StateListDrawable f4240c;

    /* renamed from: d, reason: collision with root package name */
    final Drawable f4241d;

    /* renamed from: e, reason: collision with root package name */
    private final int f4242e;

    /* renamed from: f, reason: collision with root package name */
    private final int f4243f;

    /* renamed from: g, reason: collision with root package name */
    private final StateListDrawable f4244g;

    /* renamed from: h, reason: collision with root package name */
    private final Drawable f4245h;

    /* renamed from: i, reason: collision with root package name */
    private final int f4246i;

    /* renamed from: j, reason: collision with root package name */
    private final int f4247j;

    /* renamed from: k, reason: collision with root package name */
    int f4248k;

    /* renamed from: l, reason: collision with root package name */
    int f4249l;

    /* renamed from: m, reason: collision with root package name */
    float f4250m;

    /* renamed from: n, reason: collision with root package name */
    int f4251n;

    /* renamed from: o, reason: collision with root package name */
    int f4252o;

    /* renamed from: p, reason: collision with root package name */
    float f4253p;

    /* renamed from: s, reason: collision with root package name */
    private RecyclerView f4256s;

    /* renamed from: z, reason: collision with root package name */
    final ValueAnimator f4263z;

    /* renamed from: q, reason: collision with root package name */
    private int f4254q = 0;

    /* renamed from: r, reason: collision with root package name */
    private int f4255r = 0;

    /* renamed from: t, reason: collision with root package name */
    private boolean f4257t = false;

    /* renamed from: u, reason: collision with root package name */
    private boolean f4258u = false;

    /* renamed from: v, reason: collision with root package name */
    private int f4259v = 0;

    /* renamed from: w, reason: collision with root package name */
    private int f4260w = 0;

    /* renamed from: x, reason: collision with root package name */
    private final int[] f4261x = new int[2];

    /* renamed from: y, reason: collision with root package name */
    private final int[] f4262y = new int[2];

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.q(500);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: androidx.recyclerview.widget.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0050b extends RecyclerView.n {
        C0050b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void b(RecyclerView recyclerView, int i6, int i7) {
            b.this.B(recyclerView.computeHorizontalScrollOffset(), recyclerView.computeVerticalScrollOffset());
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private class c extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        private boolean f4266a = false;

        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f4266a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f4266a) {
                this.f4266a = false;
                return;
            }
            if (((Float) b.this.f4263z.getAnimatedValue()).floatValue() == 0.0f) {
                b bVar = b.this;
                bVar.A = 0;
                bVar.y(0);
            } else {
                b bVar2 = b.this;
                bVar2.A = 2;
                bVar2.v();
            }
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    private class d implements ValueAnimator.AnimatorUpdateListener {
        d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            b.this.f4240c.setAlpha(floatValue);
            b.this.f4241d.setAlpha(floatValue);
            b.this.v();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i6, int i7, int i8) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f4263z = ofFloat;
        this.A = 0;
        this.B = new a();
        this.C = new C0050b();
        this.f4240c = stateListDrawable;
        this.f4241d = drawable;
        this.f4244g = stateListDrawable2;
        this.f4245h = drawable2;
        this.f4242e = Math.max(i6, stateListDrawable.getIntrinsicWidth());
        this.f4243f = Math.max(i6, drawable.getIntrinsicWidth());
        this.f4246i = Math.max(i6, stateListDrawable2.getIntrinsicWidth());
        this.f4247j = Math.max(i6, drawable2.getIntrinsicWidth());
        this.f4238a = i7;
        this.f4239b = i8;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        ofFloat.addListener(new c());
        ofFloat.addUpdateListener(new d());
        j(recyclerView);
    }

    private void C(float f6) {
        int[] p6 = p();
        float max = Math.max(p6[0], Math.min(p6[1], f6));
        if (Math.abs(this.f4249l - max) < 2.0f) {
            return;
        }
        int x6 = x(this.f4250m, max, p6, this.f4256s.computeVerticalScrollRange(), this.f4256s.computeVerticalScrollOffset(), this.f4255r);
        if (x6 != 0) {
            this.f4256s.scrollBy(0, x6);
        }
        this.f4250m = max;
    }

    private void k() {
        this.f4256s.removeCallbacks(this.B);
    }

    private void l() {
        this.f4256s.W0(this);
        this.f4256s.X0(this);
        this.f4256s.Y0(this.C);
        k();
    }

    private void m(Canvas canvas) {
        int i6 = this.f4255r;
        int i7 = this.f4246i;
        int i8 = this.f4252o;
        int i9 = this.f4251n;
        this.f4244g.setBounds(0, 0, i9, i7);
        this.f4245h.setBounds(0, 0, this.f4254q, this.f4247j);
        canvas.translate(0.0f, i6 - i7);
        this.f4245h.draw(canvas);
        canvas.translate(i8 - (i9 / 2), 0.0f);
        this.f4244g.draw(canvas);
        canvas.translate(-r2, -r0);
    }

    private void n(Canvas canvas) {
        int i6 = this.f4254q;
        int i7 = this.f4242e;
        int i8 = i6 - i7;
        int i9 = this.f4249l;
        int i10 = this.f4248k;
        int i11 = i9 - (i10 / 2);
        this.f4240c.setBounds(0, 0, i7, i10);
        this.f4241d.setBounds(0, 0, this.f4243f, this.f4255r);
        if (s()) {
            this.f4241d.draw(canvas);
            canvas.translate(this.f4242e, i11);
            canvas.scale(-1.0f, 1.0f);
            this.f4240c.draw(canvas);
            canvas.scale(1.0f, 1.0f);
            canvas.translate(-this.f4242e, -i11);
            return;
        }
        canvas.translate(i8, 0.0f);
        this.f4241d.draw(canvas);
        canvas.translate(0.0f, i11);
        this.f4240c.draw(canvas);
        canvas.translate(-i8, -i11);
    }

    private int[] o() {
        int[] iArr = this.f4262y;
        int i6 = this.f4239b;
        iArr[0] = i6;
        iArr[1] = this.f4254q - i6;
        return iArr;
    }

    private int[] p() {
        int[] iArr = this.f4261x;
        int i6 = this.f4239b;
        iArr[0] = i6;
        iArr[1] = this.f4255r - i6;
        return iArr;
    }

    private void r(float f6) {
        int[] o6 = o();
        float max = Math.max(o6[0], Math.min(o6[1], f6));
        if (Math.abs(this.f4252o - max) < 2.0f) {
            return;
        }
        int x6 = x(this.f4253p, max, o6, this.f4256s.computeHorizontalScrollRange(), this.f4256s.computeHorizontalScrollOffset(), this.f4254q);
        if (x6 != 0) {
            this.f4256s.scrollBy(x6, 0);
        }
        this.f4253p = max;
    }

    private boolean s() {
        if (ViewCompat.B(this.f4256s) == 1) {
            return true;
        }
        return false;
    }

    private void w(int i6) {
        k();
        this.f4256s.postDelayed(this.B, i6);
    }

    private int x(float f6, float f7, int[] iArr, int i6, int i7, int i8) {
        int i9 = iArr[1] - iArr[0];
        if (i9 == 0) {
            return 0;
        }
        int i10 = i6 - i8;
        int i11 = (int) (((f7 - f6) / i9) * i10);
        int i12 = i7 + i11;
        if (i12 >= i10 || i12 < 0) {
            return 0;
        }
        return i11;
    }

    private void z() {
        this.f4256s.h(this);
        this.f4256s.k(this);
        this.f4256s.l(this.C);
    }

    public void A() {
        int i6 = this.A;
        if (i6 != 0) {
            if (i6 != 3) {
                return;
            } else {
                this.f4263z.cancel();
            }
        }
        this.A = 1;
        ValueAnimator valueAnimator = this.f4263z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        this.f4263z.setDuration(500L);
        this.f4263z.setStartDelay(0L);
        this.f4263z.start();
    }

    void B(int i6, int i7) {
        boolean z6;
        boolean z7;
        int computeVerticalScrollRange = this.f4256s.computeVerticalScrollRange();
        int i8 = this.f4255r;
        if (computeVerticalScrollRange - i8 > 0 && i8 >= this.f4238a) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.f4257t = z6;
        int computeHorizontalScrollRange = this.f4256s.computeHorizontalScrollRange();
        int i9 = this.f4254q;
        if (computeHorizontalScrollRange - i9 > 0 && i9 >= this.f4238a) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.f4258u = z7;
        boolean z8 = this.f4257t;
        if (!z8 && !z7) {
            if (this.f4259v != 0) {
                y(0);
                return;
            }
            return;
        }
        if (z8) {
            float f6 = i8;
            this.f4249l = (int) ((f6 * (i7 + (f6 / 2.0f))) / computeVerticalScrollRange);
            this.f4248k = Math.min(i8, (i8 * i8) / computeVerticalScrollRange);
        }
        if (this.f4258u) {
            float f7 = i9;
            this.f4252o = (int) ((f7 * (i6 + (f7 / 2.0f))) / computeHorizontalScrollRange);
            this.f4251n = Math.min(i9, (i9 * i9) / computeHorizontalScrollRange);
        }
        int i10 = this.f4259v;
        if (i10 != 0 && i10 != 1) {
            return;
        }
        y(1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void a(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (this.f4259v != 0) {
            if (motionEvent.getAction() == 0) {
                boolean u6 = u(motionEvent.getX(), motionEvent.getY());
                boolean t6 = t(motionEvent.getX(), motionEvent.getY());
                if (u6 || t6) {
                    if (t6) {
                        this.f4260w = 1;
                        this.f4253p = (int) motionEvent.getX();
                    } else if (u6) {
                        this.f4260w = 2;
                        this.f4250m = (int) motionEvent.getY();
                    }
                    y(2);
                    return;
                }
                return;
            }
            if (motionEvent.getAction() == 1 && this.f4259v == 2) {
                this.f4250m = 0.0f;
                this.f4253p = 0.0f;
                y(1);
                this.f4260w = 0;
                return;
            }
            if (motionEvent.getAction() == 2 && this.f4259v == 2) {
                A();
                if (this.f4260w == 1) {
                    r(motionEvent.getX());
                }
                if (this.f4260w == 2) {
                    C(motionEvent.getY());
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public boolean b(RecyclerView recyclerView, MotionEvent motionEvent) {
        int i6 = this.f4259v;
        if (i6 == 1) {
            boolean u6 = u(motionEvent.getX(), motionEvent.getY());
            boolean t6 = t(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() != 0 || (!u6 && !t6)) {
                return false;
            }
            if (t6) {
                this.f4260w = 1;
                this.f4253p = (int) motionEvent.getX();
            } else if (u6) {
                this.f4260w = 2;
                this.f4250m = (int) motionEvent.getY();
            }
            y(2);
            return true;
        }
        if (i6 != 2) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.k
    public void i(Canvas canvas, RecyclerView recyclerView, RecyclerView.r rVar) {
        if (this.f4254q == this.f4256s.getWidth() && this.f4255r == this.f4256s.getHeight()) {
            if (this.A != 0) {
                if (this.f4257t) {
                    n(canvas);
                }
                if (this.f4258u) {
                    m(canvas);
                    return;
                }
                return;
            }
            return;
        }
        this.f4254q = this.f4256s.getWidth();
        this.f4255r = this.f4256s.getHeight();
        y(0);
    }

    public void j(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f4256s;
        if (recyclerView2 != recyclerView) {
            if (recyclerView2 != null) {
                l();
            }
            this.f4256s = recyclerView;
            if (recyclerView != null) {
                z();
            }
        }
    }

    void q(int i6) {
        int i7 = this.A;
        if (i7 != 1) {
            if (i7 != 2) {
                return;
            }
        } else {
            this.f4263z.cancel();
        }
        this.A = 3;
        ValueAnimator valueAnimator = this.f4263z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
        this.f4263z.setDuration(i6);
        this.f4263z.start();
    }

    boolean t(float f6, float f7) {
        if (f7 >= this.f4255r - this.f4246i) {
            int i6 = this.f4252o;
            int i7 = this.f4251n;
            if (f6 >= i6 - (i7 / 2) && f6 <= i6 + (i7 / 2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    boolean u(float f6, float f7) {
        if (s()) {
            if (f6 > this.f4242e / 2) {
                return false;
            }
        } else if (f6 < this.f4254q - this.f4242e) {
            return false;
        }
        int i6 = this.f4249l;
        int i7 = this.f4248k;
        if (f7 >= i6 - (i7 / 2) && f7 <= i6 + (i7 / 2)) {
            return true;
        }
        return false;
    }

    void v() {
        this.f4256s.invalidate();
    }

    void y(int i6) {
        if (i6 == 2 && this.f4259v != 2) {
            this.f4240c.setState(D);
            k();
        }
        if (i6 == 0) {
            v();
        } else {
            A();
        }
        if (this.f4259v == 2 && i6 != 2) {
            this.f4240c.setState(E);
            w(1200);
        } else if (i6 == 1) {
            w(1500);
        }
        this.f4259v = i6;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void c(boolean z6) {
    }
}
