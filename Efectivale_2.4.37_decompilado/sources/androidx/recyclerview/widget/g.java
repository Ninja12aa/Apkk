package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public class g extends k {

    /* renamed from: d, reason: collision with root package name */
    private f f4304d;

    /* renamed from: e, reason: collision with root package name */
    private f f4305e;

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a extends e {
        a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.e, androidx.recyclerview.widget.RecyclerView.SmoothScroller
        protected void o(View view, RecyclerView.r rVar, RecyclerView.SmoothScroller.a aVar) {
            g gVar = g.this;
            int[] c7 = gVar.c(gVar.f4312a.getLayoutManager(), view);
            int i6 = c7[0];
            int i7 = c7[1];
            int w6 = w(Math.max(Math.abs(i6), Math.abs(i7)));
            if (w6 > 0) {
                aVar.d(i6, i7, w6, this.f4294j);
            }
        }

        @Override // androidx.recyclerview.widget.e
        protected float v(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }

        @Override // androidx.recyclerview.widget.e
        protected int x(int i6) {
            return Math.min(100, super.x(i6));
        }
    }

    private int l(RecyclerView.LayoutManager layoutManager, View view, f fVar) {
        return (fVar.g(view) + (fVar.e(view) / 2)) - (fVar.m() + (fVar.n() / 2));
    }

    private View m(RecyclerView.LayoutManager layoutManager, f fVar) {
        int J = layoutManager.J();
        View view = null;
        if (J == 0) {
            return null;
        }
        int m6 = fVar.m() + (fVar.n() / 2);
        int i6 = Integer.MAX_VALUE;
        for (int i7 = 0; i7 < J; i7++) {
            View I = layoutManager.I(i7);
            int abs = Math.abs((fVar.g(I) + (fVar.e(I) / 2)) - m6);
            if (abs < i6) {
                view = I;
                i6 = abs;
            }
        }
        return view;
    }

    private f n(RecyclerView.LayoutManager layoutManager) {
        f fVar = this.f4305e;
        if (fVar == null || fVar.f4301a != layoutManager) {
            this.f4305e = f.a(layoutManager);
        }
        return this.f4305e;
    }

    private f o(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager.l()) {
            return p(layoutManager);
        }
        if (layoutManager.k()) {
            return n(layoutManager);
        }
        return null;
    }

    private f p(RecyclerView.LayoutManager layoutManager) {
        f fVar = this.f4304d;
        if (fVar == null || fVar.f4301a != layoutManager) {
            this.f4304d = f.c(layoutManager);
        }
        return this.f4304d;
    }

    private boolean q(RecyclerView.LayoutManager layoutManager, int i6, int i7) {
        if (layoutManager.k()) {
            if (i6 <= 0) {
                return false;
            }
            return true;
        }
        if (i7 <= 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private boolean r(RecyclerView.LayoutManager layoutManager) {
        PointF a7;
        int Y = layoutManager.Y();
        if (!(layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider) || (a7 = ((RecyclerView.SmoothScroller.ScrollVectorProvider) layoutManager).a(Y - 1)) == null) {
            return false;
        }
        if (a7.x >= 0.0f && a7.y >= 0.0f) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.k
    public int[] c(RecyclerView.LayoutManager layoutManager, View view) {
        int[] iArr = new int[2];
        if (layoutManager.k()) {
            iArr[0] = l(layoutManager, view, n(layoutManager));
        } else {
            iArr[0] = 0;
        }
        if (layoutManager.l()) {
            iArr[1] = l(layoutManager, view, p(layoutManager));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    @Override // androidx.recyclerview.widget.k
    protected e e(RecyclerView.LayoutManager layoutManager) {
        if (!(layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider)) {
            return null;
        }
        return new a(this.f4312a.getContext());
    }

    @Override // androidx.recyclerview.widget.k
    public View g(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager.l()) {
            return m(layoutManager, p(layoutManager));
        }
        if (layoutManager.k()) {
            return m(layoutManager, n(layoutManager));
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.k
    public int h(RecyclerView.LayoutManager layoutManager, int i6, int i7) {
        f o6;
        int i8;
        int Y = layoutManager.Y();
        if (Y == 0 || (o6 = o(layoutManager)) == null) {
            return -1;
        }
        int J = layoutManager.J();
        View view = null;
        int i9 = Integer.MAX_VALUE;
        int i10 = Integer.MIN_VALUE;
        View view2 = null;
        for (int i11 = 0; i11 < J; i11++) {
            View I = layoutManager.I(i11);
            if (I != null) {
                int l6 = l(layoutManager, I, o6);
                if (l6 <= 0 && l6 > i10) {
                    view2 = I;
                    i10 = l6;
                }
                if (l6 >= 0 && l6 < i9) {
                    view = I;
                    i9 = l6;
                }
            }
        }
        boolean q6 = q(layoutManager, i6, i7);
        if (q6 && view != null) {
            return layoutManager.h0(view);
        }
        if (!q6 && view2 != null) {
            return layoutManager.h0(view2);
        }
        if (q6) {
            view = view2;
        }
        if (view == null) {
            return -1;
        }
        int h02 = layoutManager.h0(view);
        if (r(layoutManager) == q6) {
            i8 = -1;
        } else {
            i8 = 1;
        }
        int i12 = h02 + i8;
        if (i12 < 0 || i12 >= Y) {
            return -1;
        }
        return i12;
    }
}
