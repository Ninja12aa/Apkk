package b0;

import N1.InterpolatorC0164z;
import U.L;
import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.widget.OverScroller;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.Arrays;
import java.util.WeakHashMap;
import org.apache.tika.pipes.PipesConfigBase;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import r2.AbstractC1198l;

/* renamed from: b0.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0420d {

    /* renamed from: v, reason: collision with root package name */
    public static final InterpolatorC0164z f9319v = new InterpolatorC0164z(1);

    /* renamed from: a, reason: collision with root package name */
    public int f9320a;

    /* renamed from: b, reason: collision with root package name */
    public final int f9321b;

    /* renamed from: d, reason: collision with root package name */
    public float[] f9323d;

    /* renamed from: e, reason: collision with root package name */
    public float[] f9324e;

    /* renamed from: f, reason: collision with root package name */
    public float[] f9325f;

    /* renamed from: g, reason: collision with root package name */
    public float[] f9326g;

    /* renamed from: h, reason: collision with root package name */
    public int[] f9327h;

    /* renamed from: i, reason: collision with root package name */
    public int[] f9328i;

    /* renamed from: j, reason: collision with root package name */
    public int[] f9329j;

    /* renamed from: k, reason: collision with root package name */
    public int f9330k;
    public VelocityTracker l;
    public final float m;

    /* renamed from: n, reason: collision with root package name */
    public final float f9331n;

    /* renamed from: o, reason: collision with root package name */
    public final int f9332o;

    /* renamed from: p, reason: collision with root package name */
    public final OverScroller f9333p;

    /* renamed from: q, reason: collision with root package name */
    public final AbstractC1198l f9334q;

    /* renamed from: r, reason: collision with root package name */
    public View f9335r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f9336s;

    /* renamed from: t, reason: collision with root package name */
    public final CoordinatorLayout f9337t;

    /* renamed from: c, reason: collision with root package name */
    public int f9322c = -1;

    /* renamed from: u, reason: collision with root package name */
    public final C6.c f9338u = new C6.c(this, 11);

    public C0420d(Context context, CoordinatorLayout coordinatorLayout, AbstractC1198l abstractC1198l) {
        if (coordinatorLayout == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (abstractC1198l == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.f9337t = coordinatorLayout;
        this.f9334q = abstractC1198l;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f9332o = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f9321b = viewConfiguration.getScaledTouchSlop();
        this.m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f9331n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f9333p = new OverScroller(context, f9319v);
    }

    public final void a() {
        this.f9322c = -1;
        float[] fArr = this.f9323d;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.f9324e, 0.0f);
            Arrays.fill(this.f9325f, 0.0f);
            Arrays.fill(this.f9326g, 0.0f);
            Arrays.fill(this.f9327h, 0);
            Arrays.fill(this.f9328i, 0);
            Arrays.fill(this.f9329j, 0);
            this.f9330k = 0;
        }
        VelocityTracker velocityTracker = this.l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.l = null;
        }
    }

    public final void b(View view, int i9) {
        ViewParent parent = view.getParent();
        CoordinatorLayout coordinatorLayout = this.f9337t;
        if (parent != coordinatorLayout) {
            throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + coordinatorLayout + ")");
        }
        this.f9335r = view;
        this.f9322c = i9;
        this.f9334q.q(view, i9);
        n(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0044 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(View view, float f9, float f10) {
        if (view != null) {
            AbstractC1198l abstractC1198l = this.f9334q;
            boolean z8 = abstractC1198l.i(view) > 0;
            boolean z9 = abstractC1198l.j() > 0;
            if (z8 && z9) {
                float f11 = (f10 * f10) + (f9 * f9);
                int i9 = this.f9321b;
                if (f11 > i9 * i9) {
                }
            } else if (!z8 ? !(!z9 || Math.abs(f10) <= this.f9321b) : Math.abs(f9) > this.f9321b) {
                return true;
            }
        }
        return false;
    }

    public final void d(int i9) {
        float[] fArr = this.f9323d;
        if (fArr != null) {
            int i10 = this.f9330k;
            int i11 = 1 << i9;
            if ((i10 & i11) != 0) {
                fArr[i9] = 0.0f;
                this.f9324e[i9] = 0.0f;
                this.f9325f[i9] = 0.0f;
                this.f9326g[i9] = 0.0f;
                this.f9327h[i9] = 0;
                this.f9328i[i9] = 0;
                this.f9329j[i9] = 0;
                this.f9330k = (~i11) & i10;
            }
        }
    }

    public final int e(int i9, int i10, int i11) {
        if (i9 == 0) {
            return 0;
        }
        float width = this.f9337t.getWidth() / 2;
        float sin = (((float) Math.sin((Math.min(1.0f, Math.abs(i9) / r0) - 0.5f) * 0.47123894f)) * width) + width;
        int abs = Math.abs(i10);
        return Math.min(abs > 0 ? Math.round(Math.abs(sin / abs) * 1000.0f) * 4 : (int) (((Math.abs(i9) / i11) + 1.0f) * 256.0f), PipesConfigBase.DEFAULT_STALE_FETCHER_TIMEOUT_SECONDS);
    }

    public final boolean f() {
        if (this.f9320a == 2) {
            OverScroller overScroller = this.f9333p;
            boolean computeScrollOffset = overScroller.computeScrollOffset();
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int left = currX - this.f9335r.getLeft();
            int top = currY - this.f9335r.getTop();
            if (left != 0) {
                View view = this.f9335r;
                WeakHashMap weakHashMap = L.f6624a;
                view.offsetLeftAndRight(left);
            }
            if (top != 0) {
                View view2 = this.f9335r;
                WeakHashMap weakHashMap2 = L.f6624a;
                view2.offsetTopAndBottom(top);
            }
            if (left != 0 || top != 0) {
                this.f9334q.s(this.f9335r, currX, currY);
            }
            if (computeScrollOffset && currX == overScroller.getFinalX() && currY == overScroller.getFinalY()) {
                overScroller.abortAnimation();
                computeScrollOffset = false;
            }
            if (!computeScrollOffset) {
                this.f9337t.post(this.f9338u);
            }
        }
        return this.f9320a == 2;
    }

    public final View g(int i9, int i10) {
        CoordinatorLayout coordinatorLayout = this.f9337t;
        for (int childCount = coordinatorLayout.getChildCount() - 1; childCount >= 0; childCount--) {
            this.f9334q.getClass();
            View childAt = coordinatorLayout.getChildAt(childCount);
            if (i9 >= childAt.getLeft() && i9 < childAt.getRight() && i10 >= childAt.getTop() && i10 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public final boolean h(int i9, int i10, int i11, int i12) {
        float f9;
        float f10;
        float f11;
        float f12;
        int left = this.f9335r.getLeft();
        int top = this.f9335r.getTop();
        int i13 = i9 - left;
        int i14 = i10 - top;
        OverScroller overScroller = this.f9333p;
        if (i13 == 0 && i14 == 0) {
            overScroller.abortAnimation();
            n(0);
            return false;
        }
        View view = this.f9335r;
        int i15 = (int) this.f9331n;
        int i16 = (int) this.m;
        int abs = Math.abs(i11);
        if (abs < i15) {
            i11 = 0;
        } else if (abs > i16) {
            i11 = i11 > 0 ? i16 : -i16;
        }
        int abs2 = Math.abs(i12);
        if (abs2 < i15) {
            i12 = 0;
        } else if (abs2 > i16) {
            i12 = i12 > 0 ? i16 : -i16;
        }
        int abs3 = Math.abs(i13);
        int abs4 = Math.abs(i14);
        int abs5 = Math.abs(i11);
        int abs6 = Math.abs(i12);
        int i17 = abs5 + abs6;
        int i18 = abs3 + abs4;
        if (i11 != 0) {
            f9 = abs5;
            f10 = i17;
        } else {
            f9 = abs3;
            f10 = i18;
        }
        float f13 = f9 / f10;
        if (i12 != 0) {
            f11 = abs6;
            f12 = i17;
        } else {
            f11 = abs4;
            f12 = i18;
        }
        float f14 = f11 / f12;
        AbstractC1198l abstractC1198l = this.f9334q;
        overScroller.startScroll(left, top, i13, i14, (int) ((e(i14, i12, abstractC1198l.j()) * f14) + (e(i13, i11, abstractC1198l.i(view)) * f13)));
        n(2);
        return true;
    }

    public final boolean i(int i9) {
        if ((this.f9330k & (1 << i9)) != 0) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i9 + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    public final void j(MotionEvent motionEvent) {
        int i9;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.l == null) {
            this.l = VelocityTracker.obtain();
        }
        this.l.addMovement(motionEvent);
        int i10 = 0;
        if (actionMasked == 0) {
            float x8 = motionEvent.getX();
            float y8 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View g2 = g((int) x8, (int) y8);
            l(x8, y8, pointerId);
            q(g2, pointerId);
            int i11 = this.f9327h[pointerId];
            return;
        }
        if (actionMasked == 1) {
            if (this.f9320a == 1) {
                k();
            }
            a();
            return;
        }
        AbstractC1198l abstractC1198l = this.f9334q;
        if (actionMasked != 2) {
            if (actionMasked == 3) {
                if (this.f9320a == 1) {
                    this.f9336s = true;
                    abstractC1198l.t(this.f9335r, 0.0f, 0.0f);
                    this.f9336s = false;
                    if (this.f9320a == 1) {
                        n(0);
                    }
                }
                a();
                return;
            }
            if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x9 = motionEvent.getX(actionIndex);
                float y9 = motionEvent.getY(actionIndex);
                l(x9, y9, pointerId2);
                if (this.f9320a == 0) {
                    q(g((int) x9, (int) y9), pointerId2);
                    int i12 = this.f9327h[pointerId2];
                    return;
                }
                int i13 = (int) x9;
                int i14 = (int) y9;
                View view = this.f9335r;
                if (view != null && i13 >= view.getLeft() && i13 < view.getRight() && i14 >= view.getTop() && i14 < view.getBottom()) {
                    q(this.f9335r, pointerId2);
                    return;
                }
                return;
            }
            if (actionMasked != 6) {
                return;
            }
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            if (this.f9320a == 1 && pointerId3 == this.f9322c) {
                int pointerCount = motionEvent.getPointerCount();
                while (true) {
                    if (i10 >= pointerCount) {
                        i9 = -1;
                        break;
                    }
                    int pointerId4 = motionEvent.getPointerId(i10);
                    if (pointerId4 != this.f9322c) {
                        View g9 = g((int) motionEvent.getX(i10), (int) motionEvent.getY(i10));
                        View view2 = this.f9335r;
                        if (g9 == view2 && q(view2, pointerId4)) {
                            i9 = this.f9322c;
                            break;
                        }
                    }
                    i10++;
                }
                if (i9 == -1) {
                    k();
                }
            }
            d(pointerId3);
            return;
        }
        if (this.f9320a == 1) {
            if (i(this.f9322c)) {
                int findPointerIndex = motionEvent.findPointerIndex(this.f9322c);
                float x10 = motionEvent.getX(findPointerIndex);
                float y10 = motionEvent.getY(findPointerIndex);
                float[] fArr = this.f9325f;
                int i15 = this.f9322c;
                int i16 = (int) (x10 - fArr[i15]);
                int i17 = (int) (y10 - this.f9326g[i15]);
                int left = this.f9335r.getLeft() + i16;
                int top = this.f9335r.getTop() + i17;
                int left2 = this.f9335r.getLeft();
                int top2 = this.f9335r.getTop();
                if (i16 != 0) {
                    left = abstractC1198l.b(this.f9335r, left);
                    WeakHashMap weakHashMap = L.f6624a;
                    this.f9335r.offsetLeftAndRight(left - left2);
                }
                if (i17 != 0) {
                    top = abstractC1198l.c(this.f9335r, top);
                    WeakHashMap weakHashMap2 = L.f6624a;
                    this.f9335r.offsetTopAndBottom(top - top2);
                }
                if (i16 != 0 || i17 != 0) {
                    abstractC1198l.s(this.f9335r, left, top);
                }
                m(motionEvent);
                return;
            }
            return;
        }
        int pointerCount2 = motionEvent.getPointerCount();
        while (i10 < pointerCount2) {
            int pointerId5 = motionEvent.getPointerId(i10);
            if (i(pointerId5)) {
                float x11 = motionEvent.getX(i10);
                float y11 = motionEvent.getY(i10);
                float f9 = x11 - this.f9323d[pointerId5];
                float f10 = y11 - this.f9324e[pointerId5];
                Math.abs(f9);
                Math.abs(f10);
                int i18 = this.f9327h[pointerId5];
                Math.abs(f10);
                Math.abs(f9);
                int i19 = this.f9327h[pointerId5];
                Math.abs(f9);
                Math.abs(f10);
                int i20 = this.f9327h[pointerId5];
                Math.abs(f10);
                Math.abs(f9);
                int i21 = this.f9327h[pointerId5];
                if (this.f9320a != 1) {
                    View g10 = g((int) x11, (int) y11);
                    if (c(g10, f9, f10) && q(g10, pointerId5)) {
                        break;
                    }
                } else {
                    break;
                }
            }
            i10++;
        }
        m(motionEvent);
    }

    public final void k() {
        VelocityTracker velocityTracker = this.l;
        float f9 = this.m;
        velocityTracker.computeCurrentVelocity(PipesIterator.DEFAULT_QUEUE_SIZE, f9);
        float xVelocity = this.l.getXVelocity(this.f9322c);
        float f10 = this.f9331n;
        float abs = Math.abs(xVelocity);
        if (abs < f10) {
            xVelocity = 0.0f;
        } else if (abs > f9) {
            xVelocity = xVelocity > 0.0f ? f9 : -f9;
        }
        float yVelocity = this.l.getYVelocity(this.f9322c);
        float abs2 = Math.abs(yVelocity);
        if (abs2 < f10) {
            f9 = 0.0f;
        } else if (abs2 <= f9) {
            f9 = yVelocity;
        } else if (yVelocity <= 0.0f) {
            f9 = -f9;
        }
        this.f9336s = true;
        this.f9334q.t(this.f9335r, xVelocity, f9);
        this.f9336s = false;
        if (this.f9320a == 1) {
            n(0);
        }
    }

    public final void l(float f9, float f10, int i9) {
        float[] fArr = this.f9323d;
        if (fArr == null || fArr.length <= i9) {
            int i10 = i9 + 1;
            float[] fArr2 = new float[i10];
            float[] fArr3 = new float[i10];
            float[] fArr4 = new float[i10];
            float[] fArr5 = new float[i10];
            int[] iArr = new int[i10];
            int[] iArr2 = new int[i10];
            int[] iArr3 = new int[i10];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f9324e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f9325f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f9326g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f9327h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f9328i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f9329j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f9323d = fArr2;
            this.f9324e = fArr3;
            this.f9325f = fArr4;
            this.f9326g = fArr5;
            this.f9327h = iArr;
            this.f9328i = iArr2;
            this.f9329j = iArr3;
        }
        float[] fArr9 = this.f9323d;
        this.f9325f[i9] = f9;
        fArr9[i9] = f9;
        float[] fArr10 = this.f9324e;
        this.f9326g[i9] = f10;
        fArr10[i9] = f10;
        int[] iArr7 = this.f9327h;
        int i11 = (int) f9;
        int i12 = (int) f10;
        CoordinatorLayout coordinatorLayout = this.f9337t;
        int left = coordinatorLayout.getLeft();
        int i13 = this.f9332o;
        int i14 = i11 < left + i13 ? 1 : 0;
        if (i12 < coordinatorLayout.getTop() + i13) {
            i14 |= 4;
        }
        if (i11 > coordinatorLayout.getRight() - i13) {
            i14 |= 2;
        }
        if (i12 > coordinatorLayout.getBottom() - i13) {
            i14 |= 8;
        }
        iArr7[i9] = i14;
        this.f9330k |= 1 << i9;
    }

    public final void m(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i9 = 0; i9 < pointerCount; i9++) {
            int pointerId = motionEvent.getPointerId(i9);
            if (i(pointerId)) {
                float x8 = motionEvent.getX(i9);
                float y8 = motionEvent.getY(i9);
                this.f9325f[pointerId] = x8;
                this.f9326g[pointerId] = y8;
            }
        }
    }

    public final void n(int i9) {
        this.f9337t.removeCallbacks(this.f9338u);
        if (this.f9320a != i9) {
            this.f9320a = i9;
            this.f9334q.r(i9);
            if (this.f9320a == 0) {
                this.f9335r = null;
            }
        }
    }

    public final boolean o(int i9, int i10) {
        if (this.f9336s) {
            return h(i9, i10, (int) this.l.getXVelocity(this.f9322c), (int) this.l.getYVelocity(this.f9322c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00cd, code lost:
    
        if (r12 != r11) goto L52;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean p(MotionEvent motionEvent) {
        View g2;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.l == null) {
            this.l = VelocityTracker.obtain();
        }
        this.l.addMovement(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked == 5) {
                            int pointerId = motionEvent.getPointerId(actionIndex);
                            float x8 = motionEvent.getX(actionIndex);
                            float y8 = motionEvent.getY(actionIndex);
                            l(x8, y8, pointerId);
                            int i9 = this.f9320a;
                            if (i9 == 0) {
                                int i10 = this.f9327h[pointerId];
                            } else if (i9 == 2 && (g2 = g((int) x8, (int) y8)) == this.f9335r) {
                                q(g2, pointerId);
                            }
                        } else if (actionMasked == 6) {
                            d(motionEvent.getPointerId(actionIndex));
                        }
                    }
                } else if (this.f9323d != null && this.f9324e != null) {
                    int pointerCount = motionEvent.getPointerCount();
                    for (int i11 = 0; i11 < pointerCount; i11++) {
                        int pointerId2 = motionEvent.getPointerId(i11);
                        if (i(pointerId2)) {
                            float x9 = motionEvent.getX(i11);
                            float y9 = motionEvent.getY(i11);
                            float f9 = x9 - this.f9323d[pointerId2];
                            float f10 = y9 - this.f9324e[pointerId2];
                            View g9 = g((int) x9, (int) y9);
                            boolean z8 = g9 != null && c(g9, f9, f10);
                            if (z8) {
                                int left = g9.getLeft();
                                AbstractC1198l abstractC1198l = this.f9334q;
                                int b9 = abstractC1198l.b(g9, ((int) f9) + left);
                                int top = g9.getTop();
                                int c3 = abstractC1198l.c(g9, ((int) f10) + top);
                                int i12 = abstractC1198l.i(g9);
                                int j9 = abstractC1198l.j();
                                if (i12 != 0) {
                                    if (i12 > 0) {
                                    }
                                }
                                if (j9 == 0) {
                                    break;
                                }
                                if (j9 > 0 && c3 == top) {
                                    break;
                                }
                            }
                            Math.abs(f9);
                            Math.abs(f10);
                            int i13 = this.f9327h[pointerId2];
                            Math.abs(f10);
                            Math.abs(f9);
                            int i14 = this.f9327h[pointerId2];
                            Math.abs(f9);
                            Math.abs(f10);
                            int i15 = this.f9327h[pointerId2];
                            Math.abs(f10);
                            Math.abs(f9);
                            int i16 = this.f9327h[pointerId2];
                            if (this.f9320a == 1) {
                                break;
                            }
                            if (z8 && q(g9, pointerId2)) {
                                break;
                            }
                        }
                    }
                    m(motionEvent);
                }
            }
            a();
        } else {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            int pointerId3 = motionEvent.getPointerId(0);
            l(x10, y10, pointerId3);
            View g10 = g((int) x10, (int) y10);
            if (g10 == this.f9335r && this.f9320a == 2) {
                q(g10, pointerId3);
            }
            int i17 = this.f9327h[pointerId3];
        }
        return this.f9320a == 1;
    }

    public final boolean q(View view, int i9) {
        if (view == this.f9335r && this.f9322c == i9) {
            return true;
        }
        if (view == null || !this.f9334q.D(view, i9)) {
            return false;
        }
        this.f9322c = i9;
        b(view, i9);
        return true;
    }
}
