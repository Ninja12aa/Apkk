package z7;

import I7.p;

/* renamed from: z7.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1569c implements p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18069a;

    public /* synthetic */ C1569c(int i9) {
        this.f18069a = i9;
    }

    @Override // I7.p
    public final Object invoke(Object obj, Object obj2) {
        C1571e c1571e;
        switch (this.f18069a) {
            case 0:
                String acc = (String) obj;
                InterfaceC1575i element = (InterfaceC1575i) obj2;
                kotlin.jvm.internal.k.f(acc, "acc");
                kotlin.jvm.internal.k.f(element, "element");
                if (acc.length() == 0) {
                    return element.toString();
                }
                return acc + ", " + element;
            default:
                k acc2 = (k) obj;
                InterfaceC1575i element2 = (InterfaceC1575i) obj2;
                kotlin.jvm.internal.k.f(acc2, "acc");
                kotlin.jvm.internal.k.f(element2, "element");
                k minusKey = acc2.minusKey(element2.getKey());
                l lVar = l.f18074a;
                if (minusKey == lVar) {
                    return element2;
                }
                C1573g c1573g = C1573g.f18073a;
                InterfaceC1574h interfaceC1574h = (InterfaceC1574h) minusKey.get(c1573g);
                if (interfaceC1574h == null) {
                    c1571e = new C1571e(element2, minusKey);
                } else {
                    k minusKey2 = minusKey.minusKey(c1573g);
                    if (minusKey2 == lVar) {
                        return new C1571e(interfaceC1574h, element2);
                    }
                    c1571e = new C1571e(interfaceC1574h, new C1571e(element2, minusKey2));
                }
                return c1571e;
        }
    }
}
