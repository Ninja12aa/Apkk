package androidx.customview.widget;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.core.view.k0;
import java.util.Arrays;

/* loaded from: classes.dex */
public class c {

    /* renamed from: w, reason: collision with root package name */
    private static final Interpolator f3223w = new a();

    /* renamed from: a, reason: collision with root package name */
    private int f3224a;

    /* renamed from: b, reason: collision with root package name */
    private int f3225b;

    /* renamed from: d, reason: collision with root package name */
    private float[] f3227d;

    /* renamed from: e, reason: collision with root package name */
    private float[] f3228e;

    /* renamed from: f, reason: collision with root package name */
    private float[] f3229f;

    /* renamed from: g, reason: collision with root package name */
    private float[] f3230g;

    /* renamed from: h, reason: collision with root package name */
    private int[] f3231h;

    /* renamed from: i, reason: collision with root package name */
    private int[] f3232i;

    /* renamed from: j, reason: collision with root package name */
    private int[] f3233j;

    /* renamed from: k, reason: collision with root package name */
    private int f3234k;

    /* renamed from: l, reason: collision with root package name */
    private VelocityTracker f3235l;

    /* renamed from: m, reason: collision with root package name */
    private float f3236m;

    /* renamed from: n, reason: collision with root package name */
    private float f3237n;

    /* renamed from: o, reason: collision with root package name */
    private int f3238o;

    /* renamed from: p, reason: collision with root package name */
    private int f3239p;

    /* renamed from: q, reason: collision with root package name */
    private OverScroller f3240q;

    /* renamed from: r, reason: collision with root package name */
    private final AbstractC0046c f3241r;

    /* renamed from: s, reason: collision with root package name */
    private View f3242s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f3243t;

    /* renamed from: u, reason: collision with root package name */
    private final ViewGroup f3244u;

    /* renamed from: c, reason: collision with root package name */
    private int f3226c = -1;

    /* renamed from: v, reason: collision with root package name */
    private final Runnable f3245v = new b();

