package u1;

import java.util.ArrayList;
import java.util.List;
import v1.c;

/* loaded from: classes.dex */
abstract class u {

    /* renamed from: a, reason: collision with root package name */
    static c.a f34431a = c.a.a("k");

    static List a(v1.c cVar, k1.i iVar, float f10, n0 n0Var, boolean z10) {
        ArrayList arrayList = new ArrayList();
        if (cVar.p() == c.b.STRING) {
            iVar.a("Lottie doesn't support expressions.");
            return arrayList;
        }
        cVar.c();
        while (cVar.f()) {
            if (cVar.u(f34431a) != 0) {
                cVar.w();
            } else if (cVar.p() == c.b.BEGIN_ARRAY) {
                cVar.b();
                if (cVar.p() == c.b.NUMBER) {
                    arrayList.add(t.c(cVar, iVar, f10, n0Var, false, z10));
                } else {
                    while (cVar.f()) {
                        arrayList.add(t.c(cVar, iVar, f10, n0Var, true, z10));
                    }
                }
                cVar.d();
            } else {
                arrayList.add(t.c(cVar, iVar, f10, n0Var, false, z10));
            }
        }
        cVar.e();
        b(arrayList);
        return arrayList;
    }

    public static void b(List list) {
        int i10;
        Object obj;
        int size = list.size();
        int i11 = 0;
        while (true) {
            i10 = size - 1;
            if (i11 >= i10) {
                break;
            }
            x1.a aVar = (x1.a) list.get(i11);
            i11++;
            x1.a aVar2 = (x1.a) list.get(i11);
            aVar.f35848h = Float.valueOf(aVar2.f35847g);
            if (aVar.f35843c == null && (obj = aVar2.f35842b) != null) {
                aVar.f35843c = obj;
                if (aVar instanceof n1.i) {
                    ((n1.i) aVar).j();
                }
            }
        }
        x1.a aVar3 = (x1.a) list.get(i10);
        if ((aVar3.f35842b == null || aVar3.f35843c == null) && list.size() > 1) {
            list.remove(aVar3);
        }
    }
}
