package g3;

import g3.q;
import java.math.BigDecimal;

/* loaded from: classes.dex */
class j extends h {
    public j(t3.b bVar) {
        super(bVar);
    }

    @Override // g3.q
    public q.b J(c0 c0Var) {
        String a10 = a();
        try {
            return new q.b(q.a.DECIMAL, new BigDecimal(a10));
        } catch (NumberFormatException unused) {
            u3.g0.f34465j.d(String.format("Error parsing constant number expression '%s'.", a10));
            return new q.b(q.a.DECIMAL, BigDecimal.ZERO);
        }
    }
}
