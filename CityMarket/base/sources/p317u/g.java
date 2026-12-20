package p317u;

import androidx.lifecycle.A;
import androidx.lifecycle.z;

/* JADX INFO: compiled from: BiometricFragment.java */
/* JADX INFO: loaded from: classes.dex */
public class g implements A<q.b> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f36396a;

    public g(e eVar) {
        this.f36396a = eVar;
    }

    @Override // androidx.lifecycle.A
    public final void a(q.b bVar) {
        q.b bVar2 = bVar;
        if (bVar2 != null) {
            e eVar = this.f36396a;
            eVar.m(bVar2);
            s sVar = eVar.f36387b;
            if (sVar.f36447p == null) {
                sVar.f36447p = new z<>();
            }
            s.j(sVar.f36447p, null);
        }
    }
}
