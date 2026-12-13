package q;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;

/* renamed from: q.v0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractViewOnTouchListenerC1142v0 implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final float f15387a;

    /* renamed from: b, reason: collision with root package name */
    public final int f15388b;

    /* renamed from: c, reason: collision with root package name */
    public final int f15389c;

    /* renamed from: d, reason: collision with root package name */
    public final View f15390d;

    /* renamed from: e, reason: collision with root package name */
    public RunnableC1140u0 f15391e;

    /* renamed from: f, reason: collision with root package name */
    public RunnableC1140u0 f15392f;

    /* renamed from: t, reason: collision with root package name */
    public boolean f15393t;

    /* renamed from: u, reason: collision with root package name */
    public int f15394u;

    /* renamed from: v, reason: collision with root package name */
    public final int[] f15395v = new int[2];

    public AbstractViewOnTouchListenerC1142v0(View view) {
        this.f15390d = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f15387a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f15388b = tapTimeout;
        this.f15389c = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    public final void a() {
        RunnableC1140u0 runnableC1140u0 = this.f15392f;
        View view = this.f15390d;
        if (runnableC1140u0 != null) {
            view.removeCallbacks(runnableC1140u0);
        }
        RunnableC1140u0 runnableC1140u02 = this.f15391e;
        if (runnableC1140u02 != null) {
            view.removeCallbacks(runnableC1140u02);
        }
    }

    public abstract p.B b();

    public abstract boolean c();

    public boolean d() {
        p.B b9 = b();
        if (b9 == null || !b9.b()) {
            return true;
        }
        b9.dismiss();
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0059, code lost:
    
        if (r14 != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007b, code lost:
    
        if (r4 != 3) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0100  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z8;
        C1136s0 f9;
        boolean z9 = this.f15393t;
        View view2 = this.f15390d;
        if (z9) {
            p.B b9 = b();
            if (b9 != null && b9.b() && (f9 = b9.f()) != null && f9.isShown()) {
                MotionEvent obtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
                int[] iArr = this.f15395v;
                view2.getLocationOnScreen(iArr);
                obtainNoHistory.offsetLocation(iArr[0], iArr[1]);
                f9.getLocationOnScreen(iArr);
                obtainNoHistory.offsetLocation(-iArr[0], -iArr[1]);
                boolean b10 = f9.b(obtainNoHistory, this.f15394u);
                obtainNoHistory.recycle();
                int actionMasked = motionEvent.getActionMasked();
                boolean z10 = (actionMasked == 1 || actionMasked == 3) ? false : true;
                if (b10) {
                }
            }
            if (d()) {
                z8 = false;
            }
            z8 = true;
        } else {
            if (view2.isEnabled()) {
                int actionMasked2 = motionEvent.getActionMasked();
                if (actionMasked2 != 0) {
                    if (actionMasked2 != 1) {
                        if (actionMasked2 == 2) {
                            int findPointerIndex = motionEvent.findPointerIndex(this.f15394u);
                            if (findPointerIndex >= 0) {
                                float x8 = motionEvent.getX(findPointerIndex);
                                float y8 = motionEvent.getY(findPointerIndex);
                                float f10 = this.f15387a;
                                float f11 = -f10;
                                if (x8 < f11 || y8 < f11 || x8 >= (view2.getRight() - view2.getLeft()) + f10 || y8 >= (view2.getBottom() - view2.getTop()) + f10) {
                                    a();
                                    view2.getParent().requestDisallowInterceptTouchEvent(true);
                                    if (c()) {
                                        z8 = true;
                                        if (z8) {
                                            long uptimeMillis = SystemClock.uptimeMillis();
                                            MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                                            view2.onTouchEvent(obtain);
                                            obtain.recycle();
                                        }
                                    }
                                }
                            }
                        }
                    }
                    a();
                } else {
                    this.f15394u = motionEvent.getPointerId(0);
                    if (this.f15391e == null) {
                        this.f15391e = new RunnableC1140u0(this, 0);
                    }
                    view2.postDelayed(this.f15391e, this.f15388b);
                    if (this.f15392f == null) {
                        this.f15392f = new RunnableC1140u0(this, 1);
                    }
                    view2.postDelayed(this.f15392f, this.f15389c);
                }
            }
            z8 = false;
            if (z8) {
            }
        }
        this.f15393t = z8;
        return z8 || z9;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f15393t = false;
        this.f15394u = -1;
        RunnableC1140u0 runnableC1140u0 = this.f15391e;
        if (runnableC1140u0 != null) {
            this.f15390d.removeCallbacks(runnableC1140u0);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
