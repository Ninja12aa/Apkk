package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: compiled from: ScrollbarHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class u {
    private u() {
    }

    public static int a(RecyclerView.x xVar, p pVar, View view, View view2, RecyclerView.m mVar, boolean z10) {
        if (mVar.v() == 0 || xVar.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z10) {
            return Math.abs(RecyclerView.m.F(view) - RecyclerView.m.F(view2)) + 1;
        }
        return Math.min(pVar.l(), pVar.b(view2) - pVar.e(view));
    }

    public static int b(RecyclerView.x xVar, p pVar, View view, View view2, RecyclerView.m mVar, boolean z10, boolean z11) {
        if (mVar.v() == 0 || xVar.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z11 ? Math.max(0, (xVar.b() - Math.max(RecyclerView.m.F(view), RecyclerView.m.F(view2))) - 1) : Math.max(0, Math.min(RecyclerView.m.F(view), RecyclerView.m.F(view2)));
        if (z10) {
            return Math.round((iMax * (Math.abs(pVar.b(view2) - pVar.e(view)) / (Math.abs(RecyclerView.m.F(view) - RecyclerView.m.F(view2)) + 1))) + (pVar.k() - pVar.e(view)));
        }
        return iMax;
    }

    public static int c(RecyclerView.x xVar, p pVar, View view, View view2, RecyclerView.m mVar, boolean z10) {
        if (mVar.v() == 0 || xVar.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z10) {
            return xVar.b();
        }
        return (int) (((pVar.b(view2) - pVar.e(view)) / (Math.abs(RecyclerView.m.F(view) - RecyclerView.m.F(view2)) + 1)) * xVar.b());
    }
}
