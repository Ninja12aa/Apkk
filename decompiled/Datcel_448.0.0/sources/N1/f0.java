package N1;

import android.view.View;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class f0 {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f4564a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public int f4565b = Integer.MIN_VALUE;

    /* renamed from: c, reason: collision with root package name */
    public int f4566c = Integer.MIN_VALUE;

    /* renamed from: d, reason: collision with root package name */
    public int f4567d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final int f4568e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ StaggeredGridLayoutManager f4569f;

    public f0(StaggeredGridLayoutManager staggeredGridLayoutManager, int i9) {
        this.f4569f = staggeredGridLayoutManager;
        this.f4568e = i9;
    }

    public final void a() {
        View view = (View) this.f4564a.get(r0.size() - 1);
        c0 c0Var = (c0) view.getLayoutParams();
        this.f4566c = this.f4569f.f9281r.b(view);
        c0Var.getClass();
    }

    public final void b() {
        this.f4564a.clear();
        this.f4565b = Integer.MIN_VALUE;
        this.f4566c = Integer.MIN_VALUE;
        this.f4567d = 0;
    }

    public final int c() {
        return this.f4569f.f9286w ? e(r1.size() - 1, -1) : e(0, this.f4564a.size());
    }

    public final int d() {
        return this.f4569f.f9286w ? e(0, this.f4564a.size()) : e(r1.size() - 1, -1);
    }

    public final int e(int i9, int i10) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.f4569f;
        int k2 = staggeredGridLayoutManager.f9281r.k();
        int g2 = staggeredGridLayoutManager.f9281r.g();
        int i11 = i10 > i9 ? 1 : -1;
        while (i9 != i10) {
            View view = (View) this.f4564a.get(i9);
            int e9 = staggeredGridLayoutManager.f9281r.e(view);
            int b9 = staggeredGridLayoutManager.f9281r.b(view);
            boolean z8 = e9 <= g2;
            boolean z9 = b9 >= k2;
            if (z8 && z9 && (e9 < k2 || b9 > g2)) {
                return I.F(view);
            }
            i9 += i11;
        }
        return -1;
    }

    public final int f(int i9) {
        int i10 = this.f4566c;
        if (i10 != Integer.MIN_VALUE) {
            return i10;
        }
        if (this.f4564a.size() == 0) {
            return i9;
        }
        a();
        return this.f4566c;
    }

    public final View g(int i9, int i10) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.f4569f;
        ArrayList arrayList = this.f4564a;
        View view = null;
        if (i10 != -1) {
            int size = arrayList.size() - 1;
            while (size >= 0) {
                View view2 = (View) arrayList.get(size);
                if ((staggeredGridLayoutManager.f9286w && I.F(view2) >= i9) || ((!staggeredGridLayoutManager.f9286w && I.F(view2) <= i9) || !view2.hasFocusable())) {
                    break;
                }
                size--;
                view = view2;
            }
            return view;
        }
        int size2 = arrayList.size();
        int i11 = 0;
        while (i11 < size2) {
            View view3 = (View) arrayList.get(i11);
            if ((staggeredGridLayoutManager.f9286w && I.F(view3) <= i9) || ((!staggeredGridLayoutManager.f9286w && I.F(view3) >= i9) || !view3.hasFocusable())) {
                break;
            }
            i11++;
            view = view3;
        }
        return view;
    }

    public final int h(int i9) {
        int i10 = this.f4565b;
        if (i10 != Integer.MIN_VALUE) {
            return i10;
        }
        if (this.f4564a.size() == 0) {
            return i9;
        }
        View view = (View) this.f4564a.get(0);
        c0 c0Var = (c0) view.getLayoutParams();
        this.f4565b = this.f4569f.f9281r.e(view);
        c0Var.getClass();
        return this.f4565b;
    }
}
