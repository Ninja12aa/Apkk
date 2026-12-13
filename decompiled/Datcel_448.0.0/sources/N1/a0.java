package N1;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public final class a0 extends L {

    /* renamed from: a, reason: collision with root package name */
    public boolean f4515a = false;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0163y f4516b;

    public a0(C0163y c0163y) {
        this.f4516b = c0163y;
    }

    @Override // N1.L
    public final void a(RecyclerView recyclerView, int i9) {
        if (i9 == 0 && this.f4515a) {
            this.f4515a = false;
            this.f4516b.f();
        }
    }

    @Override // N1.L
    public final void b(RecyclerView recyclerView, int i9, int i10) {
        if (i9 == 0 && i10 == 0) {
            return;
        }
        this.f4515a = true;
    }
}
