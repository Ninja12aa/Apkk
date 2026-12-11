package I4;

import R4.p;
import c5.j0;
import h5.w;

/* loaded from: classes.dex */
public final /* synthetic */ class c implements p {

    /* renamed from: S, reason: collision with root package name */
    public final /* synthetic */ int f2125S;

    public /* synthetic */ c(int i5) {
        this.f2125S = i5;
    }

    @Override // R4.p
    public final Object invoke(Object obj, Object obj2) {
        e eVar;
        switch (this.f2125S) {
            case 0:
                String acc = (String) obj;
                i element = (i) obj2;
                kotlin.jvm.internal.l.f(acc, "acc");
                kotlin.jvm.internal.l.f(element, "element");
                if (acc.length() == 0) {
                    return element.toString();
                }
                return acc + ", " + element;
            case 1:
                k acc2 = (k) obj;
                i element2 = (i) obj2;
                kotlin.jvm.internal.l.f(acc2, "acc");
                kotlin.jvm.internal.l.f(element2, "element");
                k p6 = acc2.p(element2.getKey());
                l lVar = l.f2130S;
                if (p6 == lVar) {
                    return element2;
                }
                g gVar = g.f2129S;
                h hVar = (h) p6.f(gVar);
                if (hVar == null) {
                    eVar = new e(p6, element2);
                } else {
                    k p7 = p6.p(gVar);
                    if (p7 == lVar) {
                        return new e(element2, hVar);
                    }
                    eVar = new e(new e(p7, element2), hVar);
                }
                return eVar;
            case 2:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return bool;
            case 3:
                return ((k) obj).m((i) obj2);
            case 4:
                return ((k) obj).m((i) obj2);
            case 5:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 6:
                i iVar = (i) obj2;
                if (!(iVar instanceof j0)) {
                    return obj;
                }
                Integer num = obj instanceof Integer ? (Integer) obj : null;
                int intValue = num != null ? num.intValue() : 1;
                return intValue == 0 ? iVar : Integer.valueOf(intValue + 1);
            case 7:
                j0 j0Var = (j0) obj;
                i iVar2 = (i) obj2;
                if (j0Var != null) {
                    return j0Var;
                }
                if (iVar2 instanceof j0) {
                    return (j0) iVar2;
                }
                return null;
            default:
                return (w) obj;
        }
    }
}
