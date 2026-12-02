package androidx.recyclerview.widget;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class k extends RecyclerView.m {

    /* renamed from: a, reason: collision with root package name */
    RecyclerView f4312a;

    /* renamed from: b, reason: collision with root package name */
    private Scroller f4313b;

    /* renamed from: c, reason: collision with root package name */
    private final RecyclerView.n f4314c = new a();

    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    class a extends RecyclerView.n {

        /* renamed from: a, reason: collision with root package name */
        boolean f4315a = false;

        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void a(RecyclerView recyclerView, int i6) {
            super.a(recyclerView, i6);
            if (i6 == 0 && this.f4315a) {
                this.f4315a = false;
                k.this.k();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public void b(RecyclerView recyclerView, int i6, int i7) {
            if (i6 == 0 && i7 == 0) {
                return;
            }
            this.f4315a = true;
        }
    }

    private void f() {
        this.f4312a.Y0(this.f4314c);
        this.f4312a.setOnFlingListener(null);
    }

    private void i() {
        if (this.f4312a.getOnFlingListener() == null) {
            this.f4312a.l(this.f4314c);
            this.f4312a.setOnFlingListener(this);
            return;
        }
        throw new IllegalStateException("An instance of OnFlingListener already set.");
    }

    private boolean j(RecyclerView.LayoutManager layoutManager, int i6, int i7) {
        RecyclerView.SmoothScroller d6;
        int h6;
        if (!(layoutManager instanceof RecyclerView.SmoothScroller.ScrollVectorProvider) || (d6 = d(layoutManager)) == null || (h6 = h(layoutManager, i6, i7)) == -1) {
            return false;
        }
        d6.p(h6);
        layoutManager.J1(d6);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public boolean a(int i6, int i7) {
        RecyclerView.LayoutManager layoutManager = this.f4312a.getLayoutManager();
        if (layoutManager == null || this.f4312a.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.f4312a.getMinFlingVelocity();
        if ((Math.abs(i7) <= minFlingVelocity && Math.abs(i6) <= minFlingVelocity) || !j(layoutManager, i6, i7)) {
            return false;
        }
        return true;
    }

    public void b(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f4312a;
        if (recyclerView2 != recyclerView) {
            if (recyclerView2 != null) {
                f();
            }
            this.f4312a = recyclerView;
            if (recyclerView != null) {
                i();
                this.f4313b = new Scroller(this.f4312a.getContext(), new DecelerateInterpolator());
                k();
            }
        }
    }

    public abstract int[] c(RecyclerView.LayoutManager layoutManager, View view);

    protected RecyclerView.SmoothScroller d(RecyclerView.LayoutManager layoutManager) {
        return e(layoutManager);
    }

    protected abstract e e(RecyclerView.LayoutManager layoutManager);

    public abstract View g(RecyclerView.LayoutManager layoutManager);

    public abstract int h(RecyclerView.LayoutManager layoutManager, int i6, int i7);

    void k() {
        RecyclerView.LayoutManager layoutManager;
        View g6;
        RecyclerView recyclerView = this.f4312a;
        if (recyclerView != null && (layoutManager = recyclerView.getLayoutManager()) != null && (g6 = g(layoutManager)) != null) {
            int[] c7 = c(layoutManager, g6);
            int i6 = c7[0];
            if (i6 == 0 && c7[1] == 0) {
                return;
            }
            this.f4312a.l1(i6, c7[1]);
        }
    }
}
