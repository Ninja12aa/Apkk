package q;

import android.view.View;

/* renamed from: q.i, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC1116i implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final C1112g f15297a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1120k f15298b;

    public RunnableC1116i(C1120k c1120k, C1112g c1112g) {
        this.f15298b = c1120k;
        this.f15297a = c1112g;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p.j jVar;
        C1120k c1120k = this.f15298b;
        p.l lVar = c1120k.f15315c;
        if (lVar != null && (jVar = lVar.f14829e) != null) {
            jVar.c(lVar);
        }
        View view = (View) c1120k.f15320u;
        if (view != null && view.getWindowToken() != null) {
            C1112g c1112g = this.f15297a;
            if (!c1112g.b()) {
                if (c1112g.f14885e != null) {
                    c1112g.d(0, 0, false, false);
                }
            }
            c1120k.f15308F = c1112g;
        }
        c1120k.f15310H = null;
    }
}
