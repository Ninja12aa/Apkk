package F0;

import F4.p;
import G4.m;
import G4.v;
import R4.q;
import X2.AbstractC0323t;
import X2.AbstractC0335v;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class j extends K4.h implements q {

    /* renamed from: S, reason: collision with root package name */
    public /* synthetic */ E0.f f1481S;

    /* renamed from: T, reason: collision with root package name */
    public /* synthetic */ G0.g f1482T;

    @Override // R4.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        j jVar = new j(3, (I4.f) obj3);
        jVar.f1481S = (E0.f) obj;
        jVar.f1482T = (G0.g) obj2;
        return jVar.invokeSuspend(p.f1660a);
    }

    @Override // K4.a
    public final Object invokeSuspend(Object obj) {
        J4.a aVar = J4.a.f2168S;
        AbstractC0323t.b(obj);
        E0.f fVar = this.f1481S;
        G0.g gVar = this.f1482T;
        Set keySet = gVar.a().keySet();
        ArrayList arrayList = new ArrayList(m.i(keySet, 10));
        Iterator it = keySet.iterator();
        while (it.hasNext()) {
            arrayList.add(((G0.e) it.next()).f1696a);
        }
        Map<String, ?> all = fVar.f1243a.getAll();
        kotlin.jvm.internal.l.e(all, "prefs.all");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, ?>> it2 = all.entrySet().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry<String, ?> next = it2.next();
            String key = next.getKey();
            LinkedHashSet linkedHashSet = fVar.f1244b;
            if (linkedHashSet != null ? linkedHashSet.contains(key) : true) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(v.c(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key2 = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Set) {
                value = G4.k.v((Iterable) value);
            }
            linkedHashMap2.put(key2, value);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            if (!arrayList.contains((String) entry2.getKey())) {
                linkedHashMap3.put(entry2.getKey(), entry2.getValue());
            }
        }
        G0.b bVar = new G0.b(v.i(gVar.a()), false);
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            String name = (String) entry3.getKey();
            Object value2 = entry3.getValue();
            if (value2 instanceof Boolean) {
                bVar.f(AbstractC0335v.a(name), value2);
            } else if (value2 instanceof Float) {
                kotlin.jvm.internal.l.f(name, "name");
                bVar.f(new G0.e(name), value2);
            } else if (value2 instanceof Integer) {
                kotlin.jvm.internal.l.f(name, "name");
                bVar.f(new G0.e(name), value2);
            } else if (value2 instanceof Long) {
                bVar.f(AbstractC0335v.b(name), value2);
            } else if (value2 instanceof String) {
                bVar.f(AbstractC0335v.c(name), value2);
            } else if (value2 instanceof Set) {
                G0.e d4 = AbstractC0335v.d(name);
                kotlin.jvm.internal.l.d(value2, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
                bVar.f(d4, (Set) value2);
            }
        }
        return new G0.b(v.i(bVar.a()), true);
    }
}
