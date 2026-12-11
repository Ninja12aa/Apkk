package c5;

import X2.AbstractC0362z2;

/* loaded from: classes.dex */
public final class o0 implements I4.i, I4.j {

    /* renamed from: S, reason: collision with root package name */
    public static final o0 f6629S = new o0();

    @Override // I4.k
    public final I4.i f(I4.j jVar) {
        return AbstractC0362z2.a(this, jVar);
    }

    @Override // I4.k
    public final I4.k m(I4.k context) {
        kotlin.jvm.internal.l.f(context, "context");
        return context == I4.l.f2130S ? this : (I4.k) context.q(this, new I4.c(1));
    }

    @Override // I4.k
    public final I4.k p(I4.j jVar) {
        return AbstractC0362z2.b(this, jVar);
    }

    @Override // I4.k
    public final Object q(Object obj, R4.p pVar) {
        return pVar.invoke(obj, this);
    }

    @Override // I4.i
    public final I4.j getKey() {
        return this;
    }
}
