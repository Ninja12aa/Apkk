package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
class l {

    /* renamed from: b, reason: collision with root package name */
    int f4411b;

    /* renamed from: c, reason: collision with root package name */
    int f4412c;

    /* renamed from: d, reason: collision with root package name */
    int f4413d;

    /* renamed from: e, reason: collision with root package name */
    int f4414e;

    /* renamed from: h, reason: collision with root package name */
    boolean f4417h;

    /* renamed from: i, reason: collision with root package name */
    boolean f4418i;

    /* renamed from: a, reason: collision with root package name */
    boolean f4410a = true;

    /* renamed from: f, reason: collision with root package name */
    int f4415f = 0;

    /* renamed from: g, reason: collision with root package name */
    int f4416g = 0;

    l() {
    }

    boolean a(RecyclerView.a0 a0Var) {
        int i10 = this.f4412c;
        return i10 >= 0 && i10 < a0Var.b();
    }

    View b(RecyclerView.v vVar) {
        View o10 = vVar.o(this.f4412c);
        this.f4412c += this.f4413d;
        return o10;
    }

    public String toString() {
        return "LayoutState{mAvailable=" + this.f4411b + ", mCurrentPosition=" + this.f4412c + ", mItemDirection=" + this.f4413d + ", mLayoutDirection=" + this.f4414e + ", mStartLine=" + this.f4415f + ", mEndLine=" + this.f4416g + '}';
    }
}
