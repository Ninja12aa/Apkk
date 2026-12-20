package p261q7;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: CycleDetector.java */
/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: compiled from: CycleDetector.java */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p261q7.a<?> f35236a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final HashSet f35237b = new HashSet();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final HashSet f35238c = new HashSet();

        public b(p261q7.a<?> aVar) {
            this.f35236a = aVar;
        }
    }

    /* JADX INFO: compiled from: CycleDetector.java */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final s<?> f35239a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f35240b;

        private c(s<?> sVar, boolean z10) {
            this.f35239a = sVar;
            this.f35240b = z10;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return cVar.f35239a.equals(this.f35239a) && cVar.f35240b == this.f35240b;
        }

        public final int hashCode() {
            return ((this.f35239a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.f35240b).hashCode();
        }
    }

    public static void a(ArrayList arrayList) {
        HashMap map = new HashMap(arrayList.size());
        Iterator it = arrayList.iterator();
        while (true) {
            int i10 = 0;
            if (!it.hasNext()) {
                Iterator it2 = map.values().iterator();
                while (it2.hasNext()) {
                    for (b bVar : (Set) it2.next()) {
                        for (i iVar : bVar.f35236a.f35207c) {
                            if (iVar.f35243c == 0) {
                                Set<b> set = (Set) map.get(new c(iVar.f35241a, iVar.f35242b == 2));
                                if (set != null) {
                                    for (b bVar2 : set) {
                                        bVar.f35237b.add(bVar2);
                                        bVar2.f35238c.add(bVar);
                                    }
                                }
                            }
                        }
                    }
                }
                HashSet<b> hashSet = new HashSet();
                Iterator it3 = map.values().iterator();
                while (it3.hasNext()) {
                    hashSet.addAll((Set) it3.next());
                }
                HashSet hashSet2 = new HashSet();
                for (b bVar3 : hashSet) {
                    if (bVar3.f35238c.isEmpty()) {
                        hashSet2.add(bVar3);
                    }
                }
                while (!hashSet2.isEmpty()) {
                    b bVar4 = (b) hashSet2.iterator().next();
                    hashSet2.remove(bVar4);
                    i10++;
                    for (b bVar5 : bVar4.f35237b) {
                        bVar5.f35238c.remove(bVar4);
                        if (bVar5.f35238c.isEmpty()) {
                            hashSet2.add(bVar5);
                        }
                    }
                }
                if (i10 == arrayList.size()) {
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                for (b bVar6 : hashSet) {
                    if (!bVar6.f35238c.isEmpty() && !bVar6.f35237b.isEmpty()) {
                        arrayList2.add(bVar6.f35236a);
                    }
                }
                throw new j(arrayList2);
            }
            p261q7.a aVar = (p261q7.a) it.next();
            b bVar7 = new b(aVar);
            Iterator it4 = aVar.f35206b.iterator();
            while (it4.hasNext()) {
                s sVar = (s) it4.next();
                c cVar = new c(sVar, !(aVar.f35209e == 0));
                if (!map.containsKey(cVar)) {
                    map.put(cVar, new HashSet());
                }
                Set set2 = (Set) map.get(cVar);
                if (!set2.isEmpty() && !cVar.f35240b) {
                    throw new IllegalArgumentException("Multiple components provide " + sVar + ".");
                }
                set2.add(bVar7);
            }
        }
    }
}
