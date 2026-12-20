package p078ee;

import Zd.o;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import p046ce.C1516o;
import p046ce.K;
import p174kotlin.collections.O;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.descriptors.g;
import p174kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$Class;
import p174kotlin.reflect.jvm.internal.impl.metadata.d;
import p174kotlin.reflect.jvm.internal.impl.types.P;
import p394yd.InterfaceC3369g;
import p394yd.M;

/* JADX INFO: loaded from: classes3.dex */
public class q implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n.c f27093a;

    public q(n.c cVar) {
        this.f27093a = cVar;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        C1516o c1516o;
        n.c cVar = this.f27093a;
        cVar.getClass();
        HashSet hashSet = new HashSet();
        n nVar = n.this;
        Iterator<P> it = nVar.f27068o.n().iterator();
        while (it.hasNext()) {
            for (InterfaceC3369g interfaceC3369g : o.a.a(it.next().s(), null, 3)) {
                if ((interfaceC3369g instanceof g) || (interfaceC3369g instanceof M)) {
                    hashSet.add(((CallableMemberDescriptor) interfaceC3369g).getName());
                }
            }
        }
        ProtoBuf$Class protoBuf$Class = nVar.f27059f;
        List<d> list = protoBuf$Class.f31912q;
        Intrinsics.checkNotNullExpressionValue(list, "getFunctionList(...)");
        Iterator<T> it2 = list.iterator();
        while (true) {
            boolean zHasNext = it2.hasNext();
            c1516o = nVar.f27066m;
            if (!zHasNext) {
                break;
            }
            hashSet.add(K.b(c1516o.f16824b, ((d) it2.next()).f32127f));
        }
        List<p174kotlin.reflect.jvm.internal.impl.metadata.g> list2 = protoBuf$Class.f31913r;
        Intrinsics.checkNotNullExpressionValue(list2, "getPropertyList(...)");
        Iterator<T> it3 = list2.iterator();
        while (it3.hasNext()) {
            hashSet.add(K.b(c1516o.f16824b, ((p174kotlin.reflect.jvm.internal.impl.metadata.g) it3.next()).f32195f));
        }
        return O.f(hashSet, hashSet);
    }
}
