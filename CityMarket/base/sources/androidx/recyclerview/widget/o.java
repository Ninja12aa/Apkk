package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: OrientationHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class o extends p {
    public o(RecyclerView.m mVar) {
        super(mVar, null);
    }

    @Override // androidx.recyclerview.widget.p
    public final int b(View view) {
        RecyclerView.n nVar = (RecyclerView.n) view.getLayoutParams();
        this.f15885a.getClass();
        return view.getBottom() + ((RecyclerView.n) view.getLayoutParams()).f15642b.bottom + ((ViewGroup.MarginLayoutParams) nVar).bottomMargin;
    }

    @Override // androidx.recyclerview.widget.p
    public final int c(View view) {
        RecyclerView.n nVar = (RecyclerView.n) view.getLayoutParams();
        this.f15885a.getClass();
        Rect rect = ((RecyclerView.n) view.getLayoutParams()).f15642b;
        return view.getMeasuredHeight() + rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) nVar).topMargin + ((ViewGroup.MarginLayoutParams) nVar).bottomMargin;
    }

    @Override // androidx.recyclerview.widget.p
    public final int d(View view) {
        RecyclerView.n nVar = (RecyclerView.n) view.getLayoutParams();
        this.f15885a.getClass();
        Rect rect = ((RecyclerView.n) view.getLayoutParams()).f15642b;
        return view.getMeasuredWidth() + rect.left + rect.right + ((ViewGroup.MarginLayoutParams) nVar).leftMargin + ((ViewGroup.MarginLayoutParams) nVar).rightMargin;
    }

    @Override // androidx.recyclerview.widget.p
    public final int e(View view) {
        RecyclerView.n nVar = (RecyclerView.n) view.getLayoutParams();
        this.f15885a.getClass();
        return (view.getTop() - ((RecyclerView.n) view.getLayoutParams()).f15642b.top) - ((ViewGroup.MarginLayoutParams) nVar).topMargin;
    }

    @Override // androidx.recyclerview.widget.p
    public final int f() {
        return this.f15885a.f15634o;
    }

    @Override // androidx.recyclerview.widget.p
    public final int g() {
        RecyclerView.m mVar = this.f15885a;
        return mVar.f15634o - mVar.B();
    }

    @Override // androidx.recyclerview.widget.p
    public final int h() {
        return this.f15885a.B();
    }

    @Override // androidx.recyclerview.widget.p
    public final int i() {
        return this.f15885a.f15632m;
    }

    @Override // androidx.recyclerview.widget.p
    public final int j() {
        return this.f15885a.f15631l;
    }

    @Override // androidx.recyclerview.widget.p
    public final int k() {
        return this.f15885a.E();
    }

    @Override // androidx.recyclerview.widget.p
    public final int l() {
        RecyclerView.m mVar = this.f15885a;
        return (mVar.f15634o - mVar.E()) - mVar.B();
    }

    @Override // androidx.recyclerview.widget.p
    public final int n(View view) {
        RecyclerView.m mVar = this.f15885a;
        Rect rect = this.f15887c;
        mVar.I(view, rect);
        return rect.bottom;
    }

    @Override // androidx.recyclerview.widget.p
    public final int o(View view) {
        RecyclerView.m mVar = this.f15885a;
        Rect rect = this.f15887c;
        mVar.I(view, rect);
        return rect.top;
    }

    @Override // androidx.recyclerview.widget.p
    public final void p(int i10) {
        this.f15885a.N(i10);
    }
}
