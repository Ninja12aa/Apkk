package q2;

import android.view.View;
import androidx.core.text.q;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.n;
import androidx.recyclerview.widget.r;
import java.util.Locale;

/* loaded from: classes.dex */
public class m extends n {

    /* renamed from: f, reason: collision with root package name */
    private r f32902f;

    /* renamed from: g, reason: collision with root package name */
    private r f32903g;

    /* renamed from: h, reason: collision with root package name */
    private int f32904h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f32905i;

    private r p(RecyclerView.o oVar) {
        if (this.f32903g == null) {
            this.f32903g = r.a(oVar);
        }
        return this.f32903g;
    }

    private r q(RecyclerView.o oVar) {
        if (this.f32902f == null) {
            this.f32902f = r.c(oVar);
        }
        return this.f32902f;
    }

    private int r(View view, r rVar) {
        return (rVar.d(view) - rVar.i()) - this.f32904h;
    }

    private int s(View view, r rVar) {
        return (rVar.g(view) - rVar.m()) - this.f32904h;
    }

    private View t(RecyclerView.o oVar, r rVar) {
        if (!(oVar instanceof LinearLayoutManager)) {
            return super.h(oVar);
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) oVar;
        int findFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        boolean z10 = linearLayoutManager.findLastCompletelyVisibleItemPosition() == oVar.getItemCount() - 1;
        if (findFirstVisibleItemPosition == -1 || z10) {
            return null;
        }
        View findViewByPosition = oVar.findViewByPosition(findFirstVisibleItemPosition);
        if (rVar.d(findViewByPosition) >= rVar.e(findViewByPosition) / 2 && rVar.d(findViewByPosition) > 0) {
            return findViewByPosition;
        }
        if (((LinearLayoutManager) oVar).findLastCompletelyVisibleItemPosition() == oVar.getItemCount() - 1) {
            return null;
        }
        return oVar.findViewByPosition(oVar instanceof GridLayoutManager ? findFirstVisibleItemPosition + ((GridLayoutManager) oVar).U() : findFirstVisibleItemPosition + 1);
    }

    @Override // androidx.recyclerview.widget.x
    public void b(RecyclerView recyclerView) {
        this.f32905i = q.a(Locale.getDefault()) == 1;
        super.b(recyclerView);
    }

    @Override // androidx.recyclerview.widget.x
    public int[] c(RecyclerView.o oVar, View view) {
        int[] iArr = new int[2];
        if (!oVar.canScrollHorizontally()) {
            iArr[0] = 0;
        } else if (this.f32905i) {
            iArr[0] = r(view, p(oVar));
        } else {
            iArr[0] = s(view, p(oVar));
        }
        if (oVar.canScrollVertically()) {
            iArr[1] = s(view, q(oVar));
        } else {
            iArr[1] = 0;
        }
        return iArr;
    }

    @Override // androidx.recyclerview.widget.n, androidx.recyclerview.widget.x
    public View h(RecyclerView.o oVar) {
        if (oVar instanceof LinearLayoutManager) {
            return t(oVar, oVar.canScrollHorizontally() ? p(oVar) : q(oVar));
        }
        return super.h(oVar);
    }
}
