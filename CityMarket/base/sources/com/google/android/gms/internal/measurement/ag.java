package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Iterator;
import java.util.TreeMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@24.0.0 */
/* JADX INFO: loaded from: classes.dex */
public final class ag {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TreeMap f17885a = new TreeMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TreeMap f17886b = new TreeMap();

    public final void a(P6 p10, B b10) {
        C1711j9 c1711j9 = new C1711j9(b10);
        TreeMap treeMap = this.f17885a;
        for (Integer num : treeMap.keySet()) {
            C1566b c1566bClone = b10.f17284b.clone();
            InterfaceC1858s4 interfaceC1858s4A = ((C1841r4) treeMap.get(num)).a(p10, Collections.singletonList(c1711j9));
            int iG = interfaceC1858s4A instanceof C1839r2 ? C1828q7.g(((C1839r2) interfaceC1858s4A).f18297a.doubleValue()) : -1;
            if (iG == 2 || iG == -1) {
                b10.f17284b = c1566bClone;
            }
        }
        TreeMap treeMap2 = this.f17886b;
        Iterator it = treeMap2.keySet().iterator();
        while (it.hasNext()) {
            InterfaceC1858s4 interfaceC1858s4A2 = ((C1841r4) treeMap2.get((Integer) it.next())).a(p10, Collections.singletonList(c1711j9));
            if (interfaceC1858s4A2 instanceof C1839r2) {
                C1828q7.g(((C1839r2) interfaceC1858s4A2).f18297a.doubleValue());
            }
        }
    }
}
