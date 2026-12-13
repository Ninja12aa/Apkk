package q;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class W0 implements p.x {

    /* renamed from: a, reason: collision with root package name */
    public p.l f15223a;

    /* renamed from: b, reason: collision with root package name */
    public p.n f15224b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Toolbar f15225c;

    public W0(Toolbar toolbar) {
        this.f15225c = toolbar;
    }

    @Override // p.x
    public final void d() {
        if (this.f15224b != null) {
            p.l lVar = this.f15223a;
            if (lVar != null) {
                int size = lVar.f14830f.size();
                for (int i9 = 0; i9 < size; i9++) {
                    if (this.f15223a.getItem(i9) == this.f15224b) {
                        return;
                    }
                }
            }
            k(this.f15224b);
        }
    }

    @Override // p.x
    public final boolean e(p.D d4) {
        return false;
    }

    @Override // p.x
    public final void g(Context context, p.l lVar) {
        p.n nVar;
        p.l lVar2 = this.f15223a;
        if (lVar2 != null && (nVar = this.f15224b) != null) {
            lVar2.d(nVar);
        }
        this.f15223a = lVar;
    }

    @Override // p.x
    public final boolean h(p.n nVar) {
        Toolbar toolbar = this.f15225c;
        toolbar.c();
        ViewParent parent = toolbar.f8748u.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.f8748u);
            }
            toolbar.addView(toolbar.f8748u);
        }
        View actionView = nVar.getActionView();
        toolbar.f8749v = actionView;
        this.f15224b = nVar;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.f8749v);
            }
            X0 h9 = Toolbar.h();
            h9.f15227a = (toolbar.f8713A & 112) | 8388611;
            h9.f15228b = 2;
            toolbar.f8749v.setLayoutParams(h9);
            toolbar.addView(toolbar.f8749v);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((X0) childAt.getLayoutParams()).f15228b != 2 && childAt != toolbar.f8735a) {
                toolbar.removeViewAt(childCount);
                toolbar.f8729R.add(childAt);
            }
        }
        toolbar.requestLayout();
        nVar.P = true;
        nVar.f14841A.p(false);
        KeyEvent.Callback callback = toolbar.f8749v;
        if (callback instanceof o.b) {
            ((p.p) ((o.b) callback)).f14872a.onActionViewExpanded();
        }
        toolbar.u();
        return true;
    }

    @Override // p.x
    public final boolean i() {
        return false;
    }

    @Override // p.x
    public final boolean k(p.n nVar) {
        Toolbar toolbar = this.f15225c;
        KeyEvent.Callback callback = toolbar.f8749v;
        if (callback instanceof o.b) {
            ((p.p) ((o.b) callback)).f14872a.onActionViewCollapsed();
        }
        toolbar.removeView(toolbar.f8749v);
        toolbar.removeView(toolbar.f8748u);
        toolbar.f8749v = null;
        ArrayList arrayList = toolbar.f8729R;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.f15224b = null;
        toolbar.requestLayout();
        nVar.P = false;
        nVar.f14841A.p(false);
        toolbar.u();
        return true;
    }

    @Override // p.x
    public final void a(p.l lVar, boolean z8) {
    }
}
