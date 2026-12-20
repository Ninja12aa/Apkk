package androidx.recyclerview.widget;

import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: SnapHelper.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class w extends RecyclerView.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RecyclerView f15898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f15899b = new a();

    /* JADX INFO: compiled from: SnapHelper.java */
    public class a extends RecyclerView.q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f15900a = false;

        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public final void a(RecyclerView recyclerView, int i10) {
            if (i10 == 0 && this.f15900a) {
                this.f15900a = false;
                w.this.f();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public final void b(RecyclerView recyclerView, int i10, int i11) {
            if (i10 == 0 && i11 == 0) {
                return;
            }
            this.f15900a = true;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final boolean a(int i10, int i11) {
        RecyclerView.w wVarC;
        int iE;
        RecyclerView.m layoutManager = this.f15898a.getLayoutManager();
        if (layoutManager == null || this.f15898a.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.f15898a.getMinFlingVelocity();
        if ((Math.abs(i11) <= minFlingVelocity && Math.abs(i10) <= minFlingVelocity) || !(layoutManager instanceof RecyclerView.w.b) || (wVarC = c(layoutManager)) == null || (iE = e(layoutManager, i10, i11)) == -1) {
            return false;
        }
        wVarC.f15662a = iE;
        layoutManager.x0(wVarC);
        return true;
    }

    public abstract int[] b(@NonNull RecyclerView.m mVar, @NonNull View view);

    public RecyclerView.w c(@NonNull RecyclerView.m mVar) {
        if (mVar instanceof RecyclerView.w.b) {
            return new x(this, this.f15898a.getContext());
        }
        return null;
    }

    public abstract View d(RecyclerView.m mVar);

    public abstract int e(RecyclerView.m mVar, int i10, int i11);

    public final void f() {
        RecyclerView.m layoutManager;
        View viewD;
        RecyclerView recyclerView = this.f15898a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (viewD = d(layoutManager)) == null) {
            return;
        }
        int[] iArrB = b(layoutManager, viewD);
        int i10 = iArrB[0];
        if (i10 == 0 && iArrB[1] == 0) {
            return;
        }
        this.f15898a.a0(i10, iArrB[1], false);
    }
}
