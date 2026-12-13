package g5;

import b5.C0445b;
import l5.C0980c;

/* loaded from: classes.dex */
public final class J extends AbstractC0763f {

    /* renamed from: d, reason: collision with root package name */
    public final C0771n f12154d;

    /* renamed from: e, reason: collision with root package name */
    public final b5.r f12155e;

    /* renamed from: f, reason: collision with root package name */
    public final l5.i f12156f;

    public J(C0771n c0771n, b5.r rVar, l5.i iVar) {
        this.f12154d = c0771n;
        this.f12155e = rVar;
        this.f12156f = iVar;
    }

    @Override // g5.AbstractC0763f
    public final AbstractC0763f a(l5.i iVar) {
        return new J(this.f12154d, this.f12155e, iVar);
    }

    @Override // g5.AbstractC0763f
    public final l5.d b(C0980c c0980c, l5.i iVar) {
        return new l5.d(5, this, new C0445b(new b5.g(this.f12154d, iVar.f14189a), c0980c.f14168b), null);
    }

    @Override // g5.AbstractC0763f
    public final void c(b5.c cVar) {
        this.f12155e.f(cVar);
    }

    @Override // g5.AbstractC0763f
    public final void d(l5.d dVar) {
        if (this.f12189a.get()) {
            return;
        }
        this.f12155e.b(dVar.f14174c);
    }

    @Override // g5.AbstractC0763f
    public final l5.i e() {
        return this.f12156f;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof J)) {
            return false;
        }
        J j9 = (J) obj;
        return j9.f12155e.equals(this.f12155e) && j9.f12154d.equals(this.f12154d) && j9.f12156f.equals(this.f12156f);
    }

    @Override // g5.AbstractC0763f
    public final boolean f(AbstractC0763f abstractC0763f) {
        return (abstractC0763f instanceof J) && ((J) abstractC0763f).f12155e.equals(this.f12155e);
    }

    @Override // g5.AbstractC0763f
    public final boolean g(int i9) {
        return i9 == 5;
    }

    public final int hashCode() {
        return this.f12156f.hashCode() + ((this.f12154d.hashCode() + (this.f12155e.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "ValueEventRegistration";
    }
}
