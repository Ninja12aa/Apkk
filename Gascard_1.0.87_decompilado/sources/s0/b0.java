package s0;

import O2.AbstractC0273l8;
import P5.C0596p;
import kotlin.jvm.functions.Function2;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class b0 implements v5.h {

    /* renamed from: H, reason: collision with root package name */
    public final b0 f12669H;

    /* renamed from: L, reason: collision with root package name */
    public final D f12670L;

    public b0(b0 b0Var, D d6) {
        this.f12669H = b0Var;
        this.f12670L = d6;
    }

    @Override // v5.j
    public final Object E(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // v5.j
    public final v5.j H(v5.j jVar) {
        G5.i.f("context", jVar);
        if (jVar == v5.k.f13850H) {
            return this;
        }
        return (v5.j) jVar.E(this, new C0596p(9));
    }

    @Override // v5.j
    public final /* bridge */ v5.h c(v5.i iVar) {
        return AbstractC0273l8.a(this, iVar);
    }

    public final void d(D d6) {
        if (this.f12670L != d6) {
            b0 b0Var = this.f12669H;
            if (b0Var != null) {
                b0Var.d(d6);
                return;
            }
            return;
        }
        throw new IllegalStateException("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
    }

    @Override // v5.h
    public final v5.i getKey() {
        return a0.f12668H;
    }

    @Override // v5.j
    public final /* bridge */ v5.j t(v5.i iVar) {
        return AbstractC0273l8.b(this, iVar);
    }
}
