package O2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import w3.C1870a;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: O2.u8, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0362u8 {
    public static void a(ArrayList arrayList) {
        boolean z3;
        boolean z4;
        HashMap hashMap = new HashMap(arrayList.size());
        Iterator it = arrayList.iterator();
        while (true) {
            int i6 = 0;
            if (it.hasNext()) {
                C1870a c1870a = (C1870a) it.next();
                w3.f fVar = new w3.f(c1870a);
                for (w3.r rVar : c1870a.f13945b) {
                    if (c1870a.f13948e == 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    w3.g gVar = new w3.g(rVar, !z4);
                    if (!hashMap.containsKey(gVar)) {
                        hashMap.put(gVar, new HashSet());
                    }
                    Set set = (Set) hashMap.get(gVar);
                    if (!set.isEmpty() && z4) {
                        throw new IllegalArgumentException("Multiple components provide " + rVar + ".");
                    }
                    set.add(fVar);
                }
            } else {
                Iterator it2 = hashMap.values().iterator();
                while (it2.hasNext()) {
                    for (w3.f fVar2 : (Set) it2.next()) {
                        for (w3.h hVar : fVar2.f13960a.f13946c) {
                            if (hVar.f13967c == 0) {
                                w3.r rVar2 = hVar.f13965a;
                                if (hVar.f13966b == 2) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                Set<w3.f> set2 = (Set) hashMap.get(new w3.g(rVar2, z3));
                                if (set2 != null) {
                                    for (w3.f fVar3 : set2) {
                                        fVar2.f13961b.add(fVar3);
                                        fVar3.f13962c.add(fVar2);
                                    }
                                }
                            }
                        }
                    }
                }
                HashSet hashSet = new HashSet();
                Iterator it3 = hashMap.values().iterator();
                while (it3.hasNext()) {
                    hashSet.addAll((Set) it3.next());
                }
                HashSet hashSet2 = new HashSet();
                Iterator it4 = hashSet.iterator();
                while (it4.hasNext()) {
                    w3.f fVar4 = (w3.f) it4.next();
                    if (fVar4.f13962c.isEmpty()) {
                        hashSet2.add(fVar4);
                    }
                }
                while (!hashSet2.isEmpty()) {
                    w3.f fVar5 = (w3.f) hashSet2.iterator().next();
                    hashSet2.remove(fVar5);
                    i6++;
                    Iterator it5 = fVar5.f13961b.iterator();
                    while (it5.hasNext()) {
                        w3.f fVar6 = (w3.f) it5.next();
                        fVar6.f13962c.remove(fVar5);
                        if (fVar6.f13962c.isEmpty()) {
                            hashSet2.add(fVar6);
                        }
                    }
                }
                if (i6 == arrayList.size()) {
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it6 = hashSet.iterator();
                while (it6.hasNext()) {
                    w3.f fVar7 = (w3.f) it6.next();
                    if (!fVar7.f13962c.isEmpty() && !fVar7.f13961b.isEmpty()) {
                        arrayList2.add(fVar7.f13960a);
                    }
                }
                throw new RuntimeException("Dependency cycle detected: " + Arrays.toString(arrayList2.toArray()));
            }
        }
    }
}
