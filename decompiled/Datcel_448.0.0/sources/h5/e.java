package h5;

import N1.AbstractC0161w;
import g5.C0764g;
import o5.s;

/* loaded from: classes.dex */
public final class e extends AbstractC0161w {

    /* renamed from: d, reason: collision with root package name */
    public final s f12350d;

    public e(d dVar, C0764g c0764g, s sVar) {
        super(1, dVar, c0764g);
        this.f12350d = sVar;
    }

    @Override // N1.AbstractC0161w
    public final AbstractC0161w p(o5.c cVar) {
        C0764g c0764g = (C0764g) this.f4691c;
        boolean isEmpty = c0764g.isEmpty();
        s sVar = this.f12350d;
        d dVar = (d) this.f4690b;
        return isEmpty ? new e(dVar, C0764g.f12192d, sVar.r(cVar)) : new e(dVar, c0764g.C(), sVar);
    }

    public final String toString() {
        return String.format("Overwrite { path=%s, source=%s, snapshot=%s }", (C0764g) this.f4691c, (d) this.f4690b, this.f12350d);
    }
}
