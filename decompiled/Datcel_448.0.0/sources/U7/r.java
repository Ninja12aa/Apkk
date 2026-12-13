package U7;

import z7.InterfaceC1572f;

/* loaded from: classes.dex */
public final class r implements InterfaceC1572f, B7.d {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1572f f6880a;

    /* renamed from: b, reason: collision with root package name */
    public final z7.k f6881b;

    public r(InterfaceC1572f interfaceC1572f, z7.k kVar) {
        this.f6880a = interfaceC1572f;
        this.f6881b = kVar;
    }

    @Override // B7.d
    public final B7.d getCallerFrame() {
        InterfaceC1572f interfaceC1572f = this.f6880a;
        if (interfaceC1572f instanceof B7.d) {
            return (B7.d) interfaceC1572f;
        }
        return null;
    }

    @Override // z7.InterfaceC1572f
    public final z7.k getContext() {
        return this.f6881b;
    }

    @Override // z7.InterfaceC1572f
    public final void resumeWith(Object obj) {
        this.f6880a.resumeWith(obj);
    }
}
