package N1;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class F {

    /* renamed from: a, reason: collision with root package name */
    public A f4423a;

    /* renamed from: b, reason: collision with root package name */
    public ArrayList f4424b;

    /* renamed from: c, reason: collision with root package name */
    public long f4425c;

    /* renamed from: d, reason: collision with root package name */
    public long f4426d;

    /* renamed from: e, reason: collision with root package name */
    public long f4427e;

    /* renamed from: f, reason: collision with root package name */
    public long f4428f;

    public static void b(X x8) {
        RecyclerView recyclerView;
        int i9 = x8.f4501j;
        if (x8.f() || (i9 & 4) != 0 || (recyclerView = x8.f4507r) == null) {
            return;
        }
        recyclerView.F(x8);
    }

    public abstract boolean a(X x8, X x9, D0.j jVar, D0.j jVar2);

    public final void c(X x8) {
        A a2 = this.f4423a;
        if (a2 != null) {
            boolean z8 = true;
            x8.n(true);
            if (x8.f4499h != null && x8.f4500i == null) {
                x8.f4499h = null;
            }
            x8.f4500i = null;
            if ((x8.f4501j & 16) != 0) {
                return;
            }
            RecyclerView recyclerView = a2.f4420a;
            recyclerView.a0();
            s3.k kVar = recyclerView.f9237e;
            E0.x xVar = (E0.x) kVar.f16021b;
            RecyclerView recyclerView2 = (RecyclerView) xVar.f2012b;
            View view = x8.f4492a;
            int indexOfChild = recyclerView2.indexOfChild(view);
            if (indexOfChild == -1) {
                kVar.W(view);
            } else {
                F0.l lVar = (F0.l) kVar.f16022c;
                if (lVar.I(indexOfChild)) {
                    lVar.K(indexOfChild);
                    kVar.W(view);
                    xVar.F(indexOfChild);
                } else {
                    z8 = false;
                }
            }
            if (z8) {
                X I8 = RecyclerView.I(view);
                O o8 = recyclerView.f9232b;
                o8.j(I8);
                o8.g(I8);
            }
            recyclerView.b0(!z8);
            if (z8 || !x8.j()) {
                return;
            }
            recyclerView.removeDetachedView(view, false);
        }
    }

    public abstract void d(X x8);

    public abstract void e();

    public abstract boolean f();
}
