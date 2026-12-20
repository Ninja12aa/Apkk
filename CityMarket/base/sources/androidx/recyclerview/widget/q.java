package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: PagerSnapHelper.java */
/* JADX INFO: loaded from: classes.dex */
public class q extends w {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public o f15888c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public n f15889d;

    /* JADX INFO: compiled from: PagerSnapHelper.java */
    public class a extends l {
        public a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.l, androidx.recyclerview.widget.RecyclerView.w
        public final void e(View view, RecyclerView.w.a aVar) {
            q qVar = q.this;
            int[] iArrB = qVar.b(qVar.f15898a.getLayoutManager(), view);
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

        @Override // androidx.recyclerview.widget.l
        public final int k(int i10) {
            return Math.min(100, super.k(i10));
        }
    }

    public static int g(@NonNull View view, p pVar) {
        return ((pVar.c(view) / 2) + pVar.e(view)) - ((pVar.l() / 2) + pVar.k());
    }

    public static View h(RecyclerView.m mVar, p pVar) {
        int iV = mVar.v();
        View view = null;
        if (iV == 0) {
            return null;
        }
        int iL = (pVar.l() / 2) + pVar.k();
        int i10 = Integer.MAX_VALUE;
        for (int i11 = 0; i11 < iV; i11++) {
            View viewU = mVar.u(i11);
            int iAbs = Math.abs(((pVar.c(viewU) / 2) + pVar.e(viewU)) - iL);
            if (iAbs < i10) {
                view = viewU;
                i10 = iAbs;
            }
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.w
    public final int[] b(@NonNull RecyclerView.m mVar, @NonNull View view) {
        int[] iArr = new int[2];
        if (mVar.d()) {
            iArr[0] = g(view, i(mVar));
        } else {
            iArr[0] = 0;
        }
        if (mVar.e()) {
            iArr[1] = g(view, j(mVar));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.w
    public final RecyclerView.w c(@NonNull RecyclerView.m mVar) {
        if (mVar instanceof RecyclerView.w.b) {
            return new a(this.f15898a.getContext());
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.w
    public final View d(RecyclerView.m mVar) {
        if (mVar.e()) {
            return h(mVar, j(mVar));
        }
        if (mVar.d()) {
            return h(mVar, i(mVar));
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.w
    public final int e(RecyclerView.m mVar, int i10, int i11) {
        PointF pointFA;
        int iZ = mVar.z();
        if (iZ == 0) {
            return -1;
        }
        View view = null;
        p pVarJ = mVar.e() ? j(mVar) : mVar.d() ? i(mVar) : null;
        if (pVarJ == null) {
            return -1;
        }
        int iV = mVar.v();
        boolean z10 = false;
        int i12 = Integer.MAX_VALUE;
        int i13 = Integer.MIN_VALUE;
        View view2 = null;
        for (int i14 = 0; i14 < iV; i14++) {
            View viewU = mVar.u(i14);
            if (viewU != null) {
                int iG = g(viewU, pVarJ);
                if (iG <= 0 && iG > i13) {
                    view2 = viewU;
                    i13 = iG;
                }
                if (iG >= 0 && iG < i12) {
                    view = viewU;
                    i12 = iG;
                }
            }
        }
        boolean z11 = !mVar.d() ? i11 <= 0 : i10 <= 0;
        if (z11 && view != null) {
            return RecyclerView.m.F(view);
        }
        if (!z11 && view2 != null) {
            return RecyclerView.m.F(view2);
        }
        if (z11) {
            view = view2;
        }
        if (view == null) {
            return -1;
        }
        int iF = RecyclerView.m.F(view);
        int iZ2 = mVar.z();
        if ((mVar instanceof RecyclerView.w.b) && (pointFA = ((RecyclerView.w.b) mVar).a(iZ2 - 1)) != null && (pointFA.x < 0.0f || pointFA.y < 0.0f)) {
            z10 = true;
        }
        int i15 = iF + (z10 == z11 ? -1 : 1);
        if (i15 < 0 || i15 >= iZ) {
            return -1;
        }
        return i15;
    }

    @NonNull
    public final p i(@NonNull RecyclerView.m mVar) {
        n nVar = this.f15889d;
        if (nVar == null || nVar.f15885a != mVar) {
            this.f15889d = new n(mVar);
        }
        return this.f15889d;
    }

    @NonNull
    public final p j(@NonNull RecyclerView.m mVar) {
        o oVar = this.f15888c;
        if (oVar == null || oVar.f15885a != mVar) {
            this.f15888c = new o(mVar);
        }
        return this.f15888c;
    }
}
