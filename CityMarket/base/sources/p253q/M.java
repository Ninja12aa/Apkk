package p253q;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import p237p.f;

/* JADX INFO: compiled from: ForwardingListener.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class M implements View.OnTouchListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f34633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f34635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f34636d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f34637e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public b f34638f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f34639g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f34640h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int[] f34641i = new int[2];

    /* JADX INFO: compiled from: ForwardingListener.java */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ViewParent parent = M.this.f34636d.getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        }
    }

    /* JADX INFO: compiled from: ForwardingListener.java */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            M m10 = M.this;
            m10.a();
            View view = m10.f34636d;
            if (view.isEnabled() && !view.isLongClickable() && m10.c()) {
                view.getParent().requestDisallowInterceptTouchEvent(true);
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                view.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
                m10.f34639g = true;
            }
        }
    }

    public M(View view) {
        this.f34636d = view;
        view.setLongClickable(true);
        view.addOnAttachStateChangeListener(this);
        this.f34633a = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        int tapTimeout = ViewConfiguration.getTapTimeout();
        this.f34634b = tapTimeout;
        this.f34635c = (ViewConfiguration.getLongPressTimeout() + tapTimeout) / 2;
    }

    public final void a() {
        b bVar = this.f34638f;
        View view = this.f34636d;
        if (bVar != null) {
            view.removeCallbacks(bVar);
        }
        a aVar = this.f34637e;
        if (aVar != null) {
            view.removeCallbacks(aVar);
        }
    }

    public abstract f b();

    public boolean c() {
        f fVarB = b();
        if (fVarB == null || fVarB.a()) {
            return true;
        }
        fVarB.show();
        return true;
    }

    public boolean d() {
        f fVarB = b();
        if (fVarB == null || !fVarB.a()) {
            return true;
        }
        fVarB.dismiss();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    /* JADX WARN: Code duplicated, block: B:25:0x0065  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cb  */
    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        boolean z10;
        K kH;
        boolean z11 = this.f34639g;
        View view2 = this.f34636d;
        if (z11) {
            f fVarB = b();
            if (fVarB != null && fVarB.a() && (kH = fVarB.h()) != null && kH.isShown()) {
                MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
                int[] iArr = this.f34641i;
                view2.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(iArr[0], iArr[1]);
                kH.getLocationOnScreen(iArr);
                motionEventObtainNoHistory.offsetLocation(-iArr[0], -iArr[1]);
                boolean zB = kH.b(motionEventObtainNoHistory, this.f34640h);
                motionEventObtainNoHistory.recycle();
                int actionMasked = motionEvent.getActionMasked();
                boolean z12 = (actionMasked == 1 || actionMasked == 3) ? false : true;
                if (zB && z12) {
                    z10 = true;
                } else if (d()) {
                    z10 = false;
                } else {
                    z10 = true;
                }
            } else if (d()) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            if (view2.isEnabled()) {
                int actionMasked2 = motionEvent.getActionMasked();
                if (actionMasked2 == 0) {
                    this.f34640h = motionEvent.getPointerId(0);
                    if (this.f34637e == null) {
                        this.f34637e = new a();
                    }
                    view2.postDelayed(this.f34637e, this.f34634b);
                    if (this.f34638f == null) {
                        this.f34638f = new b();
                    }
                    view2.postDelayed(this.f34638f, this.f34635c);
                } else if (actionMasked2 == 1) {
                    a();
                } else if (actionMasked2 == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.f34640h);
                    if (iFindPointerIndex >= 0) {
                        float x10 = motionEvent.getX(iFindPointerIndex);
                        float y10 = motionEvent.getY(iFindPointerIndex);
                        float f10 = this.f34633a;
                        float f11 = -f10;
                        if (x10 < f11 || y10 < f11 || x10 >= (view2.getRight() - view2.getLeft()) + f10 || y10 >= (view2.getBottom() - view2.getTop()) + f10) {
                            a();
                            view2.getParent().requestDisallowInterceptTouchEvent(true);
                            if (c()) {
                                z10 = true;
                            }
                        }
                    }
                } else if (actionMasked2 == 3) {
                    a();
                }
                z10 = false;
            } else {
                z10 = false;
            }
            if (z10) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                view2.onTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
            }
        }
        this.f34639g = z10;
        return z10 || z11;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f34639g = false;
        this.f34640h = -1;
        a aVar = this.f34637e;
        if (aVar != null) {
            this.f34636d.removeCallbacks(aVar);
        }
    }
}
