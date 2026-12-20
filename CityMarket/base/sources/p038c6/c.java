package p038c6;

import E0.L;
import E0.V;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: HeaderBehavior.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class c<V extends View> extends e<V> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f16500c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public OverScroller f16501d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f16502e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f16503f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f16504g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f16505h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public VelocityTracker f16506i;

    /* JADX INFO: compiled from: HeaderBehavior.java */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final CoordinatorLayout f16507a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final V f16508b;

        public a(CoordinatorLayout coordinatorLayout, V v10) {
            this.f16507a = coordinatorLayout;
            this.f16508b = v10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            c cVar;
            OverScroller overScroller;
            V v10 = this.f16508b;
            if (v10 == null || (overScroller = (cVar = c.this).f16501d) == null) {
                return;
            }
            boolean zComputeScrollOffset = overScroller.computeScrollOffset();
            CoordinatorLayout coordinatorLayout = this.f16507a;
            if (!zComputeScrollOffset) {
                cVar.C(coordinatorLayout, v10);
                return;
            }
            cVar.E(coordinatorLayout, v10, cVar.f16501d.getCurrY());
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            v10.postOnAnimation(this);
        }
    }

    public c() {
        this.f16503f = -1;
        this.f16505h = -1;
    }

    public c(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16503f = -1;
        this.f16505h = -1;
    }

    public int A(@NonNull V v10) {
        return -v10.getHeight();
    }

    public int B(@NonNull V v10) {
        return v10.getHeight();
    }

    public void C(CoordinatorLayout coordinatorLayout, V v10) {
    }

    public int D(CoordinatorLayout coordinatorLayout, V v10, int i10, int i11, int i12) {
        int iB;
        int iW = w();
        if (i11 == 0 || iW < i11 || iW > i12 || iW == (iB = p397z0.a.b(i10, i11, i12))) {
            return 0;
        }
        f fVar = this.f16514a;
        if (fVar == null) {
            this.f16515b = iB;
        } else if (fVar.f16519d != iB) {
            fVar.f16519d = iB;
            fVar.a();
        }
        return iW - iB;
    }

    public final void E(CoordinatorLayout coordinatorLayout, View view, int i10) {
        D(coordinatorLayout, view, i10, Integer.MIN_VALUE, Integer.MAX_VALUE);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean k(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull MotionEvent motionEvent) {
        int iFindPointerIndex;
        if (this.f16505h < 0) {
            this.f16505h = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f16502e) {
            int i10 = this.f16503f;
            if (i10 == -1 || (iFindPointerIndex = motionEvent.findPointerIndex(i10)) == -1) {
                return false;
            }
            int y10 = (int) motionEvent.getY(iFindPointerIndex);
            if (Math.abs(y10 - this.f16504g) > this.f16505h) {
                this.f16504g = y10;
                return true;
            }
        }
        if (motionEvent.getActionMasked() == 0) {
            this.f16503f = -1;
            int x10 = (int) motionEvent.getX();
            int y11 = (int) motionEvent.getY();
            boolean z10 = z(v10) && coordinatorLayout.p(v10, x10, y11);
            this.f16502e = z10;
            if (z10) {
                this.f16504g = y11;
                this.f16503f = motionEvent.getPointerId(0);
                if (this.f16506i == null) {
                    this.f16506i = VelocityTracker.obtain();
                }
                OverScroller overScroller = this.f16501d;
                if (overScroller != null && !overScroller.isFinished()) {
                    this.f16501d.abortAnimation();
                    return true;
                }
            }
        }
        VelocityTracker velocityTracker = this.f16506i;
        if (velocityTracker != null) {
            velocityTracker.addMovement(motionEvent);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:43:0x00de A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:47:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean v(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v10, @NonNull MotionEvent motionEvent) {
        boolean z10;
        VelocityTracker velocityTracker;
        VelocityTracker velocityTracker2;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f16503f);
                if (iFindPointerIndex == -1) {
                    return false;
                }
                int y10 = (int) motionEvent.getY(iFindPointerIndex);
                int i10 = this.f16504g - y10;
                this.f16504g = y10;
                D(coordinatorLayout, v10, x() - i10, A(v10), 0);
            } else if (actionMasked != 3) {
                if (actionMasked == 6) {
                    int i11 = motionEvent.getActionIndex() == 0 ? 1 : 0;
                    this.f16503f = motionEvent.getPointerId(i11);
                    this.f16504g = (int) (motionEvent.getY(i11) + 0.5f);
                }
            }
            z10 = false;
            velocityTracker2 = this.f16506i;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            return !this.f16502e || z10;
        }
        VelocityTracker velocityTracker3 = this.f16506i;
        if (velocityTracker3 != null) {
            velocityTracker3.addMovement(motionEvent);
            this.f16506i.computeCurrentVelocity(1000);
            float yVelocity = this.f16506i.getYVelocity(this.f16503f);
            int i12 = -B(v10);
            Runnable runnable = this.f16500c;
            if (runnable != null) {
                v10.removeCallbacks(runnable);
                this.f16500c = null;
            }
            if (this.f16501d == null) {
                this.f16501d = new OverScroller(v10.getContext());
            }
            this.f16501d.fling(0, w(), 0, Math.round(yVelocity), 0, 0, i12, 0);
            if (this.f16501d.computeScrollOffset()) {
                a aVar = new a(coordinatorLayout, v10);
                this.f16500c = aVar;
                WeakHashMap<View, V> weakHashMap = L.f1469a;
                v10.postOnAnimation(aVar);
            } else {
                C(coordinatorLayout, v10);
            }
            z10 = true;
        }
        this.f16502e = false;
        this.f16503f = -1;
        velocityTracker = this.f16506i;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f16506i = null;
        }
        velocityTracker2 = this.f16506i;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        if (this.f16502e) {
            return true;
        }
        z10 = false;
        this.f16502e = false;
        this.f16503f = -1;
        velocityTracker = this.f16506i;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f16506i = null;
        }
        velocityTracker2 = this.f16506i;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(motionEvent);
        }
        if (this.f16502e) {
            return true;
        }
    }

    public boolean z(V v10) {
        return false;
    }
}
