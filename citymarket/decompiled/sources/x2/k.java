package x2;

import android.content.Intent;
import g3.q;

/* loaded from: classes.dex */
public abstract class k extends l {

    /* renamed from: i, reason: collision with root package name */
    private final e3.b f35964i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f35965j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(h1 h1Var, e3.a aVar, g gVar, e3.b bVar) {
        super(h1Var, aVar, gVar);
        aa.k.f(h1Var, "context");
        aa.k.f(aVar, "definition");
        aa.k.f(gVar, "parameters");
        aa.k.f(bVar, "expression");
        this.f35964i = bVar;
    }

    private final i M() {
        q.b u10 = u(this.f35964i);
        aa.k.e(u10, "getParameterValue(expression)");
        if (u10.o() == q.a.WAIT) {
            this.f35965j = true;
            return i.SUCCESS_WAIT;
        }
        if (u10.o() == q.a.FAIL) {
            L(u10.k());
            return i.FAILURE;
        }
        N(u10);
        return i.SUCCESS_CONTINUE;
    }

    public abstract void N(q.b bVar);

    @Override // x2.b
    public boolean d() {
        return M().b();
    }

    @Override // x2.b
    public i f(int i10, int i11, Intent intent) {
        D(i10, i11, intent);
        return M();
    }

    @Override // x2.b
    public i g(int i10, String[] strArr, int[] iArr) {
        aa.k.f(strArr, "permissions");
        aa.k.f(iArr, "grantResults");
        H(i10, strArr, iArr);
        return M();
    }

    @Override // x2.b
    public boolean h() {
        return this.f35965j;
    }
}
