package p046ce;

import Qd.a;
import Qd.c;
import Qd.g;
import Qd.h;
import java.util.Iterator;
import p078ee.n;
import p078ee.y;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import p174kotlin.reflect.jvm.internal.impl.metadata.j;
import p174kotlin.reflect.jvm.internal.impl.metadata.l;
import p174kotlin.reflect.jvm.internal.impl.name.b;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p394yd.C;
import p394yd.H;
import p394yd.InterfaceC3364b;

/* JADX INFO: renamed from: ce.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C1511j implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1512k f16792a;

    public C1511j(C1512k c1512k) {
        this.f16792a = c1512k;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object next;
        C1516o c1516oA;
        AbstractC1518q abstractC1518q;
        f name;
        C1512k.a key = (C1512k.a) obj;
        C1512k.b bVar = C1512k.f16793c;
        Intrinsics.checkNotNullParameter(key, "key");
        C1512k c1512k = this.f16792a;
        c1512k.getClass();
        b bVar2 = key.f16797a;
        C1514m c1514m = c1512k.f16795a;
        Iterator<Ad.b> it = c1514m.f16812k.iterator();
        while (it.hasNext()) {
            InterfaceC3364b interfaceC3364bC = it.next().c(bVar2);
            if (interfaceC3364bC != null) {
                return interfaceC3364bC;
            }
        }
        if (C1512k.f16794d.contains(bVar2)) {
            return null;
        }
        C1509h c1509hA = key.f16798b;
        if (c1509hA == null && (c1509hA = c1514m.f16805d.a(bVar2)) == null) {
            return null;
        }
        b bVarE = bVar2.e();
        c cVar = c1509hA.f16788a;
        ProtoBuf$Class protoBuf$Class = c1509hA.f16789b;
        a aVar = c1509hA.f16790c;
        if (bVarE != null) {
            InterfaceC3364b interfaceC3364bA = c1512k.a(bVarE, null);
            n nVar = interfaceC3364bA instanceof n ? (n) interfaceC3364bA : null;
            if (nVar == null) {
                return null;
            }
            f name2 = bVar2.f();
            Intrinsics.checkNotNullParameter(name2, "name");
            if (!nVar.K0().m().contains(name2)) {
                return null;
            }
            c1516oA = nVar.f27066m;
        } else {
            Iterator it2 = H.c(c1514m.f16807f, bVar2.f32385a).iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                C c10 = (C) next;
                if (!(c10 instanceof AbstractC1518q)) {
                    break;
                }
                abstractC1518q = (AbstractC1518q) c10;
                name = bVar2.f();
                abstractC1518q.getClass();
                Intrinsics.checkNotNullParameter(name, "name");
            } while (!((y) ((AbstractC1520t) abstractC1518q).s()).m().contains(name));
            C c11 = (C) next;
            if (c11 == null) {
                return null;
            }
            j jVar = protoBuf$Class.f31892E;
            Intrinsics.checkNotNullExpressionValue(jVar, "getTypeTable(...)");
            g gVar = new g(jVar);
            h.a aVar2 = h.f6409b;
            l lVar = protoBuf$Class.f31894G;
            Intrinsics.checkNotNullExpressionValue(lVar, "getVersionRequirementTable(...)");
            aVar2.getClass();
            c1516oA = c1512k.f16795a.a(c11, cVar, gVar, h.a.a(lVar), aVar, null);
        }
        return new n(c1516oA, protoBuf$Class, cVar, aVar, c1509hA.f16791d);
    }
}
