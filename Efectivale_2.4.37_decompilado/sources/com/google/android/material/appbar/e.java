package com.google.android.material.appbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
abstract class e extends g {

    /* renamed from: d, reason: collision with root package name */
    private Runnable f9071d;

    /* renamed from: e, reason: collision with root package name */
    OverScroller f9072e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f9073f;

    /* renamed from: g, reason: collision with root package name */
    private int f9074g;

    /* renamed from: h, reason: collision with root package name */
    private int f9075h;

    /* renamed from: i, reason: collision with root package name */
    private int f9076i;

    /* renamed from: j, reason: collision with root package name */
    private VelocityTracker f9077j;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: b, reason: collision with root package name */
        private final CoordinatorLayout f9078b;

        /* renamed from: e, reason: collision with root package name */
        private final View f9079e;

        a(CoordinatorLayout coordinatorLayout, View view) {
            this.f9078b = coordinatorLayout;
            this.f9079e = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            OverScroller overScroller;
            if (this.f9079e != null && (overScroller = e.this.f9072e) != null) {
                if (overScroller.computeScrollOffset()) {
                    e eVar = e.this;
                    eVar.P(this.f9078b, this.f9079e, eVar.f9072e.getCurrY());
                    ViewCompat.h0(this.f9079e, this);
                    return;
                }
                e.this.N(this.f9078b, this.f9079e);
            }
        }
    }

    public e() {
        this.f9074g = -1;
        this.f9076i = -1;
    }

    private void I() {
        if (this.f9077j == null) {
            this.f9077j = VelocityTracker.obtain();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007a  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean D(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean z6;
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int i6;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1) {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    if (actionMasked == 6) {
                        if (motionEvent.getActionIndex() == 0) {
                            i6 = 1;
                        } else {
                            i6 = 0;
                        }
                        this.f9074g = motionEvent.getPointerId(i6);
                        this.f9075h = (int) (motionEvent.getY(i6) + 0.5f);
                    }
                }
            } else {
                int findPointerIndex = motionEvent.findPointerIndex(this.f9074g);
                if (findPointerIndex == -1) {
                    return false;
                }
                int y6 = (int) motionEvent.getY(findPointerIndex);
                int i7 = this.f9075h - y6;
                this.f9075h = y6;
                O(coordinatorLayout, view, i7, K(view), 0);
            }
            z6 = false;
            velocityTracker2 = this.f9077j;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            if (this.f9073f && !z6) {
                return false;
            }
            return true;
        }
        VelocityTracker velocityTracker3 = this.f9077j;
        if (velocityTracker3 != null) {
            velocityTracker3.addMovement(motionEvent);
            this.f9077j.computeCurrentVelocity(1000);
            J(coordinatorLayout, view, -L(view), 0, this.f9077j.getYVelocity(this.f9074g));
            z6 = true;
            this.f9073f = false;
            this.f9074g = -1;
            velocityTracker = this.f9077j;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f9077j = null;
            }
            velocityTracker2 = this.f9077j;
            if (velocityTracker2 != null) {
            }
            if (this.f9073f) {
            }
            return true;
        }
        z6 = false;
        this.f9073f = false;
        this.f9074g = -1;
        velocityTracker = this.f9077j;
        if (velocityTracker != null) {
        }
        velocityTracker2 = this.f9077j;
        if (velocityTracker2 != null) {
        }
        if (this.f9073f) {
        }
        return true;
    }

    abstract boolean H(View view);

    final boolean J(CoordinatorLayout coordinatorLayout, View view, int i6, int i7, float f6) {
        Runnable runnable = this.f9071d;
        if (runnable != null) {
            view.removeCallbacks(runnable);
            this.f9071d = null;
        }
        if (this.f9072e == null) {
            this.f9072e = new OverScroller(view.getContext());
        }
        this.f9072e.fling(0, E(), 0, Math.round(f6), 0, 0, i6, i7);
        if (this.f9072e.computeScrollOffset()) {
            a aVar = new a(coordinatorLayout, view);
            this.f9071d = aVar;
            ViewCompat.h0(view, aVar);
            return true;
        }
        N(coordinatorLayout, view);
        return false;
    }

    abstract int K(View view);

    abstract int L(View view);

    abstract int M();

    abstract void N(CoordinatorLayout coordinatorLayout, View view);

    /* JADX INFO: Access modifiers changed from: package-private */
    public final int O(CoordinatorLayout coordinatorLayout, View view, int i6, int i7, int i8) {
        return Q(coordinatorLayout, view, M() - i6, i7, i8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int P(CoordinatorLayout coordinatorLayout, View view, int i6) {
        return Q(coordinatorLayout, view, i6, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    abstract int Q(CoordinatorLayout coordinatorLayout, View view, int i6, int i7, int i8);

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    public boolean k(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean z6;
        int findPointerIndex;
        if (this.f9076i < 0) {
            this.f9076i = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f9073f) {
            int i6 = this.f9074g;
            if (i6 == -1 || (findPointerIndex = motionEvent.findPointerIndex(i6)) == -1) {
                return false;
            }
            int y6 = (int) motionEvent.getY(findPointerIndex);
            if (Math.abs(y6 - this.f9075h) > this.f9076i) {
                this.f9075h = y6;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.f9074g = -1;
            int x6 = (int) motionEvent.getX();
            int y7 = (int) motionEvent.getY();
            if (H(view) && coordinatorLayout.C(view, x6, y7)) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.f9073f = z6;
            if (z6) {
                this.f9075h = y7;
                this.f9074g = motionEvent.getPointerId(0);
                I();
                OverScroller overScroller = this.f9072e;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.f9072e.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.f9077j;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }

    public e(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9074g = -1;
        this.f9076i = -1;
    }
}
