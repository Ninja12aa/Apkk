package j$.time.format;

import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
final class v {

    /* renamed from: a, reason: collision with root package name */
    private final Map f13149a;

    /* renamed from: b, reason: collision with root package name */
    private final HashMap f13150b;

    v(Map map) {
        Comparator comparator;
        Comparator comparator2;
        this.f13149a = map;
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            HashMap hashMap2 = new HashMap();
            for (Map.Entry entry2 : ((Map) entry.getValue()).entrySet()) {
                String str = (String) entry2.getValue();
                String str2 = (String) entry2.getValue();
                Long l = (Long) entry2.getKey();
                int i9 = b.f13099c;
                hashMap2.put(str, new AbstractMap.SimpleImmutableEntry(str2, l));
            }
            ArrayList arrayList2 = new ArrayList(hashMap2.values());
            comparator2 = b.f13098b;
            Collections.sort(arrayList2, comparator2);
            hashMap.put((A) entry.getKey(), arrayList2);
            arrayList.addAll(arrayList2);
            hashMap.put(null, arrayList);
        }
        comparator = b.f13098b;
        Collections.sort(arrayList, comparator);
        this.f13150b = hashMap;
    }

    final String a(long j9, A a2) {
        Map map = (Map) this.f13149a.get(a2);
        if (map != null) {
            return (String) map.get(Long.valueOf(j9));
        }
        return null;
    }

    final Iterator b(A a2) {
        List list = (List) this.f13150b.get(a2);
        if (list != null) {
            return list.iterator();
        }
        return null;
    }
}
