package g5;

import b5.C0445b;
import g7.C0773a;
import l5.C0980c;

/* renamed from: g5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0758a extends AbstractC0763f {

    /* renamed from: d, reason: collision with root package name */
    public final C0771n f12166d;

    /* renamed from: e, reason: collision with root package name */
    public final C0773a f12167e;

    /* renamed from: f, reason: collision with root package name */
    public final l5.i f12168f;

    public C0758a(C0771n c0771n, C0773a c0773a, l5.i iVar) {
        this.f12166d = c0771n;
        this.f12167e = c0773a;
        this.f12168f = iVar;
    }

    @Override // g5.AbstractC0763f
    public final AbstractC0763f a(l5.i iVar) {
        return new C0758a(this.f12166d, this.f12167e, iVar);
    }

    @Override // g5.AbstractC0763f
    public final l5.d b(C0980c c0980c, l5.i iVar) {
        C0445b c0445b = new C0445b(new b5.g(this.f12166d, iVar.f14189a.v(c0980c.f14170d)), c0980c.f14168b);
        o5.c cVar = c0980c.f14171e;
        return new l5.d(c0980c.f14167a, this, c0445b, cVar != null ? cVar.f14664a : null);
    }

    @Override // g5.AbstractC0763f
    public final void c(b5.c cVar) {
        C0773a c0773a = this.f12167e;
        c0773a.getClass();
        g7.e a2 = g7.e.a(cVar);
        ((Z6.h) c0773a.f2062a).a(a2.f12303a, a2.f12304b, a2.f12305c);
    }

    @Override // g5.AbstractC0763f
    public final void d(l5.d dVar) {
        if (this.f12189a.get()) {
            return;
        }
        int d4 = B.j.d(dVar.f14172a);
        C0445b c0445b = dVar.f14174c;
        C0773a c0773a = this.f12167e;
        if (d4 == 0) {
            c0773a.p("childRemoved", c0445b, null);
            return;
        }
        String str = dVar.f14175d;
        if (d4 == 1) {
            c0773a.p("childAdded", c0445b, str);
        } else if (d4 == 2) {
            c0773a.p("childMoved", c0445b, str);
        } else {
            if (d4 != 3) {
                return;
            }
            c0773a.p("childChanged", c0445b, str);
        }
    }

    @Override // g5.AbstractC0763f
    public final l5.i e() {
        return this.f12168f;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0758a)) {
            return false;
        }
        C0758a c0758a = (C0758a) obj;
        return c0758a.f12167e.equals(this.f12167e) && c0758a.f12166d.equals(this.f12166d) && c0758a.f12168f.equals(this.f12168f);
    }

    @Override // g5.AbstractC0763f
    public final boolean f(AbstractC0763f abstractC0763f) {
        return (abstractC0763f instanceof C0758a) && ((C0758a) abstractC0763f).f12167e.equals(this.f12167e);
    }

    @Override // g5.AbstractC0763f
    public final boolean g(int i9) {
        return i9 != 5;
    }

    public final int hashCode() {
        return this.f12168f.hashCode() + ((this.f12166d.hashCode() + (this.f12167e.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "ChildEventRegistration";
    }
}
