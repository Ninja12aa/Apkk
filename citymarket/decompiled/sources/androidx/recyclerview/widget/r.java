package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public abstract class r {

    /* renamed from: a, reason: collision with root package name */
    protected final RecyclerView.o f4423a;

    /* renamed from: b, reason: collision with root package name */
    private int f4424b;

    /* renamed from: c, reason: collision with root package name */
    final Rect f4425c;

    static class a extends r {
        a(RecyclerView.o oVar) {
            super(oVar, null);
        }

        @Override // androidx.recyclerview.widget.r
        public int d(View view) {
            return this.f4423a.getDecoratedRight(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) view.getLayoutParams())).rightMargin;
        }

        @Override // androidx.recyclerview.widget.r
        public int e(View view) {
            RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
            return this.f4423a.getDecoratedMeasuredWidth(view) + ((ViewGroup.MarginLayoutParams) pVar).leftMargin + ((ViewGroup.MarginLayoutParams) pVar).rightMargin;
        }

        @Override // androidx.recyclerview.widget.r
        public int f(View view) {
            RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
            return this.f4423a.getDecoratedMeasuredHeight(view) + ((ViewGroup.MarginLayoutParams) pVar).topMargin + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.r
        public int g(View view) {
            return this.f4423a.getDecoratedLeft(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) view.getLayoutParams())).leftMargin;
        }

        @Override // androidx.recyclerview.widget.r
        public int h() {
            return this.f4423a.getWidth();
        }

        @Override // androidx.recyclerview.widget.r
        public int i() {
            return this.f4423a.getWidth() - this.f4423a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.r
        public int j() {
            return this.f4423a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.r
        public int k() {
            return this.f4423a.getWidthMode();
        }

        @Override // androidx.recyclerview.widget.r
        public int l() {
            return this.f4423a.getHeightMode();
        }

        @Override // androidx.recyclerview.widget.r
        public int m() {
            return this.f4423a.getPaddingLeft();
        }

        @Override // androidx.recyclerview.widget.r
        public int n() {
            return (this.f4423a.getWidth() - this.f4423a.getPaddingLeft()) - this.f4423a.getPaddingRight();
        }

        @Override // androidx.recyclerview.widget.r
        public int p(View view) {
            this.f4423a.getTransformedBoundingBox(view, true, this.f4425c);
            return this.f4425c.right;
        }

        @Override // androidx.recyclerview.widget.r
        public int q(View view) {
            this.f4423a.getTransformedBoundingBox(view, true, this.f4425c);
            return this.f4425c.left;
        }

        @Override // androidx.recyclerview.widget.r
        public void r(int i10) {
            this.f4423a.offsetChildrenHorizontal(i10);
        }
    }

    static class b extends r {
        b(RecyclerView.o oVar) {
            super(oVar, null);
        }

        @Override // androidx.recyclerview.widget.r
        public int d(View view) {
            return this.f4423a.getDecoratedBottom(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) view.getLayoutParams())).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.r
        public int e(View view) {
            RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
            return this.f4423a.getDecoratedMeasuredHeight(view) + ((ViewGroup.MarginLayoutParams) pVar).topMargin + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.r
        public int f(View view) {
            RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
            return this.f4423a.getDecoratedMeasuredWidth(view) + ((ViewGroup.MarginLayoutParams) pVar).leftMargin + ((ViewGroup.MarginLayoutParams) pVar).rightMargin;
        }

        @Override // androidx.recyclerview.widget.r
        public int g(View view) {
            return this.f4423a.getDecoratedTop(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.p) view.getLayoutParams())).topMargin;
        }

        @Override // androidx.recyclerview.widget.r
        public int h() {
            return this.f4423a.getHeight();
        }

        @Override // androidx.recyclerview.widget.r
        public int i() {
            return this.f4423a.getHeight() - this.f4423a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.r
        public int j() {
            return this.f4423a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.r
        public int k() {
            return this.f4423a.getHeightMode();
        }

        @Override // androidx.recyclerview.widget.r
        public int l() {
            return this.f4423a.getWidthMode();
        }

        @Override // androidx.recyclerview.widget.r
        public int m() {
            return this.f4423a.getPaddingTop();
        }

        @Override // androidx.recyclerview.widget.r
        public int n() {
            return (this.f4423a.getHeight() - this.f4423a.getPaddingTop()) - this.f4423a.getPaddingBottom();
        }

        @Override // androidx.recyclerview.widget.r
        public int p(View view) {
            this.f4423a.getTransformedBoundingBox(view, true, this.f4425c);
            return this.f4425c.bottom;
        }

        @Override // androidx.recyclerview.widget.r
        public int q(View view) {
            this.f4423a.getTransformedBoundingBox(view, true, this.f4425c);
            return this.f4425c.top;
        }

        @Override // androidx.recyclerview.widget.r
        public void r(int i10) {
            this.f4423a.offsetChildrenVertical(i10);
        }
    }

    private r(RecyclerView.o oVar) {
        this.f4424b = Integer.MIN_VALUE;
        this.f4425c = new Rect();
        this.f4423a = oVar;
    }

    public static r a(RecyclerView.o oVar) {
        return new a(oVar);
    }

    public static r b(RecyclerView.o oVar, int i10) {
        if (i10 == 0) {
            return a(oVar);
        }
        if (i10 == 1) {
            return c(oVar);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public static r c(RecyclerView.o oVar) {
        return new b(oVar);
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
        if (Integer.MIN_VALUE == this.f4424b) {
            return 0;
        }
        return n() - this.f4424b;
    }

    public abstract int p(View view);

    public abstract int q(View view);

    public abstract void r(int i10);

    public void s() {
        this.f4424b = n();
    }

    /* synthetic */ r(RecyclerView.o oVar, a aVar) {
        this(oVar);
    }
}
