package com.medallia.digital.mobilesdk;

import android.annotation.SuppressLint;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.view.Display;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* JADX INFO: renamed from: com.medallia.digital.mobilesdk.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
class ViewOnTouchListenerC2624x implements View.OnTouchListener {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f25404n = 100;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f25405o = 10;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final float f25406p = 2.0f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2571n0.b f25407a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f25409c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f25410d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f25411e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f25412f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f25413g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f25414h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f25415i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f25416j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f25417k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f25418l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Rect f25419m = new Rect(0, 0, 0, 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final GestureDetector f25408b = new GestureDetector(S1.c().d(), new a(this, 0));

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.x$a */
    public class a extends GestureDetector.SimpleOnGestureListener {
        private a() {
        }

        public /* synthetic */ a(ViewOnTouchListenerC2624x viewOnTouchListenerC2624x, int i10) {
            this();
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            return true;
        }
    }

    /* JADX INFO: renamed from: com.medallia.digital.mobilesdk.x$b */
    public enum b {
        TOP,
        BOTTOM,
        LEFT,
        RIGHT
    }

    public ViewOnTouchListenerC2624x(C2571n0 c2571n0, boolean z10, AbstractC2519e2 abstractC2519e2) {
        this.f25407a = c2571n0.f25123b;
        this.f25418l = z10;
        i();
    }

    private void a() {
        this.f25413g = 0.0f;
        this.f25411e = 0.0f;
        this.f25412f = 0.0f;
        this.f25414h = 0.0f;
        this.f25416j = 0L;
        this.f25415i = 0L;
        this.f25417k = false;
        this.f25410d = null;
    }

    private void a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        b bVar = this.f25410d;
        if (bVar == b.TOP) {
            if (Math.abs(layoutParams.topMargin) < view.getHeight() / f25406p) {
                layoutParams.topMargin = this.f25419m.top;
                view.setLayoutParams(layoutParams);
            } else {
                h();
            }
        } else if (bVar == b.BOTTOM) {
            if (Math.abs(layoutParams.bottomMargin) < view.getHeight() / f25406p) {
                layoutParams.bottomMargin = this.f25419m.bottom;
                view.setLayoutParams(layoutParams);
            } else {
                e();
            }
        } else if (bVar == b.LEFT) {
            if (Math.abs(layoutParams.rightMargin) < view.getWidth() / f25406p) {
                Rect rect = this.f25419m;
                layoutParams.rightMargin = rect.right;
                layoutParams.leftMargin = rect.left;
                view.setLayoutParams(layoutParams);
            } else {
                f();
            }
        } else if (bVar == b.RIGHT) {
            if (Math.abs(layoutParams.leftMargin) < view.getWidth() / f25406p) {
                Rect rect2 = this.f25419m;
                layoutParams.rightMargin = rect2.right;
                layoutParams.leftMargin = rect2.left;
                view.setLayoutParams(layoutParams);
            } else {
                g();
            }
        }
        a();
    }

    private void a(View view, MotionEvent motionEvent, int i10, int i11) {
        int i12;
        this.f25412f = motionEvent.getRawY();
        this.f25414h = motionEvent.getRawX();
        this.f25416j = motionEvent.getEventTime();
        if (!this.f25417k) {
            if (Math.abs(this.f25411e - this.f25412f) > 100.0f) {
                C2571n0.b bVar = this.f25407a;
                if (bVar == C2571n0.b.TOP) {
                    this.f25410d = b.TOP;
                } else if (bVar == C2571n0.b.BOTTOM) {
                    this.f25410d = b.BOTTOM;
                }
                this.f25417k = true;
            } else {
                float f10 = this.f25413g - this.f25414h;
                if (f10 <= 0.0f || Math.abs(f10) <= 100.0f) {
                    float f11 = this.f25413g - this.f25414h;
                    if (f11 < 0.0f && Math.abs(f11) > 100.0f) {
                        this.f25410d = b.RIGHT;
                        this.f25417k = true;
                    }
                } else {
                    this.f25410d = b.LEFT;
                    this.f25417k = true;
                }
            }
        }
        if (b()) {
            if (this.f25418l) {
                d();
            } else {
                AbstractC2519e2 abstractC2519e2 = (AbstractC2519e2) view;
                if (abstractC2519e2 != null && abstractC2519e2.f24685e) {
                    d();
                }
            }
            if (view != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
                if (this.f25410d == b.TOP && i10 >= 0 && i10 <= view.getHeight() + this.f25419m.top) {
                    layoutParams.topMargin = -(view.getHeight() - i10);
                    view.setLayoutParams(layoutParams);
                    return;
                }
                if (this.f25410d == b.BOTTOM && i10 < (i12 = this.f25409c)) {
                    int height = i12 - view.getHeight();
                    int i13 = this.f25419m.bottom;
                    if (i10 >= height - i13 && i10 < this.f25409c - i13) {
                        layoutParams.bottomMargin = -(view.getHeight() - (this.f25409c - i10));
                        view.setLayoutParams(layoutParams);
                        return;
                    }
                }
                b bVar2 = this.f25410d;
                if (bVar2 == b.LEFT) {
                    int width = view.getWidth() - i11;
                    layoutParams.leftMargin = -width;
                    layoutParams.rightMargin = width;
                    view.setLayoutParams(layoutParams);
                    return;
                }
                if (bVar2 == b.RIGHT) {
                    int width2 = view.getWidth() - (view.getWidth() - i11);
                    layoutParams.rightMargin = -width2;
                    layoutParams.leftMargin = width2;
                    view.setLayoutParams(layoutParams);
                }
            }
        }
    }

    private boolean b() {
        if (this.f25416j - this.f25415i <= 10) {
            return false;
        }
        this.f25415i = 0L;
        this.f25416j = 0L;
        return true;
    }

    private void i() {
        if (Build.VERSION.SDK_INT >= 30) {
            WindowManager windowManager = (WindowManager) S1.c().d().getSystemService("window");
            if (windowManager != null) {
                this.f25409c = windowManager.getCurrentWindowMetrics().getBounds().height();
            }
        } else {
            WindowManager windowManager2 = (WindowManager) S1.c().a().getSystemService("window");
            if (windowManager2 != null) {
                Display defaultDisplay = windowManager2.getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                defaultDisplay.getRealSize(point);
                this.f25409c = point.y;
            }
        }
        J1.b("screenHeight is: " + this.f25409c);
    }

    public void a(Rect rect) {
        this.f25419m = rect;
    }

    public void c() {
    }

    public void d() {
    }

    public void e() {
    }

    public void f() {
    }

    public void g() {
    }

    public void h() {
    }

    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.f25408b.onTouchEvent(motionEvent)) {
            int rawY = (int) motionEvent.getRawY();
            int rawX = (int) motionEvent.getRawX();
            if (motionEvent.getAction() == 0) {
                this.f25415i = motionEvent.getEventTime();
                this.f25411e = motionEvent.getRawY();
                this.f25413g = motionEvent.getRawX();
            }
            if (motionEvent.getAction() == 1) {
                a(view);
            }
            if (motionEvent.getAction() == 2) {
                a(view, motionEvent, rawY, rawX);
            }
        } else if (this.f25418l) {
            c();
        }
        return true;
    }
}
