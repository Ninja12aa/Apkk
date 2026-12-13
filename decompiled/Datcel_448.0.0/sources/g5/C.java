package g5;

import l5.C0980c;

/* loaded from: classes.dex */
public final class C extends AbstractC0763f {

    /* renamed from: d, reason: collision with root package name */
    public final l5.i f12136d;

    public C(l5.i iVar) {
        this.f12136d = iVar;
    }

    @Override // g5.AbstractC0763f
    public final AbstractC0763f a(l5.i iVar) {
        return new C(iVar);
    }

    @Override // g5.AbstractC0763f
    public final l5.d b(C0980c c0980c, l5.i iVar) {
        return null;
    }

    @Override // g5.AbstractC0763f
    public final l5.i e() {
        return this.f12136d;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C) && ((C) obj).f12136d.equals(this.f12136d);
    }

    @Override // g5.AbstractC0763f
    public final boolean f(AbstractC0763f abstractC0763f) {
        return abstractC0763f instanceof C;
    }

    @Override // g5.AbstractC0763f
    public final boolean g(int i9) {
        return false;
    }

    public final int hashCode() {
        return this.f12136d.hashCode();
    }

    @Override // g5.AbstractC0763f
    public final void c(b5.c cVar) {
    }

    @Override // g5.AbstractC0763f
    public final void d(l5.d dVar) {
    }
}
