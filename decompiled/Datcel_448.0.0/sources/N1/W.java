package N1;

import android.view.animation.BaseInterpolator;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public final class W implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public int f4484a;

    /* renamed from: b, reason: collision with root package name */
    public int f4485b;

    /* renamed from: c, reason: collision with root package name */
    public OverScroller f4486c;

    /* renamed from: d, reason: collision with root package name */
    public Interpolator f4487d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f4488e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f4489f;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f4490t;

    public W(RecyclerView recyclerView) {
        this.f4490t = recyclerView;
        InterpolatorC0164z interpolatorC0164z = RecyclerView.f9202H0;
        this.f4487d = interpolatorC0164z;
        this.f4488e = false;
        this.f4489f = false;
        this.f4486c = new OverScroller(recyclerView.getContext(), interpolatorC0164z);
    }

    public final void a() {
        if (this.f4488e) {
            this.f4489f = true;
            return;
        }
        RecyclerView recyclerView = this.f4490t;
        recyclerView.removeCallbacks(this);
        WeakHashMap weakHashMap = U.L.f6624a;
        recyclerView.postOnAnimation(this);
    }

    public final void b(int i9, int i10, int i11, BaseInterpolator baseInterpolator) {
        int i12;
        RecyclerView recyclerView = this.f4490t;
        if (i11 == Integer.MIN_VALUE) {
            int abs = Math.abs(i9);
            int abs2 = Math.abs(i10);
            boolean z8 = abs > abs2;
            int sqrt = (int) Math.sqrt(0);
            int sqrt2 = (int) Math.sqrt((i10 * i10) + (i9 * i9));
            int width = z8 ? recyclerView.getWidth() : recyclerView.getHeight();
            int i13 = width / 2;
            float f9 = width;
            float f10 = i13;
            float sin = (((float) Math.sin((Math.min(1.0f, (sqrt2 * 1.0f) / f9) - 0.5f) * 0.47123894f)) * f10) + f10;
            if (sqrt > 0) {
                i12 = Math.round(Math.abs(sin / sqrt) * 1000.0f) * 4;
            } else {
                if (!z8) {
                    abs = abs2;
                }
                i12 = (int) (((abs / f9) + 1.0f) * 300.0f);
            }
            i11 = Math.min(i12, 2000);
        }
        int i14 = i11;
        Interpolator interpolator = baseInterpolator;
        if (baseInterpolator == null) {
            interpolator = RecyclerView.f9202H0;
        }
        if (this.f4487d != interpolator) {
            this.f4487d = interpolator;
            this.f4486c = new OverScroller(recyclerView.getContext(), interpolator);
        }
        this.f4485b = 0;
        this.f4484a = 0;
        recyclerView.setScrollState(2);
        this.f4486c.startScroll(0, 0, i9, i10, i14);
        a();
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i9;
        int i10;
        int i11;
        int i12;
        boolean awakenScrollBars;
        RecyclerView recyclerView = this.f4490t;
        if (recyclerView.f9264y == null) {
            recyclerView.removeCallbacks(this);
            this.f4486c.abortAnimation();
            return;
        }
        this.f4489f = false;
        this.f4488e = true;
        recyclerView.m();
        OverScroller overScroller = this.f4486c;
        if (overScroller.computeScrollOffset()) {
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int i13 = currX - this.f4484a;
            int i14 = currY - this.f4485b;
            this.f4484a = currX;
            this.f4485b = currY;
            int[] iArr = recyclerView.f9206B0;
            iArr[0] = 0;
            iArr[1] = 0;
            boolean r9 = recyclerView.r(i13, i14, 1, iArr, null);
            int[] iArr2 = recyclerView.f9206B0;
            if (r9) {
                i9 = i13 - iArr2[0];
                i10 = i14 - iArr2[1];
            } else {
                i9 = i13;
                i10 = i14;
            }
            if (recyclerView.getOverScrollMode() != 2) {
                recyclerView.l(i9, i10);
            }
            if (recyclerView.f9262x != null) {
                iArr2[0] = 0;
                iArr2[1] = 0;
                recyclerView.X(i9, i10, iArr2);
                i11 = iArr2[0];
                i12 = iArr2[1];
                i9 -= i11;
                i10 -= i12;
                C0159u c0159u = recyclerView.f9264y.f4437e;
                if (c0159u != null && !c0159u.f4677d && c0159u.f4678e) {
                    int b9 = recyclerView.f9250p0.b();
                    if (b9 == 0) {
                        c0159u.i();
                    } else if (c0159u.f4674a >= b9) {
                        c0159u.f4674a = b9 - 1;
                        c0159u.g(i11, i12);
                    } else {
                        c0159u.g(i11, i12);
                    }
                }
            } else {
                i11 = 0;
                i12 = 0;
            }
            if (!recyclerView.f9266z.isEmpty()) {
                recyclerView.invalidate();
            }
            int[] iArr3 = recyclerView.f9206B0;
            iArr3[0] = 0;
            iArr3[1] = 0;
            recyclerView.s(i11, i12, i9, i10, null, 1, iArr3);
            int i15 = i9 - iArr2[0];
            int i16 = i10 - iArr2[1];
            if (i11 != 0 || i12 != 0) {
                recyclerView.t(i11, i12);
            }
            awakenScrollBars = recyclerView.awakenScrollBars();
            if (!awakenScrollBars) {
                recyclerView.invalidate();
            }
            boolean z8 = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i15 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i16 != 0));
            C0159u c0159u2 = recyclerView.f9264y.f4437e;
            if ((c0159u2 == null || !c0159u2.f4677d) && z8) {
                if (recyclerView.getOverScrollMode() != 2) {
                    int currVelocity = (int) overScroller.getCurrVelocity();
                    int i17 = i15 < 0 ? -currVelocity : i15 > 0 ? currVelocity : 0;
                    if (i16 < 0) {
                        currVelocity = -currVelocity;
                    } else if (i16 <= 0) {
                        currVelocity = 0;
                    }
                    if (i17 < 0) {
                        recyclerView.v();
                        if (recyclerView.f9223Q.isFinished()) {
                            recyclerView.f9223Q.onAbsorb(-i17);
                        }
                    } else if (i17 > 0) {
                        recyclerView.w();
                        if (recyclerView.f9225S.isFinished()) {
                            recyclerView.f9225S.onAbsorb(i17);
                        }
                    }
                    if (currVelocity < 0) {
                        recyclerView.x();
                        if (recyclerView.f9224R.isFinished()) {
                            recyclerView.f9224R.onAbsorb(-currVelocity);
                        }
                    } else if (currVelocity > 0) {
                        recyclerView.u();
                        if (recyclerView.f9226T.isFinished()) {
                            recyclerView.f9226T.onAbsorb(currVelocity);
                        }
                    }
                    if (i17 != 0 || currVelocity != 0) {
                        WeakHashMap weakHashMap = U.L.f6624a;
                        recyclerView.postInvalidateOnAnimation();
                    }
                }
                C0152m c0152m = recyclerView.f9249o0;
                int[] iArr4 = c0152m.f4630a;
                if (iArr4 != null) {
                    Arrays.fill(iArr4, -1);
                }
                c0152m.f4633d = 0;
            } else {
                a();
                RunnableC0154o runnableC0154o = recyclerView.f9248n0;
                if (runnableC0154o != null) {
                    runnableC0154o.a(recyclerView, i11, i12);
                }
            }
        }
        C0159u c0159u3 = recyclerView.f9264y.f4437e;
        if (c0159u3 != null && c0159u3.f4677d) {
            c0159u3.g(0, 0);
        }
        this.f4488e = false;
        if (!this.f4489f) {
            recyclerView.setScrollState(0);
            recyclerView.c0(1);
        } else {
            recyclerView.removeCallbacks(this);
            WeakHashMap weakHashMap2 = U.L.f6624a;
            recyclerView.postOnAnimation(this);
        }
    }
}
