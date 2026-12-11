package androidx.recyclerview.widget;

import U2.C0184d;
import a1.C;
import a1.C0610i;
import a1.t;
import a1.u;
import a1.z;
import android.content.Context;
import android.graphics.Rect;
import android.support.v4.media.session.a;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.ViewGroup;
import u.AbstractC1781v;

/* loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* renamed from: p, reason: collision with root package name */
    public final int f6227p;

    /* renamed from: q, reason: collision with root package name */
    public final C0184d f6228q;

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i5, int i6) {
        super(context, attributeSet, i5, i6);
        this.f6227p = -1;
        new SparseIntArray();
        new SparseIntArray();
        C0184d c0184d = new C0184d(10);
        this.f6228q = c0184d;
        new Rect();
        int i7 = t.w(context, attributeSet, i5, i6).f5212c;
        if (i7 == this.f6227p) {
            return;
        }
        if (i7 < 1) {
            throw new IllegalArgumentException(a.l(i7, "Span count should be at least 1. Provided "));
        }
        this.f6227p = i7;
        ((SparseIntArray) c0184d.f3142T).clear();
        H();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void Q(boolean z2) {
        if (z2) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.Q(false);
    }

    public final int R(z zVar, C c6, int i5) {
        boolean z2 = c6.f5121c;
        C0184d c0184d = this.f6228q;
        if (!z2) {
            int i6 = this.f6227p;
            c0184d.getClass();
            return C0184d.c(i5, i6);
        }
        RecyclerView recyclerView = zVar.f5241f;
        C c7 = recyclerView.f6254P0;
        if (i5 < 0 || i5 >= c7.a()) {
            StringBuilder g2 = AbstractC1781v.g(i5, "invalid position ", ". State item count is ");
            g2.append(c7.a());
            g2.append(recyclerView.h());
            throw new IndexOutOfBoundsException(g2.toString());
        }
        int j = !c7.f5121c ? i5 : recyclerView.f6261U.j(i5, 0);
        if (j != -1) {
            int i7 = this.f6227p;
            c0184d.getClass();
            return C0184d.c(j, i7);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i5);
        return 0;
    }

    @Override // a1.t
    public final boolean d(u uVar) {
        return uVar instanceof C0610i;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, a1.t
    public final u l() {
        return this.f6229h == 0 ? new C0610i(-2, -1) : new C0610i(-1, -2);
    }

    @Override // a1.t
    public final u m(Context context, AttributeSet attributeSet) {
        return new C0610i(context, attributeSet);
    }

    @Override // a1.t
    public final u n(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C0610i((ViewGroup.MarginLayoutParams) layoutParams) : new C0610i(layoutParams);
    }

    @Override // a1.t
    public final int q(z zVar, C c6) {
        if (this.f6229h == 1) {
            return this.f6227p;
        }
        if (c6.a() < 1) {
            return 0;
        }
        return R(zVar, c6, c6.a() - 1) + 1;
    }

    @Override // a1.t
    public final int x(z zVar, C c6) {
        if (this.f6229h == 0) {
            return this.f6227p;
        }
        if (c6.a() < 1) {
            return 0;
        }
        return R(zVar, c6, c6.a() - 1) + 1;
    }
}
