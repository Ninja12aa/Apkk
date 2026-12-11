package C0;

import X2.AbstractC0362z2;

/* loaded from: classes.dex */
public final class F0 implements I4.i {

    /* renamed from: S, reason: collision with root package name */
    public final F0 f515S;

    /* renamed from: T, reason: collision with root package name */
    public final T f516T;

    public F0(F0 f02, T instance) {
        kotlin.jvm.internal.l.f(instance, "instance");
        this.f515S = f02;
        this.f516T = instance;
    }

    public final void b(T t3) {
        if (this.f516T == t3) {
            throw new IllegalStateException("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
        }
        F0 f02 = this.f515S;
        if (f02 != null) {
            f02.b(t3);
        }
    }

    @Override // I4.k
    public final I4.i f(I4.j jVar) {
        return AbstractC0362z2.a(this, jVar);
    }

    @Override // I4.i
    public final I4.j getKey() {
        return E0.f511S;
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
}
