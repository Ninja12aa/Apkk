package c0;

import z7.InterfaceC1575i;
import z7.InterfaceC1576j;

/* renamed from: c0.l0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0503l0 implements InterfaceC1575i {

    /* renamed from: a, reason: collision with root package name */
    public final C0503l0 f9663a;

    /* renamed from: b, reason: collision with root package name */
    public final C0468N f9664b;

    public C0503l0(C0503l0 c0503l0, C0468N instance) {
        kotlin.jvm.internal.k.f(instance, "instance");
        this.f9663a = c0503l0;
        this.f9664b = instance;
    }

    public final void a(C0468N c0468n) {
        if (this.f9664b == c0468n) {
            throw new IllegalStateException("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
        }
        C0503l0 c0503l0 = this.f9663a;
        if (c0503l0 != null) {
            c0503l0.a(c0468n);
        }
    }

    @Override // z7.k
    public final Object fold(Object obj, I7.p pVar) {
        return pVar.invoke(obj, this);
    }

    @Override // z7.k
    public final InterfaceC1575i get(InterfaceC1576j interfaceC1576j) {
        return E2.e.n(this, interfaceC1576j);
    }

    @Override // z7.InterfaceC1575i
    public final InterfaceC1576j getKey() {
        return C0501k0.f9653a;
    }

    @Override // z7.k
    public final z7.k minusKey(InterfaceC1576j interfaceC1576j) {
        return E2.e.w(this, interfaceC1576j);
    }

    @Override // z7.k
    public final z7.k plus(z7.k kVar) {
        return E2.e.C(this, kVar);
    }
}
