package U7;

import z7.InterfaceC1575i;
import z7.InterfaceC1576j;

/* loaded from: classes.dex */
public final class h implements z7.k {

    /* renamed from: a, reason: collision with root package name */
    public final Throwable f6865a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z7.k f6866b;

    public h(Throwable th, z7.k kVar) {
        this.f6865a = th;
        this.f6866b = kVar;
    }

    @Override // z7.k
    public final Object fold(Object obj, I7.p pVar) {
        return this.f6866b.fold(obj, pVar);
    }

    @Override // z7.k
    public final InterfaceC1575i get(InterfaceC1576j interfaceC1576j) {
        return this.f6866b.get(interfaceC1576j);
    }

    @Override // z7.k
    public final z7.k minusKey(InterfaceC1576j interfaceC1576j) {
        return this.f6866b.minusKey(interfaceC1576j);
    }

    @Override // z7.k
    public final z7.k plus(z7.k kVar) {
        return this.f6866b.plus(kVar);
    }
}
