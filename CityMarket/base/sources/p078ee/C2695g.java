package p078ee;

import Td.C1234a;
import Td.C1235b;
import Zd.l;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import p046ce.C1514m;
import p046ce.C1516o;
import p046ce.K;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import p394yd.C;
import p394yd.InterfaceC3364b;
import p394yd.InterfaceC3369g;

/* JADX INFO: renamed from: ee.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2695g implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f27051a;

    public C2695g(n nVar) {
        this.f27051a = nVar;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i10 = n.f27058z;
        n sealedClass = this.f27051a;
        sealedClass.getClass();
        Modality modality = Modality.SEALED;
        if (sealedClass.f27063j != modality) {
            return EmptyList.f31207a;
        }
        List<Integer> list = sealedClass.f27059f.f31916u;
        Intrinsics.c(list);
        if (list.isEmpty()) {
            C1235b.f8209a.getClass();
            Intrinsics.checkNotNullParameter(sealedClass, "sealedClass");
            if (sealedClass.l() != modality) {
                return EmptyList.f31207a;
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            InterfaceC3369g interfaceC3369gE = sealedClass.e();
            if (interfaceC3369gE instanceof C) {
                C1235b.a(sealedClass, linkedHashSet, ((C) interfaceC3369gE).s(), false);
            }
            l lVarY0 = sealedClass.y0();
            Intrinsics.checkNotNullExpressionValue(lVarY0, "getUnsubstitutedInnerClassesScope(...)");
            C1235b.a(sealedClass, linkedHashSet, lVarY0, true);
            return CollectionsKt.e0(linkedHashSet, new C1234a());
        }
        ArrayList arrayList = new ArrayList();
        for (Integer num : list) {
            C1516o c1516o = sealedClass.f27066m;
            C1514m c1514m = c1516o.f16823a;
            Intrinsics.c(num);
            InterfaceC3364b interfaceC3364bB = c1514m.b(K.a(c1516o.f16824b, num.intValue()));
            if (interfaceC3364bB != null) {
                arrayList.add(interfaceC3364bB);
            }
        }
        return arrayList;
    }
}
