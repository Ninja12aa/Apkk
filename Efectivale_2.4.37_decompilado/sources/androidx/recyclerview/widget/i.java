package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
public abstract class i {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static int a(RecyclerView.r rVar, f fVar, View view, View view2, RecyclerView.LayoutManager layoutManager, boolean z6) {
        if (layoutManager.J() != 0 && rVar.b() != 0 && view != null && view2 != null) {
            if (!z6) {
                return Math.abs(layoutManager.h0(view) - layoutManager.h0(view2)) + 1;
            }
            return Math.min(fVar.n(), fVar.d(view2) - fVar.g(view));
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int b(RecyclerView.r rVar, f fVar, View view, View view2, RecyclerView.LayoutManager layoutManager, boolean z6, boolean z7) {
        int max;
        if (layoutManager.J() == 0 || rVar.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int min = Math.min(layoutManager.h0(view), layoutManager.h0(view2));
        int max2 = Math.max(layoutManager.h0(view), layoutManager.h0(view2));
        if (z7) {
            max = Math.max(0, (rVar.b() - max2) - 1);
        } else {
            max = Math.max(0, min);
        }
        if (!z6) {
            return max;
        }
        return Math.round((max * (Math.abs(fVar.d(view2) - fVar.g(view)) / (Math.abs(layoutManager.h0(view) - layoutManager.h0(view2)) + 1))) + (fVar.m() - fVar.g(view)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static int c(RecyclerView.r rVar, f fVar, View view, View view2, RecyclerView.LayoutManager layoutManager, boolean z6) {
        if (layoutManager.J() != 0 && rVar.b() != 0 && view != null && view2 != null) {
            if (!z6) {
                return rVar.b();
            }
            return (int) (((fVar.d(view2) - fVar.g(view)) / (Math.abs(layoutManager.h0(view) - layoutManager.h0(view2)) + 1)) * rVar.b());
        }
        return 0;
    }
}
