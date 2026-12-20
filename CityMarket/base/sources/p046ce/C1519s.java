package p046ce;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import p174kotlin.collections.q;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.reflect.jvm.internal.impl.name.b;

/* JADX INFO: renamed from: ce.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C1519s implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC1520t f16834a;

    public C1519s(AbstractC1520t abstractC1520t) {
        this.f16834a = abstractC1520t;
    }

    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        Set setKeySet = this.f16834a.f16838j.f16743d.keySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            b bVar = (b) obj;
            if (!bVar.g()) {
                C1512k.f16793c.getClass();
                if (!C1512k.f16794d.contains(bVar)) {
                    arrayList.add(obj);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(q.m(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((b) it.next()).f());
        }
        return arrayList2;
    }
}
