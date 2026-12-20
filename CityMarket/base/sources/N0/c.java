package N0;

import E0.L;
import E0.V;
import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: ViewDragHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final a f4854v = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4856b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float[] f4858d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f4859e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float[] f4860f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f4861g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f4862h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f4863i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f4864j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4865k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public VelocityTracker f4866l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f4867m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f4868n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f4869o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final OverScroller f4870p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final AbstractC0069c f4871q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public View f4872r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f4873s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ViewGroup f4874t;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4857c = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final b f4875u = new b();

    /* JADX INFO: compiled from: ViewDragHelper.java */
    public class a implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    /* JADX INFO: compiled from: ViewDragHelper.java */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            c.this.p(0);
        }
    }

    /* JADX INFO: renamed from: N0.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ViewDragHelper.java */
    public static abstract class AbstractC0069c {
        public int a(int i10, @NonNull View view) {
            return 0;
        }

        public int b(int i10, @NonNull View view) {
            return 0;
        }

        public int c(@NonNull View view) {
            return 0;
        }

        public int d() {
            return 0;
        }

        public void e(int i10, @NonNull View view) {
        }

        public void f(int i10) {
        }

        public void g(@NonNull View view, int i10, int i11) {
        }

        public void h(@NonNull View view, float f10, float f11) {
        }

        public abstract boolean i(int i10, @NonNull View view);
    }

    private c(@NonNull Context context, @NonNull ViewGroup viewGroup, @NonNull AbstractC0069c abstractC0069c) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (abstractC0069c == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.f4874t = viewGroup;
        this.f4871q = abstractC0069c;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f4869o = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f4856b = viewConfiguration.getScaledTouchSlop();
        this.f4867m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f4868n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f4870p = new OverScroller(context, f4854v);
    }

    public static c g(@NonNull ViewGroup viewGroup, @NonNull AbstractC0069c abstractC0069c) {
        return new c(viewGroup.getContext(), viewGroup, abstractC0069c);
    }

    public static c h(@NonNull com.onesignal.inAppMessages.internal.display.impl.a aVar, @NonNull com.onesignal.inAppMessages.internal.display.impl.b bVar) {
        c cVar = new c(aVar.getContext(), aVar, bVar);
        cVar.f4856b = (int) (1.0f * cVar.f4856b);
        return cVar;
    }

    public final void a() {
        this.f4857c = -1;
        float[] fArr = this.f4858d;
        if (fArr != null) {
            Arrays.fill(fArr, 0.0f);
            Arrays.fill(this.f4859e, 0.0f);
            Arrays.fill(this.f4860f, 0.0f);
            Arrays.fill(this.f4861g, 0.0f);
            Arrays.fill(this.f4862h, 0);
            Arrays.fill(this.f4863i, 0);
            Arrays.fill(this.f4864j, 0);
            this.f4865k = 0;
        }
        VelocityTracker velocityTracker = this.f4866l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f4866l = null;
        }
    }

    public final void b(int i10, @NonNull View view) {
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = this.f4874t;
        if (parent != viewGroup) {
            throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + viewGroup + ")");
        }
        this.f4872r = view;
        this.f4857c = i10;
        this.f4871q.e(i10, view);
        p(1);
    }

    public final boolean c(View view, float f10, float f11) {
        if (view == null) {
            return false;
        }
        AbstractC0069c abstractC0069c = this.f4871q;
        boolean z10 = abstractC0069c.c(view) > 0;
        boolean z11 = abstractC0069c.d() > 0;
        if (z10 && z11) {
            float f12 = (f11 * f11) + (f10 * f10);
            int i10 = this.f4856b;
            return f12 > ((float) (i10 * i10));
        }
        if (z10) {
            return Math.abs(f10) > ((float) this.f4856b);
        }
        return z11 && Math.abs(f11) > ((float) this.f4856b);
    }

    public final void d(int i10) {
        float[] fArr = this.f4858d;
        if (fArr != null) {
            int i11 = this.f4865k;
            int i12 = 1 << i10;
            if ((i11 & i12) != 0) {
                fArr[i10] = 0.0f;
                this.f4859e[i10] = 0.0f;
                this.f4860f[i10] = 0.0f;
                this.f4861g[i10] = 0.0f;
                this.f4862h[i10] = 0;
                this.f4863i[i10] = 0;
                this.f4864j[i10] = 0;
                this.f4865k = (~i12) & i11;
            }
        }
    }

    public final int e(int i10, int i11, int i12) {
        if (i10 == 0) {
            return 0;
        }
        int width = this.f4874t.getWidth();
        float f10 = width / 2;
        float fSin = (((float) Math.sin((Math.min(1.0f, Math.abs(i10) / width) - 0.5f) * 0.47123894f)) * f10) + f10;
        int iAbs = Math.abs(i11);
        return Math.min(iAbs > 0 ? Math.round(Math.abs(fSin / iAbs) * 1000.0f) * 4 : (int) (((Math.abs(i10) / i12) + 1.0f) * 256.0f), 600);
    }

    public final boolean f() {
        if (this.f4855a == 2) {
            OverScroller overScroller = this.f4870p;
            boolean zComputeScrollOffset = overScroller.computeScrollOffset();
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int left = currX - this.f4872r.getLeft();
            int top = currY - this.f4872r.getTop();
            if (left != 0) {
                View view = this.f4872r;
                WeakHashMap<View, V> weakHashMap = L.f1469a;
                view.offsetLeftAndRight(left);
            }
            if (top != 0) {
                View view2 = this.f4872r;
                WeakHashMap<View, V> weakHashMap2 = L.f1469a;
                view2.offsetTopAndBottom(top);
            }
            if (left != 0 || top != 0) {
                this.f4871q.g(this.f4872r, currX, currY);
            }
            if (zComputeScrollOffset && currX == overScroller.getFinalX() && currY == overScroller.getFinalY()) {
                overScroller.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                this.f4874t.post(this.f4875u);
            }
        }
        return this.f4855a == 2;
    }

    public final View i(int i10, int i11) {
        ViewGroup viewGroup = this.f4874t;
        for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
            this.f4871q.getClass();
            View childAt = viewGroup.getChildAt(childCount);
            if (i10 >= childAt.getLeft() && i10 < childAt.getRight() && i11 >= childAt.getTop() && i11 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public final boolean j(int i10, int i11, int i12, int i13) {
        float f10;
        float f11;
        float f12;
        float f13;
        int left = this.f4872r.getLeft();
        int top = this.f4872r.getTop();
        int i14 = i10 - left;
        int i15 = i11 - top;
        OverScroller overScroller = this.f4870p;
        int i16 = 0;
        if (i14 == 0 && i15 == 0) {
            overScroller.abortAnimation();
            p(0);
            return false;
        }
        View view = this.f4872r;
        int i17 = (int) this.f4868n;
        int i18 = (int) this.f4867m;
        int iAbs = Math.abs(i12);
        if (iAbs < i17) {
            i12 = 0;
        } else if (iAbs > i18) {
            i12 = i12 > 0 ? i18 : -i18;
        }
        int iAbs2 = Math.abs(i13);
        if (iAbs2 < i17) {
            i13 = i16;
        } else if (iAbs2 > i18) {
            if (i13 > 0) {
                i13 = i18;
            } else {
                i16 = -i18;
                i13 = i16;
            }
        }
        int iAbs3 = Math.abs(i14);
        int iAbs4 = Math.abs(i15);
        int iAbs5 = Math.abs(i12);
        int iAbs6 = Math.abs(i13);
        int i19 = iAbs5 + iAbs6;
        int i20 = iAbs3 + iAbs4;
        if (i12 != 0) {
            f10 = iAbs5;
            f11 = i19;
        } else {
            f10 = iAbs3;
            f11 = i20;
        }
        float f14 = f10 / f11;
        if (i13 != 0) {
            f12 = iAbs6;
            f13 = i19;
        } else {
            f12 = iAbs4;
            f13 = i20;
        }
        float f15 = f12 / f13;
        AbstractC0069c abstractC0069c = this.f4871q;
        overScroller.startScroll(left, top, i14, i15, (int) ((e(i15, i13, abstractC0069c.d()) * f15) + (e(i14, i12, abstractC0069c.c(view)) * f14)));
        p(2);
        return true;
    }

    public final boolean k(int i10) {
        if ((this.f4865k & (1 << i10)) != 0) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i10 + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    public final void l(@NonNull MotionEvent motionEvent) {
        int i10;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f4866l == null) {
            this.f4866l = VelocityTracker.obtain();
        }
        this.f4866l.addMovement(motionEvent);
        int i11 = 0;
        if (actionMasked == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewI = i((int) x10, (int) y10);
            n(pointerId, x10, y10);
            t(pointerId, viewI);
            int i12 = this.f4862h[pointerId];
            return;
        }
        if (actionMasked == 1) {
            if (this.f4855a == 1) {
                m();
            }
            a();
            return;
        }
        AbstractC0069c abstractC0069c = this.f4871q;
        if (actionMasked != 2) {
            if (actionMasked == 3) {
                if (this.f4855a == 1) {
                    this.f4873s = true;
                    abstractC0069c.h(this.f4872r, 0.0f, 0.0f);
                    this.f4873s = false;
                    if (this.f4855a == 1) {
                        p(0);
                    }
                }
                a();
                return;
            }
            if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x11 = motionEvent.getX(actionIndex);
                float y11 = motionEvent.getY(actionIndex);
                n(pointerId2, x11, y11);
                if (this.f4855a == 0) {
                    t(pointerId2, i((int) x11, (int) y11));
                    int i13 = this.f4862h[pointerId2];
                    return;
                }
                int i14 = (int) x11;
                int i15 = (int) y11;
                View view = this.f4872r;
                if (view != null) {
                    i11 = (i14 < view.getLeft() || i14 >= view.getRight() || i15 < view.getTop() || i15 >= view.getBottom()) ? 0 : 1;
                }
                if (i11 != 0) {
                    t(pointerId2, this.f4872r);
                    return;
                }
                return;
            }
            if (actionMasked != 6) {
                return;
            }
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            if (this.f4855a == 1 && pointerId3 == this.f4857c) {
                int pointerCount = motionEvent.getPointerCount();
                while (true) {
                    if (i11 >= pointerCount) {
                        i10 = -1;
                        break;
                    }
                    int pointerId4 = motionEvent.getPointerId(i11);
                    if (pointerId4 != this.f4857c) {
                        View viewI2 = i((int) motionEvent.getX(i11), (int) motionEvent.getY(i11));
                        View view2 = this.f4872r;
                        if (viewI2 == view2 && t(pointerId4, view2)) {
                            i10 = this.f4857c;
                            break;
                        }
                    }
                    i11++;
                }
                if (i10 == -1) {
                    m();
                }
            }
            d(pointerId3);
            return;
        }
        if (this.f4855a == 1) {
            if (k(this.f4857c)) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f4857c);
                float x12 = motionEvent.getX(iFindPointerIndex);
                float y12 = motionEvent.getY(iFindPointerIndex);
                float[] fArr = this.f4860f;
                int i16 = this.f4857c;
                int i17 = (int) (x12 - fArr[i16]);
                int i18 = (int) (y12 - this.f4861g[i16]);
                int left = this.f4872r.getLeft() + i17;
                int top = this.f4872r.getTop() + i18;
                int left2 = this.f4872r.getLeft();
                int top2 = this.f4872r.getTop();
                if (i17 != 0) {
                    left = abstractC0069c.a(left, this.f4872r);
                    WeakHashMap<View, V> weakHashMap = L.f1469a;
                    this.f4872r.offsetLeftAndRight(left - left2);
                }
                if (i18 != 0) {
                    top = abstractC0069c.b(top, this.f4872r);
                    WeakHashMap<View, V> weakHashMap2 = L.f1469a;
                    this.f4872r.offsetTopAndBottom(top - top2);
                }
                if (i17 != 0 || i18 != 0) {
                    abstractC0069c.g(this.f4872r, left, top);
                }
                o(motionEvent);
                return;
            }
            return;
        }
        int pointerCount2 = motionEvent.getPointerCount();
        while (i11 < pointerCount2) {
            int pointerId5 = motionEvent.getPointerId(i11);
            if (k(pointerId5)) {
                float x13 = motionEvent.getX(i11);
                float y13 = motionEvent.getY(i11);
                float f10 = x13 - this.f4858d[pointerId5];
                float f11 = y13 - this.f4859e[pointerId5];
                Math.abs(f10);
                Math.abs(f11);
                int i19 = this.f4862h[pointerId5];
                Math.abs(f11);
                Math.abs(f10);
                int i20 = this.f4862h[pointerId5];
                Math.abs(f10);
                Math.abs(f11);
                int i21 = this.f4862h[pointerId5];
                Math.abs(f11);
                Math.abs(f10);
                int i22 = this.f4862h[pointerId5];
                if (this.f4855a != 1) {
                    View viewI3 = i((int) x13, (int) y13);
                    if (c(viewI3, f10, f11) && t(pointerId5, viewI3)) {
                        break;
                    }
                } else {
                    break;
                }
            }
            i11++;
        }
        o(motionEvent);
    }

    public final void m() {
        VelocityTracker velocityTracker = this.f4866l;
        float f10 = this.f4867m;
        velocityTracker.computeCurrentVelocity(1000, f10);
        float xVelocity = this.f4866l.getXVelocity(this.f4857c);
        float f11 = this.f4868n;
        float fAbs = Math.abs(xVelocity);
        float f12 = 0.0f;
        if (fAbs < f11) {
            xVelocity = 0.0f;
        } else if (fAbs > f10) {
            xVelocity = xVelocity > 0.0f ? f10 : -f10;
        }
        float yVelocity = this.f4866l.getYVelocity(this.f4857c);
        float fAbs2 = Math.abs(yVelocity);
        if (fAbs2 >= f11) {
            if (fAbs2 > f10) {
                if (yVelocity <= 0.0f) {
                    f10 = -f10;
                }
                f12 = f10;
            } else {
                f12 = yVelocity;
            }
        }
        this.f4873s = true;
        this.f4871q.h(this.f4872r, xVelocity, f12);
        this.f4873s = false;
        if (this.f4855a == 1) {
            p(0);
        }
    }

    public final void n(int i10, float f10, float f11) {
        float[] fArr = this.f4858d;
        if (fArr == null || fArr.length <= i10) {
            int i11 = i10 + 1;
            float[] fArr2 = new float[i11];
            float[] fArr3 = new float[i11];
            float[] fArr4 = new float[i11];
            float[] fArr5 = new float[i11];
            int[] iArr = new int[i11];
            int[] iArr2 = new int[i11];
            int[] iArr3 = new int[i11];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.f4859e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f4860f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f4861g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f4862h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f4863i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f4864j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f4858d = fArr2;
            this.f4859e = fArr3;
            this.f4860f = fArr4;
            this.f4861g = fArr5;
            this.f4862h = iArr;
            this.f4863i = iArr2;
            this.f4864j = iArr3;
        }
        float[] fArr9 = this.f4858d;
        this.f4860f[i10] = f10;
        fArr9[i10] = f10;
        float[] fArr10 = this.f4859e;
        this.f4861g[i10] = f11;
        fArr10[i10] = f11;
        int[] iArr7 = this.f4862h;
        int i12 = (int) f10;
        int i13 = (int) f11;
        ViewGroup viewGroup = this.f4874t;
        int left = viewGroup.getLeft();
        int i14 = this.f4869o;
        int i15 = i12 < left + i14 ? 1 : 0;
        if (i13 < viewGroup.getTop() + i14) {
            i15 |= 4;
        }
        if (i12 > viewGroup.getRight() - i14) {
            i15 |= 2;
        }
        if (i13 > viewGroup.getBottom() - i14) {
            i15 |= 8;
        }
        iArr7[i10] = i15;
        this.f4865k = (1 << i10) | this.f4865k;
    }

    public final void o(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i10 = 0; i10 < pointerCount; i10++) {
            int pointerId = motionEvent.getPointerId(i10);
            if (k(pointerId)) {
                float x10 = motionEvent.getX(i10);
                float y10 = motionEvent.getY(i10);
                this.f4860f[pointerId] = x10;
                this.f4861g[pointerId] = y10;
            }
        }
    }

    public final void p(int i10) {
        this.f4874t.removeCallbacks(this.f4875u);
        if (this.f4855a != i10) {
            this.f4855a = i10;
            this.f4871q.f(i10);
            if (this.f4855a == 0) {
                this.f4872r = null;
            }
        }
    }

    public final boolean q(int i10, int i11) {
        if (this.f4873s) {
            return j(i10, i11, (int) this.f4866l.getXVelocity(this.f4857c), (int) this.f4866l.getYVelocity(this.f4857c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Code duplicated, block: B:52:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:61:0x0114  */
    public final boolean r(@NonNull MotionEvent motionEvent) {
        View viewI;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f4866l == null) {
            this.f4866l = VelocityTracker.obtain();
        }
        this.f4866l.addMovement(motionEvent);
        if (actionMasked == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            n(pointerId, x10, y10);
            View viewI2 = i((int) x10, (int) y10);
            if (viewI2 == this.f4872r && this.f4855a == 2) {
                t(pointerId, viewI2);
            }
            int i10 = this.f4862h[pointerId];
        } else if (actionMasked == 1) {
            a();
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                a();
            } else if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x11 = motionEvent.getX(actionIndex);
                float y11 = motionEvent.getY(actionIndex);
                n(pointerId2, x11, y11);
                int i11 = this.f4855a;
                if (i11 == 0) {
                    int i12 = this.f4862h[pointerId2];
                } else if (i11 == 2 && (viewI = i((int) x11, (int) y11)) == this.f4872r) {
                    t(pointerId2, viewI);
                }
            } else if (actionMasked == 6) {
                d(motionEvent.getPointerId(actionIndex));
            }
        } else if (this.f4858d != null && this.f4859e != null) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i13 = 0; i13 < pointerCount; i13++) {
                int pointerId3 = motionEvent.getPointerId(i13);
                if (k(pointerId3)) {
                    float x12 = motionEvent.getX(i13);
                    float y12 = motionEvent.getY(i13);
                    float f10 = x12 - this.f4858d[pointerId3];
                    float f11 = y12 - this.f4859e[pointerId3];
                    View viewI3 = i((int) x12, (int) y12);
                    boolean z10 = viewI3 != null && c(viewI3, f10, f11);
                    if (!z10) {
                        Math.abs(f10);
                        Math.abs(f11);
                        int i14 = this.f4862h[pointerId3];
                        Math.abs(f11);
                        Math.abs(f10);
                        int i15 = this.f4862h[pointerId3];
                        Math.abs(f10);
                        Math.abs(f11);
                        int i16 = this.f4862h[pointerId3];
                        Math.abs(f11);
                        Math.abs(f10);
                        int i17 = this.f4862h[pointerId3];
                        if (this.f4855a != 1) {
                            break;
                        }
                    } else {
                        int left = viewI3.getLeft();
                        AbstractC0069c abstractC0069c = this.f4871q;
                        int iA = abstractC0069c.a(((int) f10) + left, viewI3);
                        int top = viewI3.getTop();
                        int iB = abstractC0069c.b(((int) f11) + top, viewI3);
                        int iC = abstractC0069c.c(viewI3);
                        int iD = abstractC0069c.d();
                        if ((iC == 0 || (iC > 0 && iA == left)) && (iD == 0 || (iD > 0 && iB == top))) {
                            break;
                        }
                        Math.abs(f10);
                        Math.abs(f11);
                        int i18 = this.f4862h[pointerId3];
                        Math.abs(f11);
                        Math.abs(f10);
                        int i19 = this.f4862h[pointerId3];
                        Math.abs(f10);
                        Math.abs(f11);
                        int i110 = this.f4862h[pointerId3];
                        Math.abs(f11);
                        Math.abs(f10);
                        int i111 = this.f4862h[pointerId3];
                        if (this.f4855a != 1 || (z10 && t(pointerId3, viewI3))) {
                            break;
                        }
                    }
                }
            }
            o(motionEvent);
        }
        return this.f4855a == 1;
    }

    public final boolean s(@NonNull View view, int i10, int i11) {
        this.f4872r = view;
        this.f4857c = -1;
        boolean zJ = j(i10, i11, 0, 0);
        if (!zJ && this.f4855a == 0 && this.f4872r != null) {
            this.f4872r = null;
        }
        return zJ;
    }

    public final boolean t(int i10, View view) {
        if (view == this.f4872r && this.f4857c == i10) {
            return true;
        }
        if (view == null || !this.f4871q.i(i10, view)) {
            return false;
        }
        this.f4857c = i10;
        b(i10, view);
        return true;
    }
}
