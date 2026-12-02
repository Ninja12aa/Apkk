package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    protected final RecyclerView.LayoutManager f4301a;

    /* renamed from: b, reason: collision with root package name */
    private int f4302b;

    /* renamed from: c, reason: collision with root package name */
    final Rect f4303c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class a extends f {
        a(RecyclerView.LayoutManager layoutManager) {
            super(layoutManager, null);
        }

        @Override // androidx.recyclerview.widget.f
        public int d(View view) {
            return this.f4301a.T(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.l) view.getLayoutParams())).rightMargin;
        }

        @Override // androidx.recyclerview.widget.f
        public int e(View view) {
            RecyclerView.l lVar = (RecyclerView.l) view.getLayoutParams();
            return this.f4301a.S(view) + ((ViewGroup.MarginLayoutParams) lVar).leftMargin + ((ViewGroup.MarginLayoutParams) lVar).rightMargin;
        }

        @Override // androidx.recyclerview.widget.f
        public int f(View view) {
            RecyclerView.l lVar = (RecyclerView.l) view.getLayoutParams();
            return this.f4301a.R(view) + ((ViewGroup.MarginLayoutParams) lVar).topMargin + ((ViewGroup.MarginLayoutParams) lVar).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.f
        public int g(View view) {
            return this.f4301a.Q(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.l) view.getLayoutParams())).leftMargin;
        }

        @Override // androidx.recyclerview.widget.f
        public int h() {
            return this.f4301a.o0();
        }

        @Override // androidx.recyclerview.widget.f
        public int i() {
            return this.f4301a.o0() - this.f4301a.f0();
        }

        @Override // androidx.recyclerview.widget.f
        public int j() {
            return this.f4301a.f0();
        }

        @Override // androidx.recyclerview.widget.f
        public int k() {
            return this.f4301a.p0();
        }

        @Override // androidx.recyclerview.widget.f
        public int l() {
            return this.f4301a.X();
        }

        @Override // androidx.recyclerview.widget.f
        public int m() {
            return this.f4301a.e0();
        }

        @Override // androidx.recyclerview.widget.f
        public int n() {
            return (this.f4301a.o0() - this.f4301a.e0()) - this.f4301a.f0();
        }

        @Override // androidx.recyclerview.widget.f
        public int p(View view) {
            this.f4301a.n0(view, true, this.f4303c);
            return this.f4303c.right;
        }

        @Override // androidx.recyclerview.widget.f
        public int q(View view) {
            this.f4301a.n0(view, true, this.f4303c);
            return this.f4303c.left;
        }

        @Override // androidx.recyclerview.widget.f
        public void r(int i6) {
            this.f4301a.C0(i6);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b extends f {
        b(RecyclerView.LayoutManager layoutManager) {
            super(layoutManager, null);
        }

        @Override // androidx.recyclerview.widget.f
        public int d(View view) {
            return this.f4301a.O(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.l) view.getLayoutParams())).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.f
        public int e(View view) {
            RecyclerView.l lVar = (RecyclerView.l) view.getLayoutParams();
            return this.f4301a.R(view) + ((ViewGroup.MarginLayoutParams) lVar).topMargin + ((ViewGroup.MarginLayoutParams) lVar).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.f
        public int f(View view) {
            RecyclerView.l lVar = (RecyclerView.l) view.getLayoutParams();
            return this.f4301a.S(view) + ((ViewGroup.MarginLayoutParams) lVar).leftMargin + ((ViewGroup.MarginLayoutParams) lVar).rightMargin;
        }

        @Override // androidx.recyclerview.widget.f
        public int g(View view) {
            return this.f4301a.U(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.l) view.getLayoutParams())).topMargin;
        }

        @Override // androidx.recyclerview.widget.f
        public int h() {
            return this.f4301a.W();
        }

        @Override // androidx.recyclerview.widget.f
        public int i() {
            return this.f4301a.W() - this.f4301a.d0();
        }

        @Override // androidx.recyclerview.widget.f
        public int j() {
            return this.f4301a.d0();
        }

        @Override // androidx.recyclerview.widget.f
        public int k() {
            return this.f4301a.X();
        }

        @Override // androidx.recyclerview.widget.f
        public int l() {
            return this.f4301a.p0();
        }

        @Override // androidx.recyclerview.widget.f
        public int m() {
            return this.f4301a.g0();
        }

        @Override // androidx.recyclerview.widget.f
        public int n() {
            return (this.f4301a.W() - this.f4301a.g0()) - this.f4301a.d0();
        }

        @Override // androidx.recyclerview.widget.f
        public int p(View view) {
            this.f4301a.n0(view, true, this.f4303c);
            return this.f4303c.bottom;
        }

        @Override // androidx.recyclerview.widget.f
        public int q(View view) {
            this.f4301a.n0(view, true, this.f4303c);
            return this.f4303c.top;
        }

        @Override // androidx.recyclerview.widget.f
        public void r(int i6) {
            this.f4301a.D0(i6);
        }
    }

    /* synthetic */ f(RecyclerView.LayoutManager layoutManager, a aVar) {
        this(layoutManager);
    }

    public static f a(RecyclerView.LayoutManager layoutManager) {
        return new a(layoutManager);
    }

    public static f b(RecyclerView.LayoutManager layoutManager, int i6) {
        if (i6 != 0) {
            if (i6 == 1) {
                return c(layoutManager);
            }
            throw new IllegalArgumentException("invalid orientation");
        }
        return a(layoutManager);
    }

    public static f c(RecyclerView.LayoutManager layoutManager) {
        return new b(layoutManager);
    }

    public abstract int d(View view);

    public abstract int e(View view);

    public abstract int f(View view);

    public abstract int g(View view);

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public abstract int m();

    public abstract int n();

    public int o() {
        if (Integer.MIN_VALUE == this.f4302b) {
            return 0;
        }
        return n() - this.f4302b;
    }

    public abstract int p(View view);

    public abstract int q(View view);

    public abstract void r(int i6);

    public void s() {
        this.f4302b = n();
    }

    private f(RecyclerView.LayoutManager layoutManager) {
        this.f4302b = Integer.MIN_VALUE;
        this.f4303c = new Rect();
        this.f4301a = layoutManager;
    }
}
