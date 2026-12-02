package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class e extends RecyclerView.SmoothScroller {

    /* renamed from: k, reason: collision with root package name */
    protected PointF f4295k;

    /* renamed from: l, reason: collision with root package name */
    private final DisplayMetrics f4296l;

    /* renamed from: n, reason: collision with root package name */
    private float f4298n;

    /* renamed from: i, reason: collision with root package name */
    protected final LinearInterpolator f4293i = new LinearInterpolator();

    /* renamed from: j, reason: collision with root package name */
    protected final DecelerateInterpolator f4294j = new DecelerateInterpolator();

    /* renamed from: m, reason: collision with root package name */
    private boolean f4297m = false;

    /* renamed from: o, reason: collision with root package name */
    protected int f4299o = 0;

    /* renamed from: p, reason: collision with root package name */
    protected int f4300p = 0;

    public e(Context context) {
        this.f4296l = context.getResources().getDisplayMetrics();
    }

    private float A() {
        if (!this.f4297m) {
            this.f4298n = v(this.f4296l);
            this.f4297m = true;
        }
        return this.f4298n;
    }

    private int y(int i6, int i7) {
        int i8 = i6 - i7;
        if (i6 * i8 <= 0) {
            return 0;
        }
        return i8;
    }

    protected int B() {
        PointF pointF = this.f4295k;
        if (pointF != null) {
            float f6 = pointF.y;
            if (f6 != 0.0f) {
                if (f6 > 0.0f) {
                    return 1;
                }
                return -1;
            }
            return 0;
        }
        return 0;
    }

    protected void C(RecyclerView.SmoothScroller.a aVar) {
        PointF a7 = a(f());
        if (a7 != null && (a7.x != 0.0f || a7.y != 0.0f)) {
            i(a7);
            this.f4295k = a7;
            this.f4299o = (int) (a7.x * 10000.0f);
            this.f4300p = (int) (a7.y * 10000.0f);
            aVar.d((int) (this.f4299o * 1.2f), (int) (this.f4300p * 1.2f), (int) (x(10000) * 1.2f), this.f4293i);
            return;
        }
        aVar.b(f());
        r();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
    protected void l(int i6, int i7, RecyclerView.r rVar, RecyclerView.SmoothScroller.a aVar) {
        if (c() == 0) {
            r();
            return;
        }
        this.f4299o = y(this.f4299o, i6);
        int y6 = y(this.f4300p, i7);
        this.f4300p = y6;
        if (this.f4299o == 0 && y6 == 0) {
            C(aVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
    protected void n() {
        this.f4300p = 0;
        this.f4299o = 0;
        this.f4295k = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
    protected void o(View view, RecyclerView.r rVar, RecyclerView.SmoothScroller.a aVar) {
        int t6 = t(view, z());
        int u6 = u(view, B());
        int w6 = w((int) Math.sqrt((t6 * t6) + (u6 * u6)));
        if (w6 > 0) {
            aVar.d(-t6, -u6, w6, this.f4294j);
        }
    }

    public int s(int i6, int i7, int i8, int i9, int i10) {
        if (i10 != -1) {
            if (i10 != 0) {
                if (i10 == 1) {
                    return i9 - i7;
                }
                throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
            }
            int i11 = i8 - i6;
            if (i11 > 0) {
                return i11;
            }
            int i12 = i9 - i7;
            if (i12 < 0) {
                return i12;
            }
            return 0;
        }
        return i8 - i6;
    }

    public int t(View view, int i6) {
        RecyclerView.LayoutManager e6 = e();
        if (e6 != null && e6.k()) {
            RecyclerView.l lVar = (RecyclerView.l) view.getLayoutParams();
            return s(e6.Q(view) - ((ViewGroup.MarginLayoutParams) lVar).leftMargin, e6.T(view) + ((ViewGroup.MarginLayoutParams) lVar).rightMargin, e6.e0(), e6.o0() - e6.f0(), i6);
        }
        return 0;
    }

    public int u(View view, int i6) {
        RecyclerView.LayoutManager e6 = e();
        if (e6 != null && e6.l()) {
            RecyclerView.l lVar = (RecyclerView.l) view.getLayoutParams();
            return s(e6.U(view) - ((ViewGroup.MarginLayoutParams) lVar).topMargin, e6.O(view) + ((ViewGroup.MarginLayoutParams) lVar).bottomMargin, e6.g0(), e6.W() - e6.d0(), i6);
        }
        return 0;
    }

    protected float v(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int w(int i6) {
        return (int) Math.ceil(x(i6) / 0.3356d);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public int x(int i6) {
        return (int) Math.ceil(Math.abs(i6) * A());
    }

    protected int z() {
        PointF pointF = this.f4295k;
        if (pointF != null) {
            float f6 = pointF.x;
            if (f6 != 0.0f) {
                if (f6 > 0.0f) {
                    return 1;
                }
                return -1;
            }
            return 0;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.SmoothScroller
    protected void m() {
    }
}
