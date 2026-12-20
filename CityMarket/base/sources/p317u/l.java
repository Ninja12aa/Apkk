package p317u;

import androidx.lifecycle.A;
import androidx.lifecycle.z;

/* JADX INFO: compiled from: BiometricFragment.java */
/* JADX INFO: loaded from: classes.dex */
public class l implements A<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f36401a;

    public l(e eVar) {
        this.f36401a = eVar;
    }

    @Override // androidx.lifecycle.A
    public final void a(Boolean bool) {
        if (bool.booleanValue()) {
            e eVar = this.f36401a;
            eVar.e(1);
            eVar.f();
            s sVar = eVar.f36387b;
            if (sVar.f36453v == null) {
                sVar.f36453v = new z<>();
            }
            s.j(sVar.f36453v, Boolean.FALSE);
        }
    }
}
