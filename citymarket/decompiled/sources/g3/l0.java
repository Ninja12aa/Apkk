package g3;

import g3.q;
import java.util.HashMap;

/* loaded from: classes.dex */
abstract class l0 implements q {

    /* renamed from: a, reason: collision with root package name */
    private final String f28047a;

    /* renamed from: b, reason: collision with root package name */
    private final n f28048b;

    public l0(t3.b bVar) {
        this.f28047a = bVar.getString("@exprValue");
        this.f28048b = s.c(bVar.l("@exprDataType"));
    }

    @Override // g3.q
    public void C(HashMap hashMap) {
        if (hashMap.containsKey(this.f28047a)) {
            return;
        }
        hashMap.put(this.f28047a, this.f28048b);
    }

    @Override // g3.q
    public q.b J(c0 c0Var) {
        return (this.f28047a.equalsIgnoreCase("nowait") || this.f28047a.equalsIgnoreCase("status") || this.f28047a.equalsIgnoreCase("keep")) ? q.b.G(this.f28047a) : c0Var.m(this.f28047a, this.f28048b.f28050a);
    }

    @Override // g3.q
    public boolean U0() {
        return false;
    }

    public q.a a() {
        return this.f28048b.f28050a;
    }

    public String getName() {
        return this.f28047a;
    }

    public String toString() {
        return this.f28047a;
    }
}
