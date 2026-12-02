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
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.core.content.ContextCompat;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.NestedScrollingParent;
import androidx.core.view.ViewCompat;
import androidx.core.view.l;
import androidx.core.view.m;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class SwipeRefreshLayout extends ViewGroup implements NestedScrollingParent, NestedScrollingChild {
    private static final String R = "SwipeRefreshLayout";
    private static final int[] S = {R.attr.enabled};
    float A;
    protected int B;
    int C;
    int D;
    CircularProgressDrawable E;
    private Animation F;
    private Animation G;
    private Animation H;
    private Animation I;
    private Animation J;
    boolean K;
    private int L;
    boolean M;
    private OnChildScrollUpCallback N;
    private Animation.AnimationListener O;
    private final Animation P;
    private final Animation Q;

    /* renamed from: b, reason: collision with root package name */
    private View f4501b;

    /* renamed from: e, reason: collision with root package name */
    OnRefreshListener f4502e;

    /* renamed from: f, reason: collision with root package name */
    boolean f4503f;

    /* renamed from: g, reason: collision with root package name */
    private int f4504g;

    /* renamed from: h, reason: collision with root package name */
    private float f4505h;

    /* renamed from: i, reason: collision with root package name */
    private float f4506i;

    /* renamed from: j, reason: collision with root package name */
    private final m f4507j;

    /* renamed from: k, reason: collision with root package name */
    private final l f4508k;

    /* renamed from: l, reason: collision with root package name */
    private final int[] f4509l;

    /* renamed from: m, reason: collision with root package name */
    private final int[] f4510m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f4511n;

    /* renamed from: o, reason: collision with root package name */
    private int f4512o;

    /* renamed from: p, reason: collision with root package name */
    int f4513p;

    /* renamed from: q, reason: collision with root package name */
    private float f4514q;

    /* renamed from: r, reason: collision with root package name */
    private float f4515r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f4516s;

    /* renamed from: t, reason: collision with root package name */
    private int f4517t;

    /* renamed from: u, reason: collision with root package name */
    boolean f4518u;

    /* renamed from: v, reason: collision with root package name */
    private boolean f4519v;

    /* renamed from: w, reason: collision with root package name */
    private final DecelerateInterpolator f4520w;

    /* renamed from: x, reason: collision with root package name */
    androidx.swiperefreshlayout.widget.a f4521x;

    /* renamed from: y, reason: collision with root package name */
    private int f4522y;

    /* renamed from: z, reason: collision with root package name */
    protected int f4523z;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface OnChildScrollUpCallback {
        boolean a(SwipeRefreshLayout swipeRefreshLayout, View view);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public interface OnRefreshListener {
        void a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class b extends Animation {
        b() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f6, Transformation transformation) {
            SwipeRefreshLayout.this.setAnimationProgress(f6);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class c extends Animation {
        c() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f6, Transformation transformation) {
            SwipeRefreshLayout.this.setAnimationProgress(1.0f - f6);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class d extends Animation {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f4527b;

        /* renamed from: e, reason: collision with root package name */
        final /* synthetic */ int f4528e;

        d(int i6, int i7) {
            this.f4527b = i6;
            this.f4528e = i7;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f6, Transformation transformation) {
            SwipeRefreshLayout.this.E.setAlpha((int) (this.f4527b + ((this.f4528e - r0) * f6)));
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class f extends Animation {
        f() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f6, Transformation transformation) {
            int i6;
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (!swipeRefreshLayout.M) {
                i6 = swipeRefreshLayout.C - Math.abs(swipeRefreshLayout.B);
            } else {
                i6 = swipeRefreshLayout.C;
            }
            SwipeRefreshLayout swipeRefreshLayout2 = SwipeRefreshLayout.this;
            SwipeRefreshLayout.this.setTargetOffsetTopAndBottom((swipeRefreshLayout2.f4523z + ((int) ((i6 - r1) * f6))) - swipeRefreshLayout2.f4521x.getTop());
            SwipeRefreshLayout.this.E.e(1.0f - f6);
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class g extends Animation {
        g() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f6, Transformation transformation) {
            SwipeRefreshLayout.this.i(f6);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class h extends Animation {
        h() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f6, Transformation transformation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            float f7 = swipeRefreshLayout.A;
            swipeRefreshLayout.setAnimationProgress(f7 + ((-f7) * f6));
            SwipeRefreshLayout.this.i(f6);
        }
    }

    public SwipeRefreshLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4503f = false;
        this.f4505h = -1.0f;
        this.f4509l = new int[2];
        this.f4510m = new int[2];
        this.f4517t = -1;
        this.f4522y = -1;
        this.O = new a();
        this.P = new f();
        this.Q = new g();
        this.f4504g = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f4512o = getResources().getInteger(R.integer.config_mediumAnimTime);
        setWillNotDraw(false);
        this.f4520w = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.L = (int) (displayMetrics.density * 40.0f);
        d();
        setChildrenDrawingOrderEnabled(true);
        int i6 = (int) (displayMetrics.density * 64.0f);
        this.C = i6;
        this.f4505h = i6;
        this.f4507j = new m(this);
        this.f4508k = new l(this);
        setNestedScrollingEnabled(true);
        int i7 = -this.L;
        this.f4513p = i7;
        this.B = i7;
        i(1.0f);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, S);
        setEnabled(obtainStyledAttributes.getBoolean(0, true));
        obtainStyledAttributes.recycle();
    }

    private void a(int i6, Animation.AnimationListener animationListener) {
        this.f4523z = i6;
        this.P.reset();
        this.P.setDuration(200L);
        this.P.setInterpolator(this.f4520w);
        if (animationListener != null) {
            this.f4521x.b(animationListener);
        }
        this.f4521x.clearAnimation();
        this.f4521x.startAnimation(this.P);
    }

    private void b(int i6, Animation.AnimationListener animationListener) {
        if (this.f4518u) {
            x(i6, animationListener);
            return;
        }
        this.f4523z = i6;
        this.Q.reset();
        this.Q.setDuration(200L);
        this.Q.setInterpolator(this.f4520w);
        if (animationListener != null) {
            this.f4521x.b(animationListener);
        }
        this.f4521x.clearAnimation();
        this.f4521x.startAnimation(this.Q);
    }

    private void d() {
        this.f4521x = new androidx.swiperefreshlayout.widget.a(getContext(), -328966);
        CircularProgressDrawable circularProgressDrawable = new CircularProgressDrawable(getContext());
        this.E = circularProgressDrawable;
        circularProgressDrawable.l(1);
        this.f4521x.setImageDrawable(this.E);
        this.f4521x.setVisibility(8);
        addView(this.f4521x);
    }

    private void e() {
        if (this.f4501b == null) {
            for (int i6 = 0; i6 < getChildCount(); i6++) {
                View childAt = getChildAt(i6);
                if (!childAt.equals(this.f4521x)) {
                    this.f4501b = childAt;
                    return;
                }
            }
        }
    }

    private void f(float f6) {
        e eVar;
        if (f6 > this.f4505h) {
            r(true, true);
            return;
        }
        this.f4503f = false;
        this.E.j(0.0f, 0.0f);
        if (!this.f4518u) {
            eVar = new e();
        } else {
            eVar = null;
        }
        b(this.f4513p, eVar);
        this.E.d(false);
    }

    private boolean g(Animation animation) {
        if (animation != null && animation.hasStarted() && !animation.hasEnded()) {
            return true;
        }
        return false;
    }

    private void h(float f6) {
        this.E.d(true);
        float min = Math.min(1.0f, Math.abs(f6 / this.f4505h));
        float max = (((float) Math.max(min - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float abs = Math.abs(f6) - this.f4505h;
        int i6 = this.D;
        if (i6 <= 0) {
            if (this.M) {
                i6 = this.C - this.B;
            } else {
                i6 = this.C;
            }
        }
        float f7 = i6;
        double max2 = Math.max(0.0f, Math.min(abs, f7 * 2.0f) / f7) / 4.0f;
        float pow = ((float) (max2 - Math.pow(max2, 2.0d))) * 2.0f;
        int i7 = this.B + ((int) ((f7 * min) + (f7 * pow * 2.0f)));
        if (this.f4521x.getVisibility() != 0) {
            this.f4521x.setVisibility(0);
        }
        if (!this.f4518u) {
            this.f4521x.setScaleX(1.0f);
            this.f4521x.setScaleY(1.0f);
        }
        if (this.f4518u) {
            setAnimationProgress(Math.min(1.0f, f6 / this.f4505h));
        }
        if (f6 < this.f4505h) {
            if (this.E.getAlpha() > 76 && !g(this.H)) {
                v();
            }
        } else if (this.E.getAlpha() < 255 && !g(this.I)) {
            u();
        }
        this.E.j(0.0f, Math.min(0.8f, max * 0.8f));
        this.E.e(Math.min(1.0f, max));
        this.E.g((((max * 0.4f) - 0.25f) + (pow * 2.0f)) * 0.5f);
        setTargetOffsetTopAndBottom(i7 - this.f4513p);
    }

    private void p(MotionEvent motionEvent) {
        int i6;
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f4517t) {
            if (actionIndex == 0) {
                i6 = 1;
            } else {
                i6 = 0;
            }
            this.f4517t = motionEvent.getPointerId(i6);
        }
    }

    private void r(boolean z6, boolean z7) {
        if (this.f4503f != z6) {
            this.K = z7;
            e();
            this.f4503f = z6;
            if (z6) {
                a(this.f4513p, this.O);
            } else {
                w(this.O);
            }
        }
    }

    private Animation s(int i6, int i7) {
        d dVar = new d(i6, i7);
        dVar.setDuration(300L);
        this.f4521x.b(null);
        this.f4521x.clearAnimation();
        this.f4521x.startAnimation(dVar);
        return dVar;
    }

    private void setColorViewAlpha(int i6) {
        this.f4521x.getBackground().setAlpha(i6);
        this.E.setAlpha(i6);
    }

    private void t(float f6) {
        float f7 = this.f4515r;
        float f8 = f6 - f7;
        int i6 = this.f4504g;
        if (f8 > i6 && !this.f4516s) {
            this.f4514q = f7 + i6;
            this.f4516s = true;
            this.E.setAlpha(76);
        }
    }

    private void u() {
        this.I = s(this.E.getAlpha(), 255);
    }

    private void v() {
        this.H = s(this.E.getAlpha(), 76);
    }

    private void x(int i6, Animation.AnimationListener animationListener) {
        this.f4523z = i6;
        this.A = this.f4521x.getScaleX();
        h hVar = new h();
        this.J = hVar;
        hVar.setDuration(150L);
        if (animationListener != null) {
            this.f4521x.b(animationListener);
        }
        this.f4521x.clearAnimation();
        this.f4521x.startAnimation(this.J);
    }

    private void y(Animation.AnimationListener animationListener) {
        this.f4521x.setVisibility(0);
        this.E.setAlpha(255);
        b bVar = new b();
        this.F = bVar;
        bVar.setDuration(this.f4512o);
        if (animationListener != null) {
            this.f4521x.b(animationListener);
        }
        this.f4521x.clearAnimation();
        this.f4521x.startAnimation(this.F);
    }

    public boolean c() {
        OnChildScrollUpCallback onChildScrollUpCallback = this.N;
        if (onChildScrollUpCallback != null) {
            return onChildScrollUpCallback.a(this, this.f4501b);
        }
        View view = this.f4501b;
        if (view instanceof ListView) {
            return androidx.core.widget.g.a((ListView) view, -1);
        }
        return view.canScrollVertically(-1);
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f6, float f7, boolean z6) {
        return this.f4508k.a(f6, f7, z6);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f6, float f7) {
        return this.f4508k.b(f6, f7);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i6, int i7, int[] iArr, int[] iArr2) {
        return this.f4508k.c(i6, i7, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i6, int i7, int i8, int i9, int[] iArr) {
        return this.f4508k.f(i6, i7, i8, i9, iArr);
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i6, int i7) {
        int i8 = this.f4522y;
        if (i8 >= 0) {
            if (i7 == i6 - 1) {
                return i8;
            }
            if (i7 >= i8) {
                return i7 + 1;
            }
            return i7;
        }
        return i7;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.f4507j.a();
    }

    public int getProgressCircleDiameter() {
        return this.L;
    }

    public int getProgressViewEndOffset() {
        return this.C;
    }

    public int getProgressViewStartOffset() {
        return this.B;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return this.f4508k.j();
    }

    void i(float f6) {
        setTargetOffsetTopAndBottom((this.f4523z + ((int) ((this.B - r0) * f6))) - this.f4521x.getTop());
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return this.f4508k.l();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q();
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        e();
        int actionMasked = motionEvent.getActionMasked();
        if (this.f4519v && actionMasked == 0) {
            this.f4519v = false;
        }
        if (!isEnabled() || this.f4519v || c() || this.f4503f || this.f4511n) {
            return false;
        }
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked == 6) {
                            p(motionEvent);
                        }
                    }
                } else {
                    int i6 = this.f4517t;
                    if (i6 == -1) {
                        Log.e(R, "Got ACTION_MOVE event but don't have an active pointer id.");
                        return false;
                    }
                    int findPointerIndex = motionEvent.findPointerIndex(i6);
                    if (findPointerIndex < 0) {
                        return false;
                    }
                    t(motionEvent.getY(findPointerIndex));
                }
            }
            this.f4516s = false;
            this.f4517t = -1;
        } else {
            setTargetOffsetTopAndBottom(this.B - this.f4521x.getTop());
            int pointerId = motionEvent.getPointerId(0);
            this.f4517t = pointerId;
            this.f4516s = false;
            int findPointerIndex2 = motionEvent.findPointerIndex(pointerId);
            if (findPointerIndex2 < 0) {
                return false;
            }
            this.f4515r = motionEvent.getY(findPointerIndex2);
        }
        return this.f4516s;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z6, int i6, int i7, int i8, int i9) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() != 0) {
            if (this.f4501b == null) {
                e();
            }
            View view = this.f4501b;
            if (view == null) {
                return;
            }
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
            int measuredWidth2 = this.f4521x.getMeasuredWidth();
            int measuredHeight2 = this.f4521x.getMeasuredHeight();
            int i10 = measuredWidth / 2;
            int i11 = measuredWidth2 / 2;
            int i12 = this.f4513p;
            this.f4521x.layout(i10 - i11, i12, i10 + i11, measuredHeight2 + i12);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i6, int i7) {
        super.onMeasure(i6, i7);
        if (this.f4501b == null) {
            e();
        }
        View view = this.f4501b;
        if (view != null) {
            view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
            this.f4521x.measure(View.MeasureSpec.makeMeasureSpec(this.L, 1073741824), View.MeasureSpec.makeMeasureSpec(this.L, 1073741824));
            this.f4522y = -1;
            for (int i8 = 0; i8 < getChildCount(); i8++) {
                if (getChildAt(i8) == this.f4521x) {
                    this.f4522y = i8;
                    return;
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f6, float f7, boolean z6) {
        return dispatchNestedFling(f6, f7, z6);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f6, float f7) {
        return dispatchNestedPreFling(f6, f7);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i6, int i7, int[] iArr) {
        if (i7 > 0) {
            float f6 = this.f4506i;
            if (f6 > 0.0f) {
                float f7 = i7;
                if (f7 > f6) {
                    iArr[1] = i7 - ((int) f6);
                    this.f4506i = 0.0f;
                } else {
                    this.f4506i = f6 - f7;
                    iArr[1] = i7;
                }
                h(this.f4506i);
            }
        }
        if (this.M && i7 > 0 && this.f4506i == 0.0f && Math.abs(i7 - iArr[1]) > 0) {
            this.f4521x.setVisibility(8);
        }
        int[] iArr2 = this.f4509l;
        if (dispatchNestedPreScroll(i6 - iArr[0], i7 - iArr[1], iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i6, int i7, int i8, int i9) {
        dispatchNestedScroll(i6, i7, i8, i9, this.f4510m);
        if (i9 + this.f4510m[1] < 0 && !c()) {
            float abs = this.f4506i + Math.abs(r11);
            this.f4506i = abs;
            h(abs);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i6) {
        this.f4507j.b(view, view2, i6);
        startNestedScroll(i6 & 2);
        this.f4506i = 0.0f;
        this.f4511n = true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i6) {
        if (isEnabled() && !this.f4519v && !this.f4503f && (i6 & 2) != 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        this.f4507j.d(view);
        this.f4511n = false;
        float f6 = this.f4506i;
        if (f6 > 0.0f) {
            f(f6);
            this.f4506i = 0.0f;
        }
        stopNestedScroll();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (this.f4519v && actionMasked == 0) {
            this.f4519v = false;
        }
        if (!isEnabled() || this.f4519v || c() || this.f4503f || this.f4511n) {
            return false;
        }
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked == 3) {
                        return false;
                    }
                    if (actionMasked != 5) {
                        if (actionMasked == 6) {
                            p(motionEvent);
                        }
                    } else {
                        int actionIndex = motionEvent.getActionIndex();
                        if (actionIndex < 0) {
                            Log.e(R, "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                            return false;
                        }
                        this.f4517t = motionEvent.getPointerId(actionIndex);
                    }
                } else {
                    int findPointerIndex = motionEvent.findPointerIndex(this.f4517t);
                    if (findPointerIndex < 0) {
                        Log.e(R, "Got ACTION_MOVE event but have an invalid active pointer id.");
                        return false;
                    }
                    float y6 = motionEvent.getY(findPointerIndex);
                    t(y6);
                    if (this.f4516s) {
                        float f6 = (y6 - this.f4514q) * 0.5f;
                        if (f6 <= 0.0f) {
                            return false;
                        }
                        h(f6);
                    }
                }
            } else {
                int findPointerIndex2 = motionEvent.findPointerIndex(this.f4517t);
                if (findPointerIndex2 < 0) {
                    Log.e(R, "Got ACTION_UP event but don't have an active pointer id.");
                    return false;
                }
                if (this.f4516s) {
                    float y7 = (motionEvent.getY(findPointerIndex2) - this.f4514q) * 0.5f;
                    this.f4516s = false;
                    f(y7);
                }
                this.f4517t = -1;
                return false;
            }
        } else {
            this.f4517t = motionEvent.getPointerId(0);
            this.f4516s = false;
        }
        return true;
    }

    void q() {
        this.f4521x.clearAnimation();
        this.E.stop();
        this.f4521x.setVisibility(8);
        setColorViewAlpha(255);
        if (this.f4518u) {
            setAnimationProgress(0.0f);
        } else {
            setTargetOffsetTopAndBottom(this.B - this.f4513p);
        }
        this.f4513p = this.f4521x.getTop();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z6) {
        View view = this.f4501b;
        if (view != null && !ViewCompat.V(view)) {
            return;
        }
        super.requestDisallowInterceptTouchEvent(z6);
    }

    void setAnimationProgress(float f6) {
        this.f4521x.setScaleX(f6);
        this.f4521x.setScaleY(f6);
    }

    @Deprecated
    public void setColorScheme(@ColorRes int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeColors(@ColorInt int... iArr) {
        e();
        this.E.f(iArr);
    }

    public void setColorSchemeResources(@ColorRes int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i6 = 0; i6 < iArr.length; i6++) {
            iArr2[i6] = ContextCompat.c(context, iArr[i6]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setDistanceToTriggerSync(int i6) {
        this.f4505h = i6;
    }

    @Override // android.view.View
    public void setEnabled(boolean z6) {
        super.setEnabled(z6);
        if (!z6) {
            q();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z6) {
        this.f4508k.m(z6);
    }

    public void setOnChildScrollUpCallback(@Nullable OnChildScrollUpCallback onChildScrollUpCallback) {
        this.N = onChildScrollUpCallback;
    }

    public void setOnRefreshListener(@Nullable OnRefreshListener onRefreshListener) {
        this.f4502e = onRefreshListener;
    }

    @Deprecated
    public void setProgressBackgroundColor(int i6) {
        setProgressBackgroundColorSchemeResource(i6);
    }

    public void setProgressBackgroundColorSchemeColor(@ColorInt int i6) {
        this.f4521x.setBackgroundColor(i6);
    }

    public void setProgressBackgroundColorSchemeResource(@ColorRes int i6) {
        setProgressBackgroundColorSchemeColor(ContextCompat.c(getContext(), i6));
    }

    public void setRefreshing(boolean z6) {
        int i6;
        if (z6 && this.f4503f != z6) {
            this.f4503f = z6;
            if (!this.M) {
                i6 = this.C + this.B;
            } else {
                i6 = this.C;
            }
            setTargetOffsetTopAndBottom(i6 - this.f4513p);
            this.K = false;
            y(this.O);
            return;
        }
        r(z6, false);
    }

    public void setSize(int i6) {
        if (i6 != 0 && i6 != 1) {
            return;
        }
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        if (i6 == 0) {
            this.L = (int) (displayMetrics.density * 56.0f);
        } else {
            this.L = (int) (displayMetrics.density * 40.0f);
        }
        this.f4521x.setImageDrawable(null);
        this.E.l(i6);
        this.f4521x.setImageDrawable(this.E);
    }

    public void setSlingshotDistance(@Px int i6) {
        this.D = i6;
    }

    void setTargetOffsetTopAndBottom(int i6) {
        this.f4521x.bringToFront();
        ViewCompat.a0(this.f4521x, i6);
        this.f4513p = this.f4521x.getTop();
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i6) {
        return this.f4508k.o(i6);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        this.f4508k.q();
    }

    void w(Animation.AnimationListener animationListener) {
        c cVar = new c();
        this.G = cVar;
        cVar.setDuration(150L);
        this.f4521x.b(animationListener);
        this.f4521x.clearAnimation();
        this.f4521x.startAnimation(this.G);
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a implements Animation.AnimationListener {
        a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            OnRefreshListener onRefreshListener;
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (swipeRefreshLayout.f4503f) {
                swipeRefreshLayout.E.setAlpha(255);
                SwipeRefreshLayout.this.E.start();
                SwipeRefreshLayout swipeRefreshLayout2 = SwipeRefreshLayout.this;
                if (swipeRefreshLayout2.K && (onRefreshListener = swipeRefreshLayout2.f4502e) != null) {
                    onRefreshListener.a();
                }
                SwipeRefreshLayout swipeRefreshLayout3 = SwipeRefreshLayout.this;
                swipeRefreshLayout3.f4513p = swipeRefreshLayout3.f4521x.getTop();
                return;
            }
            swipeRefreshLayout.q();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class e implements Animation.AnimationListener {
        e() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (!swipeRefreshLayout.f4518u) {
                swipeRefreshLayout.w(null);
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }
}
