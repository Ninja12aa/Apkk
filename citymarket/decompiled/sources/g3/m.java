package g3;

import g3.q;
import java.util.HashMap;

/* loaded from: classes.dex */
class m implements q {

    /* renamed from: a, reason: collision with root package name */
    private final String f28049a;

    public m(t3.b bVar) {
        this.f28049a = bVar.getString("@exprValue");
    }

    @Override // g3.q
    public void C(HashMap hashMap) {
    }

    @Override // g3.q
    public q.b J(c0 c0Var) {
        return new q.b(q.a.CONTROL, c0Var.c(this.f28049a));
    }

    @Override // g3.q
    public boolean U0() {
        return false;
    }

    public String toString() {
        return this.f28049a;
    }
}
