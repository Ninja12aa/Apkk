package androidx.recyclerview.widget;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public final class b implements p {

    /* renamed from: a, reason: collision with root package name */
    private final RecyclerView.g f4265a;

    public b(RecyclerView.g gVar) {
        this.f4265a = gVar;
    }

    @Override // androidx.recyclerview.widget.p
    public void a(int i10, int i11) {
        this.f4265a.notifyItemMoved(i10, i11);
    }

    @Override // androidx.recyclerview.widget.p
    public void b(int i10, int i11) {
        this.f4265a.notifyItemRangeInserted(i10, i11);
    }

    @Override // androidx.recyclerview.widget.p
    public void c(int i10, int i11) {
        this.f4265a.notifyItemRangeRemoved(i10, i11);
    }

    @Override // androidx.recyclerview.widget.p
    public void d(int i10, int i11, Object obj) {
        this.f4265a.notifyItemRangeChanged(i10, i11, obj);
    }
}
