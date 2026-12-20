package androidx.recyclerview.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.core.view.k0;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.ConnectionResult;
import com.medallia.digital.mobilesdk.j3;

/* loaded from: classes.dex */
class j extends RecyclerView.n implements RecyclerView.s {
    private static final int[] D = {R.attr.state_pressed};
    private static final int[] E = new int[0];
    int A;
    private final Runnable B;
    private final RecyclerView.t C;

    /* renamed from: a, reason: collision with root package name */
    private final int f4364a;

    /* renamed from: b, reason: collision with root package name */
    private final int f4365b;

    /* renamed from: c, reason: collision with root package name */
    final StateListDrawable f4366c;

    /* renamed from: d, reason: collision with root package name */
    final Drawable f4367d;

    /* renamed from: e, reason: collision with root package name */
    private final int f4368e;

    /* renamed from: f, reason: collision with root package name */
    private final int f4369f;

    /* renamed from: g, reason: collision with root package name */
    private final StateListDrawable f4370g;

    /* renamed from: h, reason: collision with root package name */
    private final Drawable f4371h;

    /* renamed from: i, reason: collision with root package name */
    private final int f4372i;

    /* renamed from: j, reason: collision with root package name */
    private final int f4373j;

    /* renamed from: k, reason: collision with root package name */
    int f4374k;

    /* renamed from: l, reason: collision with root package name */
    int f4375l;

    /* renamed from: m, reason: collision with root package name */
    float f4376m;

    /* renamed from: n, reason: collision with root package name */
    int f4377n;

    /* renamed from: o, reason: collision with root package name */
    int f4378o;

    /* renamed from: p, reason: collision with root package name */
    float f4379p;

    /* renamed from: s, reason: collision with root package name */
    private RecyclerView f4382s;

    /* renamed from: z, reason: collision with root package name */
    final ValueAnimator f4389z;

    /* renamed from: q, reason: collision with root package name */
    private int f4380q = 0;

    /* renamed from: r, reason: collision with root package name */
    private int f4381r = 0;

    /* renamed from: t, reason: collision with root package name */
    private boolean f4383t = false;

    /* renamed from: u, reason: collision with root package name */
    private boolean f4384u = false;

    /* renamed from: v, reason: collision with root package name */
    private int f4385v = 0;

    /* renamed from: w, reason: collision with root package name */
    private int f4386w = 0;

    /* renamed from: x, reason: collision with root package name */
    private final int[] f4387x = new int[2];

