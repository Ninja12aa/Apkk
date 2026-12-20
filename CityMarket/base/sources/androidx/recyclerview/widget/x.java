package androidx.recyclerview.widget;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;

/* JADX INFO: compiled from: SnapHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class x extends l {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final /* synthetic */ w f15902q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(w wVar, Context context) {
        super(context);
        this.f15902q = wVar;
    }

    @Override // androidx.recyclerview.widget.l, androidx.recyclerview.widget.RecyclerView.w
    public final void e(View view, RecyclerView.w.a aVar) {
        w wVar = this.f15902q;
        RecyclerView recyclerView = wVar.f15898a;
        if (recyclerView == null) {
            return;
        }
        int[] iArrB = wVar.b(recyclerView.getLayoutManager(), view);
        int i10 = iArrB[0];
        int i11 = iArrB[1];
        int iCeil = (int) Math.ceil(((double) k(Math.max(Math.abs(i10), Math.abs(i11)))) / 0.3356d);
        if (iCeil > 0) {
            DecelerateInterpolator decelerateInterpolator = this.f15877j;
            aVar.f15670a = i10;
            aVar.f15671b = i11;
            aVar.f15672c = iCeil;
            aVar.f15674e = decelerateInterpolator;
            aVar.f15675f = true;
        }
    }

    @Override // androidx.recyclerview.widget.l
    public final float j(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }
}
