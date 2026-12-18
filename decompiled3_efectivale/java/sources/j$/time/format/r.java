package j$.time.format;

import j$.util.stream.y6;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final Map f12243a;

    public void b(y6 y6Var) {
        ((EnumMap) this.f12243a).put((EnumMap) y6Var, (y6) 1);
    }

    public r(int i6, Map map) {
        switch (i6) {
            case 1:
                this.f12243a = map;
                return;
            default:
                this.f12243a = map;
                HashMap hashMap = new HashMap();
                ArrayList arrayList = new ArrayList();
                for (Map.Entry entry : map.entrySet()) {
                    HashMap hashMap2 = new HashMap();
                    for (Map.Entry entry2 : ((Map) entry.getValue()).entrySet()) {
                        String str = (String) entry2.getValue();
                        String str2 = (String) entry2.getValue();
                        Long l6 = (Long) entry2.getKey();
                        q qVar = b.f12205b;
                        hashMap2.put(str, new AbstractMap.SimpleImmutableEntry(str2, l6));
                    }
                    ArrayList arrayList2 = new ArrayList(hashMap2.values());
                    Collections.sort(arrayList2, b.f12205b);
                    hashMap.put((v) entry.getKey(), arrayList2);
                    arrayList.addAll(arrayList2);
                    hashMap.put(null, arrayList);
                }
                Collections.sort(arrayList, b.f12205b);
                return;
        }
    }

    public String a(long j6, v vVar) {
        Map map = (Map) this.f12243a.get(vVar);
        if (map != null) {
            return (String) map.get(Long.valueOf(j6));
        }
        return null;
    }
}
