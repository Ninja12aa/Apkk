package androidx.swiperefreshlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import android.widget.ListView;
import androidx.core.view.c0;
import androidx.core.view.k0;
import androidx.core.view.y;
import androidx.core.view.z;
import com.google.common.primitives.Ints;
import com.medallia.digital.mobilesdk.j3;

/* loaded from: classes.dex */
public class c extends ViewGroup implements y {
    private static final String N = "c";
    private static final int[] O = {R.attr.enabled};
    int A;
    androidx.swiperefreshlayout.widget.b B;
    private Animation C;
    private Animation D;
    private Animation E;
    private Animation F;
    private Animation G;
    boolean H;
    private int I;
    boolean J;
    private Animation.AnimationListener K;
    private final Animation L;
    private final Animation M;

    /* renamed from: a, reason: collision with root package name */
    private View f4622a;

    /* renamed from: b, reason: collision with root package name */
    j f4623b;

    /* renamed from: c, reason: collision with root package name */
    boolean f4624c;

    /* renamed from: d, reason: collision with root package name */
    private int f4625d;

    /* renamed from: e, reason: collision with root package name */
    private float f4626e;

    /* renamed from: f, reason: collision with root package name */
    private float f4627f;

    /* renamed from: g, reason: collision with root package name */
    private final c0 f4628g;

    /* renamed from: h, reason: collision with root package name */
    private final z f4629h;

    /* renamed from: i, reason: collision with root package name */
    private final int[] f4630i;

    /* renamed from: j, reason: collision with root package name */
    private final int[] f4631j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f4632k;

    /* renamed from: l, reason: collision with root package name */
    private int f4633l;

    /* renamed from: m, reason: collision with root package name */
    int f4634m;

    /* renamed from: n, reason: collision with root package name */
    private float f4635n;

    /* renamed from: o, reason: collision with root package name */
    private float f4636o;

    /* renamed from: p, reason: collision with root package name */
    private boolean f4637p;

    /* renamed from: q, reason: collision with root package name */
    private int f4638q;

    /* renamed from: r, reason: collision with root package name */
    boolean f4639r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f4640s;

    /* renamed from: t, reason: collision with root package name */
    private final DecelerateInterpolator f4641t;

    /* renamed from: u, reason: collision with root package name */
    androidx.swiperefreshlayout.widget.a f4642u;

    /* renamed from: v, reason: collision with root package name */
    private int f4643v;

    /* renamed from: w, reason: collision with root package name */
    protected int f4644w;

    /* renamed from: x, reason: collision with root package name */
    float f4645x;

    /* renamed from: y, reason: collision with root package name */
    protected int f4646y;

    /* renamed from: z, reason: collision with root package name */
    int f4647z;

    class a implements Animation.AnimationListener {
        a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            j jVar;
            c cVar = c.this;
            if (!cVar.f4624c) {
                cVar.k();
                return;
            }
            cVar.B.setAlpha(j3.f23711c);
            c.this.B.start();
            c cVar2 = c.this;
            if (cVar2.H && (jVar = cVar2.f4623b) != null) {
                jVar.a();
            }
            c cVar3 = c.this;
            cVar3.f4634m = cVar3.f4642u.getTop();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    class b extends Animation {
        b() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            c.this.setAnimationProgress(f10);
        }
    }

