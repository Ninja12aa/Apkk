package q2;

import android.content.Context;
import android.graphics.Rect;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.genexus.android.controls.grids.smart.BySizeLayoutManager;
import k3.n;
import u3.g0;

/* loaded from: classes.dex */
public class c extends b {

    /* renamed from: r, reason: collision with root package name */
    private int f32875r;

    /* renamed from: s, reason: collision with root package name */
    private int f32876s;

    /* renamed from: t, reason: collision with root package name */
    private boolean f32877t;

    /* renamed from: u, reason: collision with root package name */
    private boolean f32878u;

    public c(Context context, d5.c cVar, n nVar) {
        super(context, cVar, nVar);
        this.f32878u = true;
        this.f32877t = nVar.w1();
    }

    @Override // q2.b
    protected void I0(k3.m mVar, boolean z10) {
        RecyclerView.o oVar;
        this.f32875r = !mVar.k("@SDSmartGridscrollDirection").equals("horizontal") ? 1 : 0;
        boolean equals = mVar.k("@SDSmartGridsnapToGrid").equals("True");
        String k10 = mVar.k("@SDSmartGridmultipleItems");
        boolean equals2 = k10.equals("multiple_quantity");
        boolean equals3 = k10.equals("staggered_quantity");
        boolean equals4 = k10.equals("multiple_size");
        if (equals2 || equals3) {
            int y10 = mVar.y(this.f32875r == 1 ? "@SDSmartGriditemsPerRow" : "@SDSmartGriditemsPerColumn");
            this.f32876s = y10;
            if (equals2) {
                oVar = new GridLayoutManager(getContext(), this.f32876s, this.f32875r, z10);
            } else {
                StaggeredGridLayoutManager staggeredGridLayoutManager = new StaggeredGridLayoutManager(y10, this.f32875r);
                staggeredGridLayoutManager.setReverseLayout(z10);
                oVar = staggeredGridLayoutManager;
            }
        } else {
            this.f32876s = 1;
            if (equals4) {
                int y11 = mVar.y(this.f32875r == 1 ? "@SDSmartGridminimumWidth" : "@SDSmartGridminimumHeight");
                oVar = new BySizeLayoutManager(this, getContext(), g0.f34458c.f(y11), g0.f34458c.f(mVar.y(this.f32875r == 1 ? "@SDSmartGridmaximumWidth" : "@SDSmartGridmaxnimumHeight")), this.f32875r, z10);
            } else {
                oVar = new LinearLayoutManager(getContext(), this.f32875r, z10);
            }
        }
        if (equals) {
            new m().b(this);
        }
        setClipToPadding(false);
        setLayoutManager(oVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    protected void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f32877t && this.f32875r == 0) {
            int max = Math.max(1, Math.min(this.f32876s, getChildCount()));
            GridLayoutManager gridLayoutManager = (GridLayoutManager) n5.d.a(GridLayoutManager.class, getLayoutManager());
            if (gridLayoutManager != null) {
                gridLayoutManager.b0(max);
                return;
            }
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) n5.d.a(StaggeredGridLayoutManager.class, getLayoutManager());
            if (staggeredGridLayoutManager != null) {
                staggeredGridLayoutManager.Y(max);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i10, Rect rect) {
        if (!this.f32877t || !this.f32878u) {
            return super.requestFocus(i10, rect);
        }
        this.f32878u = false;
        return true;
    }
}
