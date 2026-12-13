package h5;

import N1.AbstractC0161w;
import g5.C0764g;
import j5.AbstractC0876n;
import j5.C0869g;

/* renamed from: h5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0783a extends AbstractC0161w {

    /* renamed from: d, reason: collision with root package name */
    public final boolean f12342d;

    /* renamed from: e, reason: collision with root package name */
    public final C0869g f12343e;

    public C0783a(C0764g c0764g, C0869g c0869g, boolean z8) {
        super(3, d.f12345d, c0764g);
        this.f12343e = c0869g;
        this.f12342d = z8;
    }

    @Override // N1.AbstractC0161w
    public final AbstractC0161w p(o5.c cVar) {
        C0764g c0764g = (C0764g) this.f4691c;
        boolean isEmpty = c0764g.isEmpty();
        boolean z8 = this.f12342d;
        C0869g c0869g = this.f12343e;
        if (!isEmpty) {
            AbstractC0876n.b("operationForChild called for unrelated child.", c0764g.z().equals(cVar));
            return new C0783a(c0764g.C(), c0869g, z8);
        }
        if (c0869g.f13393a != null) {
            AbstractC0876n.b("affectedTree should not have overlapping affected paths.", c0869g.f13394b.isEmpty());
            return this;
        }
        return new C0783a(C0764g.f12192d, c0869g.D(new C0764g(cVar)), z8);
    }

    public final String toString() {
        return "AckUserWrite { path=" + ((C0764g) this.f4691c) + ", revert=" + this.f12342d + ", affectedTree=" + this.f12343e + " }";
    }
}