    /* renamed from: y, reason: collision with root package name */
    private final int[] f4388y = new int[2];

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            j.this.h(500);
        }
    }

    class b extends RecyclerView.t {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
            j.this.u(recyclerView.computeHorizontalScrollOffset(), recyclerView.computeVerticalScrollOffset());
        }
    }

    private class c extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        private boolean f4392a = false;

        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f4392a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f4392a) {
                this.f4392a = false;
                return;
            }
            if (((Float) j.this.f4389z.getAnimatedValue()).floatValue() == 0.0f) {
                j jVar = j.this;
                jVar.A = 0;
                jVar.q(0);
            } else {
                j jVar2 = j.this;
                jVar2.A = 2;
                jVar2.n();
            }
        }
    }

    private class d implements ValueAnimator.AnimatorUpdateListener {
        d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            j.this.f4366c.setAlpha(floatValue);
            j.this.f4367d.setAlpha(floatValue);
            j.this.n();
        }
    }

    j(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i10, int i11, int i12) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f4389z = ofFloat;
        this.A = 0;
        this.B = new a();
        this.C = new b();
        this.f4366c = stateListDrawable;
        this.f4367d = drawable;
        this.f4370g = stateListDrawable2;
        this.f4371h = drawable2;
        this.f4368e = Math.max(i10, stateListDrawable.getIntrinsicWidth());
        this.f4369f = Math.max(i10, drawable.getIntrinsicWidth());
        this.f4372i = Math.max(i10, stateListDrawable2.getIntrinsicWidth());
        this.f4373j = Math.max(i10, drawable2.getIntrinsicWidth());
        this.f4364a = i11;
        this.f4365b = i12;
        stateListDrawable.setAlpha(j3.f23711c);
        drawable.setAlpha(j3.f23711c);
        ofFloat.addListener(new c());
        ofFloat.addUpdateListener(new d());
        a(recyclerView);
    }

    private void b() {
        this.f4382s.removeCallbacks(this.B);
    }

    private void c() {
        this.f4382s.removeItemDecoration(this);
        this.f4382s.removeOnItemTouchListener(this);
        this.f4382s.removeOnScrollListener(this.C);
        b();
    }

    private void d(Canvas canvas) {
        int i10 = this.f4381r;
        int i11 = this.f4372i;
        int i12 = this.f4378o;
        int i13 = this.f4377n;
        this.f4370g.setBounds(0, 0, i13, i11);
        this.f4371h.setBounds(0, 0, this.f4380q, this.f4373j);
        canvas.translate(0.0f, i10 - i11);
        this.f4371h.draw(canvas);
        canvas.translate(i12 - (i13 / 2), 0.0f);
        this.f4370g.draw(canvas);
        canvas.translate(-r2, -r0);
    }

    private void e(Canvas canvas) {
        int i10 = this.f4380q;
        int i11 = this.f4368e;
        int i12 = i10 - i11;
        int i13 = this.f4375l;
        int i14 = this.f4374k;
        int i15 = i13 - (i14 / 2);
        this.f4366c.setBounds(0, 0, i11, i14);
        this.f4367d.setBounds(0, 0, this.f4369f, this.f4381r);
        if (j()) {
            this.f4367d.draw(canvas);
            canvas.translate(this.f4368e, i15);
            canvas.scale(-1.0f, 1.0f);
            this.f4366c.draw(canvas);
            canvas.scale(1.0f, 1.0f);
            i12 = this.f4368e;
        } else {
            canvas.translate(i12, 0.0f);
            this.f4367d.draw(canvas);
            canvas.translate(0.0f, i15);
            this.f4366c.draw(canvas);
        }
        canvas.translate(-i12, -i15);
    }

    private int[] f() {
        int[] iArr = this.f4388y;
        int i10 = this.f4365b;
        iArr[0] = i10;
        iArr[1] = this.f4380q - i10;
        return iArr;
    }

    private int[] g() {
        int[] iArr = this.f4387x;
        int i10 = this.f4365b;
        iArr[0] = i10;
        iArr[1] = this.f4381r - i10;
        return iArr;
    }

    private void i(float f10) {
        int[] f11 = f();
        float max = Math.max(f11[0], Math.min(f11[1], f10));
        if (Math.abs(this.f4378o - max) < 2.0f) {
            return;
        }
        int p10 = p(this.f4379p, max, f11, this.f4382s.computeHorizontalScrollRange(), this.f4382s.computeHorizontalScrollOffset(), this.f4380q);
        if (p10 != 0) {
            this.f4382s.scrollBy(p10, 0);
        }
        this.f4379p = max;
    }

    private boolean j() {
        return k0.E(this.f4382s) == 1;
    }

    private void o(int i10) {
        b();
        this.f4382s.postDelayed(this.B, i10);
    }

    private int p(float f10, float f11, int[] iArr, int i10, int i11, int i12) {
        int i13 = iArr[1] - iArr[0];
        if (i13 == 0) {
            return 0;
        }
        int i14 = i10 - i12;
        int i15 = (int) (((f11 - f10) / i13) * i14);
        int i16 = i11 + i15;
        if (i16 >= i14 || i16 < 0) {
            return 0;
        }
        return i15;
    }

    private void r() {
        this.f4382s.addItemDecoration(this);
        this.f4382s.addOnItemTouchListener(this);
        this.f4382s.addOnScrollListener(this.C);
    }

    private void v(float f10) {
        int[] g10 = g();
        float max = Math.max(g10[0], Math.min(g10[1], f10));
        if (Math.abs(this.f4375l - max) < 2.0f) {
            return;
        }
        int p10 = p(this.f4376m, max, g10, this.f4382s.computeVerticalScrollRange(), this.f4382s.computeVerticalScrollOffset(), this.f4381r);
        if (p10 != 0) {
            this.f4382s.scrollBy(0, p10);
        }
        this.f4376m = max;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public void G(boolean z10) {
    }

    public void a(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f4382s;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            c();
        }
        this.f4382s = recyclerView;
        if (recyclerView != null) {
            r();
        }
    }

    void h(int i10) {
        int i11 = this.A;
        if (i11 == 1) {
            this.f4389z.cancel();
        } else if (i11 != 2) {
            return;
        }
        this.A = 3;
        ValueAnimator valueAnimator = this.f4389z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
        this.f4389z.setDuration(i10);
        this.f4389z.start();
    }

    boolean k(float f10, float f11) {
        if (f11 >= this.f4381r - this.f4372i) {
            int i10 = this.f4378o;
            int i11 = this.f4377n;
            if (f10 >= i10 - (i11 / 2) && f10 <= i10 + (i11 / 2)) {
                return true;
            }
        }
        return false;
    }

    boolean l(float f10, float f11) {
        if (!j() ? f10 >= this.f4380q - this.f4368e : f10 <= this.f4368e / 2) {
            int i10 = this.f4375l;
            int i11 = this.f4374k;
            if (f11 >= i10 - (i11 / 2) && f11 <= i10 + (i11 / 2)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public void m(RecyclerView recyclerView, MotionEvent motionEvent) {
        if (this.f4385v == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean l10 = l(motionEvent.getX(), motionEvent.getY());
            boolean k10 = k(motionEvent.getX(), motionEvent.getY());
            if (l10 || k10) {
                if (k10) {
                    this.f4386w = 1;
                    this.f4379p = (int) motionEvent.getX();
                } else if (l10) {
                    this.f4386w = 2;
                    this.f4376m = (int) motionEvent.getY();
                }
                q(2);
                return;
            }
            return;
        }
        if (motionEvent.getAction() == 1 && this.f4385v == 2) {
            this.f4376m = 0.0f;
            this.f4379p = 0.0f;
            q(1);
            this.f4386w = 0;
            return;
        }
        if (motionEvent.getAction() == 2 && this.f4385v == 2) {
            t();
            if (this.f4386w == 1) {
                i(motionEvent.getX());
            }
            if (this.f4386w == 2) {
                v(motionEvent.getY());
            }
        }
    }

    void n() {
        this.f4382s.invalidate();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.a0 a0Var) {
        if (this.f4380q != this.f4382s.getWidth() || this.f4381r != this.f4382s.getHeight()) {
            this.f4380q = this.f4382s.getWidth();
            this.f4381r = this.f4382s.getHeight();
            q(0);
        } else if (this.A != 0) {
            if (this.f4383t) {
                e(canvas);
            }
            if (this.f4384u) {
                d(canvas);
            }
        }
    }

    void q(int i10) {
        int i11;
        if (i10 == 2 && this.f4385v != 2) {
            this.f4366c.setState(D);
            b();
        }
        if (i10 == 0) {
            n();
        } else {
            t();
        }
        if (this.f4385v != 2 || i10 == 2) {
            i11 = i10 == 1 ? ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED : 1200;
            this.f4385v = i10;
        }
        this.f4366c.setState(E);
        o(i11);
        this.f4385v = i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public boolean s(RecyclerView recyclerView, MotionEvent motionEvent) {
        int i10 = this.f4385v;
        if (i10 == 1) {
            boolean l10 = l(motionEvent.getX(), motionEvent.getY());
            boolean k10 = k(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() != 0) {
                return false;
            }
            if (!l10 && !k10) {
                return false;
            }
            if (k10) {
                this.f4386w = 1;
                this.f4379p = (int) motionEvent.getX();
            } else if (l10) {
                this.f4386w = 2;
                this.f4376m = (int) motionEvent.getY();
            }
            q(2);
        } else if (i10 != 2) {
            return false;
        }
        return true;
    }

    public void t() {
        int i10 = this.A;
        if (i10 != 0) {
            if (i10 != 3) {
                return;
            } else {
                this.f4389z.cancel();
            }
        }
        this.A = 1;
        ValueAnimator valueAnimator = this.f4389z;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        this.f4389z.setDuration(500L);
        this.f4389z.setStartDelay(0L);
        this.f4389z.start();
    }

    void u(int i10, int i11) {
        int computeVerticalScrollRange = this.f4382s.computeVerticalScrollRange();
        int i12 = this.f4381r;
        this.f4383t = computeVerticalScrollRange - i12 > 0 && i12 >= this.f4364a;
        int computeHorizontalScrollRange = this.f4382s.computeHorizontalScrollRange();
        int i13 = this.f4380q;
        boolean z10 = computeHorizontalScrollRange - i13 > 0 && i13 >= this.f4364a;
        this.f4384u = z10;
        boolean z11 = this.f4383t;
        if (!z11 && !z10) {
            if (this.f4385v != 0) {
                q(0);
                return;
            }
            return;
        }
        if (z11) {
            float f10 = i12;
            this.f4375l = (int) ((f10 * (i11 + (f10 / 2.0f))) / computeVerticalScrollRange);
            this.f4374k = Math.min(i12, (i12 * i12) / computeVerticalScrollRange);
        }
        if (this.f4384u) {
            float f11 = i13;
            this.f4378o = (int) ((f11 * (i10 + (f11 / 2.0f))) / computeHorizontalScrollRange);
            this.f4377n = Math.min(i13, (i13 * i13) / computeHorizontalScrollRange);
        }
        int i14 = this.f4385v;
        if (i14 == 0 || i14 == 1) {
            q(1);
        }
    }
}
