package a1;

import android.R;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.perf.util.Constants;
import java.lang.reflect.Field;
import java.util.ArrayList;

/* renamed from: a1.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0607f {

    /* renamed from: x, reason: collision with root package name */
    public static final int[] f5172x = {R.attr.state_pressed};

    /* renamed from: y, reason: collision with root package name */
    public static final int[] f5173y = new int[0];

    /* renamed from: a, reason: collision with root package name */
    public final int f5174a;

    /* renamed from: b, reason: collision with root package name */
    public final StateListDrawable f5175b;

    /* renamed from: c, reason: collision with root package name */
    public final Drawable f5176c;

    /* renamed from: d, reason: collision with root package name */
    public final int f5177d;

    /* renamed from: e, reason: collision with root package name */
    public final int f5178e;

    /* renamed from: f, reason: collision with root package name */
    public final StateListDrawable f5179f;

    /* renamed from: g, reason: collision with root package name */
    public final Drawable f5180g;

    /* renamed from: h, reason: collision with root package name */
    public final int f5181h;

    /* renamed from: i, reason: collision with root package name */
    public final int f5182i;
    public float j;

    /* renamed from: k, reason: collision with root package name */
    public float f5183k;

    /* renamed from: n, reason: collision with root package name */
    public final RecyclerView f5186n;

    /* renamed from: u, reason: collision with root package name */
    public final ValueAnimator f5193u;

    /* renamed from: v, reason: collision with root package name */
    public int f5194v;

    /* renamed from: w, reason: collision with root package name */
    public final A3.a f5195w;

    /* renamed from: l, reason: collision with root package name */
    public int f5184l = 0;

    /* renamed from: m, reason: collision with root package name */
    public int f5185m = 0;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f5187o = false;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f5188p = false;

    /* renamed from: q, reason: collision with root package name */
    public int f5189q = 0;

    /* renamed from: r, reason: collision with root package name */
    public int f5190r = 0;

    /* renamed from: s, reason: collision with root package name */
    public final int[] f5191s = new int[2];

    /* renamed from: t, reason: collision with root package name */
    public final int[] f5192t = new int[2];

    public C0607f(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i5, int i6, int i7) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f5193u = ofFloat;
        this.f5194v = 0;
        A3.a aVar = new A3.a(11, this);
        this.f5195w = aVar;
        C0604c c0604c = new C0604c();
        this.f5175b = stateListDrawable;
        this.f5176c = drawable;
        this.f5179f = stateListDrawable2;
        this.f5180g = drawable2;
        this.f5177d = Math.max(i5, stateListDrawable.getIntrinsicWidth());
        this.f5178e = Math.max(i5, drawable.getIntrinsicWidth());
        this.f5181h = Math.max(i5, stateListDrawable2.getIntrinsicWidth());
        this.f5182i = Math.max(i5, drawable2.getIntrinsicWidth());
        this.f5174a = i7;
        stateListDrawable.setAlpha(Constants.MAX_HOST_LENGTH);
        drawable.setAlpha(Constants.MAX_HOST_LENGTH);
        ofFloat.addListener(new C0605d(this));
        ofFloat.addUpdateListener(new C0606e(this));
        RecyclerView recyclerView2 = this.f5186n;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            t tVar = recyclerView2.f6271d0;
            if (tVar != null) {
                tVar.a("Cannot remove item decoration during a scroll  or layout");
            }
            ArrayList arrayList = recyclerView2.f6272e0;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                recyclerView2.setWillNotDraw(recyclerView2.getOverScrollMode() == 2);
            }
            recyclerView2.m();
            recyclerView2.requestLayout();
            RecyclerView recyclerView3 = this.f5186n;
            recyclerView3.f6273f0.remove(this);
            if (recyclerView3.f6274g0 == this) {
                recyclerView3.f6274g0 = null;
            }
            ArrayList arrayList2 = this.f5186n.f6255Q0;
            if (arrayList2 != null) {
                arrayList2.remove(c0604c);
            }
            this.f5186n.removeCallbacks(aVar);
        }
        this.f5186n = recyclerView;
        t tVar2 = recyclerView.f6271d0;
        if (tVar2 != null) {
            tVar2.a("Cannot add item decoration during a scroll  or layout");
        }
        ArrayList arrayList3 = recyclerView.f6272e0;
        if (arrayList3.isEmpty()) {
            recyclerView.setWillNotDraw(false);
        }
        arrayList3.add(this);
        recyclerView.m();
        recyclerView.requestLayout();
        this.f5186n.f6273f0.add(this);
        RecyclerView recyclerView4 = this.f5186n;
        if (recyclerView4.f6255Q0 == null) {
            recyclerView4.f6255Q0 = new ArrayList();
        }
        recyclerView4.f6255Q0.add(c0604c);
    }

    public static int d(float f6, float f7, int[] iArr, int i5, int i6, int i7) {
        int i8 = iArr[1] - iArr[0];
        if (i8 != 0) {
            int i9 = i5 - i7;
            int i10 = (int) (((f7 - f6) / i8) * i9);
            int i11 = i6 + i10;
            if (i11 < i9 && i11 >= 0) {
                return i10;
            }
        }
        return 0;
    }

    public final boolean a(float f6, float f7) {
        return f7 >= ((float) (this.f5185m - this.f5181h)) && f6 >= ((float) (0 - (0 / 2))) && f6 <= ((float) ((0 / 2) + 0));
    }

    public final boolean b(float f6, float f7) {
        RecyclerView recyclerView = this.f5186n;
        Field field = w0.I.f12291a;
        boolean z2 = recyclerView.getLayoutDirection() == 1;
        int i5 = this.f5177d;
        if (!z2 ? f6 >= this.f5184l - i5 : f6 <= i5 / 2) {
            int i6 = 0 / 2;
            if (f7 >= 0 - i6 && f7 <= i6 + 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean c(MotionEvent motionEvent) {
        int i5 = this.f5189q;
        if (i5 != 1) {
            return i5 == 2;
        }
        boolean b2 = b(motionEvent.getX(), motionEvent.getY());
        boolean a3 = a(motionEvent.getX(), motionEvent.getY());
        if (motionEvent.getAction() != 0) {
            return false;
        }
        if (!b2 && !a3) {
            return false;
        }
        if (a3) {
            this.f5190r = 1;
            this.f5183k = (int) motionEvent.getX();
        } else if (b2) {
            this.f5190r = 2;
            this.j = (int) motionEvent.getY();
        }
        e(2);
        return true;
    }

    public final void e(int i5) {
        A3.a aVar = this.f5195w;
        StateListDrawable stateListDrawable = this.f5175b;
        if (i5 == 2 && this.f5189q != 2) {
            stateListDrawable.setState(f5172x);
            this.f5186n.removeCallbacks(aVar);
        }
        if (i5 == 0) {
            this.f5186n.invalidate();
        } else {
            f();
        }
        if (this.f5189q == 2 && i5 != 2) {
            stateListDrawable.setState(f5173y);
            this.f5186n.removeCallbacks(aVar);
            this.f5186n.postDelayed(aVar, 1200);
        } else if (i5 == 1) {
            this.f5186n.removeCallbacks(aVar);
            this.f5186n.postDelayed(aVar, 1500);
        }
        this.f5189q = i5;
    }

    public final void f() {
        int i5 = this.f5194v;
        ValueAnimator valueAnimator = this.f5193u;
        if (i5 != 0) {
            if (i5 != 3) {
                return;
            } else {
                valueAnimator.cancel();
            }
        }
        this.f5194v = 1;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        valueAnimator.setDuration(500L);
        valueAnimator.setStartDelay(0L);
        valueAnimator.start();
    }
}