    /* renamed from: androidx.swiperefreshlayout.widget.c$c, reason: collision with other inner class name */
    class C0078c extends Animation {
        C0078c() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            c.this.setAnimationProgress(1.0f - f10);
        }
    }

    class d extends Animation {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f4651a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f4652b;

        d(int i10, int i11) {
            this.f4651a = i10;
            this.f4652b = i11;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            c.this.B.setAlpha((int) (this.f4651a + ((this.f4652b - r0) * f10)));
        }
    }

    class e implements Animation.AnimationListener {
        e() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            c cVar = c.this;
            if (cVar.f4639r) {
                return;
            }
            cVar.q(null);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    class f extends Animation {
        f() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            c cVar = c.this;
            int abs = !cVar.J ? cVar.f4647z - Math.abs(cVar.f4646y) : cVar.f4647z;
            c cVar2 = c.this;
            c.this.setTargetOffsetTopAndBottom((cVar2.f4644w + ((int) ((abs - r1) * f10))) - cVar2.f4642u.getTop());
            c.this.B.e(1.0f - f10);
        }
    }

    class g extends Animation {
        g() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            c.this.i(f10);
        }
    }

    class h extends Animation {
        h() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            c cVar = c.this;
            float f11 = cVar.f4645x;
            cVar.setAnimationProgress(f11 + ((-f11) * f10));
            c.this.i(f10);
        }
    }

    public interface i {
    }

    public interface j {
        void a();
    }

    public c(Context context) {
        this(context, null);
    }

    private void a(int i10, Animation.AnimationListener animationListener) {
        this.f4644w = i10;
        this.L.reset();
        this.L.setDuration(200L);
        this.L.setInterpolator(this.f4641t);
        if (animationListener != null) {
            this.f4642u.b(animationListener);
        }
        this.f4642u.clearAnimation();
        this.f4642u.startAnimation(this.L);
    }

    private void b(int i10, Animation.AnimationListener animationListener) {
        if (this.f4639r) {
            r(i10, animationListener);
            return;
        }
        this.f4644w = i10;
        this.M.reset();
        this.M.setDuration(200L);
        this.M.setInterpolator(this.f4641t);
        if (animationListener != null) {
            this.f4642u.b(animationListener);
        }
        this.f4642u.clearAnimation();
        this.f4642u.startAnimation(this.M);
    }

    private void d() {
        this.f4642u = new androidx.swiperefreshlayout.widget.a(getContext(), -328966);
        androidx.swiperefreshlayout.widget.b bVar = new androidx.swiperefreshlayout.widget.b(getContext());
        this.B = bVar;
        bVar.l(1);
        this.f4642u.setImageDrawable(this.B);
        this.f4642u.setVisibility(8);
        addView(this.f4642u);
    }

    private void e() {
        if (this.f4622a == null) {
            for (int i10 = 0; i10 < getChildCount(); i10++) {
                View childAt = getChildAt(i10);
                if (!childAt.equals(this.f4642u)) {
                    this.f4622a = childAt;
                    return;
                }
            }
        }
    }

    private void f(float f10) {
        if (f10 > this.f4626e) {
            l(true, true);
            return;
        }
        this.f4624c = false;
        this.B.j(0.0f, 0.0f);
        b(this.f4634m, !this.f4639r ? new e() : null);
        this.B.d(false);
    }

    private boolean g(Animation animation) {
        return (animation == null || !animation.hasStarted() || animation.hasEnded()) ? false : true;
    }

    private void h(float f10) {
        this.B.d(true);
        float min = Math.min(1.0f, Math.abs(f10 / this.f4626e));
        float max = (((float) Math.max(min - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float abs = Math.abs(f10) - this.f4626e;
        int i10 = this.A;
        if (i10 <= 0) {
            i10 = this.J ? this.f4647z - this.f4646y : this.f4647z;
        }
        float f11 = i10;
        double max2 = Math.max(0.0f, Math.min(abs, f11 * 2.0f) / f11) / 4.0f;
        float pow = ((float) (max2 - Math.pow(max2, 2.0d))) * 2.0f;
        int i11 = this.f4646y + ((int) ((f11 * min) + (f11 * pow * 2.0f)));
        if (this.f4642u.getVisibility() != 0) {
            this.f4642u.setVisibility(0);
        }
        if (!this.f4639r) {
            this.f4642u.setScaleX(1.0f);
            this.f4642u.setScaleY(1.0f);
        }
        if (this.f4639r) {
            setAnimationProgress(Math.min(1.0f, f10 / this.f4626e));
        }
        if (f10 < this.f4626e) {
            if (this.B.getAlpha() > 76 && !g(this.E)) {
                p();
            }
        } else if (this.B.getAlpha() < 255 && !g(this.F)) {
            o();
        }
        this.B.j(0.0f, Math.min(0.8f, max * 0.8f));
        this.B.e(Math.min(1.0f, max));
        this.B.g((((max * 0.4f) - 0.25f) + (pow * 2.0f)) * 0.5f);
        setTargetOffsetTopAndBottom(i11 - this.f4634m);
    }

    private void j(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f4638q) {
            this.f4638q = motionEvent.getPointerId(actionIndex == 0 ? 1 : 0);
        }
    }

    private void l(boolean z10, boolean z11) {
        if (this.f4624c != z10) {
            this.H = z11;
            e();
            this.f4624c = z10;
            if (z10) {
                a(this.f4634m, this.K);
            } else {
                q(this.K);
            }
        }
    }

    private Animation m(int i10, int i11) {
        d dVar = new d(i10, i11);
        dVar.setDuration(300L);
        this.f4642u.b(null);
        this.f4642u.clearAnimation();
        this.f4642u.startAnimation(dVar);
        return dVar;
    }

    private void n(float f10) {
        float f11 = this.f4636o;
        float f12 = f10 - f11;
        int i10 = this.f4625d;
        if (f12 <= i10 || this.f4637p) {
            return;
        }
        this.f4635n = f11 + i10;
        this.f4637p = true;
        this.B.setAlpha(76);
    }

    private void o() {
        this.F = m(this.B.getAlpha(), j3.f23711c);
    }

    private void p() {
        this.E = m(this.B.getAlpha(), 76);
    }

    private void r(int i10, Animation.AnimationListener animationListener) {
        this.f4644w = i10;
        this.f4645x = this.f4642u.getScaleX();
        h hVar = new h();
        this.G = hVar;
        hVar.setDuration(150L);
        if (animationListener != null) {
            this.f4642u.b(animationListener);
        }
        this.f4642u.clearAnimation();
        this.f4642u.startAnimation(this.G);
    }

    private void s(Animation.AnimationListener animationListener) {
        this.f4642u.setVisibility(0);
        this.B.setAlpha(j3.f23711c);
        b bVar = new b();
        this.C = bVar;
        bVar.setDuration(this.f4633l);
        if (animationListener != null) {
            this.f4642u.b(animationListener);
        }
        this.f4642u.clearAnimation();
        this.f4642u.startAnimation(this.C);
    }

    private void setColorViewAlpha(int i10) {
        this.f4642u.getBackground().setAlpha(i10);
        this.B.setAlpha(i10);
    }

    public boolean c() {
        View view = this.f4622a;
        return view instanceof ListView ? androidx.core.widget.g.a((ListView) view, -1) : view.canScrollVertically(-1);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        return this.f4629h.a(f10, f11, z10);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f10, float f11) {
        return this.f4629h.b(f10, f11);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return this.f4629h.c(i10, i11, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr) {
        return this.f4629h.f(i10, i11, i12, i13, iArr);
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i10, int i11) {
        int i12 = this.f4643v;
        return i12 < 0 ? i11 : i11 == i10 + (-1) ? i12 : i11 >= i12 ? i11 + 1 : i11;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f4628g.a();
    }

    public int getProgressCircleDiameter() {
        return this.I;
    }

    public int getProgressViewEndOffset() {
        return this.f4647z;
    }

    public int getProgressViewStartOffset() {
        return this.f4646y;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return this.f4629h.k();
    }

    void i(float f10) {
        setTargetOffsetTopAndBottom((this.f4644w + ((int) ((this.f4646y - r0) * f10))) - this.f4642u.getTop());
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.f4629h.m();
    }

    void k() {
        this.f4642u.clearAnimation();
        this.B.stop();
        this.f4642u.setVisibility(8);
        setColorViewAlpha(j3.f23711c);
        if (this.f4639r) {
            setAnimationProgress(0.0f);
        } else {
            setTargetOffsetTopAndBottom(this.f4646y - this.f4634m);
        }
        this.f4634m = this.f4642u.getTop();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        e();
        int actionMasked = motionEvent.getActionMasked();
        if (this.f4640s && actionMasked == 0) {
            this.f4640s = false;
        }
        if (!isEnabled() || this.f4640s || c() || this.f4624c || this.f4632k) {
            return false;
        }
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    int i10 = this.f4638q;
                    if (i10 == -1) {
                        Log.e(N, "Got ACTION_MOVE event but don't have an active pointer id.");
                        return false;
                    }
                    int findPointerIndex = motionEvent.findPointerIndex(i10);
                    if (findPointerIndex < 0) {
                        return false;
                    }
                    n(motionEvent.getY(findPointerIndex));
                } else if (actionMasked != 3) {
                    if (actionMasked == 6) {
                        j(motionEvent);
                    }
                }
            }
            this.f4637p = false;
            this.f4638q = -1;
        } else {
            setTargetOffsetTopAndBottom(this.f4646y - this.f4642u.getTop());
            int pointerId = motionEvent.getPointerId(0);
            this.f4638q = pointerId;
            this.f4637p = false;
            int findPointerIndex2 = motionEvent.findPointerIndex(pointerId);
            if (findPointerIndex2 < 0) {
                return false;
            }
            this.f4636o = motionEvent.getY(findPointerIndex2);
        }
        return this.f4637p;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.f4622a == null) {
            e();
        }
        View view = this.f4622a;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        int measuredWidth2 = this.f4642u.getMeasuredWidth();
        int measuredHeight2 = this.f4642u.getMeasuredHeight();
        int i14 = measuredWidth / 2;
        int i15 = measuredWidth2 / 2;
        int i16 = this.f4634m;
        this.f4642u.layout(i14 - i15, i16, i14 + i15, measuredHeight2 + i16);
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f4622a == null) {
            e();
        }
        View view = this.f4622a;
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), Ints.MAX_POWER_OF_TWO), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), Ints.MAX_POWER_OF_TWO));
        this.f4642u.measure(View.MeasureSpec.makeMeasureSpec(this.I, Ints.MAX_POWER_OF_TWO), View.MeasureSpec.makeMeasureSpec(this.I, Ints.MAX_POWER_OF_TWO));
        this.f4643v = -1;
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            if (getChildAt(i12) == this.f4642u) {
                this.f4643v = i12;
                return;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        return dispatchNestedFling(f10, f11, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f10, float f11) {
        return dispatchNestedPreFling(f10, f11);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
        if (i11 > 0) {
            float f10 = this.f4627f;
            if (f10 > 0.0f) {
                float f11 = i11;
                if (f11 > f10) {
                    iArr[1] = i11 - ((int) f10);
                    this.f4627f = 0.0f;
                } else {
                    this.f4627f = f10 - f11;
                    iArr[1] = i11;
                }
                h(this.f4627f);
            }
        }
        if (this.J && i11 > 0 && this.f4627f == 0.0f && Math.abs(i11 - iArr[1]) > 0) {
            this.f4642u.setVisibility(8);
        }
        int[] iArr2 = this.f4630i;
        if (dispatchNestedPreScroll(i10 - iArr[0], i11 - iArr[1], iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        dispatchNestedScroll(i10, i11, i12, i13, this.f4631j);
        if (i13 + this.f4631j[1] >= 0 || c()) {
            return;
        }
        float abs = this.f4627f + Math.abs(r11);
        this.f4627f = abs;
        h(abs);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i10) {
        this.f4628g.b(view, view2, i10);
        startNestedScroll(i10 & 2);
        this.f4627f = 0.0f;
        this.f4632k = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i10) {
        return (!isEnabled() || this.f4640s || this.f4624c || (i10 & 2) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        this.f4628g.d(view);
        this.f4632k = false;
        float f10 = this.f4627f;
        if (f10 > 0.0f) {
            f(f10);
            this.f4627f = 0.0f;
        }
        stopNestedScroll();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (this.f4640s && actionMasked == 0) {
            this.f4640s = false;
        }
        if (!isEnabled() || this.f4640s || c() || this.f4624c || this.f4632k) {
            return false;
        }
        if (actionMasked == 0) {
            this.f4638q = motionEvent.getPointerId(0);
            this.f4637p = false;
        } else {
            if (actionMasked == 1) {
                int findPointerIndex = motionEvent.findPointerIndex(this.f4638q);
                if (findPointerIndex < 0) {
                    Log.e(N, "Got ACTION_UP event but don't have an active pointer id.");
                    return false;
                }
                if (this.f4637p) {
                    float y10 = (motionEvent.getY(findPointerIndex) - this.f4635n) * 0.5f;
                    this.f4637p = false;
                    f(y10);
                }
                this.f4638q = -1;
                return false;
            }
            if (actionMasked == 2) {
                int findPointerIndex2 = motionEvent.findPointerIndex(this.f4638q);
                if (findPointerIndex2 < 0) {
                    Log.e(N, "Got ACTION_MOVE event but have an invalid active pointer id.");
                    return false;
                }
                float y11 = motionEvent.getY(findPointerIndex2);
                n(y11);
                if (this.f4637p) {
                    float f10 = (y11 - this.f4635n) * 0.5f;
                    if (f10 <= 0.0f) {
                        return false;
                    }
                    h(f10);
                }
            } else {
                if (actionMasked == 3) {
                    return false;
                }
                if (actionMasked == 5) {
                    int actionIndex = motionEvent.getActionIndex();
                    if (actionIndex < 0) {
                        Log.e(N, "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                        return false;
                    }
                    this.f4638q = motionEvent.getPointerId(actionIndex);
                } else if (actionMasked == 6) {
                    j(motionEvent);
                }
            }
        }
        return true;
    }

    void q(Animation.AnimationListener animationListener) {
        C0078c c0078c = new C0078c();
        this.D = c0078c;
        c0078c.setDuration(150L);
        this.f4642u.b(animationListener);
        this.f4642u.clearAnimation();
        this.f4642u.startAnimation(this.D);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        View view = this.f4622a;
        if (view == null || k0.X(view)) {
            super.requestDisallowInterceptTouchEvent(z10);
        }
    }

    void setAnimationProgress(float f10) {
        this.f4642u.setScaleX(f10);
        this.f4642u.setScaleY(f10);
    }

    @Deprecated
    public void setColorScheme(int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeColors(int... iArr) {
        e();
        this.B.f(iArr);
    }

    public void setColorSchemeResources(int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i10 = 0; i10 < iArr.length; i10++) {
            iArr2[i10] = androidx.core.content.a.getColor(context, iArr[i10]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setDistanceToTriggerSync(int i10) {
        this.f4626e = i10;
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        if (z10) {
            return;
        }
        k();
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z10) {
        this.f4629h.n(z10);
    }

    public void setOnChildScrollUpCallback(i iVar) {
    }

    public void setOnRefreshListener(j jVar) {
        this.f4623b = jVar;
    }

    @Deprecated
    public void setProgressBackgroundColor(int i10) {
        setProgressBackgroundColorSchemeResource(i10);
    }

    public void setProgressBackgroundColorSchemeColor(int i10) {
        this.f4642u.setBackgroundColor(i10);
    }

    public void setProgressBackgroundColorSchemeResource(int i10) {
        setProgressBackgroundColorSchemeColor(androidx.core.content.a.getColor(getContext(), i10));
    }

    public void setRefreshing(boolean z10) {
        if (!z10 || this.f4624c == z10) {
            l(z10, false);
            return;
        }
        this.f4624c = z10;
        setTargetOffsetTopAndBottom((!this.J ? this.f4647z + this.f4646y : this.f4647z) - this.f4634m);
        this.H = false;
        s(this.K);
    }

    public void setSize(int i10) {
        if (i10 == 0 || i10 == 1) {
            this.I = (int) (getResources().getDisplayMetrics().density * (i10 == 0 ? 56.0f : 40.0f));
            this.f4642u.setImageDrawable(null);
            this.B.l(i10);
            this.f4642u.setImageDrawable(this.B);
        }
    }

    public void setSlingshotDistance(int i10) {
        this.A = i10;
    }

    void setTargetOffsetTopAndBottom(int i10) {
        this.f4642u.bringToFront();
        k0.d0(this.f4642u, i10);
        this.f4634m = this.f4642u.getTop();
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i10) {
        return this.f4629h.p(i10);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        this.f4629h.r();
    }

    public c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4624c = false;
        this.f4626e = -1.0f;
        this.f4630i = new int[2];
        this.f4631j = new int[2];
        this.f4638q = -1;
        this.f4643v = -1;
        this.K = new a();
        this.L = new f();
        this.M = new g();
        this.f4625d = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f4633l = getResources().getInteger(R.integer.config_mediumAnimTime);
        setWillNotDraw(false);
        this.f4641t = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.I = (int) (displayMetrics.density * 40.0f);
        d();
        setChildrenDrawingOrderEnabled(true);
        int i10 = (int) (displayMetrics.density * 64.0f);
        this.f4647z = i10;
        this.f4626e = i10;
        this.f4628g = new c0(this);
        this.f4629h = new z(this);
        setNestedScrollingEnabled(true);
        int i11 = -this.I;
        this.f4634m = i11;
        this.f4646y = i11;
        i(1.0f);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, O);
        setEnabled(obtainStyledAttributes.getBoolean(0, true));
        obtainStyledAttributes.recycle();
    }
}