    static class a implements Interpolator {
        a() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.J(0);
        }
    }

    /* renamed from: androidx.customview.widget.c$c, reason: collision with other inner class name */
    public static abstract class AbstractC0046c {
        public abstract int clampViewPositionHorizontal(View view, int i10, int i11);

        public abstract int clampViewPositionVertical(View view, int i10, int i11);

        public int getOrderedChildIndex(int i10) {
            return i10;
        }

        public int getViewHorizontalDragRange(View view) {
            return 0;
        }

        public int getViewVerticalDragRange(View view) {
            return 0;
        }

        public void onEdgeDragStarted(int i10, int i11) {
        }

        public boolean onEdgeLock(int i10) {
            return false;
        }

        public void onEdgeTouched(int i10, int i11) {
        }

        public void onViewCaptured(View view, int i10) {
        }

        public void onViewDragStateChanged(int i10) {
        }

        public void onViewPositionChanged(View view, int i10, int i11, int i12, int i13) {
        }

        public abstract void onViewReleased(View view, float f10, float f11);

        public abstract boolean tryCaptureView(View view, int i10);
    }

    private c(Context context, ViewGroup viewGroup, AbstractC0046c abstractC0046c) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (abstractC0046c == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.f3244u = viewGroup;
        this.f3241r = abstractC0046c;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f3238o = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.f3225b = viewConfiguration.getScaledTouchSlop();
        this.f3236m = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f3237n = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f3240q = new OverScroller(context, f3223w);
    }

    private boolean C(int i10) {
        if (B(i10)) {
            return true;
        }
        Log.e("ViewDragHelper", "Ignoring pointerId=" + i10 + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    private void F() {
        this.f3235l.computeCurrentVelocity(1000, this.f3236m);
        p(g(this.f3235l.getXVelocity(this.f3226c), this.f3237n, this.f3236m), g(this.f3235l.getYVelocity(this.f3226c), this.f3237n, this.f3236m));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r3v3, types: [androidx.customview.widget.c$c] */
    private void G(float f10, float f11, int i10) {
        boolean c10 = c(f10, f11, i10, 1);
        boolean z10 = c10;
        if (c(f11, f10, i10, 4)) {
            z10 = (c10 ? 1 : 0) | 4;
        }
        boolean z11 = z10;
        if (c(f10, f11, i10, 2)) {
            z11 = (z10 ? 1 : 0) | 2;
        }
        ?? r02 = z11;
        if (c(f11, f10, i10, 8)) {
            r02 = (z11 ? 1 : 0) | 8;
        }
        if (r02 != 0) {
            int[] iArr = this.f3232i;
            iArr[i10] = iArr[i10] | r02;
            this.f3241r.onEdgeDragStarted(r02, i10);
        }
    }

    private void H(float f10, float f11, int i10) {
        s(i10);
        float[] fArr = this.f3227d;
        this.f3229f[i10] = f10;
        fArr[i10] = f10;
        float[] fArr2 = this.f3228e;
        this.f3230g[i10] = f11;
        fArr2[i10] = f11;
        this.f3231h[i10] = x((int) f10, (int) f11);
        this.f3234k |= 1 << i10;
    }

    private void I(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i10 = 0; i10 < pointerCount; i10++) {
            int pointerId = motionEvent.getPointerId(i10);
            if (C(pointerId)) {
                float x10 = motionEvent.getX(i10);
                float y10 = motionEvent.getY(i10);
                this.f3229f[pointerId] = x10;
                this.f3230g[pointerId] = y10;
            }
        }
    }

    private boolean c(float f10, float f11, int i10, int i11) {
        float abs = Math.abs(f10);
        float abs2 = Math.abs(f11);
        if ((this.f3231h[i10] & i11) != i11 || (this.f3239p & i11) == 0 || (this.f3233j[i10] & i11) == i11 || (this.f3232i[i10] & i11) == i11) {
            return false;
        }
        int i12 = this.f3225b;
        if (abs <= i12 && abs2 <= i12) {
            return false;
        }
        if (abs >= abs2 * 0.5f || !this.f3241r.onEdgeLock(i11)) {
            return (this.f3232i[i10] & i11) == 0 && abs > ((float) this.f3225b);
        }
        int[] iArr = this.f3233j;
        iArr[i10] = iArr[i10] | i11;
        return false;
    }

    private boolean f(View view, float f10, float f11) {
        if (view == null) {
            return false;
        }
        boolean z10 = this.f3241r.getViewHorizontalDragRange(view) > 0;
        boolean z11 = this.f3241r.getViewVerticalDragRange(view) > 0;
        if (!z10 || !z11) {
            return z10 ? Math.abs(f10) > ((float) this.f3225b) : z11 && Math.abs(f11) > ((float) this.f3225b);
        }
        float f12 = (f10 * f10) + (f11 * f11);
        int i10 = this.f3225b;
        return f12 > ((float) (i10 * i10));
    }

    private float g(float f10, float f11, float f12) {
        float abs = Math.abs(f10);
        if (abs < f11) {
            return 0.0f;
        }
        return abs > f12 ? f10 > 0.0f ? f12 : -f12 : f10;
    }

    private int h(int i10, int i11, int i12) {
        int abs = Math.abs(i10);
        if (abs < i11) {
            return 0;
        }
        return abs > i12 ? i10 > 0 ? i12 : -i12 : i10;
    }

    private void i() {
        float[] fArr = this.f3227d;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.f3228e, 0.0f);
        Arrays.fill(this.f3229f, 0.0f);
        Arrays.fill(this.f3230g, 0.0f);
        Arrays.fill(this.f3231h, 0);
        Arrays.fill(this.f3232i, 0);
        Arrays.fill(this.f3233j, 0);
        this.f3234k = 0;
    }

    private void j(int i10) {
        if (this.f3227d == null || !B(i10)) {
            return;
        }
        this.f3227d[i10] = 0.0f;
        this.f3228e[i10] = 0.0f;
        this.f3229f[i10] = 0.0f;
        this.f3230g[i10] = 0.0f;
        this.f3231h[i10] = 0;
        this.f3232i[i10] = 0;
        this.f3233j[i10] = 0;
        this.f3234k = (~(1 << i10)) & this.f3234k;
    }

    private int k(int i10, int i11, int i12) {
        if (i10 == 0) {
            return 0;
        }
        int width = this.f3244u.getWidth();
        float f10 = width / 2;
        float q10 = f10 + (q(Math.min(1.0f, Math.abs(i10) / width)) * f10);
        int abs = Math.abs(i11);
        return Math.min(abs > 0 ? Math.round(Math.abs(q10 / abs) * 1000.0f) * 4 : (int) (((Math.abs(i10) / i12) + 1.0f) * 256.0f), 600);
    }

    private int l(View view, int i10, int i11, int i12, int i13) {
        float f10;
        float f11;
        float f12;
        float f13;
        int h10 = h(i12, (int) this.f3237n, (int) this.f3236m);
        int h11 = h(i13, (int) this.f3237n, (int) this.f3236m);
        int abs = Math.abs(i10);
        int abs2 = Math.abs(i11);
        int abs3 = Math.abs(h10);
        int abs4 = Math.abs(h11);
        int i14 = abs3 + abs4;
        int i15 = abs + abs2;
        if (h10 != 0) {
            f10 = abs3;
            f11 = i14;
        } else {
            f10 = abs;
            f11 = i15;
        }
        float f14 = f10 / f11;
        if (h11 != 0) {
            f12 = abs4;
            f13 = i14;
        } else {
            f12 = abs2;
            f13 = i15;
        }
        return (int) ((k(i10, h10, this.f3241r.getViewHorizontalDragRange(view)) * f14) + (k(i11, h11, this.f3241r.getViewVerticalDragRange(view)) * (f12 / f13)));
    }

    public static c n(ViewGroup viewGroup, float f10, AbstractC0046c abstractC0046c) {
        c o10 = o(viewGroup, abstractC0046c);
        o10.f3225b = (int) (o10.f3225b * (1.0f / f10));
        return o10;
    }

    public static c o(ViewGroup viewGroup, AbstractC0046c abstractC0046c) {
        return new c(viewGroup.getContext(), viewGroup, abstractC0046c);
    }

    private void p(float f10, float f11) {
        this.f3243t = true;
        this.f3241r.onViewReleased(this.f3242s, f10, f11);
        this.f3243t = false;
        if (this.f3224a == 1) {
            J(0);
        }
    }

    private float q(float f10) {
        return (float) Math.sin((f10 - 0.5f) * 0.47123894f);
    }

    private void r(int i10, int i11, int i12, int i13) {
        int left = this.f3242s.getLeft();
        int top = this.f3242s.getTop();
        if (i12 != 0) {
            i10 = this.f3241r.clampViewPositionHorizontal(this.f3242s, i10, i12);
            k0.c0(this.f3242s, i10 - left);
        }
        int i14 = i10;
        if (i13 != 0) {
            i11 = this.f3241r.clampViewPositionVertical(this.f3242s, i11, i13);
            k0.d0(this.f3242s, i11 - top);
        }
        int i15 = i11;
        if (i12 == 0 && i13 == 0) {
            return;
        }
        this.f3241r.onViewPositionChanged(this.f3242s, i14, i15, i14 - left, i15 - top);
    }

    private void s(int i10) {
        float[] fArr = this.f3227d;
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
                float[] fArr6 = this.f3228e;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.f3229f;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.f3230g;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.f3231h;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.f3232i;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.f3233j;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.f3227d = fArr2;
            this.f3228e = fArr3;
            this.f3229f = fArr4;
            this.f3230g = fArr5;
            this.f3231h = iArr;
            this.f3232i = iArr2;
            this.f3233j = iArr3;
        }
    }

    private boolean u(int i10, int i11, int i12, int i13) {
        int left = this.f3242s.getLeft();
        int top = this.f3242s.getTop();
        int i14 = i10 - left;
        int i15 = i11 - top;
        if (i14 == 0 && i15 == 0) {
            this.f3240q.abortAnimation();
            J(0);
            return false;
        }
        this.f3240q.startScroll(left, top, i14, i15, l(this.f3242s, i14, i15, i12, i13));
        J(2);
        return true;
    }

    private int x(int i10, int i11) {
        int i12 = i10 < this.f3244u.getLeft() + this.f3238o ? 1 : 0;
        if (i11 < this.f3244u.getTop() + this.f3238o) {
            i12 |= 4;
        }
        if (i10 > this.f3244u.getRight() - this.f3238o) {
            i12 |= 2;
        }
        return i11 > this.f3244u.getBottom() - this.f3238o ? i12 | 8 : i12;
    }

    public boolean A(int i10, int i11) {
        return D(this.f3242s, i10, i11);
    }

    public boolean B(int i10) {
        return ((1 << i10) & this.f3234k) != 0;
    }

    public boolean D(View view, int i10, int i11) {
        return view != null && i10 >= view.getLeft() && i10 < view.getRight() && i11 >= view.getTop() && i11 < view.getBottom();
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0066, code lost:
    
        if (r9.f3226c == (-1)) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006c, code lost:
    
        F();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void E(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f3235l == null) {
            this.f3235l = VelocityTracker.obtain();
        }
        this.f3235l.addMovement(motionEvent);
        int i10 = 0;
        if (actionMasked == 0) {
            float x10 = motionEvent.getX();
            float y10 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View t10 = t((int) x10, (int) y10);
            H(x10, y10, pointerId);
            P(t10, pointerId);
            int i11 = this.f3231h[pointerId];
            int i12 = this.f3239p;
            if ((i11 & i12) != 0) {
                this.f3241r.onEdgeTouched(i11 & i12, pointerId);
                return;
            }
            return;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                if (this.f3224a != 1) {
                    int pointerCount = motionEvent.getPointerCount();
                    while (i10 < pointerCount) {
                        int pointerId2 = motionEvent.getPointerId(i10);
                        if (C(pointerId2)) {
                            float x11 = motionEvent.getX(i10);
                            float y11 = motionEvent.getY(i10);
                            float f10 = x11 - this.f3227d[pointerId2];
                            float f11 = y11 - this.f3228e[pointerId2];
                            G(f10, f11, pointerId2);
                            if (this.f3224a != 1) {
                                View t11 = t((int) x11, (int) y11);
                                if (f(t11, f10, f11) && P(t11, pointerId2)) {
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                        i10++;
                    }
                } else {
                    if (!C(this.f3226c)) {
                        return;
                    }
                    int findPointerIndex = motionEvent.findPointerIndex(this.f3226c);
                    float x12 = motionEvent.getX(findPointerIndex);
                    float y12 = motionEvent.getY(findPointerIndex);
                    float[] fArr = this.f3229f;
                    int i13 = this.f3226c;
                    int i14 = (int) (x12 - fArr[i13]);
                    int i15 = (int) (y12 - this.f3230g[i13]);
                    r(this.f3242s.getLeft() + i14, this.f3242s.getTop() + i15, i14, i15);
                }
                I(motionEvent);
                return;
            }
            if (actionMasked != 3) {
                if (actionMasked == 5) {
                    int pointerId3 = motionEvent.getPointerId(actionIndex);
                    float x13 = motionEvent.getX(actionIndex);
                    float y13 = motionEvent.getY(actionIndex);
                    H(x13, y13, pointerId3);
                    if (this.f3224a != 0) {
                        if (A((int) x13, (int) y13)) {
                            P(this.f3242s, pointerId3);
                            return;
                        }
                        return;
                    } else {
                        P(t((int) x13, (int) y13), pointerId3);
                        int i16 = this.f3231h[pointerId3];
                        int i17 = this.f3239p;
                        if ((i16 & i17) != 0) {
                            this.f3241r.onEdgeTouched(i16 & i17, pointerId3);
                            return;
                        }
                        return;
                    }
                }
                if (actionMasked != 6) {
                    return;
                }
                int pointerId4 = motionEvent.getPointerId(actionIndex);
                if (this.f3224a == 1 && pointerId4 == this.f3226c) {
                    int pointerCount2 = motionEvent.getPointerCount();
                    while (true) {
                        if (i10 >= pointerCount2) {
                            break;
                        }
                        int pointerId5 = motionEvent.getPointerId(i10);
                        if (pointerId5 != this.f3226c) {
                            View t12 = t((int) motionEvent.getX(i10), (int) motionEvent.getY(i10));
                            View view = this.f3242s;
                            if (t12 == view && P(view, pointerId5)) {
                            }
                        }
                        i10++;
                    }
                }
                j(pointerId4);
                return;
            }
            if (this.f3224a == 1) {
                p(0.0f, 0.0f);
            }
        } else if (this.f3224a == 1) {
            F();
        }
        a();
    }

    void J(int i10) {
        this.f3244u.removeCallbacks(this.f3245v);
        if (this.f3224a != i10) {
            this.f3224a = i10;
            this.f3241r.onViewDragStateChanged(i10);
            if (this.f3224a == 0) {
                this.f3242s = null;
            }
        }
    }

    public void K(int i10) {
        this.f3239p = i10;
    }

    public void L(float f10) {
        this.f3237n = f10;
    }

    public boolean M(int i10, int i11) {
        if (this.f3243t) {
            return u(i10, i11, (int) this.f3235l.getXVelocity(this.f3226c), (int) this.f3235l.getYVelocity(this.f3226c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00dd, code lost:
    
        if (r12 != r11) goto L54;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean N(MotionEvent motionEvent) {
        boolean z10;
        View t10;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f3235l == null) {
            this.f3235l = VelocityTracker.obtain();
        }
        this.f3235l.addMovement(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked == 5) {
                            int pointerId = motionEvent.getPointerId(actionIndex);
                            float x10 = motionEvent.getX(actionIndex);
                            float y10 = motionEvent.getY(actionIndex);
                            H(x10, y10, pointerId);
                            int i10 = this.f3224a;
                            if (i10 == 0) {
                                int i11 = this.f3231h[pointerId];
                                int i12 = this.f3239p;
                                if ((i11 & i12) != 0) {
                                    this.f3241r.onEdgeTouched(i11 & i12, pointerId);
                                }
                            } else if (i10 == 2 && (t10 = t((int) x10, (int) y10)) == this.f3242s) {
                                P(t10, pointerId);
                            }
                        } else if (actionMasked == 6) {
                            j(motionEvent.getPointerId(actionIndex));
                        }
                    }
                } else if (this.f3227d != null && this.f3228e != null) {
                    int pointerCount = motionEvent.getPointerCount();
                    for (int i13 = 0; i13 < pointerCount; i13++) {
                        int pointerId2 = motionEvent.getPointerId(i13);
                        if (C(pointerId2)) {
                            float x11 = motionEvent.getX(i13);
                            float y11 = motionEvent.getY(i13);
                            float f10 = x11 - this.f3227d[pointerId2];
                            float f11 = y11 - this.f3228e[pointerId2];
                            View t11 = t((int) x11, (int) y11);
                            boolean z11 = t11 != null && f(t11, f10, f11);
                            if (z11) {
                                int left = t11.getLeft();
                                int i14 = (int) f10;
                                int clampViewPositionHorizontal = this.f3241r.clampViewPositionHorizontal(t11, left + i14, i14);
                                int top = t11.getTop();
                                int i15 = (int) f11;
                                int clampViewPositionVertical = this.f3241r.clampViewPositionVertical(t11, top + i15, i15);
                                int viewHorizontalDragRange = this.f3241r.getViewHorizontalDragRange(t11);
                                int viewVerticalDragRange = this.f3241r.getViewVerticalDragRange(t11);
                                if (viewHorizontalDragRange != 0) {
                                    if (viewHorizontalDragRange > 0) {
                                    }
                                }
                                if (viewVerticalDragRange == 0) {
                                    break;
                                }
                                if (viewVerticalDragRange > 0 && clampViewPositionVertical == top) {
                                    break;
                                }
                            }
                            G(f10, f11, pointerId2);
                            if (this.f3224a == 1) {
                                break;
                            }
                            if (z11 && P(t11, pointerId2)) {
                                break;
                            }
                        }
                    }
                    I(motionEvent);
                }
                z10 = false;
            }
            a();
            z10 = false;
        } else {
            float x12 = motionEvent.getX();
            float y12 = motionEvent.getY();
            z10 = false;
            int pointerId3 = motionEvent.getPointerId(0);
            H(x12, y12, pointerId3);
            View t12 = t((int) x12, (int) y12);
            if (t12 == this.f3242s && this.f3224a == 2) {
                P(t12, pointerId3);
            }
            int i16 = this.f3231h[pointerId3];
            int i17 = this.f3239p;
            if ((i16 & i17) != 0) {
                this.f3241r.onEdgeTouched(i16 & i17, pointerId3);
            }
        }
        if (this.f3224a == 1) {
            return true;
        }
        return z10;
    }

    public boolean O(View view, int i10, int i11) {
        this.f3242s = view;
        this.f3226c = -1;
        boolean u10 = u(i10, i11, 0, 0);
        if (!u10 && this.f3224a == 0 && this.f3242s != null) {
            this.f3242s = null;
        }
        return u10;
    }

    boolean P(View view, int i10) {
        if (view == this.f3242s && this.f3226c == i10) {
            return true;
        }
        if (view == null || !this.f3241r.tryCaptureView(view, i10)) {
            return false;
        }
        this.f3226c = i10;
        b(view, i10);
        return true;
    }

    public void a() {
        this.f3226c = -1;
        i();
        VelocityTracker velocityTracker = this.f3235l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f3235l = null;
        }
    }

    public void b(View view, int i10) {
        if (view.getParent() == this.f3244u) {
            this.f3242s = view;
            this.f3226c = i10;
            this.f3241r.onViewCaptured(view, i10);
            J(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.f3244u + ")");
    }

    public boolean d(int i10) {
        int length = this.f3227d.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (e(i10, i11)) {
                return true;
            }
        }
        return false;
    }

    public boolean e(int i10, int i11) {
        if (!B(i11)) {
            return false;
        }
        boolean z10 = (i10 & 1) == 1;
        boolean z11 = (i10 & 2) == 2;
        float f10 = this.f3229f[i11] - this.f3227d[i11];
        float f11 = this.f3230g[i11] - this.f3228e[i11];
        if (!z10 || !z11) {
            return z10 ? Math.abs(f10) > ((float) this.f3225b) : z11 && Math.abs(f11) > ((float) this.f3225b);
        }
        float f12 = (f10 * f10) + (f11 * f11);
        int i12 = this.f3225b;
        return f12 > ((float) (i12 * i12));
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x005b, code lost:
    
        if (r0 == false) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m(boolean z10) {
        if (this.f3224a == 2) {
            boolean computeScrollOffset = this.f3240q.computeScrollOffset();
            int currX = this.f3240q.getCurrX();
            int currY = this.f3240q.getCurrY();
            int left = currX - this.f3242s.getLeft();
            int top = currY - this.f3242s.getTop();
            if (left != 0) {
                k0.c0(this.f3242s, left);
            }
            if (top != 0) {
                k0.d0(this.f3242s, top);
            }
            if (left != 0 || top != 0) {
                this.f3241r.onViewPositionChanged(this.f3242s, currX, currY, left, top);
            }
            if (computeScrollOffset && currX == this.f3240q.getFinalX() && currY == this.f3240q.getFinalY()) {
                this.f3240q.abortAnimation();
            }
            if (z10) {
                this.f3244u.post(this.f3245v);
            } else {
                J(0);
            }
        }
        return this.f3224a == 2;
    }

    public View t(int i10, int i11) {
        for (int childCount = this.f3244u.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.f3244u.getChildAt(this.f3241r.getOrderedChildIndex(childCount));
            if (i10 >= childAt.getLeft() && i10 < childAt.getRight() && i11 >= childAt.getTop() && i11 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public View v() {
        return this.f3242s;
    }

    public int w() {
        return this.f3238o;
    }

    public int y() {
        return this.f3225b;
    }

    public int z() {
        return this.f3224a;
    }
}
