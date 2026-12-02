package L0;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import n0.C1455b;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class F extends C1455b {

    /* renamed from: d, reason: collision with root package name */
    public final G f1758d;

    public F(G g6) {
        this.f1758d = g6;
    }

    @Override // n0.C1455b
    public final void b(View view, o0.d dVar) {
        this.f12068a.onInitializeAccessibilityNodeInfo(view, dVar.f12179a);
        G g6 = this.f1758d;
        RecyclerView recyclerView = g6.f1759d;
        RecyclerView recyclerView2 = g6.f1759d;
        if (!recyclerView.l() && recyclerView2.getLayoutManager() != null) {
            recyclerView2.getLayoutManager().getClass();
            RecyclerView.j(view);
        }
    }

    @Override // n0.C1455b
    public final boolean c(View view, int i6, Bundle bundle) {
        if (super.c(view, i6, bundle)) {
            return true;
        }
        G g6 = this.f1758d;
        RecyclerView recyclerView = g6.f1759d;
        RecyclerView recyclerView2 = g6.f1759d;
        if (!recyclerView.l() && recyclerView2.getLayoutManager() != null) {
            y yVar = recyclerView2.getLayoutManager().f1851b.f6108H;
        }
        return false;
    }
}
