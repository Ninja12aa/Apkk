package Jd;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import p174kotlin.collections.CollectionsKt;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;

/* JADX INFO: loaded from: classes3.dex */
public class P implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W f3932a;

    public P(W w10) {
        this.f3932a = w10;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        p174kotlin.reflect.jvm.internal.impl.name.f name = (p174kotlin.reflect.jvm.internal.impl.name.f) obj;
        p174kotlin.reflect.j<Object>[] jVarArr = W.f3938m;
        Intrinsics.checkNotNullParameter(name, "name");
        W w10 = this.f3932a;
        LinkedHashSet linkedHashSet = new LinkedHashSet((Collection) ((LockBasedStorageManager.k) w10.f3943f).invoke(name));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : linkedHashSet) {
            String strA = p174kotlin.reflect.jvm.internal.impl.load.kotlin.C.a((p174kotlin.reflect.jvm.internal.impl.descriptors.g) obj2, 2);
            Object arrayList = linkedHashMap.get(strA);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(strA, arrayList);
            }
            ((List) arrayList).add(obj2);
        }
        for (List list : linkedHashMap.values()) {
            if (list.size() != 1) {
                List list2 = list;
                Collection collectionA = Td.w.a(list2, V.f3937a);
                linkedHashSet.removeAll(list2);
                linkedHashSet.addAll(collectionA);
            }
        }
        w10.m(linkedHashSet, name);
        Id.k kVar = w10.f3939b;
        return CollectionsKt.i0(kVar.f3236a.f3219r.c(kVar, linkedHashSet));
    }
}
