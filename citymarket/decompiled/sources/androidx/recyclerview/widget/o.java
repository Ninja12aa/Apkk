package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.d;
import androidx.recyclerview.widget.h;
import java.util.List;

/* loaded from: classes.dex */
public abstract class o extends RecyclerView.g {
    final d mDiffer;
    private final d.b mListener;

    class a implements d.b {
        a() {
        }

        @Override // androidx.recyclerview.widget.d.b
        public void a(List list, List list2) {
            o.this.onCurrentListChanged(list, list2);
        }
    }

    protected o(h.d dVar) {
        a aVar = new a();
        this.mListener = aVar;
        d dVar2 = new d(new b(this), new c.a(dVar).a());
        this.mDiffer = dVar2;
        dVar2.a(aVar);
    }

    public List<Object> getCurrentList() {
        return this.mDiffer.b();
    }

    protected Object getItem(int i10) {
        return this.mDiffer.b().get(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.g
    public int getItemCount() {
        return this.mDiffer.b().size();
    }

    public void onCurrentListChanged(List<Object> list, List<Object> list2) {
    }

    public void submitList(List list) {
        this.mDiffer.e(list);
    }

    public void submitList(List<Object> list, Runnable runnable) {
        this.mDiffer.f(list, runnable);
    }
}
