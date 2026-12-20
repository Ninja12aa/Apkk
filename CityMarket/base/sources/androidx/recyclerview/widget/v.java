package androidx.recyclerview.widget;

import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: SimpleItemAnimator.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class v extends RecyclerView.j {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f15897g = true;

    @Override // androidx.recyclerview.widget.RecyclerView.j
    public final boolean a(@NonNull RecyclerView.A a10, RecyclerView.j.b bVar, @NonNull RecyclerView.j.b bVar2) {
        int i10;
        int i11;
        if (bVar != null && ((i10 = bVar.f15617a) != (i11 = bVar2.f15617a) || bVar.f15618b != bVar2.f15618b)) {
            return o(a10, i10, bVar.f15618b, i11, bVar2.f15618b);
        }
        m(a10);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.j
    public final boolean b(@NonNull RecyclerView.A a10, @NonNull RecyclerView.A a11, @NonNull RecyclerView.j.b bVar, @NonNull RecyclerView.j.b bVar2) {
        int i10;
        int i11;
        int i12 = bVar.f15617a;
        int i13 = bVar.f15618b;
        if (a11.p()) {
            int i14 = bVar.f15617a;
            i11 = bVar.f15618b;
            i10 = i14;
        } else {
            i10 = bVar2.f15617a;
            i11 = bVar2.f15618b;
        }
        return n(a10, a11, i12, i13, i10, i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.j
    public final boolean c(@NonNull RecyclerView.A a10, @NonNull RecyclerView.j.b bVar, RecyclerView.j.b bVar2) {
        int i10 = bVar.f15617a;
        int i11 = bVar.f15618b;
        View view = a10.f15585a;
        int left = bVar2 == null ? view.getLeft() : bVar2.f15617a;
        int top = bVar2 == null ? view.getTop() : bVar2.f15618b;
        if (a10.i() || (i10 == left && i11 == top)) {
            p(a10);
            return true;
        }
        view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
        return o(a10, i10, i11, left, top);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.j
    public final boolean d(@NonNull RecyclerView.A a10, @NonNull RecyclerView.j.b bVar, @NonNull RecyclerView.j.b bVar2) {
        int i10 = bVar.f15617a;
        int i11 = bVar2.f15617a;
        if (i10 != i11 || bVar.f15618b != bVar2.f15618b) {
            return o(a10, i10, bVar.f15618b, i11, bVar2.f15618b);
        }
        h(a10);
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.j
    public final boolean f(@NonNull RecyclerView.A a10) {
        return !this.f15897g || a10.g();
    }

    public abstract void m(RecyclerView.A a10);

    public abstract boolean n(RecyclerView.A a10, RecyclerView.A a11, int i10, int i11, int i12, int i13);

    public abstract boolean o(RecyclerView.A a10, int i10, int i11, int i12, int i13);

    public abstract void p(RecyclerView.A a10);
}
