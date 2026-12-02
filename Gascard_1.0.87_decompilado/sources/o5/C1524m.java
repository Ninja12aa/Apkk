package o5;

import s5.C1686n;
import w5.EnumC1877a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: o5.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1524m implements S5.d {

    /* renamed from: H, reason: collision with root package name */
    public final /* synthetic */ int f12270H;

    /* renamed from: L, reason: collision with root package name */
    public final /* synthetic */ S5.d f12271L;

    /* renamed from: M, reason: collision with root package name */
    public final /* synthetic */ v0.c f12272M;

    public /* synthetic */ C1524m(S5.d dVar, v0.c cVar, int i6) {
        this.f12270H = i6;
        this.f12271L = dVar;
        this.f12272M = cVar;
    }

    @Override // S5.d
    public final Object k(S5.e eVar, v5.e eVar2) {
        switch (this.f12270H) {
            case 0:
                Object k6 = this.f12271L.k(new C1523l(eVar, this.f12272M, 0), eVar2);
                if (k6 != EnumC1877a.COROUTINE_SUSPENDED) {
                    return C1686n.f12852a;
                }
                return k6;
            case 1:
                Object k7 = this.f12271L.k(new C1523l(eVar, this.f12272M, 1), eVar2);
                if (k7 != EnumC1877a.COROUTINE_SUSPENDED) {
                    return C1686n.f12852a;
                }
                return k7;
            case 2:
                Object k8 = this.f12271L.k(new C1523l(eVar, this.f12272M, 2), eVar2);
                if (k8 != EnumC1877a.COROUTINE_SUSPENDED) {
                    return C1686n.f12852a;
                }
                return k8;
            default:
                Object k9 = this.f12271L.k(new C1523l(eVar, this.f12272M, 3), eVar2);
                if (k9 != EnumC1877a.COROUTINE_SUSPENDED) {
                    return C1686n.f12852a;
                }
                return k9;
        }
    }
}
