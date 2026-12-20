package g3;

import com.medallia.digital.mobilesdk.o2;
import g3.q;
import java.math.MathContext;

/* loaded from: classes.dex */
class a extends c {

    /* renamed from: d, reason: collision with root package name */
    private static final MathContext f28020d = new MathContext(30);

    public a(t3.b bVar) {
        super(bVar);
    }

    private static void d(String str, q.b bVar, q.b bVar2) {
        if (bVar == null) {
            throw new IllegalArgumentException("Operator '" + str + "' has a null value as its left operand.");
        }
        if (bVar2 != null) {
            return;
        }
        throw new IllegalArgumentException("Operator '" + str + "' has a null value as its right operand.");
    }

    @Override // g3.q
    public q.b J(c0 c0Var) {
        String b10 = b();
        q.b h10 = a() != null ? c0Var.h(a()) : null;
        if (h10 != null && h10.q()) {
            return h10;
        }
        q.b h11 = c() != null ? c0Var.h(c()) : null;
        if (h11 != null && h11.q()) {
            return h11;
        }
        if ("+".equalsIgnoreCase(b10)) {
            d(b10, h10, h11);
            q.a o10 = h10.o();
            q.a aVar = q.a.DATE;
            if (o10 == aVar && h11.o().c()) {
                return new q.b(aVar, h2.d0.dadd(h10.d(), h11.h()));
            }
            q.a o11 = h10.o();
            q.a aVar2 = q.a.STRING;
            return (o11 == aVar2 || h11.o() == aVar2) ? new q.b(aVar2, h10.l().concat(h11.l())) : new q.b(q.a.DECIMAL, h10.j().add(h11.j()));
        }
        if ("-".equalsIgnoreCase(b10)) {
            if (h10 == null) {
                return new q.b(h11.o(), h11.j().negate());
            }
            d(b10, h10, h11);
            q.a o12 = h10.o();
            q.a aVar3 = q.a.DATE;
            return (o12 == aVar3 && h11.o() == aVar3) ? q.b.E(h2.d0.ddiff(h10.d(), h11.d())) : (h10.o() == aVar3 && h11.o().c()) ? new q.b(aVar3, h2.d0.dadd(h10.d(), -h11.h())) : new q.b(q.a.DECIMAL, h10.j().subtract(h11.j()));
        }
        if ("*".equalsIgnoreCase(b10)) {
            d(b10, h10, h11);
            return new q.b(q.a.DECIMAL, h10.j().multiply(h11.j()));
        }
        if (o2.f23978c.equalsIgnoreCase(b10)) {
            d(b10, h10, h11);
            return new q.b(q.a.DECIMAL, h10.j().divide(h11.j(), f28020d));
        }
        if (!"^".equalsIgnoreCase(b10)) {
            throw new IllegalArgumentException(String.format("Unknown arithmetic operator: '%s'.", b10));
        }
        d(b10, h10, h11);
        return new q.b(q.a.DECIMAL, h2.k.e(h10.j(), h11.j()));
    }
}
