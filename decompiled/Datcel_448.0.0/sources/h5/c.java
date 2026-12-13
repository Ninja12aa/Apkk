package h5;

import N1.AbstractC0161w;
import g5.C0759b;
import g5.C0764g;
import j5.C0869g;
import o5.s;

/* loaded from: classes.dex */
public final class c extends AbstractC0161w {

    /* renamed from: d, reason: collision with root package name */
    public final C0759b f12344d;

    public c(d dVar, C0764g c0764g, C0759b c0759b) {
        super(2, dVar, c0764g);
        this.f12344d = c0759b;
    }

    @Override // N1.AbstractC0161w
    public final AbstractC0161w p(o5.c cVar) {
        C0764g c0764g = (C0764g) this.f4691c;
        boolean isEmpty = c0764g.isEmpty();
        C0759b c0759b = this.f12344d;
        d dVar = (d) this.f4690b;
        if (!isEmpty) {
            if (c0764g.z().equals(cVar)) {
                return new c(dVar, c0764g.C(), c0759b);
            }
            return null;
        }
        C0759b x8 = c0759b.x(new C0764g(cVar));
        C0869g c0869g = x8.f12170a;
        if (c0869g.isEmpty()) {
            return null;
        }
        Object obj = c0869g.f13393a;
        return ((s) obj) != null ? new e(dVar, C0764g.f12192d, (s) obj) : new c(dVar, C0764g.f12192d, x8);
    }

    public final String toString() {
        return "Merge { path=" + ((C0764g) this.f4691c) + ", source=" + ((d) this.f4690b) + ", children=" + this.f12344d + " }";
    }
}
