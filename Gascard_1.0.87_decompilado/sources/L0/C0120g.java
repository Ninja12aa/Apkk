package L0;

import B0.RunnableC0053p;
import android.R;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.lang.reflect.Field;
import java.util.ArrayList;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: L0.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0120g {

    /* renamed from: x, reason: collision with root package name */
    public static final int[] f1802x = {R.attr.state_pressed};

    /* renamed from: y, reason: collision with root package name */
    public static final int[] f1803y = new int[0];

    /* renamed from: a, reason: collision with root package name */
    public final int f1804a;

    /* renamed from: b, reason: collision with root package name */
    public final StateListDrawable f1805b;

    /* renamed from: c, reason: collision with root package name */
    public final Drawable f1806c;

    /* renamed from: d, reason: collision with root package name */
    public final int f1807d;

    /* renamed from: e, reason: collision with root package name */
    public final int f1808e;

    /* renamed from: f, reason: collision with root package name */
    public final StateListDrawable f1809f;

    /* renamed from: g, reason: collision with root package name */
    public final Drawable f1810g;

    /* renamed from: h, reason: collision with root package name */
    public final int f1811h;

    /* renamed from: i, reason: collision with root package name */
    public final int f1812i;
    public float j;

    /* renamed from: k, reason: collision with root package name */
    public float f1813k;

    /* renamed from: n, reason: collision with root package name */
    public final RecyclerView f1816n;

    /* renamed from: u, reason: collision with root package name */
    public final ValueAnimator f1823u;

    /* renamed from: v, reason: collision with root package name */
    public int f1824v;

    /* renamed from: w, reason: collision with root package name */
    public final RunnableC0053p f1825w;

    /* renamed from: l, reason: collision with root package name */
    public int f1814l = 0;

    /* renamed from: m, reason: collision with root package name */
    public int f1815m = 0;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f1817o = false;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f1818p = false;

    /* renamed from: q, reason: collision with root package name */
    public int f1819q = 0;

    /* renamed from: r, reason: collision with root package name */
    public int f1820r = 0;

    /* renamed from: s, reason: collision with root package name */
    public final int[] f1821s = new int[2];

    /* renamed from: t, reason: collision with root package name */
    public final int[] f1822t = new int[2];

    public C0120g(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i6, int i7, int i8) {
        boolean z3;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f1823u = ofFloat;
        this.f1824v = 0;
        RunnableC0053p runnableC0053p = new RunnableC0053p(7, this);
        this.f1825w = runnableC0053p;
        Object obj = new Object();
        this.f1805b = stateListDrawable;
        this.f1806c = drawable;
        this.f1809f = stateListDrawable2;
        this.f1810g = drawable2;
        this.f1807d = Math.max(i6, stateListDrawable.getIntrinsicWidth());
        this.f1808e = Math.max(i6, drawable.getIntrinsicWidth());
        this.f1811h = Math.max(i6, stateListDrawable2.getIntrinsicWidth());
        this.f1812i = Math.max(i6, drawable2.getIntrinsicWidth());
        this.f1804a = i8;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        ofFloat.addListener(new C0118e(this));
        ofFloat.addUpdateListener(new C0119f(this));
        RecyclerView recyclerView2 = this.f1816n;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            ArrayList arrayList = recyclerView2.f6135f0;
            s sVar = recyclerView2.f6134e0;
            if (sVar != null) {
                sVar.a("Cannot remove item decoration during a scroll  or layout");
            }
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                if (recyclerView2.getOverScrollMode() == 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                recyclerView2.setWillNotDraw(z3);
            }
            recyclerView2.m();
            recyclerView2.requestLayout();
            RecyclerView recyclerView3 = this.f1816n;
            recyclerView3.f6136g0.remove(this);
            if (recyclerView3.h0 == this) {
                recyclerView3.h0 = null;
            }
            ArrayList arrayList2 = this.f1816n.f6122R0;
            if (arrayList2 != null) {
                arrayList2.remove(obj);
            }
            this.f1816n.removeCallbacks(runnableC0053p);
        }
        this.f1816n = recyclerView;
        ArrayList arrayList3 = recyclerView.f6135f0;
        s sVar2 = recyclerView.f6134e0;
        if (sVar2 != null) {
            sVar2.a("Cannot add item decoration during a scroll  or layout");
        }
        if (arrayList3.isEmpty()) {
            recyclerView.setWillNotDraw(false);
        }
        arrayList3.add(this);
        recyclerView.m();
        recyclerView.requestLayout();
        this.f1816n.f6136g0.add(this);
        RecyclerView recyclerView4 = this.f1816n;
        if (recyclerView4.f6122R0 == null) {
            recyclerView4.f6122R0 = new ArrayList();
        }
        recyclerView4.f6122R0.add(obj);
    }

    public static int d(float f2, float f6, int[] iArr, int i6, int i7, int i8) {
        int i9 = iArr[1] - iArr[0];
        if (i9 != 0) {
            int i10 = i6 - i8;
            int i11 = (int) (((f6 - f2) / i9) * i10);
            int i12 = i7 + i11;
            if (i12 < i10 && i12 >= 0) {
                return i11;
            }
        }
        return 0;
    }

    public final boolean a(float f2, float f6) {
        if (f6 >= this.f1815m - this.f1811h && f2 >= 0 - (0 / 2) && f2 <= (0 / 2) + 0) {
            return true;
        }
        return false;
    }

    public final boolean b(float f2, float f6) {
        Field field = n0.z.f12105a;
        int layoutDirection = this.f1816n.getLayoutDirection();
        int i6 = this.f1807d;
        if (layoutDirection != 1 ? f2 >= this.f1814l - i6 : f2 <= i6 / 2) {
            int i7 = 0 / 2;
            if (f6 >= 0 - i7 && f6 <= i7 + 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean c(MotionEvent motionEvent) {
        int i6 = this.f1819q;
        if (i6 == 1) {
            boolean b6 = b(motionEvent.getX(), motionEvent.getY());
            boolean a6 = a(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() == 0) {
                if (b6 || a6) {
                    if (a6) {
                        this.f1820r = 1;
                        this.f1813k = (int) motionEvent.getX();
                    } else if (b6) {
                        this.f1820r = 2;
                        this.j = (int) motionEvent.getY();
                    }
                    e(2);
                    return true;
                }
                return false;
            }
            return false;
        }
        if (i6 == 2) {
            return true;
        }
        return false;
    }

    public final void e(int i6) {
        RunnableC0053p runnableC0053p = this.f1825w;
        StateListDrawable stateListDrawable = this.f1805b;
        if (i6 == 2 && this.f1819q != 2) {
            stateListDrawable.setState(f1802x);
            this.f1816n.removeCallbacks(runnableC0053p);
        }
        if (i6 == 0) {
            this.f1816n.invalidate();
        } else {
            f();
        }
        if (this.f1819q == 2 && i6 != 2) {
            stateListDrawable.setState(f1803y);
            this.f1816n.removeCallbacks(runnableC0053p);
            this.f1816n.postDelayed(runnableC0053p, 1200);
        } else if (i6 == 1) {
            this.f1816n.removeCallbacks(runnableC0053p);
            this.f1816n.postDelayed(runnableC0053p, 1500);
        }
        this.f1819q = i6;
    }

    public final void f() {
        int i6 = this.f1824v;
        ValueAnimator valueAnimator = this.f1823u;
        if (i6 != 0) {
            if (i6 != 3) {
                return;
            } else {
                valueAnimator.cancel();
            }
        }
        this.f1824v = 1;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        valueAnimator.setDuration(500L);
        valueAnimator.setStartDelay(0L);
        valueAnimator.start();
    }
}
