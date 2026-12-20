package p174kotlin.reflect.jvm.internal;

import Td.i;
import Wd.e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.j;
import p174kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import p174kotlin.reflect.jvm.internal.impl.name.f;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p174kotlin.reflect.jvm.internal.impl.types.Y;
import p220ne.a;
import p378xd.p;
import p394yd.InterfaceC3364b;

/* JADX INFO: loaded from: classes3.dex */
public class U implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W.a f31364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final W f31365b;

    public U(W.a aVar, W w10) {
        this.f31364a = aVar;
        this.f31365b = w10;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        j<Object>[] jVarArr = W.a.f31375m;
        W.a aVar = this.f31364a;
        Collection<P> collectionN = aVar.a().k().n();
        Intrinsics.checkNotNullExpressionValue(collectionN, "getSupertypes(...)");
        ArrayList arrayList = new ArrayList(collectionN.size());
        for (P p10 : collectionN) {
            Intrinsics.c(p10);
            arrayList.add(new S0(p10, new K(p10, aVar, this.f31365b)));
        }
        InterfaceC3364b interfaceC3364bA = aVar.a();
        if (interfaceC3364bA == null) {
            p378xd.j.a(107);
            throw null;
        }
        f fVar = p378xd.j.f37423e;
        if (!p378xd.j.b(interfaceC3364bA, p.a.f37490b) && !p378xd.j.b(interfaceC3364bA, p.a.f37492c)) {
            if (arrayList.isEmpty()) {
                Y yE = e.e(aVar.a()).e();
                Intrinsics.checkNotNullExpressionValue(yE, "getAnyType(...)");
                arrayList.add(new S0(yE, L.f31337a));
            } else {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ClassKind classKindF = i.c(((S0) it.next()).f31356a).f();
                    Intrinsics.checkNotNullExpressionValue(classKindF, "getKind(...)");
                    if (classKindF == ClassKind.INTERFACE || classKindF == ClassKind.ANNOTATION_CLASS) {
                    }
                }
                Y yE2 = e.e(aVar.a()).e();
                Intrinsics.checkNotNullExpressionValue(yE2, "getAnyType(...)");
                arrayList.add(new S0(yE2, L.f31337a));
            }
        }
        return a.b(arrayList);
    }
}
