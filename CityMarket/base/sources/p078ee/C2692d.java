package p078ee;

import Qd.b;
import Td.h;
import java.util.Iterator;
import java.util.List;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.metadata.a;
import p394yd.T;

/* JADX INFO: renamed from: ee.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2692d implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f27048a;

    public C2692d(n nVar) {
        this.f27048a = nVar;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        Object next;
        n nVar = this.f27048a;
        if (nVar.f27065l.isSingleton()) {
            T.a aVar = T.f38018a;
            if (aVar == null) {
                h.a(21);
                throw null;
            }
            h.a aVar2 = new h.a(nVar, aVar, false);
            aVar2.S0(nVar.u());
            return aVar2;
        }
        List<a> list = nVar.f27059f.f31911p;
        Intrinsics.checkNotNullExpressionValue(list, "getConstructorList(...)");
        Iterator<T> it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (b.f6389n.c(((a) next).f32095d).booleanValue());
        a aVar3 = (a) next;
        if (aVar3 != null) {
            return nVar.f27066m.f16831i.d(aVar3, true);
        }
        return null;
    }
}
