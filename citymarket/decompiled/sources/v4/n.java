package v4;

import com.medallia.digital.mobilesdk.o2;
import e3.k0;
import u3.g0;
import y3.o0;

/* loaded from: classes.dex */
class n implements c3.b {

    /* renamed from: a, reason: collision with root package name */
    private final e3.k f34633a;

    public n(e3.k kVar) {
        this.f34633a = kVar;
    }

    private String e(r3.k kVar) {
        String name = this.f34633a.getName();
        return g0.f34456a.get().f27247h.p(name.lastIndexOf(46) != -1 ? name.replace(".", o2.f23978c) : this.f34633a.getName(), kVar.z0());
    }

    private void f(o0 o0Var, r3.k kVar) {
        if (this.f34633a.a().size() == 1) {
            kVar.b(((k0) this.f34633a.a().get(0)).getName(), o0Var.getData());
        }
    }

    @Override // c3.b
    public c3.g b(r3.k kVar) {
        o0 v10 = g0.f34461f.v(e(kVar), null, false);
        f(v10, kVar);
        return r.d(v10);
    }
}
