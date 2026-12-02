package r;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.annotation.Px;
import androidx.core.view.ViewCompat;
import java.util.Arrays;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class a {

    /* renamed from: x, reason: collision with root package name */
    private static final Interpolator f14445x = new InterpolatorC0166a();

    /* renamed from: a, reason: collision with root package name */
    private int f14446a;

    /* renamed from: b, reason: collision with root package name */
    private int f14447b;

    /* renamed from: d, reason: collision with root package name */
    private float[] f14449d;

    /* renamed from: e, reason: collision with root package name */
    private float[] f14450e;

    /* renamed from: f, reason: collision with root package name */
    private float[] f14451f;

    /* renamed from: g, reason: collision with root package name */
    private float[] f14452g;

    /* renamed from: h, reason: collision with root package name */
    private int[] f14453h;

    /* renamed from: i, reason: collision with root package name */
    private int[] f14454i;

    /* renamed from: j, reason: collision with root package name */
    private int[] f14455j;

    /* renamed from: k, reason: collision with root package name */
    private int f14456k;

    /* renamed from: l, reason: collision with root package name */
    private VelocityTracker f14457l;

    /* renamed from: m, reason: collision with root package name */
    private float f14458m;

    /* renamed from: n, reason: collision with root package name */
    private float f14459n;

    /* renamed from: o, reason: collision with root package name */
    private int f14460o;

    /* renamed from: p, reason: collision with root package name */
    private final int f14461p;

    /* renamed from: q, reason: collision with root package name */
    private int f14462q;

    /* renamed from: r, reason: collision with root package name */
    private OverScroller f14463r;

    /* renamed from: s, reason: collision with root package name */
    private final c f14464s;

    /* renamed from: t, reason: collision with root package name */
    private View f14465t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f14466u;

    /* renamed from: v, reason: collision with root package name */
    private final ViewGroup f14467v;

    /* renamed from: c, reason: collision with root package name */
    private int f14448c = -1;

    /* renamed from: w, reason: collision with root package name */
    private final Runnable f14468w = new b();

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* renamed from: r.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class InterpolatorC0166a implements Interpolator {
        InterpolatorC0166a() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f6) {
            float f7 = f6 - 1.0f;
            return (f7 * f7 * f7 * f7 * f7) + 1.0f;
        }
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.K(0);
        }
    }

    private a(Context context, ViewGroup viewGroup, c cVar) {
        if (viewGroup != null) {
            if (cVar != null) {
                this.f14467v = viewGroup;
                this.f14464s = cVar;
                ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
                int i6 = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
                this.f14461p = i6;
                this.f14460o = i6;
                this.f14447b = viewConfiguration.getScaledTouchSlop();
                this.f14458m = viewConfiguration.getScaledMaximumFlingVelocity();
                this.f14459n = viewConfiguration.getScaledMinimumFlingVelocity();
                this.f14463r = new OverScroller(context, f14445x);
                return;
            }
            throw new IllegalArgumentException("Callback may not be null");
        }
        throw new IllegalArgumentException("Parent view may not be null");
    }

    private boolean D(int i6) {
        if (!C(i6)) {
            Log.e("ViewDragHelper", "Ignoring pointerId=" + i6 + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  ViewDragHelper did not receive all the events in the event stream.");
            return false;
        }
        return true;
    }

    private void G() {
        this.f14457l.computeCurrentVelocity(1000, this.f14458m);
        p(g(this.f14457l.getXVelocity(this.f14448c), this.f14459n, this.f14458m), g(this.f14457l.getYVelocity(this.f14448c), this.f14459n, this.f14458m));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r3v3, types: [r.a$c] */
    private void H(float f6, float f7, int i6) {
        boolean c7 = c(f6, f7, i6, 1);
        boolean z6 = c7;
        if (c(f7, f6, i6, 4)) {
            z6 = (c7 ? 1 : 0) | 4;
        }
        boolean z7 = z6;
        if (c(f6, f7, i6, 2)) {
            z7 = (z6 ? 1 : 0) | 2;
        }
        ?? r02 = z7;
        if (c(f7, f6, i6, 8)) {
            r02 = (z7 ? 1 : 0) | 8;
        }
        if (r02 != 0) {
            int[] iArr = this.f14454i;
            iArr[i6] = iArr[i6] | r02;
            this.f14464s.onEdgeDragStarted(r02, i6);
        }
    }

    private void I(float f6, float f7, int i6) {
        s(i6);
        float[] fArr = this.f14449d;
        this.f14451f[i6] = f6;
        fArr[i6] = f6;
        float[] fArr2 = this.f14450e;
        this.f14452g[i6] = f7;
        fArr2[i6] = f7;
        this.f14453h[i6] = y((int) f6, (int) f7);
        this.f14456k |= 1 << i6;
    }

    private void J(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i6 = 0; i6 < pointerCount; i6++) {
            int pointerId = motionEvent.getPointerId(i6);
            if (D(pointerId)) {
                float x6 = motionEvent.getX(i6);
                float y6 = motionEvent.getY(i6);
                this.f14451f[pointerId] = x6;
                this.f14452g[pointerId] = y6;
            }
        }
    }

    private boolean c(float f6, float f7, int i6, int i7) {
        float abs = Math.abs(f6);
        float abs2 = Math.abs(f7);
        if ((this.f14453h[i6] & i7) == i7 && (this.f14462q & i7) != 0 && (this.f14455j[i6] & i7) != i7 && (this.f14454i[i6] & i7) != i7) {
            int i8 = this.f14447b;
            if (abs > i8 || abs2 > i8) {
                if (abs < abs2 * 0.5f && this.f14464s.onEdgeLock(i7)) {
                    int[] iArr = this.f14455j;
                    iArr[i6] = iArr[i6] | i7;
                    return false;
                }
                if ((this.f14454i[i6] & i7) == 0 && abs > this.f14447b) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean f(View view, float f6, float f7) {
        boolean z6;
        boolean z7;
        if (view == null) {
            return false;
        }
        if (this.f14464s.getViewHorizontalDragRange(view) > 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (this.f14464s.getViewVerticalDragRange(view) > 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        if (z6 && z7) {
            float f8 = (f6 * f6) + (f7 * f7);
            int i6 = this.f14447b;
            if (f8 <= i6 * i6) {
                return false;
            }
            return true;
        }
        if (z6) {
            if (Math.abs(f6) <= this.f14447b) {
                return false;
            }
            return true;
        }
        if (!z7 || Math.abs(f7) <= this.f14447b) {
            return false;
        }
        return true;
    }

    private float g(float f6, float f7, float f8) {
        float abs = Math.abs(f6);
        if (abs < f7) {
            return 0.0f;
        }
        if (abs > f8) {
            if (f6 > 0.0f) {
                return f8;
            }
            return -f8;
        }
        return f6;
    }

    private int h(int i6, int i7, int i8) {
        int abs = Math.abs(i6);
        if (abs < i7) {
            return 0;
        }
        if (abs > i8) {
            if (i6 > 0) {
                return i8;
            }
            return -i8;
        }
        return i6;
    }

    private void i() {
        float[] fArr = this.f14449d;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.f14450e, 0.0f);
        Arrays.fill(this.f14451f, 0.0f);
        Arrays.fill(this.f14452g, 0.0f);
        Arrays.fill(this.f14453h, 0);
        Arrays.fill(this.f14454i, 0);
        Arrays.fill(this.f14455j, 0);
        this.f14456k = 0;
    }

    private void j(int i6) {
        if (this.f14449d != null && C(i6)) {
            this.f14449d[i6] = 0.0f;
            this.f14450e[i6] = 0.0f;
            this.f14451f[i6] = 0.0f;
            this.f14452g[i6] = 0.0f;
            this.f14453h[i6] = 0;
            this.f14454i[i6] = 0;
            this.f14455j[i6] = 0;
            this.f14456k = (~(1 << i6)) & this.f14456k;
        }
    }

    private int k(int i6, int i7, int i8) {
        int abs;
        if (i6 == 0) {
            return 0;
        }
        int width = this.f14467v.getWidth();
        float f6 = width / 2;
        float q6 = f6 + (q(Math.min(1.0f, Math.abs(i6) / width)) * f6);
        int abs2 = Math.abs(i7);
        if (abs2 > 0) {
            abs = Math.round(Math.abs(q6 / abs2) * 1000.0f) * 4;
        } else {
            abs = (int) (((Math.abs(i6) / i8) + 1.0f) * 256.0f);
        }
        return Math.min(abs, 600);
    }

    private int l(View view, int i6, int i7, int i8, int i9) {
        float f6;
        float f7;
        float f8;
        float f9;
        int h6 = h(i8, (int) this.f14459n, (int) this.f14458m);
        int h7 = h(i9, (int) this.f14459n, (int) this.f14458m);
        int abs = Math.abs(i6);
        int abs2 = Math.abs(i7);
        int abs3 = Math.abs(h6);
        int abs4 = Math.abs(h7);
        int i10 = abs3 + abs4;
        int i11 = abs + abs2;
        if (h6 != 0) {
            f6 = abs3;
            f7 = i10;
        } else {
            f6 = abs;
            f7 = i11;
        }
        float f10 = f6 / f7;
        if (h7 != 0) {
            f8 = abs4;
            f9 = i10;
        } else {
            f8 = abs2;
            f9 = i11;
        }
        return (int) ((k(i6, h6, this.f14464s.getViewHorizontalDragRange(view)) * f10) + (k(i7, h7, this.f14464s.getViewVerticalDragRange(view)) * (f8 / f9)));
    }

    public static a n(ViewGroup viewGroup, float f6, c cVar) {
        a o6 = o(viewGroup, cVar);
        o6.f14447b = (int) (o6.f14447b * (1.0f / f6));
        return o6;
    }

    public static a o(ViewGroup viewGroup, c cVar) {
        return new a(viewGroup.getContext(), viewGroup, cVar);
    }

    private void p(float f6, float f7) {
        this.f14466u = true;
        this.f14464s.onViewReleased(this.f14465t, f6, f7);
        this.f14466u = false;
        if (this.f14446a == 1) {
            K(0);
        }
    }

    private float q(float f6) {
        return (float) Math.sin((f6 - 0.5f) * 0.47123894f);
    }

    private void r(int i6, int i7, int i8, int i9) {
        int left = this.f14465t.getLeft();
        int top = this.f14465t.getTop();
        if (i8 != 0) {
            i6 = this.f14464s.clampViewPositionHorizontal(this.f14465t, i6, i8);
            ViewCompat.Z(this.f14465t, i6 - left);
        }
        int i10 = i6;
        if (i9 != 0) {
            i7 = this.f14464s.clampViewPositionVertical(this.f14465t, i7, i9);
            ViewCompat.a0(this.f14465t, i7 - top);
        }
        int i11 = i7;
        if (i8 == 0 && i9 == 0) {
            return;
        }
        this.f14464s.onViewPositionChanged(this.f14465t, i10, i11, i10 - left, i11 - top);
    }

    private void s(int i6) {
        float[] fArr = this.f14449d;
        if (fArr != null && fArr.length > i6) {
            return;
        }
        int i7 = i6 + 1;
        float[] fArr2 = new float[i7];
        float[] fArr3 = new float[i7];
        float[] fArr4 = new float[i7];
        float[] fArr5 = new float[i7];
        int[] iArr = new int[i7];
        int[] iArr2 = new int[i7];
        int[] iArr3 = new int[i7];
        if (fArr != null) {
            System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
            float[] fArr6 = this.f14450e;
            System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
            float[] fArr7 = this.f14451f;
            System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
            float[] fArr8 = this.f14452g;
            System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
            int[] iArr4 = this.f14453h;
            System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
            int[] iArr5 = this.f14454i;
            System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
            int[] iArr6 = this.f14455j;
            System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
        }
        this.f14449d = fArr2;
        this.f14450e = fArr3;
        this.f14451f = fArr4;
        this.f14452g = fArr5;
        this.f14453h = iArr;
        this.f14454i = iArr2;
        this.f14455j = iArr3;
    }

    private boolean u(int i6, int i7, int i8, int i9) {
        int left = this.f14465t.getLeft();
        int top = this.f14465t.getTop();
        int i10 = i6 - left;
        int i11 = i7 - top;
        if (i10 == 0 && i11 == 0) {
            this.f14463r.abortAnimation();
            K(0);
            return false;
        }
        this.f14463r.startScroll(left, top, i10, i11, l(this.f14465t, i10, i11, i8, i9));
        K(2);
        return true;
    }

    private int y(int i6, int i7) {
        int i8;
        if (i6 < this.f14467v.getLeft() + this.f14460o) {
            i8 = 1;
        } else {
            i8 = 0;
        }
        if (i7 < this.f14467v.getTop() + this.f14460o) {
            i8 |= 4;
        }
        if (i6 > this.f14467v.getRight() - this.f14460o) {
            i8 |= 2;
        }
        if (i7 > this.f14467v.getBottom() - this.f14460o) {
            return i8 | 8;
        }
        return i8;
    }

    public int A() {
        return this.f14446a;
    }

    public boolean B(int i6, int i7) {
        return E(this.f14465t, i6, i7);
    }

    public boolean C(int i6) {
        if (((1 << i6) & this.f14456k) != 0) {
            return true;
        }
        return false;
    }

    public boolean E(View view, int i6, int i7) {
        if (view == null || i6 < view.getLeft() || i6 >= view.getRight() || i7 < view.getTop() || i7 >= view.getBottom()) {
            return false;
        }
        return true;
    }

    public void F(MotionEvent motionEvent) {
        int i6;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f14457l == null) {
            this.f14457l = VelocityTracker.obtain();
        }
        this.f14457l.addMovement(motionEvent);
        int i7 = 0;
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked == 6) {
                                int pointerId = motionEvent.getPointerId(actionIndex);
                                if (this.f14446a == 1 && pointerId == this.f14448c) {
                                    int pointerCount = motionEvent.getPointerCount();
                                    while (true) {
                                        if (i7 < pointerCount) {
                                            int pointerId2 = motionEvent.getPointerId(i7);
                                            if (pointerId2 != this.f14448c) {
                                                View t6 = t((int) motionEvent.getX(i7), (int) motionEvent.getY(i7));
                                                View view = this.f14465t;
                                                if (t6 == view && R(view, pointerId2)) {
                                                    i6 = this.f14448c;
                                                    break;
                                                }
                                            }
                                            i7++;
                                        } else {
                                            i6 = -1;
                                            break;
                                        }
                                    }
                                    if (i6 == -1) {
                                        G();
                                    }
                                }
                                j(pointerId);
                                return;
                            }
                            return;
                        }
                        int pointerId3 = motionEvent.getPointerId(actionIndex);
                        float x6 = motionEvent.getX(actionIndex);
                        float y6 = motionEvent.getY(actionIndex);
                        I(x6, y6, pointerId3);
                        if (this.f14446a == 0) {
                            R(t((int) x6, (int) y6), pointerId3);
                            int i8 = this.f14453h[pointerId3];
                            int i9 = this.f14462q;
                            if ((i8 & i9) != 0) {
                                this.f14464s.onEdgeTouched(i8 & i9, pointerId3);
                                return;
                            }
                            return;
                        }
                        if (B((int) x6, (int) y6)) {
                            R(this.f14465t, pointerId3);
                            return;
                        }
                        return;
                    }
                    if (this.f14446a == 1) {
                        p(0.0f, 0.0f);
                    }
                    a();
                    return;
                }
                if (this.f14446a == 1) {
                    if (D(this.f14448c)) {
                        int findPointerIndex = motionEvent.findPointerIndex(this.f14448c);
                        float x7 = motionEvent.getX(findPointerIndex);
                        float y7 = motionEvent.getY(findPointerIndex);
                        float[] fArr = this.f14451f;
                        int i10 = this.f14448c;
                        int i11 = (int) (x7 - fArr[i10]);
                        int i12 = (int) (y7 - this.f14452g[i10]);
                        r(this.f14465t.getLeft() + i11, this.f14465t.getTop() + i12, i11, i12);
                        J(motionEvent);
                        return;
                    }
                    return;
                }
                int pointerCount2 = motionEvent.getPointerCount();
                while (i7 < pointerCount2) {
                    int pointerId4 = motionEvent.getPointerId(i7);
                    if (D(pointerId4)) {
                        float x8 = motionEvent.getX(i7);
                        float y8 = motionEvent.getY(i7);
                        float f6 = x8 - this.f14449d[pointerId4];
                        float f7 = y8 - this.f14450e[pointerId4];
                        H(f6, f7, pointerId4);
                        if (this.f14446a != 1) {
                            View t7 = t((int) x8, (int) y8);
                            if (f(t7, f6, f7) && R(t7, pointerId4)) {
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    i7++;
                }
                J(motionEvent);
                return;
            }
            if (this.f14446a == 1) {
                G();
            }
            a();
            return;
        }
        float x9 = motionEvent.getX();
        float y9 = motionEvent.getY();
        int pointerId5 = motionEvent.getPointerId(0);
        View t8 = t((int) x9, (int) y9);
        I(x9, y9, pointerId5);
        R(t8, pointerId5);
        int i13 = this.f14453h[pointerId5];
        int i14 = this.f14462q;
        if ((i13 & i14) != 0) {
            this.f14464s.onEdgeTouched(i13 & i14, pointerId5);
        }
    }

    void K(int i6) {
        this.f14467v.removeCallbacks(this.f14468w);
        if (this.f14446a != i6) {
            this.f14446a = i6;
            this.f14464s.onViewDragStateChanged(i6);
            if (this.f14446a == 0) {
                this.f14465t = null;
            }
        }
    }

    public void L(int i6) {
        this.f14460o = i6;
    }

    public void M(int i6) {
        this.f14462q = i6;
    }

    public void N(float f6) {
        this.f14459n = f6;
    }

    public boolean O(int i6, int i7) {
        if (this.f14466u) {
            return u(i6, i7, (int) this.f14457l.getXVelocity(this.f14448c), (int) this.f14457l.getYVelocity(this.f14448c));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00e0, code lost:
    
        if (r12 != r11) goto L54;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean P(MotionEvent motionEvent) {
        boolean z6;
        View t6;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            a();
        }
        if (this.f14457l == null) {
            this.f14457l = VelocityTracker.obtain();
        }
        this.f14457l.addMovement(motionEvent);
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked == 6) {
                                j(motionEvent.getPointerId(actionIndex));
                            }
                        } else {
                            int pointerId = motionEvent.getPointerId(actionIndex);
                            float x6 = motionEvent.getX(actionIndex);
                            float y6 = motionEvent.getY(actionIndex);
                            I(x6, y6, pointerId);
                            int i6 = this.f14446a;
                            if (i6 == 0) {
                                int i7 = this.f14453h[pointerId];
                                int i8 = this.f14462q;
                                if ((i7 & i8) != 0) {
                                    this.f14464s.onEdgeTouched(i7 & i8, pointerId);
                                }
                            } else if (i6 == 2 && (t6 = t((int) x6, (int) y6)) == this.f14465t) {
                                R(t6, pointerId);
                            }
                        }
                    }
                } else if (this.f14449d != null && this.f14450e != null) {
                    int pointerCount = motionEvent.getPointerCount();
                    for (int i9 = 0; i9 < pointerCount; i9++) {
                        int pointerId2 = motionEvent.getPointerId(i9);
                        if (D(pointerId2)) {
                            float x7 = motionEvent.getX(i9);
                            float y7 = motionEvent.getY(i9);
                            float f6 = x7 - this.f14449d[pointerId2];
                            float f7 = y7 - this.f14450e[pointerId2];
                            View t7 = t((int) x7, (int) y7);
                            if (t7 != null && f(t7, f6, f7)) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (z6) {
                                int left = t7.getLeft();
                                int i10 = (int) f6;
                                int clampViewPositionHorizontal = this.f14464s.clampViewPositionHorizontal(t7, left + i10, i10);
                                int top = t7.getTop();
                                int i11 = (int) f7;
                                int clampViewPositionVertical = this.f14464s.clampViewPositionVertical(t7, top + i11, i11);
                                int viewHorizontalDragRange = this.f14464s.getViewHorizontalDragRange(t7);
                                int viewVerticalDragRange = this.f14464s.getViewVerticalDragRange(t7);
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
                            H(f6, f7, pointerId2);
                            if (this.f14446a == 1) {
                                break;
                            }
                            if (z6 && R(t7, pointerId2)) {
                                break;
                            }
                        }
                    }
                    J(motionEvent);
                }
            }
            a();
        } else {
            float x8 = motionEvent.getX();
            float y8 = motionEvent.getY();
            int pointerId3 = motionEvent.getPointerId(0);
            I(x8, y8, pointerId3);
            View t8 = t((int) x8, (int) y8);
            if (t8 == this.f14465t && this.f14446a == 2) {
                R(t8, pointerId3);
            }
            int i12 = this.f14453h[pointerId3];
            int i13 = this.f14462q;
            if ((i12 & i13) != 0) {
                this.f14464s.onEdgeTouched(i12 & i13, pointerId3);
            }
        }
        if (this.f14446a == 1) {
            return true;
        }
        return false;
    }

    public boolean Q(View view, int i6, int i7) {
        this.f14465t = view;
        this.f14448c = -1;
        boolean u6 = u(i6, i7, 0, 0);
        if (!u6 && this.f14446a == 0 && this.f14465t != null) {
            this.f14465t = null;
        }
        return u6;
    }

    boolean R(View view, int i6) {
        if (view == this.f14465t && this.f14448c == i6) {
            return true;
        }
        if (view != null && this.f14464s.tryCaptureView(view, i6)) {
            this.f14448c = i6;
            b(view, i6);
            return true;
        }
        return false;
    }

    public void a() {
        this.f14448c = -1;
        i();
        VelocityTracker velocityTracker = this.f14457l;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f14457l = null;
        }
    }

    public void b(View view, int i6) {
        if (view.getParent() == this.f14467v) {
            this.f14465t = view;
            this.f14448c = i6;
            this.f14464s.onViewCaptured(view, i6);
            K(1);
            return;
        }
        throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (" + this.f14467v + ")");
    }

    public boolean d(int i6) {
        int length = this.f14449d.length;
        for (int i7 = 0; i7 < length; i7++) {
            if (e(i6, i7)) {
                return true;
            }
        }
        return false;
    }

    public boolean e(int i6, int i7) {
        boolean z6;
        boolean z7;
        if (!C(i7)) {
            return false;
        }
        if ((i6 & 1) == 1) {
            z6 = true;
        } else {
            z6 = false;
        }
        if ((i6 & 2) == 2) {
            z7 = true;
        } else {
            z7 = false;
        }
        float f6 = this.f14451f[i7] - this.f14449d[i7];
        float f7 = this.f14452g[i7] - this.f14450e[i7];
        if (z6 && z7) {
            float f8 = (f6 * f6) + (f7 * f7);
            int i8 = this.f14447b;
            if (f8 <= i8 * i8) {
                return false;
            }
            return true;
        }
        if (z6) {
            if (Math.abs(f6) <= this.f14447b) {
                return false;
            }
            return true;
        }
        if (!z7 || Math.abs(f7) <= this.f14447b) {
            return false;
        }
        return true;
    }

    public boolean m(boolean z6) {
        if (this.f14446a == 2) {
            boolean computeScrollOffset = this.f14463r.computeScrollOffset();
            int currX = this.f14463r.getCurrX();
            int currY = this.f14463r.getCurrY();
            int left = currX - this.f14465t.getLeft();
            int top = currY - this.f14465t.getTop();
            if (left != 0) {
                ViewCompat.Z(this.f14465t, left);
            }
            if (top != 0) {
                ViewCompat.a0(this.f14465t, top);
            }
            if (left != 0 || top != 0) {
                this.f14464s.onViewPositionChanged(this.f14465t, currX, currY, left, top);
            }
            if (computeScrollOffset && currX == this.f14463r.getFinalX() && currY == this.f14463r.getFinalY()) {
                this.f14463r.abortAnimation();
                computeScrollOffset = false;
            }
            if (!computeScrollOffset) {
                if (z6) {
                    this.f14467v.post(this.f14468w);
                } else {
                    K(0);
                }
            }
        }
        if (this.f14446a != 2) {
            return false;
        }
        return true;
    }

    public View t(int i6, int i7) {
        for (int childCount = this.f14467v.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.f14467v.getChildAt(this.f14464s.getOrderedChildIndex(childCount));
            if (i6 >= childAt.getLeft() && i6 < childAt.getRight() && i7 >= childAt.getTop() && i7 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public View v() {
        return this.f14465t;
    }

    public int w() {
        return this.f14461p;
    }

    public int x() {
        return this.f14460o;
    }

    public int z() {
        return this.f14447b;
    }

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static abstract class c {
        public abstract int clampViewPositionHorizontal(View view, int i6, int i7);

        public abstract int clampViewPositionVertical(View view, int i6, int i7);

        public int getViewHorizontalDragRange(@NonNull View view) {
            return 0;
        }

        public int getViewVerticalDragRange(@NonNull View view) {
            return 0;
        }

        public boolean onEdgeLock(int i6) {
            return false;
        }

        public abstract void onViewReleased(View view, float f6, float f7);

        public abstract boolean tryCaptureView(View view, int i6);

        public int getOrderedChildIndex(int i6) {
            return i6;
        }

        public void onViewDragStateChanged(int i6) {
        }

        public void onEdgeDragStarted(int i6, int i7) {
        }

        public void onEdgeTouched(int i6, int i7) {
        }

        public void onViewCaptured(@NonNull View view, int i6) {
        }

        public void onViewPositionChanged(@NonNull View view, int i6, int i7, @Px int i8, @Px int i9) {
        }
    }
}
