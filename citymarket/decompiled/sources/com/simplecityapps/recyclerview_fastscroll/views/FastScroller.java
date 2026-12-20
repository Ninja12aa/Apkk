package com.simplecityapps.recyclerview_fastscroll.views;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.annotation.Keep;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.ConnectionResult;

/* loaded from: classes3.dex */
public class FastScroller {

    /* renamed from: a, reason: collision with root package name */
    private com.simplecityapps.recyclerview_fastscroll.views.a f25774a;

    /* renamed from: b, reason: collision with root package name */
    private FastScrollPopup f25775b;

    /* renamed from: c, reason: collision with root package name */
    private int f25776c;

    /* renamed from: d, reason: collision with root package name */
    private int f25777d;

    /* renamed from: e, reason: collision with root package name */
    private Paint f25778e;

    /* renamed from: f, reason: collision with root package name */
    private Paint f25779f;

    /* renamed from: g, reason: collision with root package name */
    private int f25780g;

    /* renamed from: k, reason: collision with root package name */
    private int f25784k;

    /* renamed from: l, reason: collision with root package name */
    private int f25785l;

    /* renamed from: o, reason: collision with root package name */
    private boolean f25788o;

    /* renamed from: p, reason: collision with root package name */
    private Animator f25789p;

    /* renamed from: q, reason: collision with root package name */
    private boolean f25790q;

    /* renamed from: r, reason: collision with root package name */
    private int f25791r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f25792s;

    /* renamed from: t, reason: collision with root package name */
    private final Runnable f25793t;

    /* renamed from: u, reason: collision with root package name */
    private int f25794u;

    /* renamed from: v, reason: collision with root package name */
    private int f25795v;

    /* renamed from: w, reason: collision with root package name */
    private boolean f25796w;

    /* renamed from: x, reason: collision with root package name */
    private int f25797x;

    /* renamed from: y, reason: collision with root package name */
    private int f25798y;

    /* renamed from: h, reason: collision with root package name */
    private Rect f25781h = new Rect();

    /* renamed from: i, reason: collision with root package name */
    private Rect f25782i = new Rect();

    /* renamed from: j, reason: collision with root package name */
    private Rect f25783j = new Rect();

    /* renamed from: m, reason: collision with root package name */
    private Point f25786m = new Point(-1, -1);

    /* renamed from: n, reason: collision with root package name */
    private Point f25787n = new Point(0, 0);

