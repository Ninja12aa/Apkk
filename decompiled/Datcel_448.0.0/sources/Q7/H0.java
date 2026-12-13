package Q7;

import z7.InterfaceC1575i;
import z7.InterfaceC1576j;

/* loaded from: classes.dex */
public final class H0 implements InterfaceC1575i, InterfaceC1576j {

    /* renamed from: a, reason: collision with root package name */
    public static final H0 f5526a = new H0();

    @Override // z7.k
    public final Object fold(Object obj, I7.p pVar) {
        return pVar.invoke(obj, this);
    }

    @Override // z7.k
    public final InterfaceC1575i get(InterfaceC1576j interfaceC1576j) {
        return E2.e.n(this, interfaceC1576j);
    }

    @Override // z7.k
    public final z7.k minusKey(InterfaceC1576j interfaceC1576j) {
        return E2.e.w(this, interfaceC1576j);
    }

    @Override // z7.k
    public final z7.k plus(z7.k kVar) {
        return E2.e.C(this, kVar);
    }

    @Override // z7.InterfaceC1575i
    public final InterfaceC1576j getKey() {
        return this;
    }
}
