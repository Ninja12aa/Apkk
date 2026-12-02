package com.google.firebase.components;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
/* loaded from: classes.dex */
abstract class m {

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        private final d f10339a;

        /* renamed from: b, reason: collision with root package name */
        private final Set f10340b = new HashSet();

        /* renamed from: c, reason: collision with root package name */
        private final Set f10341c = new HashSet();

        b(d dVar) {
            this.f10339a = dVar;
        }

        void a(b bVar) {
            this.f10340b.add(bVar);
        }

        void b(b bVar) {
            this.f10341c.add(bVar);
        }

        d c() {
            return this.f10339a;
        }

        Set d() {
            return this.f10340b;
        }

        boolean e() {
            return this.f10340b.isEmpty();
        }

        boolean f() {
            return this.f10341c.isEmpty();
        }

        void g(b bVar) {
            this.f10341c.remove(bVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: r8-map-id-5f45c9cc2298d36c5e76c92b7044e15b0857049cfd29c65d3815ec26a73b161a */
    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: a, reason: collision with root package name */
        private final Class f10342a;

        /* renamed from: b, reason: collision with root package name */
        private final boolean f10343b;

        public boolean equals(Object obj) {
            if (obj instanceof c) {
                c cVar = (c) obj;
                if (cVar.f10342a.equals(this.f10342a) && cVar.f10343b == this.f10343b) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((this.f10342a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.f10343b).hashCode();
        }

        private c(Class cls, boolean z6) {
            this.f10342a = cls;
            this.f10343b = z6;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(List list) {
        Set<b> c7 = c(list);
        Set b7 = b(c7);
        int i6 = 0;
        while (!b7.isEmpty()) {
            b bVar = (b) b7.iterator().next();
            b7.remove(bVar);
            i6++;
            for (b bVar2 : bVar.d()) {
                bVar2.g(bVar);
                if (bVar2.f()) {
                    b7.add(bVar2);
                }
            }
        }
        if (i6 == list.size()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (b bVar3 : c7) {
            if (!bVar3.f() && !bVar3.e()) {
                arrayList.add(bVar3.c());
            }
        }
        throw new o(arrayList);
    }

    private static Set b(Set set) {
        HashSet hashSet = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (bVar.f()) {
                hashSet.add(bVar);
            }
        }
        return hashSet;
    }

    private static Set c(List list) {
        Set<b> set;
        HashMap hashMap = new HashMap(list.size());
        Iterator it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                d dVar = (d) it.next();
                b bVar = new b(dVar);
                for (Class cls : dVar.h()) {
                    c cVar = new c(cls, !dVar.n());
                    if (!hashMap.containsKey(cVar)) {
                        hashMap.put(cVar, new HashSet());
                    }
                    Set set2 = (Set) hashMap.get(cVar);
                    if (!set2.isEmpty() && !cVar.f10343b) {
                        throw new IllegalArgumentException(String.format("Multiple components provide %s.", cls));
                    }
                    set2.add(bVar);
                }
            } else {
                Iterator it2 = hashMap.values().iterator();
                while (it2.hasNext()) {
                    for (b bVar2 : (Set) it2.next()) {
                        for (n nVar : bVar2.c().e()) {
                            if (nVar.e() && (set = (Set) hashMap.get(new c(nVar.c(), nVar.g()))) != null) {
                                for (b bVar3 : set) {
                                    bVar2.a(bVar3);
                                    bVar3.b(bVar2);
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
                return hashSet;
            }
        }
    }
}
