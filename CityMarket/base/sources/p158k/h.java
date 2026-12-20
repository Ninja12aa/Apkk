package p158k;

import E0.InterfaceC0600v;
import E0.L;
import E0.a0;
import android.view.View;
import p318u0.b;

/* JADX INFO: compiled from: AppCompatDelegateImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class h implements InterfaceC0600v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f30920a;

    public h(g gVar) {
        this.f30920a = gVar;
    }

    @Override // E0.InterfaceC0600v
    public final a0 onApplyWindowInsets(View view, a0 a0Var) {
        int iD = a0Var.d();
        int iA0 = this.f30920a.a0(null, a0Var);
        if (iD != iA0) {
            int iB = a0Var.b();
            int iC = a0Var.c();
            int iA = a0Var.a();
            a0.b bVar = new a0.b(a0Var);
            b bVarB = b.b(iB, iA0, iC, iA);
            a0.f fVar = bVar.f1533a;
            fVar.g(bVarB);
            a0Var = fVar.b();
        }
        return L.i(view, a0Var);
    }
}
