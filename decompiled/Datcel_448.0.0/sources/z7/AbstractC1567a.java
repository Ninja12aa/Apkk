package z7;

import I7.p;

/* renamed from: z7.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1567a implements InterfaceC1575i {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1576j f18066a;

    public AbstractC1567a(InterfaceC1576j interfaceC1576j) {
        this.f18066a = interfaceC1576j;
    }

    @Override // z7.k
    public final Object fold(Object obj, p pVar) {
        return pVar.invoke(obj, this);
    }

    @Override // z7.k
    public InterfaceC1575i get(InterfaceC1576j interfaceC1576j) {
        return E2.e.n(this, interfaceC1576j);
    }

    @Override // z7.InterfaceC1575i
    public final InterfaceC1576j getKey() {
        return this.f18066a;
    }

    @Override // z7.k
    public k minusKey(InterfaceC1576j interfaceC1576j) {
        return E2.e.w(this, interfaceC1576j);
    }

    @Override // z7.k
    public final k plus(k kVar) {
        return E2.e.C(this, kVar);
    }
}
