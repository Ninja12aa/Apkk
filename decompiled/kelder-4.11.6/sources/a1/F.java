package a1;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import w0.C1817b;
import x0.C1850e;

/* loaded from: classes.dex */
public final class F extends C1817b {

    /* renamed from: d, reason: collision with root package name */
    public final G f5131d;

    public F(G g2) {
        this.f5131d = g2;
    }

    @Override // w0.C1817b
    public final void b(View view, C1850e c1850e) {
        this.f12327a.onInitializeAccessibilityNodeInfo(view, c1850e.f12394a);
        G g2 = this.f5131d;
        if (g2.f5132d.l()) {
            return;
        }
        RecyclerView recyclerView = g2.f5132d;
        if (recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().getClass();
            RecyclerView.j(view);
        }
    }

    @Override // w0.C1817b
    public final boolean c(View view, int i5, Bundle bundle) {
        if (super.c(view, i5, bundle)) {
            return true;
        }
        G g2 = this.f5131d;
        if (!g2.f5132d.l()) {
            RecyclerView recyclerView = g2.f5132d;
            if (recyclerView.getLayoutManager() != null) {
                z zVar = recyclerView.getLayoutManager().f5226b.f6257S;
            }
        }
        return false;
    }
}
