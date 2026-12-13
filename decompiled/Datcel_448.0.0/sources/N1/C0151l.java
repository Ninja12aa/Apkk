package N1;

import android.R;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* renamed from: N1.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0151l extends G {

    /* renamed from: C, reason: collision with root package name */
    public static final int[] f4602C = {R.attr.state_pressed};

    /* renamed from: D, reason: collision with root package name */
    public static final int[] f4603D = new int[0];

    /* renamed from: A, reason: collision with root package name */
    public int f4604A;

    /* renamed from: B, reason: collision with root package name */
    public final C6.c f4605B;

    /* renamed from: a, reason: collision with root package name */
    public final int f4606a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4607b;

    /* renamed from: c, reason: collision with root package name */
    public final StateListDrawable f4608c;

    /* renamed from: d, reason: collision with root package name */
    public final Drawable f4609d;

    /* renamed from: e, reason: collision with root package name */
    public final int f4610e;

    /* renamed from: f, reason: collision with root package name */
    public final int f4611f;

    /* renamed from: g, reason: collision with root package name */
    public final StateListDrawable f4612g;

    /* renamed from: h, reason: collision with root package name */
    public final Drawable f4613h;

    /* renamed from: i, reason: collision with root package name */
    public final int f4614i;

    /* renamed from: j, reason: collision with root package name */
    public final int f4615j;

    /* renamed from: k, reason: collision with root package name */
    public int f4616k;
    public int l;
    public float m;

    /* renamed from: n, reason: collision with root package name */
    public int f4617n;

    /* renamed from: o, reason: collision with root package name */
    public int f4618o;

    /* renamed from: p, reason: collision with root package name */
    public float f4619p;

    /* renamed from: s, reason: collision with root package name */
    public final RecyclerView f4622s;

    /* renamed from: z, reason: collision with root package name */
    public final ValueAnimator f4629z;

    /* renamed from: q, reason: collision with root package name */
    public int f4620q = 0;

    /* renamed from: r, reason: collision with root package name */
    public int f4621r = 0;

    /* renamed from: t, reason: collision with root package name */
    public boolean f4623t = false;

    /* renamed from: u, reason: collision with root package name */
    public boolean f4624u = false;

    /* renamed from: v, reason: collision with root package name */
    public int f4625v = 0;

    /* renamed from: w, reason: collision with root package name */
    public int f4626w = 0;

    /* renamed from: x, reason: collision with root package name */
    public final int[] f4627x = new int[2];

    /* renamed from: y, reason: collision with root package name */
    public final int[] f4628y = new int[2];

    public C0151l(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i9, int i10, int i11) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f4629z = ofFloat;
        this.f4604A = 0;
        C6.c cVar = new C6.c(this, 1 == true ? 1 : 0);
        this.f4605B = cVar;
        C0148i c0148i = new C0148i(this);
        this.f4608c = stateListDrawable;
        this.f4609d = drawable;
        this.f4612g = stateListDrawable2;
        this.f4613h = drawable2;
        this.f4610e = Math.max(i9, stateListDrawable.getIntrinsicWidth());
        this.f4611f = Math.max(i9, drawable.getIntrinsicWidth());
        this.f4614i = Math.max(i9, stateListDrawable2.getIntrinsicWidth());
        this.f4615j = Math.max(i9, drawable2.getIntrinsicWidth());
        this.f4606a = i10;
        this.f4607b = i11;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        ofFloat.addListener(new C0149j(this));
        ofFloat.addUpdateListener(new C0150k(this, 0));
        RecyclerView recyclerView2 = this.f4622s;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            I i12 = recyclerView2.f9264y;
            if (i12 != null) {
                i12.c("Cannot remove item decoration during a scroll  or layout");
            }
            ArrayList arrayList = recyclerView2.f9266z;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                recyclerView2.setWillNotDraw(recyclerView2.getOverScrollMode() == 2);
            }
            recyclerView2.N();
            recyclerView2.requestLayout();
            RecyclerView recyclerView3 = this.f4622s;
            recyclerView3.f9203A.remove(this);
            if (recyclerView3.f9205B == this) {
                recyclerView3.f9205B = null;
            }
            ArrayList arrayList2 = this.f4622s.f9252r0;
            if (arrayList2 != null) {
                arrayList2.remove(c0148i);
            }
            this.f4622s.removeCallbacks(cVar);
        }
        this.f4622s = recyclerView;
        if (recyclerView != null) {
            recyclerView.g(this);
            this.f4622s.f9203A.add(this);
            this.f4622s.h(c0148i);
        }
    }

    public static int e(float f9, float f10, int[] iArr, int i9, int i10, int i11) {
        int i12 = iArr[1] - iArr[0];
        if (i12 != 0) {
            int i13 = i9 - i11;
            int i14 = (int) (((f10 - f9) / i12) * i13);
            int i15 = i10 + i14;
            if (i15 < i13 && i15 >= 0) {
                return i14;
            }
        }
        return 0;
    }

    @Override // N1.G
    public final void b(Canvas canvas, RecyclerView recyclerView) {
        int i9 = this.f4620q;
        RecyclerView recyclerView2 = this.f4622s;
        if (i9 != recyclerView2.getWidth() || this.f4621r != recyclerView2.getHeight()) {
            this.f4620q = recyclerView2.getWidth();
            this.f4621r = recyclerView2.getHeight();
            f(0);
            return;
        }
        if (this.f4604A != 0) {
            if (this.f4623t) {
                int i10 = this.f4620q;
                int i11 = this.f4610e;
                int i12 = i10 - i11;
                int i13 = this.l;
                int i14 = this.f4616k;
                int i15 = i13 - (i14 / 2);
                StateListDrawable stateListDrawable = this.f4608c;
                stateListDrawable.setBounds(0, 0, i11, i14);
                int i16 = this.f4621r;
                int i17 = this.f4611f;
                Drawable drawable = this.f4609d;
                drawable.setBounds(0, 0, i17, i16);
                WeakHashMap weakHashMap = U.L.f6624a;
                if (recyclerView2.getLayoutDirection() == 1) {
                    drawable.draw(canvas);
                    canvas.translate(i11, i15);
                    canvas.scale(-1.0f, 1.0f);
                    stateListDrawable.draw(canvas);
                    canvas.scale(1.0f, 1.0f);
                    canvas.translate(-i11, -i15);
                } else {
                    canvas.translate(i12, 0.0f);
                    drawable.draw(canvas);
                    canvas.translate(0.0f, i15);
                    stateListDrawable.draw(canvas);
                    canvas.translate(-i12, -i15);
                }
            }
            if (this.f4624u) {
                int i18 = this.f4621r;
                int i19 = this.f4614i;
                int i20 = i18 - i19;
                int i21 = this.f4618o;
                int i22 = this.f4617n;
                int i23 = i21 - (i22 / 2);
                StateListDrawable stateListDrawable2 = this.f4612g;
                stateListDrawable2.setBounds(0, 0, i22, i19);
                int i24 = this.f4620q;
                int i25 = this.f4615j;
                Drawable drawable2 = this.f4613h;
                drawable2.setBounds(0, 0, i24, i25);
                canvas.translate(0.0f, i20);
                drawable2.draw(canvas);
                canvas.translate(i23, 0.0f);
                stateListDrawable2.draw(canvas);
                canvas.translate(-i23, -i20);
            }
        }
    }

    public final boolean c(float f9, float f10) {
        if (f10 < this.f4621r - this.f4614i) {
            return false;
        }
        int i9 = this.f4618o;
        int i10 = this.f4617n;
        return f9 >= ((float) (i9 - (i10 / 2))) && f9 <= ((float) ((i10 / 2) + i9));
    }

    public final boolean d(float f9, float f10) {
        RecyclerView recyclerView = this.f4622s;
        WeakHashMap weakHashMap = U.L.f6624a;
        boolean z8 = recyclerView.getLayoutDirection() == 1;
        int i9 = this.f4610e;
        if (!z8 ? f9 >= this.f4620q - i9 : f9 <= i9 / 2) {
            int i10 = this.l;
            int i11 = this.f4616k / 2;
            if (f10 >= i10 - i11 && f10 <= i11 + i10) {
                return true;
            }
        }
        return false;
    }

    public final void f(int i9) {
        C6.c cVar = this.f4605B;
        StateListDrawable stateListDrawable = this.f4608c;
        if (i9 == 2 && this.f4625v != 2) {
            stateListDrawable.setState(f4602C);
            this.f4622s.removeCallbacks(cVar);
        }
        if (i9 == 0) {
            this.f4622s.invalidate();
        } else {
            g();
        }
        if (this.f4625v == 2 && i9 != 2) {
            stateListDrawable.setState(f4603D);
            this.f4622s.removeCallbacks(cVar);
            this.f4622s.postDelayed(cVar, 1200);
        } else if (i9 == 1) {
            this.f4622s.removeCallbacks(cVar);
            this.f4622s.postDelayed(cVar, 1500);
        }
        this.f4625v = i9;
    }

    public final void g() {
        int i9 = this.f4604A;
        ValueAnimator valueAnimator = this.f4629z;
        if (i9 != 0) {
            if (i9 != 3) {
                return;
            } else {
                valueAnimator.cancel();
            }
        }
        this.f4604A = 1;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        valueAnimator.setDuration(500L);
        valueAnimator.setStartDelay(0L);
        valueAnimator.start();
    }
}
