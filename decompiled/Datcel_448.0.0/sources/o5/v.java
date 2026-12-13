package o5;

import g5.C0764g;
import j5.AbstractC0876n;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import r2.AbstractC1195i;

/* loaded from: classes.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final C0764g f14699a;

    /* renamed from: b, reason: collision with root package name */
    public final C0764g f14700b;

    /* renamed from: c, reason: collision with root package name */
    public final s f14701c;

    public v(e5.t tVar) {
        ArrayList arrayList = tVar.f11656a;
        this.f14699a = arrayList != null ? new C0764g(arrayList) : null;
        ArrayList arrayList2 = tVar.f11657b;
        this.f14700b = arrayList2 != null ? new C0764g(arrayList2) : null;
        this.f14701c = AbstractC1195i.a(tVar.f11658c, k.f14683e);
    }

    public final s a(C0764g c0764g, s sVar, s sVar2) {
        boolean z8 = true;
        C0764g c0764g2 = this.f14699a;
        int compareTo = c0764g2 == null ? 1 : c0764g.compareTo(c0764g2);
        C0764g c0764g3 = this.f14700b;
        int compareTo2 = c0764g3 == null ? -1 : c0764g.compareTo(c0764g3);
        boolean z9 = c0764g2 != null && c0764g.x(c0764g2);
        boolean z10 = c0764g3 != null && c0764g.x(c0764g3);
        if (compareTo > 0 && compareTo2 < 0 && !z10) {
            return sVar2;
        }
        if (compareTo > 0 && z10 && sVar2.o()) {
            return sVar2;
        }
        if (compareTo > 0 && compareTo2 == 0) {
            AbstractC0876n.c(z10);
            AbstractC0876n.c(!sVar2.o());
            return sVar.o() ? k.f14683e : sVar;
        }
        if (!z9 && !z10) {
            if (compareTo2 <= 0 && compareTo > 0) {
                z8 = false;
            }
            AbstractC0876n.c(z8);
            return sVar;
        }
        HashSet hashSet = new HashSet();
        Iterator it = sVar.iterator();
        while (it.hasNext()) {
            hashSet.add(((q) it.next()).f14694a);
        }
        Iterator it2 = sVar2.iterator();
        while (it2.hasNext()) {
            hashSet.add(((q) it2.next()).f14694a);
        }
        ArrayList arrayList = new ArrayList(hashSet.size() + 1);
        arrayList.addAll(hashSet);
        if (!sVar2.g().isEmpty() || !sVar.g().isEmpty()) {
            arrayList.add(c.f14662d);
        }
        Iterator it3 = arrayList.iterator();
        s sVar3 = sVar;
        while (it3.hasNext()) {
            c cVar = (c) it3.next();
            s r9 = sVar.r(cVar);
            s a2 = a(c0764g.v(cVar), sVar.r(cVar), sVar2.r(cVar));
            if (a2 != r9) {
                sVar3 = sVar3.l(cVar, a2);
            }
        }
        return sVar3;
    }

    public final String toString() {
        return "RangeMerge{optExclusiveStart=" + this.f14699a + ", optInclusiveEnd=" + this.f14700b + ", snap=" + this.f14701c + '}';
    }
}
