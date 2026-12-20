package p174kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import p174kotlin.jvm.functions.Function1;
import p174kotlin.jvm.internal.Intrinsics;
import p174kotlin.reflect.jvm.internal.impl.name.c;
import p174kotlin.reflect.jvm.internal.impl.name.e;

/* JADX INFO: loaded from: classes3.dex */
public class I implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J f31629a;

    public I(J j10) {
        this.f31629a = j10;
    }

    @Override // p174kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object next;
        c cVar = (c) obj;
        Intrinsics.c(cVar);
        Map<c, T> values = this.f31629a.f31630b;
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        Intrinsics.checkNotNullParameter(values, "values");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = values.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            c packageName = (c) entry.getKey();
            if (!Intrinsics.a(cVar, packageName)) {
                Intrinsics.checkNotNullParameter(cVar, "<this>");
                Intrinsics.checkNotNullParameter(packageName, "packageName");
                Intrinsics.checkNotNullParameter(cVar, "<this>");
                if (Intrinsics.a(cVar.f32390a.c() ? null : cVar.b(), packageName)) {
                }
            }
            linkedHashMap.put(entry.getKey(), entry.getValue());
        }
        if (linkedHashMap.isEmpty()) {
            linkedHashMap = null;
        }
        if (linkedHashMap == null) {
            return null;
        }
        Iterator it2 = linkedHashMap.entrySet().iterator();
        if (it2.hasNext()) {
            next = it2.next();
            if (it2.hasNext()) {
                int length = e.b((c) ((Map.Entry) next).getKey(), cVar).f32390a.f32394a.length();
                do {
                    Object next2 = it2.next();
                    int length2 = e.b((c) ((Map.Entry) next2).getKey(), cVar).f32390a.f32394a.length();
                    if (length > length2) {
                        next = next2;
                        length = length2;
                    }
                } while (it2.hasNext());
            }
        } else {
            next = null;
        }
        Map.Entry entry2 = (Map.Entry) next;
        if (entry2 != null) {
            return entry2.getValue();
        }
        return null;
    }
}
