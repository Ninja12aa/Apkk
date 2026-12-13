package h5;

import N1.AbstractC0161w;
import g5.C0764g;
import j5.AbstractC0876n;

/* loaded from: classes.dex */
public final class b extends AbstractC0161w {
    public b(d dVar, C0764g c0764g) {
        super(4, dVar, c0764g);
        AbstractC0876n.b("Can't have a listen complete from a user source", !(dVar.f12347a == 1));
    }

    @Override // N1.AbstractC0161w
    public final AbstractC0161w p(o5.c cVar) {
        C0764g c0764g = (C0764g) this.f4691c;
        boolean isEmpty = c0764g.isEmpty();
        d dVar = (d) this.f4690b;
        return isEmpty ? new b(dVar, C0764g.f12192d) : new b(dVar, c0764g.C());
    }

    public final String toString() {
        return "ListenComplete { path=" + ((C0764g) this.f4691c) + ", source=" + ((d) this.f4690b) + " }";
    }
}
