package q;

import android.content.Context;
import android.view.View;
import com.linn.datcel.R;

/* renamed from: q.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1112g extends p.v {
    public final /* synthetic */ int l = 0;
    public final /* synthetic */ C1120k m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1112g(C1120k c1120k, Context context, p.l lVar, View view) {
        super(R.attr.actionOverflowMenuStyle, context, view, lVar, true);
        this.m = c1120k;
        this.f14886f = 8388613;
        Y6.f fVar = c1120k.f15312J;
        this.f14888h = fVar;
        p.t tVar = this.f14889i;
        if (tVar != null) {
            tVar.j(fVar);
        }
    }

    @Override // p.v
    public final void c() {
        switch (this.l) {
            case 0:
                C1120k c1120k = this.m;
                c1120k.f15309G = null;
                c1120k.getClass();
                super.c();
                break;
            default:
                C1120k c1120k2 = this.m;
                p.l lVar = c1120k2.f15315c;
                if (lVar != null) {
                    lVar.c(true);
                }
                c1120k2.f15308F = null;
                super.c();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1112g(C1120k c1120k, Context context, p.D d4, View view) {
        super(R.attr.actionOverflowMenuStyle, context, view, d4, false);
        this.m = c1120k;
        if ((d4.f14750N.f14851K & 32) != 32) {
            View view2 = c1120k.f15321v;
            this.f14885e = view2 == null ? (View) c1120k.f15320u : view2;
        }
        Y6.f fVar = c1120k.f15312J;
        this.f14888h = fVar;
        p.t tVar = this.f14889i;
        if (tVar != null) {
            tVar.j(fVar);
        }
    }
}
