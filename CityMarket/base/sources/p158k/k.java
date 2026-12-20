package p158k;

import E0.L;
import E0.V;
import E0.X;
import android.view.ViewGroup;

/* JADX INFO: compiled from: AppCompatDelegateImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f30923a;

    /* JADX INFO: compiled from: AppCompatDelegateImpl.java */
    public class a extends X {
        public a() {
        }

        @Override // E0.X, E0.W
        public final void b() {
            k kVar = k.this;
            kVar.f30923a.f30880v.setAlpha(1.0f);
            g gVar = kVar.f30923a;
            gVar.f30883y.d(null);
            gVar.f30883y = null;
        }

        @Override // E0.X, E0.W
        public final void c() {
            k.this.f30923a.f30880v.setVisibility(0);
        }
    }

    public k(g gVar) {
        this.f30923a = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        g gVar = this.f30923a;
        gVar.f30881w.showAtLocation(gVar.f30880v, 55, 0, 0);
        V v10 = gVar.f30883y;
        if (v10 != null) {
            v10.b();
        }
        if (!(gVar.f30834A && (viewGroup = gVar.f30835B) != null && viewGroup.isLaidOut())) {
            gVar.f30880v.setAlpha(1.0f);
            gVar.f30880v.setVisibility(0);
            return;
        }
        gVar.f30880v.setAlpha(0.0f);
        V vA = L.a(gVar.f30880v);
        vA.a(1.0f);
        gVar.f30883y = vA;
        vA.d(new a());
    }
}
