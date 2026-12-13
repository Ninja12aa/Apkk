package Q3;

import U.L;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public abstract class a extends G.a {

    /* renamed from: a, reason: collision with root package name */
    public b f5428a;

    @Override // G.a
    public boolean g(CoordinatorLayout coordinatorLayout, View view, int i9) {
        r(coordinatorLayout, view, i9);
        if (this.f5428a == null) {
            this.f5428a = new b(view);
        }
        b bVar = this.f5428a;
        View view2 = bVar.f5430b;
        bVar.f5429a = view2.getTop();
        bVar.f5431c = view2.getLeft();
        b bVar2 = this.f5428a;
        View view3 = bVar2.f5430b;
        int top = 0 - (view3.getTop() - bVar2.f5429a);
        WeakHashMap weakHashMap = L.f6624a;
        view3.offsetTopAndBottom(top);
        view3.offsetLeftAndRight(0 - (view3.getLeft() - bVar2.f5431c));
        return true;
    }

    public void r(CoordinatorLayout coordinatorLayout, View view, int i9) {
        coordinatorLayout.q(view, i9);
    }
}
