package p078ee;

import Qd.b;
import androidx.camera.camera2.pipe.internal.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p046ce.C1516o;
import p046ce.J;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.p;
import p174kotlin.collections.q;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.metadata.a;

/* JADX INFO: renamed from: ee.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2693e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f27049a;

    public C2693e(n nVar) {
        this.f27049a = nVar;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        n nVar = this.f27049a;
        List<a> list = nVar.f27059f.f31911p;
        Intrinsics.checkNotNullExpressionValue(list, "getConstructorList(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (j.s(b.f6389n, ((a) obj).f32095d, "get(...)")) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(q.m(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            C1516o c1516o = nVar.f27066m;
            if (!zHasNext) {
                return CollectionsKt.V(c1516o.f16823a.f16815n.d(nVar), CollectionsKt.V(p.h(nVar.R()), arrayList2));
            }
            a aVar = (a) it.next();
            J j10 = c1516o.f16831i;
            Intrinsics.c(aVar);
            arrayList2.add(j10.d(aVar, false));
        }
    }
}
