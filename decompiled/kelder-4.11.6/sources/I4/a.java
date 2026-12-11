package I4;

import R4.p;
import X2.AbstractC0362z2;

/* loaded from: classes.dex */
public abstract class a implements i {

    /* renamed from: S, reason: collision with root package name */
    public final j f2122S;

    public a(j jVar) {
        this.f2122S = jVar;
    }

    @Override // I4.k
    public /* bridge */ i f(j jVar) {
        return AbstractC0362z2.a(this, jVar);
    }

    @Override // I4.i
    public final j getKey() {
        return this.f2122S;
    }

    @Override // I4.k
    public final k m(k context) {
        kotlin.jvm.internal.l.f(context, "context");
        return context == l.f2130S ? this : (k) context.q(this, new c(1));
    }

    @Override // I4.k
    public /* bridge */ k p(j jVar) {
        return AbstractC0362z2.b(this, jVar);
    }

    @Override // I4.k
    public final Object q(Object obj, p pVar) {
        return pVar.invoke(obj, this);
    }
}
