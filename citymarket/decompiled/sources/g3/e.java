package g3;

import g3.q;

/* loaded from: classes.dex */
class e extends h {
    public e(t3.b bVar) {
        super(bVar);
    }

    @Override // g3.q
    public q.b J(c0 c0Var) {
        String a10 = a();
        Boolean z10 = u3.g0.f34473r.z(a10);
        if (z10 != null) {
            return q.b.t(z10.booleanValue());
        }
        u3.g0.f34465j.d(String.format("Unexpected value parsing constant boolean expression '%s'.", a10));
        return new q.b(q.a.BOOLEAN, Boolean.FALSE);
    }
}