    /* renamed from: z, reason: collision with root package name */
    RectF f25799z = new RectF();

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (FastScroller.this.f25788o) {
                return;
            }
            if (FastScroller.this.f25789p != null) {
                FastScroller.this.f25789p.cancel();
            }
            FastScroller fastScroller = FastScroller.this;
            int[] iArr = new int[1];
            iArr[0] = (t7.a.a(fastScroller.f25774a.getResources()) ? -1 : 1) * FastScroller.this.j();
            fastScroller.f25789p = ObjectAnimator.ofInt(fastScroller, "offsetX", iArr);
            FastScroller.this.f25789p.setInterpolator(new g0.a());
            FastScroller.this.f25789p.setDuration(200L);
            FastScroller.this.f25789p.start();
        }
    }

    class b extends RecyclerView.t {
        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.t
        public void onScrolled(RecyclerView recyclerView, int i10, int i11) {
            super.onScrolled(recyclerView, i10, i11);
            if (FastScroller.this.f25774a.isInEditMode()) {
                return;
            }
            FastScroller.this.A();
        }
    }

    class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            super.onAnimationCancel(animator);
            FastScroller.this.f25790q = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            FastScroller.this.f25790q = false;
        }
    }

    public FastScroller(Context context, com.simplecityapps.recyclerview_fastscroll.views.a aVar, AttributeSet attributeSet) {
        this.f25791r = ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED;
        this.f25792s = true;
        this.f25795v = 2030043136;
        Resources resources = context.getResources();
        this.f25774a = aVar;
        this.f25775b = new FastScrollPopup(resources, aVar);
        this.f25776c = t7.a.b(resources, 52.0f);
        this.f25777d = t7.a.b(resources, 8.0f);
        this.f25780g = t7.a.b(resources, 6.0f);
        this.f25784k = t7.a.b(resources, -24.0f);
        this.f25778e = new Paint(1);
        this.f25779f = new Paint(1);
        this.f25797x = ViewConfiguration.get(context).getScaledTouchSlop();
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, r7.a.f33469t, 0, 0);
        try {
            this.f25792s = obtainStyledAttributes.getBoolean(r7.a.f33470u, true);
            this.f25791r = obtainStyledAttributes.getInteger(r7.a.f33471v, ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED);
            this.f25796w = obtainStyledAttributes.getBoolean(r7.a.f33472w, true);
            this.f25794u = obtainStyledAttributes.getColor(r7.a.D, 2030043136);
            this.f25795v = obtainStyledAttributes.getColor(r7.a.F, 2030043136);
            int color = obtainStyledAttributes.getColor(r7.a.G, 671088640);
            int color2 = obtainStyledAttributes.getColor(r7.a.f33474y, -16777216);
            int color3 = obtainStyledAttributes.getColor(r7.a.A, -1);
            int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(r7.a.B, t7.a.c(resources, 32.0f));
            int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(r7.a.f33473x, t7.a.b(resources, 62.0f));
            int integer = obtainStyledAttributes.getInteger(r7.a.C, 0);
            int integer2 = obtainStyledAttributes.getInteger(r7.a.f33475z, 0);
            this.f25779f.setColor(color);
            this.f25778e.setColor(this.f25796w ? this.f25795v : this.f25794u);
            this.f25775b.f(color2);
            this.f25775b.j(color3);
            this.f25775b.k(dimensionPixelSize);
            this.f25775b.e(dimensionPixelSize2);
            this.f25775b.h(integer);
            this.f25775b.g(integer2);
            obtainStyledAttributes.recycle();
            this.f25793t = new a();
            this.f25774a.addOnScrollListener(new b());
            if (this.f25792s) {
                n();
            }
        } catch (Throwable th) {
            obtainStyledAttributes.recycle();
            throw th;
        }
    }

    private boolean m(int i10, int i11) {
        Rect rect = this.f25781h;
        Point point = this.f25786m;
        int i12 = point.x;
        int i13 = point.y;
        rect.set(i12, i13, this.f25780g + i12, this.f25776c + i13);
        Rect rect2 = this.f25781h;
        int i14 = this.f25784k;
        rect2.inset(i14, i14);
        return this.f25781h.contains(i10, i11);
    }

    public void A() {
        if (!this.f25790q) {
            Animator animator = this.f25789p;
            if (animator != null) {
                animator.cancel();
            }
            ObjectAnimator ofInt = ObjectAnimator.ofInt(this, "offsetX", 0);
            this.f25789p = ofInt;
            ofInt.setInterpolator(new g0.c());
            this.f25789p.setDuration(150L);
            this.f25789p.addListener(new c());
            this.f25790q = true;
            this.f25789p.start();
        }
        if (this.f25792s) {
            n();
        } else {
            f();
        }
    }

    protected void f() {
        com.simplecityapps.recyclerview_fastscroll.views.a aVar = this.f25774a;
        if (aVar != null) {
            aVar.removeCallbacks(this.f25793t);
        }
    }

    public void g(Canvas canvas) {
        Point point = this.f25786m;
        int i10 = point.x;
        if (i10 < 0 || point.y < 0) {
            return;
        }
        RectF rectF = this.f25799z;
        Point point2 = this.f25787n;
        float f10 = i10 + point2.x + (this.f25777d - this.f25780g);
        float paddingTop = point2.y + this.f25774a.getPaddingTop();
        int i11 = this.f25786m.x + this.f25787n.x;
        int i12 = this.f25780g;
        rectF.set(f10, paddingTop, i11 + i12 + (this.f25777d - i12), (this.f25774a.getHeight() + this.f25787n.y) - this.f25774a.getPaddingBottom());
        RectF rectF2 = this.f25799z;
        int i13 = this.f25780g;
        canvas.drawRoundRect(rectF2, i13, i13, this.f25779f);
        RectF rectF3 = this.f25799z;
        Point point3 = this.f25786m;
        int i14 = point3.x;
        Point point4 = this.f25787n;
        int i15 = point4.x;
        int i16 = this.f25777d;
        int i17 = this.f25780g;
        int i18 = point3.y;
        int i19 = point4.y;
        rectF3.set(i14 + i15 + ((i16 - i17) / 2), i18 + i19, i14 + i15 + i16 + ((i16 - i17) / 2), i18 + i19 + this.f25776c);
        RectF rectF4 = this.f25799z;
        int i20 = this.f25777d;
        canvas.drawRoundRect(rectF4, i20, i20, this.f25778e);
        this.f25775b.c(canvas);
    }

    @Keep
    public int getOffsetX() {
        return this.f25787n.x;
    }

    public void h(boolean z10) {
        this.f25796w = z10;
        this.f25778e.setColor(z10 ? this.f25795v : this.f25794u);
    }

    public int i() {
        return this.f25776c;
    }

    public int j() {
        return Math.max(this.f25780g, this.f25777d);
    }

    public void k(MotionEvent motionEvent, int i10, int i11, int i12, s7.a aVar) {
        int action = motionEvent.getAction();
        int y10 = (int) motionEvent.getY();
        if (action == 0) {
            if (m(i10, i11)) {
                this.f25785l = i11 - this.f25786m.y;
                return;
            }
            return;
        }
        if (action != 1) {
            if (action == 2) {
                if (!this.f25788o && m(i10, i11) && Math.abs(y10 - i11) > this.f25797x) {
                    this.f25774a.getParent().requestDisallowInterceptTouchEvent(true);
                    this.f25788o = true;
                    this.f25785l += i12 - i11;
                    this.f25775b.a(true);
                    if (aVar != null) {
                        aVar.b();
                    }
                    if (this.f25796w) {
                        this.f25778e.setColor(this.f25794u);
                    }
                }
                if (this.f25788o) {
                    int i13 = this.f25798y;
                    if (i13 == 0 || Math.abs(i13 - y10) >= this.f25797x) {
                        this.f25798y = y10;
                        boolean v02 = this.f25774a.v0();
                        float max = Math.max(0, Math.min(r7, y10 - this.f25785l)) / (this.f25774a.getHeight() - this.f25776c);
                        if (v02) {
                            max = 1.0f - max;
                        }
                        this.f25775b.i(this.f25774a.x0(max));
                        this.f25775b.a(!r5.isEmpty());
                        com.simplecityapps.recyclerview_fastscroll.views.a aVar2 = this.f25774a;
                        aVar2.invalidate(this.f25775b.m(aVar2, this.f25786m.y));
                        return;
                    }
                    return;
                }
                return;
            }
            if (action != 3) {
                return;
            }
        }
        this.f25785l = 0;
        this.f25798y = 0;
        if (this.f25788o) {
            this.f25788o = false;
            this.f25775b.a(false);
            if (aVar != null) {
                aVar.a();
            }
        }
        if (this.f25796w) {
            this.f25778e.setColor(this.f25795v);
        }
    }

    public boolean l() {
        return this.f25788o;
    }

    protected void n() {
        if (this.f25774a != null) {
            f();
            this.f25774a.postDelayed(this.f25793t, this.f25791r);
        }
    }

    public void o(int i10) {
        this.f25791r = i10;
        if (this.f25792s) {
            n();
        }
    }

    public void p(boolean z10) {
        this.f25792s = z10;
        if (z10) {
            n();
        } else {
            f();
        }
    }

    public void q(int i10, int i11) {
        Point point = this.f25787n;
        int i12 = point.x;
        if (i12 == i10 && point.y == i11) {
            return;
        }
        Rect rect = this.f25782i;
        int i13 = this.f25786m.x;
        rect.set(i13 + i12, point.y, i13 + i12 + this.f25780g, this.f25774a.getHeight() + this.f25787n.y);
        this.f25787n.set(i10, i11);
        Rect rect2 = this.f25783j;
        int i14 = this.f25786m.x;
        Point point2 = this.f25787n;
        int i15 = point2.x;
        rect2.set(i14 + i15, point2.y, i14 + i15 + this.f25780g, this.f25774a.getHeight() + this.f25787n.y);
        this.f25782i.union(this.f25783j);
        this.f25774a.invalidate(this.f25782i);
    }

    public void r(int i10) {
        this.f25775b.f(i10);
    }

    public void s(int i10) {
        this.f25775b.g(i10);
    }

    @Keep
    public void setOffsetX(int i10) {
        q(i10, this.f25787n.y);
    }

    public void t(int i10) {
        this.f25775b.j(i10);
    }

    public void u(int i10) {
        this.f25775b.k(i10);
    }

    public void v(Typeface typeface) {
        this.f25775b.l(typeface);
    }

    public void w(int i10) {
        this.f25794u = i10;
        this.f25778e.setColor(i10);
        this.f25774a.invalidate(this.f25782i);
    }

    public void x(int i10) {
        this.f25795v = i10;
        h(true);
    }

    public void y(int i10, int i11) {
        Point point = this.f25786m;
        int i12 = point.x;
        if (i12 == i10 && point.y == i11) {
            return;
        }
        Rect rect = this.f25782i;
        Point point2 = this.f25787n;
        int i13 = point2.x;
        rect.set(i12 + i13, point2.y, i12 + i13 + this.f25780g, this.f25774a.getHeight() + this.f25787n.y);
        this.f25786m.set(i10, i11);
        Rect rect2 = this.f25783j;
        int i14 = this.f25786m.x;
        Point point3 = this.f25787n;
        int i15 = point3.x;
        rect2.set(i14 + i15, point3.y, i14 + i15 + this.f25780g, this.f25774a.getHeight() + this.f25787n.y);
        this.f25782i.union(this.f25783j);
        this.f25774a.invalidate(this.f25782i);
    }

    public void z(int i10) {
        this.f25779f.setColor(i10);
        this.f25774a.invalidate(this.f25782i);
    }
}
