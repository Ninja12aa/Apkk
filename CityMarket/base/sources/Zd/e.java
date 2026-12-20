package Zd;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.collections.EmptyList;
import p174kotlin.jvm.functions.Function0;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import p174kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import p174kotlin.reflect.jvm.internal.impl.types.P;

/* JADX INFO: loaded from: classes3.dex */
public class e implements Function0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f10401a;

    public e(g gVar) {
        this.f10401a = gVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r8v4, types: [kotlin.collections.z] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.util.ArrayList] */
    @Override // p174kotlin.jvm.functions.Function0
    public final Object invoke() {
        ?? arrayList;
        p174kotlin.reflect.j<Object>[] jVarArr = g.f10404d;
        g gVar = this.f10401a;
        List<p174kotlin.reflect.jvm.internal.impl.descriptors.e> listH = gVar.h();
        List<p174kotlin.reflect.jvm.internal.impl.descriptors.e> list = listH;
        ArrayList arrayList2 = new ArrayList(3);
        Collection<P> collectionN = gVar.f10405b.k().n();
        Intrinsics.checkNotNullExpressionValue(collectionN, "getSupertypes(...)");
        ArrayList arrayList3 = new ArrayList();
        Iterator it = collectionN.iterator();
        while (it.hasNext()) {
            p174kotlin.collections.u.q(o.a.a(((P) it.next()).s(), null, 3), arrayList3);
        }
        ArrayList arrayList4 = new ArrayList();
        for (Object obj : arrayList3) {
            if (obj instanceof CallableMemberDescriptor) {
                arrayList4.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList4) {
            p174kotlin.reflect.jvm.internal.impl.name.f name = ((CallableMemberDescriptor) obj2).getName();
            Object arrayList5 = linkedHashMap.get(name);
            if (arrayList5 == null) {
                arrayList5 = new ArrayList();
                linkedHashMap.put(name, arrayList5);
            }
            ((List) arrayList5).add(obj2);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
            p174kotlin.reflect.jvm.internal.impl.name.f fVar = (p174kotlin.reflect.jvm.internal.impl.name.f) key;
            List list2 = (List) entry.getValue();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Object obj3 : list2) {
                Boolean boolValueOf = Boolean.valueOf(((CallableMemberDescriptor) obj3) instanceof p174kotlin.reflect.jvm.internal.impl.descriptors.e);
                Object arrayList6 = linkedHashMap2.get(boolValueOf);
                if (arrayList6 == null) {
                    arrayList6 = new ArrayList();
                    linkedHashMap2.put(boolValueOf, arrayList6);
                }
                ((List) arrayList6).add(obj3);
            }
            for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                boolean zBooleanValue = ((Boolean) entry2.getKey()).booleanValue();
                List list3 = (List) entry2.getValue();
                OverridingUtil overridingUtil = OverridingUtil.f32619f;
                List list4 = list3;
                if (zBooleanValue) {
                    arrayList = new ArrayList();
                    for (Object obj4 : listH) {
                        if (Intrinsics.a(((p174kotlin.reflect.jvm.internal.impl.descriptors.e) obj4).getName(), fVar)) {
                            arrayList.add(obj4);
                        }
                    }
                } else {
                    arrayList = EmptyList.f31207a;
                }
                overridingUtil.j(fVar, list4, (Collection) arrayList, gVar.f10405b, new f(arrayList2, gVar));
            }
        }
        return CollectionsKt.V(p220ne.a.b(arrayList2), list);
    }
}
