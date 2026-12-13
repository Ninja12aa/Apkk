package N1;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public final class A {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f4420a;

    public /* synthetic */ A(RecyclerView recyclerView) {
        this.f4420a = recyclerView;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(X x8, D0.j jVar, D0.j jVar2) {
        boolean z8;
        RecyclerView recyclerView = this.f4420a;
        recyclerView.getClass();
        x8.n(false);
        C0147h c0147h = (C0147h) recyclerView.f9227U;
        if (jVar != null) {
            c0147h.getClass();
            int i9 = jVar.f1282b;
            int i10 = jVar2.f1282b;
            if (i9 != i10 || jVar.f1283c != jVar2.f1283c) {
                z8 = c0147h.g(x8, i9, jVar.f1283c, i10, jVar2.f1283c);
                if (z8) {
                    return;
                }
                recyclerView.S();
                return;
            }
        }
        c0147h.l(x8);
        x8.f4492a.setAlpha(0.0f);
        c0147h.f4584i.add(x8);
        z8 = true;
        if (z8) {
        }
    }

    public void b(X x8, D0.j jVar, D0.j jVar2) {
        boolean z8;
        RecyclerView recyclerView = this.f4420a;
        recyclerView.f9232b.j(x8);
        recyclerView.f(x8);
        x8.n(false);
        C0147h c0147h = (C0147h) recyclerView.f9227U;
        c0147h.getClass();
        int i9 = jVar.f1282b;
        int i10 = jVar.f1283c;
        View view = x8.f4492a;
        int left = jVar2 == null ? view.getLeft() : jVar2.f1282b;
        int top = jVar2 == null ? view.getTop() : jVar2.f1283c;
        if (x8.h() || (i9 == left && i10 == top)) {
            c0147h.l(x8);
            c0147h.f4583h.add(x8);
            z8 = true;
        } else {
            view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
            z8 = c0147h.g(x8, i9, i10, left, top);
        }
        if (z8) {
            recyclerView.S();
        }
    }
}
