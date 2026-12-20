package g3;

import g3.q;
import java.util.Iterator;
import java.util.UUID;

/* loaded from: classes.dex */
class d extends c {

    /* renamed from: d, reason: collision with root package name */
    private static final q.b f28026d;

    /* renamed from: e, reason: collision with root package name */
    private static final q.b f28027e;

    static {
        q.a aVar = q.a.BOOLEAN;
        f28026d = new q.b(aVar, Boolean.TRUE);
        f28027e = new q.b(aVar, Boolean.FALSE);
    }

    public d(t3.b bVar) {
        super(bVar);
    }

    private int d(q.b bVar, q.b bVar2) {
        Object p10 = bVar.p();
        Object p11 = bVar2.p();
        if ((p10 instanceof UUID) && (p11 instanceof UUID)) {
            return h2.d0.guidCompare((UUID) p10, (UUID) p11, 0);
        }
        Comparable comparable = (Comparable) n5.d.a(Comparable.class, p10);
        if (comparable != null) {
            return comparable.compareTo(p11);
        }
        throw new IllegalArgumentException(String.format("Trying to evaluate comparison expression '%s', but left side could not be evaluated into a Comparable instance.", toString()));
    }

    @Override // g3.q
    public q.b J(c0 c0Var) {
        String b10 = b();
        if ("and".equalsIgnoreCase(b10)) {
            q.b h10 = c0Var.h(a());
            if (h10.q()) {
                return h10;
            }
            if (!h10.b().booleanValue()) {
                return f28027e;
            }
            q.b h11 = c0Var.h(c());
            return h11.q() ? h11 : new q.b(q.a.BOOLEAN, h11.b());
        }
        if ("or".equalsIgnoreCase(b10)) {
            q.b h12 = c0Var.h(a());
            if (h12.q()) {
                return h12;
            }
            if (h12.b().booleanValue()) {
                return f28026d;
            }
            q.b h13 = c0Var.h(c());
            return h13.q() ? h13 : new q.b(q.a.BOOLEAN, h13.b());
        }
        if ("not".equalsIgnoreCase(b10)) {
            q.b h14 = c0Var.h(c());
            return h14.q() ? h14 : h14.b().booleanValue() ? f28027e : f28026d;
        }
        q.b h15 = c0Var.h(a());
        if (h15.q()) {
            return h15;
        }
        q.b h16 = c0Var.h(c());
        if (h16.q()) {
            return h16;
        }
        if ("in".equalsIgnoreCase(b10)) {
            String l10 = h15.l();
            Iterator<E> it = h16.c().iterator();
            while (it.hasNext()) {
                if (l10.equals(it.next().toString())) {
                    return f28026d;
                }
            }
            return f28027e;
        }
        int d10 = d(h15, h16);
        if ("=".equalsIgnoreCase(b10)) {
            return d10 == 0 ? f28026d : f28027e;
        }
        if ("<>".equalsIgnoreCase(b10)) {
            return d10 != 0 ? f28026d : f28027e;
        }
        if ("<".equalsIgnoreCase(b10)) {
            return d10 < 0 ? f28026d : f28027e;
        }
        if ("<=".equalsIgnoreCase(b10)) {
            return d10 <= 0 ? f28026d : f28027e;
        }
        if (">=".equalsIgnoreCase(b10)) {
            return d10 >= 0 ? f28026d : f28027e;
        }
        if (">".equalsIgnoreCase(b10)) {
            return d10 > 0 ? f28026d : f28027e;
        }
        throw new IllegalArgumentException(String.format("Unknown boolean operator: '%s'.", b10));
    }
}
