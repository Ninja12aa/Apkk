package com.google.android.material.appbar;

import Q3.a;
import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import org.apache.tika.pipes.pipesiterator.PipesIterator;

/* loaded from: classes.dex */
public class AppBarLayout$BaseBehavior<T> extends a {

    /* renamed from: b, reason: collision with root package name */
    public boolean f10232b;

    /* renamed from: d, reason: collision with root package name */
    public int f10234d;

    /* renamed from: f, reason: collision with root package name */
    public VelocityTracker f10236f;

    /* renamed from: c, reason: collision with root package name */
    public int f10233c = -1;

    /* renamed from: e, reason: collision with root package name */
    public int f10235e = -1;

    public AppBarLayout$BaseBehavior() {
    }

    @Override // G.a
    public final boolean f(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int findPointerIndex;
        if (this.f10235e < 0) {
            this.f10235e = ViewConfiguration.get(coordinatorLayout.getContext()).getScaledTouchSlop();
        }
        if (motionEvent.getActionMasked() == 2 && this.f10232b) {
            int i9 = this.f10233c;
            if (i9 != -1 && (findPointerIndex = motionEvent.findPointerIndex(i9)) != -1) {
                int y8 = (int) motionEvent.getY(findPointerIndex);
                if (Math.abs(y8 - this.f10234d) > this.f10235e) {
                    this.f10234d = y8;
                    return true;
                }
            }
            return false;
        }
        if (motionEvent.getActionMasked() != 0) {
            VelocityTracker velocityTracker = this.f10236f;
            if (velocityTracker != null) {
                velocityTracker.addMovement(motionEvent);
            }
            return false;
        }
        this.f10233c = -1;
        motionEvent.getX();
        motionEvent.getY();
        throw new ClassCastException();
    }

    @Override // Q3.a, G.a
    public final boolean g(CoordinatorLayout coordinatorLayout, View view, int i9) {
        throw new ClassCastException();
    }

    @Override // G.a
    public final boolean h(CoordinatorLayout coordinatorLayout, View view, int i9, int i10, int i11) {
        throw new ClassCastException();
    }

    @Override // G.a
    public final /* synthetic */ void j(CoordinatorLayout coordinatorLayout, View view, View view2, int i9, int i10, int[] iArr, int i11) {
        throw new ClassCastException();
    }

    @Override // G.a
    public final void k(CoordinatorLayout coordinatorLayout, View view, int i9, int i10, int i11, int[] iArr) {
        throw new ClassCastException();
    }

    @Override // G.a
    public final void m(View view, Parcelable parcelable) {
        throw new ClassCastException();
    }

    @Override // G.a
    public final Parcelable n(View view) {
        throw new ClassCastException();
    }

    @Override // G.a
    public final boolean o(View view, int i9, int i10) {
        throw new ClassCastException();
    }

    @Override // G.a
    public final void p(View view, View view2, int i9) {
        throw new ClassCastException();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0063 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0064 A[RETURN] */
    @Override // G.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean q(View view, MotionEvent motionEvent) {
        VelocityTracker velocityTracker;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 1) {
            VelocityTracker velocityTracker2 = this.f10236f;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
                this.f10236f.computeCurrentVelocity(PipesIterator.DEFAULT_QUEUE_SIZE);
                this.f10236f.getYVelocity(this.f10233c);
                view.getClass();
                throw new ClassCastException();
            }
        } else {
            if (actionMasked == 2) {
                int findPointerIndex = motionEvent.findPointerIndex(this.f10233c);
                if (findPointerIndex != -1) {
                    this.f10234d = (int) motionEvent.getY(findPointerIndex);
                    view.getClass();
                    throw new ClassCastException();
                }
            }
            if (actionMasked != 3) {
                if (actionMasked == 6) {
                    int i9 = motionEvent.getActionIndex() == 0 ? 1 : 0;
                    this.f10233c = motionEvent.getPointerId(i9);
                    this.f10234d = (int) (motionEvent.getY(i9) + 0.5f);
                }
                velocityTracker = this.f10236f;
                if (velocityTracker != null) {
                    velocityTracker.addMovement(motionEvent);
                }
                return !this.f10232b;
            }
        }
        this.f10232b = false;
        this.f10233c = -1;
        VelocityTracker velocityTracker3 = this.f10236f;
        if (velocityTracker3 != null) {
            velocityTracker3.recycle();
            this.f10236f = null;
        }
        velocityTracker = this.f10236f;
        if (velocityTracker != null) {
        }
        if (!this.f10232b) {
        }
    }

    public AppBarLayout$BaseBehavior(Context context, AttributeSet attributeSet) {
    }
}
