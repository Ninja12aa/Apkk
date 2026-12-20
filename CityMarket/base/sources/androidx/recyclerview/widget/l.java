package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* JADX INFO: compiled from: LinearSmoothScroller.java */
/* JADX INFO: loaded from: classes.dex */
public class l extends RecyclerView.w {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public PointF f15878k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final DisplayMetrics f15879l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f15881n;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinearInterpolator f15876i = new LinearInterpolator();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final DecelerateInterpolator f15877j = new DecelerateInterpolator();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f15880m = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f15882o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f15883p = 0;

    public l(Context context) {
        this.f15879l = context.getResources().getDisplayMetrics();
    }

    public static int g(int i10, int i11, int i12, int i13, int i14) {
        if (i14 == -1) {
            return i12 - i10;
        }
        if (i14 != 0) {
            if (i14 == 1) {
                return i13 - i11;
            }
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
        int i15 = i12 - i10;
        if (i15 > 0) {
            return i15;
        }
        int i16 = i13 - i11;
        if (i16 < 0) {
            return i16;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.w
    public final void c(int i10, int i11, RecyclerView.w.a aVar) {
        if (this.f15663b.f15557l.v() == 0) {
            f();
            return;
        }
        int i12 = this.f15882o;
        int i13 = i12 - i10;
        if (i12 * i13 <= 0) {
            i13 = 0;
        }
        this.f15882o = i13;
        int i14 = this.f15883p;
        int i15 = i14 - i11;
        int i16 = i14 * i15 > 0 ? i15 : 0;
        this.f15883p = i16;
        if (i13 == 0 && i16 == 0) {
            PointF pointFA = a(this.f15662a);
            if (pointFA != null) {
                float f10 = pointFA.x;
                if (f10 != 0.0f || pointFA.y != 0.0f) {
                    float f11 = pointFA.y;
                    float fSqrt = (float) Math.sqrt((f11 * f11) + (f10 * f10));
                    float f12 = pointFA.x / fSqrt;
                    pointFA.x = f12;
                    float f13 = pointFA.y / fSqrt;
                    pointFA.y = f13;
                    this.f15878k = pointFA;
                    this.f15882o = (int) (f12 * 10000.0f);
                    this.f15883p = (int) (f13 * 10000.0f);
                    int iK = k(10000);
                    int i17 = (int) (this.f15882o * 1.2f);
                    int i18 = (int) (this.f15883p * 1.2f);
                    LinearInterpolator linearInterpolator = this.f15876i;
                    aVar.f15670a = i17;
                    aVar.f15671b = i18;
                    aVar.f15672c = (int) (iK * 1.2f);
                    aVar.f15674e = linearInterpolator;
                    aVar.f15675f = true;
                    return;
                }
            }
            aVar.f15673d = this.f15662a;
            f();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.w
    public final void d() {
        this.f15883p = 0;
        this.f15882o = 0;
        this.f15878k = null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0015  */
    @Override // androidx.recyclerview.widget.RecyclerView.w
    public void e(View view, RecyclerView.w.a aVar) {
        int i10;
        PointF pointF = this.f15878k;
        int i11 = 0;
        if (pointF != null) {
            float f10 = pointF.x;
            if (f10 == 0.0f) {
                i10 = 0;
            } else {
                i10 = f10 > 0.0f ? 1 : -1;
            }
        } else {
            i10 = 0;
        }
        int iH = h(i10, view);
        PointF pointF2 = this.f15878k;
        if (pointF2 != null) {
            float f11 = pointF2.y;
            if (f11 != 0.0f) {
                i11 = f11 > 0.0f ? 1 : -1;
            }
        }
        int i12 = i(i11, view);
        int iCeil = (int) Math.ceil(((double) k((int) Math.sqrt((i12 * i12) + (iH * iH)))) / 0.3356d);
        if (iCeil > 0) {
            DecelerateInterpolator decelerateInterpolator = this.f15877j;
            aVar.f15670a = -iH;
            aVar.f15671b = -i12;
            aVar.f15672c = iCeil;
            aVar.f15674e = decelerateInterpolator;
            aVar.f15675f = true;
        }
    }

    public int h(int i10, View view) {
        RecyclerView.m mVar = this.f15664c;
        if (mVar == null || !mVar.d()) {
            return 0;
        }
        RecyclerView.n nVar = (RecyclerView.n) view.getLayoutParams();
        return g((view.getLeft() - ((RecyclerView.n) view.getLayoutParams()).f15642b.left) - ((ViewGroup.MarginLayoutParams) nVar).leftMargin, view.getRight() + ((RecyclerView.n) view.getLayoutParams()).f15642b.right + ((ViewGroup.MarginLayoutParams) nVar).rightMargin, mVar.C(), mVar.f15633n - mVar.D(), i10);
    }

    public int i(int i10, View view) {
        RecyclerView.m mVar = this.f15664c;
        if (mVar == null || !mVar.e()) {
            return 0;
        }
        RecyclerView.n nVar = (RecyclerView.n) view.getLayoutParams();
        return g((view.getTop() - ((RecyclerView.n) view.getLayoutParams()).f15642b.top) - ((ViewGroup.MarginLayoutParams) nVar).topMargin, view.getBottom() + ((RecyclerView.n) view.getLayoutParams()).f15642b.bottom + ((ViewGroup.MarginLayoutParams) nVar).bottomMargin, mVar.E(), mVar.f15634o - mVar.B(), i10);
    }

    public float j(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    public int k(int i10) {
        float fAbs = Math.abs(i10);
        if (!this.f15880m) {
            this.f15881n = j(this.f15879l);
            this.f15880m = true;
        }
        return (int) Math.ceil(fAbs * this.f15881n);
    }
}
