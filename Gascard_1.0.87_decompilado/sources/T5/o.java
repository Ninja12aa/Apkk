package T5;

import x5.InterfaceC1904d;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* loaded from: classes.dex */
public final class o implements v5.e, InterfaceC1904d {

    /* renamed from: H, reason: collision with root package name */
    public final v5.e f4290H;

    /* renamed from: L, reason: collision with root package name */
    public final v5.j f4291L;

    public o(v5.e eVar, v5.j jVar) {
        this.f4290H = eVar;
        this.f4291L = jVar;
    }

    @Override // x5.InterfaceC1904d
    public final InterfaceC1904d d() {
        v5.e eVar = this.f4290H;
        if (eVar instanceof InterfaceC1904d) {
            return (InterfaceC1904d) eVar;
        }
        return null;
    }

    @Override // v5.e
    public final v5.j getContext() {
        return this.f4291L;
    }

    @Override // v5.e
    public final void resumeWith(Object obj) {
        this.f4290H.resumeWith(obj);
    }
}
