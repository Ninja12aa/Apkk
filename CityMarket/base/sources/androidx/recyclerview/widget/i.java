package androidx.recyclerview.widget;

import E0.L;
import E0.V;
import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import com.medallia.digital.mobilesdk.C2606t1;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: FastScroller.java */
/* JADX INFO: loaded from: classes.dex */
public class i extends RecyclerView.l implements RecyclerView.p {

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final int[] f15817C = {R.attr.state_pressed};

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final int[] f15818D = new int[0];

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f15819A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final a f15820B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f15822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final StateListDrawable f15823c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Drawable f15824d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f15825e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f15826f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final StateListDrawable f15827g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Drawable f15828h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f15829i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f15830j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f15831k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f15832l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f15833m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f15834n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f15835o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f15836p;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final RecyclerView f15839s;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final ValueAnimator f15846z;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f15837q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f15838r = 0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f15840t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f15841u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f15842v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f15843w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int[] f15844x = new int[2];

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int[] f15845y = new int[2];

    /* JADX INFO: compiled from: FastScroller.java */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            i iVar = i.this;
            int i10 = iVar.f15819A;
            ValueAnimator valueAnimator = iVar.f15846z;
            if (i10 == 1) {
                valueAnimator.cancel();
            } else if (i10 != 2) {
                return;
            }
            iVar.f15819A = 3;
            valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
            valueAnimator.setDuration(500);
            valueAnimator.start();
        }
    }

    /* JADX INFO: compiled from: FastScroller.java */
    public class b extends RecyclerView.q {
        public b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public final void b(RecyclerView recyclerView, int i10, int i11) {
            int iComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
            int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
            i iVar = i.this;
            int iComputeVerticalScrollRange = iVar.f15839s.computeVerticalScrollRange();
            int i12 = iVar.f15838r;
            int i13 = iComputeVerticalScrollRange - i12;
            int i14 = iVar.f15821a;
            iVar.f15840t = i13 > 0 && i12 >= i14;
            int iComputeHorizontalScrollRange = iVar.f15839s.computeHorizontalScrollRange();
            int i15 = iVar.f15837q;
            boolean z10 = iComputeHorizontalScrollRange - i15 > 0 && i15 >= i14;
            iVar.f15841u = z10;
            boolean z11 = iVar.f15840t;
            if (!z11 && !z10) {
                if (iVar.f15842v != 0) {
                    iVar.h(0);
                    return;
                }
                return;
            }
            if (z11) {
                float f10 = i12;
                iVar.f15832l = (int) ((((f10 / 2.0f) + iComputeVerticalScrollOffset) * f10) / iComputeVerticalScrollRange);
                iVar.f15831k = Math.min(i12, (i12 * i12) / iComputeVerticalScrollRange);
            }
            if (iVar.f15841u) {
                float f11 = iComputeHorizontalScrollOffset;
                float f12 = i15;
                iVar.f15835o = (int) ((((f12 / 2.0f) + f11) * f12) / iComputeHorizontalScrollRange);
                iVar.f15834n = Math.min(i15, (i15 * i15) / iComputeHorizontalScrollRange);
            }
            int i16 = iVar.f15842v;
            if (i16 == 0 || i16 == 1) {
                iVar.h(1);
            }
        }
    }

    /* JADX INFO: compiled from: FastScroller.java */
    public class c extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f15849a = false;

        public c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.f15849a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            if (this.f15849a) {
                this.f15849a = false;
                return;
            }
            i iVar = i.this;
            if (((Float) iVar.f15846z.getAnimatedValue()).floatValue() == 0.0f) {
                iVar.f15819A = 0;
                iVar.h(0);
            } else {
                iVar.f15819A = 2;
                iVar.f15839s.invalidate();
            }
        }
    }

    /* JADX INFO: compiled from: FastScroller.java */
    public class d implements ValueAnimator.AnimatorUpdateListener {
        public d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
            int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
            i iVar = i.this;
            iVar.f15823c.setAlpha(iFloatValue);
            iVar.f15824d.setAlpha(iFloatValue);
            iVar.f15839s.invalidate();
        }
    }

    public i(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i10, int i11, int i12) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f15846z = valueAnimatorOfFloat;
        this.f15819A = 0;
        a aVar = new a();
        this.f15820B = aVar;
        b bVar = new b();
        this.f15823c = stateListDrawable;
        this.f15824d = drawable;
        this.f15827g = stateListDrawable2;
        this.f15828h = drawable2;
        this.f15825e = Math.max(i10, stateListDrawable.getIntrinsicWidth());
        this.f15826f = Math.max(i10, drawable.getIntrinsicWidth());
        this.f15829i = Math.max(i10, stateListDrawable2.getIntrinsicWidth());
        this.f15830j = Math.max(i10, drawable2.getIntrinsicWidth());
        this.f15821a = i11;
        this.f15822b = i12;
        stateListDrawable.setAlpha(C2606t1.f25309c);
        drawable.setAlpha(C2606t1.f25309c);
        valueAnimatorOfFloat.addListener(new c());
        valueAnimatorOfFloat.addUpdateListener(new d());
        RecyclerView recyclerView2 = this.f15839s;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            RecyclerView.m mVar = recyclerView2.f15557l;
            if (mVar != null) {
                mVar.c("Cannot remove item decoration during a scroll  or layout");
            }
            ArrayList<RecyclerView.l> arrayList = recyclerView2.f15563o;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                recyclerView2.setWillNotDraw(recyclerView2.getOverScrollMode() == 2);
            }
            recyclerView2.N();
            recyclerView2.requestLayout();
            RecyclerView recyclerView3 = this.f15839s;
            recyclerView3.f15565p.remove(this);
            if (recyclerView3.f15567q == this) {
                recyclerView3.f15567q = null;
            }
            ArrayList arrayList2 = this.f15839s.f15548g0;
            if (arrayList2 != null) {
                arrayList2.remove(bVar);
            }
            this.f15839s.removeCallbacks(aVar);
        }
        this.f15839s = recyclerView;
        if (recyclerView != null) {
            recyclerView.g(this);
            this.f15839s.f15565p.add(this);
            this.f15839s.h(bVar);
        }
    }

    public static int g(float f10, float f11, int[] iArr, int i10, int i11, int i12) {
        int i13 = iArr[1] - iArr[0];
        if (i13 == 0) {
            return 0;
        }
        int i14 = i10 - i12;
        int i15 = (int) (((f11 - f10) / i13) * i14);
        int i16 = i11 + i15;
        if (i16 >= i14 || i16 < 0) {
            return 0;
        }
        return i15;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public final void a(@NonNull MotionEvent motionEvent) {
        if (this.f15842v == 0) {
            return;
        }
        if (motionEvent.getAction() == 0) {
            boolean zF = f(motionEvent.getX(), motionEvent.getY());
            boolean zE = e(motionEvent.getX(), motionEvent.getY());
            if (zF || zE) {
                if (zE) {
                    this.f15843w = 1;
                    this.f15836p = (int) motionEvent.getX();
                } else if (zF) {
                    this.f15843w = 2;
                    this.f15833m = (int) motionEvent.getY();
                }
                h(2);
                return;
            }
            return;
        }
        if (motionEvent.getAction() == 1 && this.f15842v == 2) {
            this.f15833m = 0.0f;
            this.f15836p = 0.0f;
            h(1);
            this.f15843w = 0;
            return;
        }
        if (motionEvent.getAction() == 2 && this.f15842v == 2) {
            i();
            int i10 = this.f15843w;
            int i11 = this.f15822b;
            if (i10 == 1) {
                float x10 = motionEvent.getX();
                int[] iArr = this.f15845y;
                iArr[0] = i11;
                int i12 = this.f15837q - i11;
                iArr[1] = i12;
                float fMax = Math.max(i11, Math.min(i12, x10));
                if (Math.abs(this.f15835o - fMax) >= 2.0f) {
                    int iG = g(this.f15836p, fMax, iArr, this.f15839s.computeHorizontalScrollRange(), this.f15839s.computeHorizontalScrollOffset(), this.f15837q);
                    if (iG != 0) {
                        this.f15839s.scrollBy(iG, 0);
                    }
                    this.f15836p = fMax;
                }
            }
            if (this.f15843w == 2) {
                float y10 = motionEvent.getY();
                int[] iArr2 = this.f15844x;
                iArr2[0] = i11;
                int i13 = this.f15838r - i11;
                iArr2[1] = i13;
                float fMax2 = Math.max(i11, Math.min(i13, y10));
                if (Math.abs(this.f15832l - fMax2) < 2.0f) {
                    return;
                }
                int iG2 = g(this.f15833m, fMax2, iArr2, this.f15839s.computeVerticalScrollRange(), this.f15839s.computeVerticalScrollOffset(), this.f15838r);
                if (iG2 != 0) {
                    this.f15839s.scrollBy(0, iG2);
                }
                this.f15833m = fMax2;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public final boolean b(@NonNull MotionEvent motionEvent) {
        int i10 = this.f15842v;
        if (i10 == 1) {
            boolean zF = f(motionEvent.getX(), motionEvent.getY());
            boolean zE = e(motionEvent.getX(), motionEvent.getY());
            if (motionEvent.getAction() != 0) {
                return false;
            }
            if (!zF && !zE) {
                return false;
            }
            if (zE) {
                this.f15843w = 1;
                this.f15836p = (int) motionEvent.getX();
            } else if (zF) {
                this.f15843w = 2;
                this.f15833m = (int) motionEvent.getY();
            }
            h(2);
        } else if (i10 != 2) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.l
    public final void d(Canvas canvas, RecyclerView recyclerView) {
        int i10 = this.f15837q;
        RecyclerView recyclerView2 = this.f15839s;
        if (i10 != recyclerView2.getWidth() || this.f15838r != recyclerView2.getHeight()) {
            this.f15837q = recyclerView2.getWidth();
            this.f15838r = recyclerView2.getHeight();
            h(0);
            return;
        }
        if (this.f15819A != 0) {
            if (this.f15840t) {
                int i11 = this.f15837q;
                int i12 = this.f15825e;
                int i13 = i11 - i12;
                int i14 = this.f15832l;
                int i15 = this.f15831k;
                int i16 = i14 - (i15 / 2);
                StateListDrawable stateListDrawable = this.f15823c;
                stateListDrawable.setBounds(0, 0, i12, i15);
                int i17 = this.f15838r;
                int i18 = this.f15826f;
                Drawable drawable = this.f15824d;
                drawable.setBounds(0, 0, i18, i17);
                WeakHashMap<View, V> weakHashMap = L.f1469a;
                if (recyclerView2.getLayoutDirection() == 1) {
                    drawable.draw(canvas);
                    canvas.translate(i12, i16);
                    canvas.scale(-1.0f, 1.0f);
                    stateListDrawable.draw(canvas);
                    canvas.scale(-1.0f, 1.0f);
                    canvas.translate(-i12, -i16);
                } else {
                    canvas.translate(i13, 0.0f);
                    drawable.draw(canvas);
                    canvas.translate(0.0f, i16);
                    stateListDrawable.draw(canvas);
                    canvas.translate(-i13, -i16);
                }
            }
            if (this.f15841u) {
                int i19 = this.f15838r;
                int i20 = this.f15829i;
                int i21 = i19 - i20;
                int i22 = this.f15835o;
                int i23 = this.f15834n;
                int i24 = i22 - (i23 / 2);
                StateListDrawable stateListDrawable2 = this.f15827g;
                stateListDrawable2.setBounds(0, 0, i23, i20);
                int i25 = this.f15837q;
                int i26 = this.f15830j;
                Drawable drawable2 = this.f15828h;
                drawable2.setBounds(0, 0, i25, i26);
                canvas.translate(0.0f, i21);
                drawable2.draw(canvas);
                canvas.translate(i24, 0.0f);
                stateListDrawable2.draw(canvas);
                canvas.translate(-i24, -i21);
            }
        }
    }

    public final boolean e(float f10, float f11) {
        if (f11 >= this.f15838r - this.f15829i) {
            int i10 = this.f15835o;
            int i11 = this.f15834n;
            if (f10 >= i10 - (i11 / 2) && f10 <= (i11 / 2) + i10) {
                return true;
            }
        }
        return false;
    }

    public final boolean f(float f10, float f11) {
        RecyclerView recyclerView = this.f15839s;
        WeakHashMap<View, V> weakHashMap = L.f1469a;
        boolean z10 = recyclerView.getLayoutDirection() == 1;
        int i10 = this.f15825e;
        if (z10) {
            if (f10 > i10) {
                return false;
            }
        } else if (f10 < this.f15837q - i10) {
            return false;
        }
        int i11 = this.f15832l;
        int i12 = this.f15831k / 2;
        return f11 >= ((float) (i11 - i12)) && f11 <= ((float) (i12 + i11));
    }

    public final void h(int i10) {
        a aVar = this.f15820B;
        StateListDrawable stateListDrawable = this.f15823c;
        if (i10 == 2 && this.f15842v != 2) {
            stateListDrawable.setState(f15817C);
            this.f15839s.removeCallbacks(aVar);
        }
        if (i10 == 0) {
            this.f15839s.invalidate();
        } else {
            i();
        }
        if (this.f15842v == 2 && i10 != 2) {
            stateListDrawable.setState(f15818D);
            this.f15839s.removeCallbacks(aVar);
            this.f15839s.postDelayed(aVar, 1200);
        } else if (i10 == 1) {
            this.f15839s.removeCallbacks(aVar);
            this.f15839s.postDelayed(aVar, 1500);
        }
        this.f15842v = i10;
    }

    public final void i() {
        int i10 = this.f15819A;
        ValueAnimator valueAnimator = this.f15846z;
        if (i10 != 0) {
            if (i10 != 3) {
                return;
            } else {
                valueAnimator.cancel();
            }
        }
        this.f15819A = 1;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        valueAnimator.setDuration(500L);
        valueAnimator.setStartDelay(0L);
        valueAnimator.start();
    }
}
