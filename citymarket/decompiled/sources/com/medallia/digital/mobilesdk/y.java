package com.medallia.digital.mobilesdk;

import android.annotation.SuppressLint;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.medallia.digital.mobilesdk.i1;

/* loaded from: classes3.dex */
class y implements View.OnTouchListener {

    /* renamed from: n, reason: collision with root package name */
    private static final int f24773n = 100;

    /* renamed from: o, reason: collision with root package name */
    private static final int f24774o = 10;

    /* renamed from: p, reason: collision with root package name */
    private static final float f24775p = 2.0f;

    /* renamed from: a, reason: collision with root package name */
    private final i1.c f24776a;

    /* renamed from: c, reason: collision with root package name */
    private int f24778c;

    /* renamed from: d, reason: collision with root package name */
    private c f24779d;

    /* renamed from: e, reason: collision with root package name */
    private float f24780e;

    /* renamed from: f, reason: collision with root package name */
    private float f24781f;

    /* renamed from: g, reason: collision with root package name */
    private float f24782g;

    /* renamed from: h, reason: collision with root package name */
    private float f24783h;

    /* renamed from: i, reason: collision with root package name */
    private long f24784i;

    /* renamed from: j, reason: collision with root package name */
    private long f24785j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f24786k;

    /* renamed from: l, reason: collision with root package name */
    private final boolean f24787l;

    /* renamed from: m, reason: collision with root package name */
    private Rect f24788m = new Rect(0, 0, 0, 0);

    /* renamed from: b, reason: collision with root package name */
    private final GestureDetector f24777b = new GestureDetector(g4.c().b(), new b());

    private class b extends GestureDetector.SimpleOnGestureListener {
        private b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            return true;
        }
    }

    private enum c {
        TOP,
        BOTTOM,
        LEFT,
        RIGHT
    }

    y(i1 i1Var, boolean z10, k4 k4Var) {
        this.f24776a = i1Var.f23612b;
        this.f24787l = z10;
        WindowManager windowManager = (WindowManager) g4.c().a().getSystemService("window");
        if (windowManager != null) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getSize(point);
            defaultDisplay.getRealSize(point);
            this.f24778c = point.y;
        }
    }

    private void a() {
        this.f24782g = 0.0f;
        this.f24780e = 0.0f;
        this.f24781f = 0.0f;
        this.f24783h = 0.0f;
        this.f24785j = 0L;
        this.f24784i = 0L;
        this.f24786k = false;
        this.f24779d = null;
    }

    private boolean b() {
        if (this.f24785j - this.f24784i <= 10) {
            return false;
        }
        this.f24784i = 0L;
        this.f24785j = 0L;
        return true;
    }

    protected void c() {
    }

    protected void d() {
    }

    protected void e() {
    }

    protected void f() {
    }

    protected void g() {
    }

    protected void h() {
    }

    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.f24777b.onTouchEvent(motionEvent)) {
            int rawY = (int) motionEvent.getRawY();
            int rawX = (int) motionEvent.getRawX();
            if (motionEvent.getAction() == 0) {
                this.f24784i = motionEvent.getEventTime();
                this.f24780e = motionEvent.getRawY();
                this.f24782g = motionEvent.getRawX();
            }
            if (motionEvent.getAction() == 1) {
                a(view);
            }
            if (motionEvent.getAction() == 2) {
                a(view, motionEvent, rawY, rawX);
            }
        } else if (this.f24787l) {
            c();
        }
        return true;
    }

    protected void a(Rect rect) {
        this.f24788m = rect;
    }

    private void a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        c cVar = this.f24779d;
        if (cVar == c.TOP) {
            if (Math.abs(layoutParams.topMargin) < view.getHeight() / 2.0f) {
                layoutParams.topMargin = this.f24788m.top;
                view.setLayoutParams(layoutParams);
            } else {
                h();
            }
        } else if (cVar != c.BOTTOM) {
            if (cVar == c.LEFT) {
                if (Math.abs(layoutParams.rightMargin) >= view.getWidth() / 2.0f) {
                    f();
                }
                Rect rect = this.f24788m;
                layoutParams.rightMargin = rect.right;
                layoutParams.leftMargin = rect.left;
            } else if (cVar == c.RIGHT) {
                if (Math.abs(layoutParams.leftMargin) >= view.getWidth() / 2.0f) {
                    g();
                }
                Rect rect2 = this.f24788m;
                layoutParams.rightMargin = rect2.right;
                layoutParams.leftMargin = rect2.left;
            }
            view.setLayoutParams(layoutParams);
        } else if (Math.abs(layoutParams.bottomMargin) < view.getHeight() / 2.0f) {
            layoutParams.bottomMargin = this.f24788m.bottom;
            view.setLayoutParams(layoutParams);
        } else {
            e();
        }
        a();
    }

    private void a(View view, MotionEvent motionEvent, int i10, int i11) {
        int i12;
        k4 k4Var;
        c cVar;
        this.f24781f = motionEvent.getRawY();
        this.f24783h = motionEvent.getRawX();
        this.f24785j = motionEvent.getEventTime();
        if (!this.f24786k) {
            if (Math.abs(this.f24780e - this.f24781f) > 100.0f) {
                i1.c cVar2 = this.f24776a;
                if (cVar2 == i1.c.TOP) {
                    cVar = c.TOP;
                } else {
                    if (cVar2 == i1.c.BOTTOM) {
                        cVar = c.BOTTOM;
                    }
                    this.f24786k = true;
                }
            } else {
                float f10 = this.f24782g - this.f24783h;
                if (f10 <= 0.0f || Math.abs(f10) <= 100.0f) {
                    float f11 = this.f24782g - this.f24783h;
                    if (f11 < 0.0f && Math.abs(f11) > 100.0f) {
                        cVar = c.RIGHT;
                    }
                } else {
                    cVar = c.LEFT;
                }
            }
            this.f24779d = cVar;
            this.f24786k = true;
        }
        if (b()) {
            if (this.f24787l || ((k4Var = (k4) view) != null && k4Var.f23765e)) {
                d();
            }
            if (view != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
                if (this.f24779d != c.TOP || i10 < 0 || i10 > view.getHeight() + this.f24788m.top) {
                    if (this.f24779d == c.BOTTOM && i10 < (i12 = this.f24778c)) {
                        int height = i12 - view.getHeight();
                        int i13 = this.f24788m.bottom;
                        if (i10 >= height - i13 && i10 < this.f24778c - i13) {
                            layoutParams.bottomMargin = -(view.getHeight() - (this.f24778c - i10));
                        }
                    }
                    c cVar3 = this.f24779d;
                    if (cVar3 == c.LEFT) {
                        int width = view.getWidth() - i11;
                        layoutParams.leftMargin = -width;
                        layoutParams.rightMargin = width;
                    } else {
                        if (cVar3 != c.RIGHT) {
                            return;
                        }
                        int width2 = view.getWidth() - (view.getWidth() - i11);
                        layoutParams.rightMargin = -width2;
                        layoutParams.leftMargin = width2;
                    }
                } else {
                    layoutParams.topMargin = -(view.getHeight() - i10);
                }
                view.setLayoutParams(layoutParams);
            }
        }
    }
}
