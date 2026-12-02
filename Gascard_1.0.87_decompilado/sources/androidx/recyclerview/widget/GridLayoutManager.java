package androidx.recyclerview.widget;

import A.j;
import B.AbstractC0025m0;
import L0.C;
import L0.C0123j;
import L0.s;
import L0.t;
import L0.y;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.ViewGroup;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* renamed from: p, reason: collision with root package name */
    public final int f6089p;

    /* renamed from: q, reason: collision with root package name */
    public final j f6090q;

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i6, int i7) {
        super(context, attributeSet, i6, i7);
        this.f6089p = -1;
        new SparseIntArray();
        new SparseIntArray();
        j jVar = new j(9);
        this.f6090q = jVar;
        new Rect();
        int i8 = s.w(context, attributeSet, i6, i7).f1839c;
        if (i8 == this.f6089p) {
            return;
        }
        if (i8 >= 1) {
            this.f6089p = i8;
            ((SparseIntArray) jVar.f24L).clear();
            H();
            return;
        }
        throw new IllegalArgumentException(AbstractC0025m0.i(i8, "Span count should be at least 1. Provided "));
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void Q(boolean z3) {
        if (!z3) {
            super.Q(false);
            return;
        }
        throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
    }

    public final int R(y yVar, C c6, int i6) {
        int m6;
        boolean z3 = c6.f1748c;
        j jVar = this.f6090q;
        if (!z3) {
            jVar.getClass();
            return j.V(i6, this.f6089p);
        }
        RecyclerView recyclerView = yVar.f1866f;
        C c7 = recyclerView.f6121Q0;
        if (i6 >= 0 && i6 < c7.a()) {
            if (!c7.f1748c) {
                m6 = i6;
            } else {
                m6 = recyclerView.f6115M.m(i6, 0);
            }
            if (m6 == -1) {
                Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i6);
                return 0;
            }
            jVar.getClass();
            return j.V(m6, this.f6089p);
        }
        StringBuilder p6 = AbstractC0025m0.p("invalid position ", i6, ". State item count is ");
        p6.append(c7.a());
        p6.append(recyclerView.h());
        throw new IndexOutOfBoundsException(p6.toString());
    }

    @Override // L0.s
    public final boolean d(t tVar) {
        return tVar instanceof C0123j;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, L0.s
    public final t l() {
        if (this.f6091h == 0) {
            return new t(-2, -1);
        }
        return new t(-1, -2);
    }

    @Override // L0.s
    public final t m(Context context, AttributeSet attributeSet) {
        return new t(context, attributeSet);
    }

    @Override // L0.s
    public final t n(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new t((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new t(layoutParams);
    }

    @Override // L0.s
    public final int q(y yVar, C c6) {
        if (this.f6091h == 1) {
            return this.f6089p;
        }
        if (c6.a() < 1) {
            return 0;
        }
        return R(yVar, c6, c6.a() - 1) + 1;
    }

    @Override // L0.s
    public final int x(y yVar, C c6) {
        if (this.f6091h == 0) {
            return this.f6089p;
        }
        if (c6.a() < 1) {
            return 0;
        }
        return R(yVar, c6, c6.a() - 1) + 1;
    }
}
