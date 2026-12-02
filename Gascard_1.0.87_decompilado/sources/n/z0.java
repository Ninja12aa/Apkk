package n;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class z0 implements m.n {

    /* renamed from: H, reason: collision with root package name */
    public m.h f12031H;

    /* renamed from: L, reason: collision with root package name */
    public m.i f12032L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ Toolbar f12033M;

    public z0(Toolbar toolbar) {
        this.f12033M = toolbar;
    }

    @Override // m.n
    public final void c() {
        if (this.f12032L != null) {
            m.h hVar = this.f12031H;
            if (hVar != null) {
                int size = hVar.f11629f.size();
                for (int i6 = 0; i6 < size; i6++) {
                    if (this.f12031H.getItem(i6) == this.f12032L) {
                        return;
                    }
                }
            }
            k(this.f12032L);
        }
    }

    @Override // m.n
    public final boolean e(m.i iVar) {
        Toolbar toolbar = this.f12033M;
        toolbar.c();
        ViewParent parent = toolbar.f5718d0.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.f5718d0);
            }
            toolbar.addView(toolbar.f5718d0);
        }
        View view = iVar.f11669z;
        if (view == null) {
            view = null;
        }
        toolbar.f5719e0 = view;
        this.f12032L = iVar;
        ViewParent parent2 = view.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.f5719e0);
            }
            A0 g6 = Toolbar.g();
            g6.f11805a = (toolbar.f5723j0 & 112) | 8388611;
            g6.f11806b = 2;
            toolbar.f5719e0.setLayoutParams(g6);
            toolbar.addView(toolbar.f5719e0);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((A0) childAt.getLayoutParams()).f11806b != 2 && childAt != toolbar.f5706H) {
                toolbar.removeViewAt(childCount);
                toolbar.f5699A0.add(childAt);
            }
        }
        toolbar.requestLayout();
        iVar.f11644B = true;
        iVar.f11657n.o(false);
        toolbar.s();
        return true;
    }

    @Override // m.n
    public final void f(Context context, m.h hVar) {
        m.i iVar;
        m.h hVar2 = this.f12031H;
        if (hVar2 != null && (iVar = this.f12032L) != null) {
            hVar2.d(iVar);
        }
        this.f12031H = hVar;
    }

    @Override // m.n
    public final boolean g() {
        return false;
    }

    @Override // m.n
    public final boolean h(m.r rVar) {
        return false;
    }

    @Override // m.n
    public final boolean k(m.i iVar) {
        Toolbar toolbar = this.f12033M;
        toolbar.removeView(toolbar.f5719e0);
        toolbar.removeView(toolbar.f5718d0);
        toolbar.f5719e0 = null;
        ArrayList arrayList = toolbar.f5699A0;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.f12032L = null;
        toolbar.requestLayout();
        iVar.f11644B = false;
        iVar.f11657n.o(false);
        toolbar.s();
        return true;
    }

    @Override // m.n
    public final void b(m.h hVar, boolean z3) {
    }
}
