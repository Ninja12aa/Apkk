package p158k;

import E0.L;
import E0.V;
import E0.X;
import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: AppCompatDelegateImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class l extends X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f30925a;

    public l(g gVar) {
        this.f30925a = gVar;
    }

    @Override // E0.X, E0.W
    public final void b() {
        g gVar = this.f30925a;
        gVar.f30880v.setAlpha(1.0f);
        gVar.f30883y.d(null);
        gVar.f30883y = null;
    }

    @Override // E0.X, E0.W
    public final void c() {
        g gVar = this.f30925a;
        gVar.f30880v.setVisibility(0);
        if (gVar.f30880v.getParent() instanceof View) {
            View view = (View) gVar.f30880v.getParent();
            WeakHashMap<View, V> weakHashMap = L.f1469a;
            L.c.c(view);
        }
    }
}
