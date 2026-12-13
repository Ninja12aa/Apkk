package g5;

import N1.AbstractC0161w;
import h5.C0783a;
import j5.AbstractC0876n;
import j5.C0869g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import l5.C0978a;
import l5.C0980c;
import m5.InterfaceC0993b;

/* loaded from: classes.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f12253a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final i5.b f12254b;

    public t(i5.b bVar) {
        this.f12254b = bVar;
    }

    public final ArrayList a(AbstractC0161w abstractC0161w, b5.m mVar, o5.s sVar) {
        l5.h hVar = ((h5.d) abstractC0161w.f4690b).f12348b;
        HashMap hashMap = this.f12253a;
        if (hVar != null) {
            l5.j jVar = (l5.j) hashMap.get(hVar);
            AbstractC0876n.c(jVar != null);
            return b(jVar, abstractC0161w, mVar, sVar);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.addAll(b((l5.j) ((Map.Entry) it.next()).getValue(), abstractC0161w, mVar, sVar));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x0221  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList b(l5.j jVar, AbstractC0161w abstractC0161w, b5.m mVar, o5.s sVar) {
        l5.g gVar;
        l5.g b9;
        l5.g gVar2;
        C0764g c0764g;
        P6.c cVar;
        P6.c cVar2;
        boolean z8;
        P6.c cVar3;
        o5.m b10;
        l5.g z9;
        C0764g c0764g2;
        o5.s a2;
        jVar.getClass();
        int i9 = abstractC0161w.f4689a;
        if (i9 == 2 && ((h5.d) abstractC0161w.f4690b).f12348b != null) {
            AbstractC0876n.b("We should always have a full cache before handling merges", jVar.f14193c.k() != null);
            AbstractC0876n.b("Missing event cache, even though we have a server cache", jVar.f14193c.j() != null);
        }
        l5.g gVar3 = jVar.f14193c;
        l5.k kVar = jVar.f14192b;
        kVar.getClass();
        P6.c cVar4 = new P6.c(2);
        int d4 = B.j.d(i9);
        if (d4 == 0) {
            gVar = gVar3;
            h5.e eVar = (h5.e) abstractC0161w;
            h5.d dVar = (h5.d) eVar.f4690b;
            int i10 = dVar.f12347a;
            if (i10 == 1) {
                b9 = kVar.c(gVar, (C0764g) eVar.f4691c, eVar.f12350d, mVar, sVar, cVar4);
            } else {
                AbstractC0876n.c(i10 == 2);
                b9 = kVar.b(gVar, (C0764g) eVar.f4691c, eVar.f12350d, mVar, sVar, dVar.f12349c || (((C0978a) gVar.f14179c).f14163c && !((C0764g) eVar.f4691c).isEmpty()), cVar4);
            }
        } else if (d4 == 1) {
            b5.m mVar2 = mVar;
            o5.s sVar2 = sVar;
            P6.c cVar5 = cVar4;
            gVar2 = gVar3;
            h5.c cVar6 = (h5.c) abstractC0161w;
            h5.d dVar2 = (h5.d) cVar6.f4690b;
            int i11 = dVar2.f12347a;
            if (i11 == 1) {
                C0759b c0759b = cVar6.f12344d;
                AbstractC0876n.b("Can't have a merge that is an overwrite", ((o5.s) c0759b.f12170a.f13393a) == null);
                C0869g c0869g = c0759b.f12170a;
                Iterator it = c0869g.iterator();
                l5.g gVar4 = gVar2;
                while (true) {
                    boolean hasNext = it.hasNext();
                    c0764g = (C0764g) cVar6.f4691c;
                    if (!hasNext) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    C0764g k2 = c0764g.k((C0764g) entry.getKey());
                    if (((C0978a) gVar2.f14178b).a(k2.z())) {
                        P6.c cVar7 = cVar5;
                        gVar4 = kVar.c(gVar4, k2, (o5.s) entry.getValue(), mVar2, sVar2, cVar7);
                        cVar2 = cVar7;
                    } else {
                        cVar2 = cVar5;
                    }
                    mVar2 = mVar;
                    sVar2 = sVar;
                    cVar5 = cVar2;
                }
                cVar = cVar5;
                Iterator it2 = c0869g.iterator();
                while (it2.hasNext()) {
                    Map.Entry entry2 = (Map.Entry) it2.next();
                    C0764g k8 = c0764g.k((C0764g) entry2.getKey());
                    if (!((C0978a) gVar2.f14178b).a(k8.z())) {
                        gVar4 = kVar.c(gVar4, k8, (o5.s) entry2.getValue(), mVar, sVar, cVar);
                    }
                }
                b9 = gVar4;
                gVar = gVar2;
                cVar4 = cVar;
            } else {
                AbstractC0876n.c(i11 == 2);
                boolean z10 = dVar2.f12349c || ((C0978a) gVar2.f14179c).f14163c;
                gVar = gVar2;
                cVar4 = cVar5;
                b9 = kVar.a(gVar, (C0764g) cVar6.f4691c, cVar6.f12344d, mVar, sVar, z10, cVar4);
            }
        } else if (d4 == 2) {
            C0783a c0783a = (C0783a) abstractC0161w;
            boolean z11 = c0783a.f12342d;
            C0764g c0764g3 = (C0764g) c0783a.f4691c;
            if (z11) {
                if (mVar.c0(c0764g3) != null) {
                    z9 = gVar3;
                    cVar3 = cVar4;
                } else {
                    s3.k kVar2 = new s3.k(mVar, gVar3, sVar, 28);
                    C0978a c0978a = (C0978a) gVar3.f14178b;
                    boolean isEmpty = c0764g3.isEmpty();
                    InterfaceC0993b interfaceC0993b = kVar.f14197a;
                    C0978a c0978a2 = (C0978a) gVar3.f14179c;
                    M m = (M) mVar.f9451b;
                    C0764g c0764g4 = (C0764g) mVar.f9452c;
                    o5.m mVar3 = c0978a.f14161a;
                    boolean z12 = c0978a2.f14162b;
                    if (isEmpty || c0764g3.z().equals(o5.c.f14662d)) {
                        z8 = z12;
                        cVar3 = cVar4;
                        b10 = interfaceC0993b.b(mVar3, new o5.m(z8 ? m.a(c0764g4, gVar3.k(), Collections.EMPTY_LIST, false) : mVar.u(c0978a2.f14161a.f14685a), interfaceC0993b.f()), cVar3);
                    } else {
                        z8 = z12;
                        o5.c z13 = c0764g3.z();
                        o5.s t5 = mVar.t(z13, c0978a2);
                        if (t5 == null && c0978a2.a(z13)) {
                            t5 = mVar3.f14685a.r(z13);
                        }
                        if (t5 != null) {
                            c0764g2 = c0764g4;
                            b10 = interfaceC0993b.g(mVar3, z13, t5, c0764g3.C(), kVar2, cVar4);
                        } else {
                            c0764g2 = c0764g4;
                            if (t5 == null && ((C0978a) gVar3.f14178b).f14161a.f14685a.h(z13)) {
                                b10 = interfaceC0993b.g(mVar3, z13, o5.k.f14683e, c0764g3.C(), kVar2, cVar4);
                            } else {
                                cVar3 = cVar4;
                                b10 = mVar3;
                                if (b10.f14685a.isEmpty() && z8) {
                                    a2 = m.a(c0764g2, gVar3.k(), Collections.EMPTY_LIST, false);
                                    if (a2.o()) {
                                        b10 = interfaceC0993b.b(b10, new o5.m(a2, interfaceC0993b.f()), cVar3);
                                    }
                                }
                            }
                        }
                        cVar3 = cVar4;
                        if (b10.f14685a.isEmpty()) {
                            a2 = m.a(c0764g2, gVar3.k(), Collections.EMPTY_LIST, false);
                            if (a2.o()) {
                            }
                        }
                    }
                    z9 = gVar3.z(b10, z8 || mVar.c0(C0764g.f12192d) != null, interfaceC0993b.d());
                }
                b9 = z9;
                gVar = gVar3;
                cVar4 = cVar3;
            } else {
                if (mVar.c0(c0764g3) == null) {
                    C0978a c0978a3 = (C0978a) gVar3.f14179c;
                    C0869g c0869g2 = c0783a.f12343e;
                    Object obj = c0869g2.f13393a;
                    boolean z14 = c0978a3.f14163c;
                    o5.m mVar4 = c0978a3.f14161a;
                    if (obj == null) {
                        C0759b c0759b2 = C0759b.f12169b;
                        Iterator it3 = c0869g2.iterator();
                        while (it3.hasNext()) {
                            C0764g c0764g5 = (C0764g) ((Map.Entry) it3.next()).getKey();
                            C0764g k9 = c0764g3.k(c0764g5);
                            if (c0978a3.b(k9)) {
                                c0759b2 = c0759b2.i(c0764g5, mVar4.f14685a.m(k9));
                            }
                        }
                        gVar3 = kVar.a(gVar3, c0764g3, c0759b2, mVar, sVar, z14, cVar4);
                    } else if ((c0764g3.isEmpty() && c0978a3.f14162b) || c0978a3.b(c0764g3)) {
                        gVar3 = kVar.b(gVar3, c0764g3, mVar4.f14685a.m(c0764g3), mVar, sVar, z14, cVar4);
                    } else if (c0764g3.isEmpty()) {
                        C0759b c0759b3 = C0759b.f12169b;
                        for (o5.q qVar : mVar4.f14685a) {
                            o5.c cVar8 = qVar.f14694a;
                            c0759b3.getClass();
                            c0759b3 = c0759b3.i(new C0764g(cVar8), qVar.f14695b);
                        }
                        gVar3 = kVar.a(gVar3, c0764g3, c0759b3, mVar, sVar, z14, cVar4);
                    } else {
                        gVar3 = gVar3;
                    }
                    cVar = cVar4;
                    gVar2 = gVar3;
                    b9 = gVar3;
                    gVar = gVar2;
                    cVar4 = cVar;
                }
                cVar = cVar4;
                gVar2 = gVar3;
                b9 = gVar3;
                gVar = gVar2;
                cVar4 = cVar;
            }
        } else {
            if (d4 != 3) {
                throw new AssertionError("Unknown operation: ".concat(i9 != 1 ? i9 != 2 ? i9 != 3 ? i9 != 4 ? "null" : "ListenComplete" : "AckUserWrite" : "Merge" : "Overwrite"));
            }
            C0978a c0978a4 = (C0978a) gVar3.f14179c;
            boolean z15 = c0978a4.f14162b;
            C0764g c0764g6 = (C0764g) abstractC0161w.f4691c;
            b9 = kVar.d(new l5.g(2, (C0978a) gVar3.f14178b, new C0978a(c0978a4.f14161a, z15 || c0764g6.isEmpty(), c0978a4.f14163c)), c0764g6, mVar, l5.k.f14196b, cVar4);
            gVar = gVar3;
        }
        ArrayList arrayList = new ArrayList(new ArrayList(cVar4.f5341a.values()));
        C0978a c0978a5 = (C0978a) b9.f14178b;
        if (c0978a5.f14162b) {
            o5.m mVar5 = c0978a5.f14161a;
            boolean o8 = mVar5.f14685a.o();
            o5.s sVar3 = mVar5.f14685a;
            boolean z16 = o8 || sVar3.isEmpty();
            if (!arrayList.isEmpty() || !((C0978a) gVar.f14178b).f14162b || ((z16 && !sVar3.equals(gVar.j())) || !sVar3.g().equals(gVar.j().g()))) {
                arrayList.add(new C0980c(5, mVar5, null, null, null));
            }
        }
        AbstractC0876n.b("Once a server snap is complete, it should never go back", ((C0978a) b9.f14179c).f14162b || !((C0978a) gVar.f14179c).f14162b);
        jVar.f14193c = b9;
        ArrayList a4 = jVar.a(arrayList, ((C0978a) b9.f14178b).f14161a, null);
        l5.i iVar = jVar.f14191a;
        if (!iVar.f14190b.h()) {
            HashSet hashSet = new HashSet();
            HashSet hashSet2 = new HashSet();
            Iterator it4 = arrayList.iterator();
            while (it4.hasNext()) {
                C0980c c0980c = (C0980c) it4.next();
                int i12 = c0980c.f14167a;
                o5.c cVar9 = c0980c.f14170d;
                if (i12 == 2) {
                    hashSet2.add(cVar9);
                } else if (i12 == 1) {
                    hashSet.add(cVar9);
                }
            }
            if (!hashSet2.isEmpty() || !hashSet.isEmpty()) {
                this.f12254b.n(iVar, hashSet2, hashSet);
                return a4;
            }
        }
        return a4;
    }

    public final o5.s c(C0764g c0764g) {
        o5.s sVar;
        Iterator it = this.f12253a.values().iterator();
        do {
            sVar = null;
            if (!it.hasNext()) {
                break;
            }
            l5.j jVar = (l5.j) it.next();
            o5.s k2 = jVar.f14193c.k();
            if (k2 != null && (jVar.f14191a.f14190b.h() || (!c0764g.isEmpty() && !k2.r(c0764g.z()).isEmpty()))) {
                sVar = k2.m(c0764g);
            }
        } while (sVar == null);
        return sVar;
    }

    public final l5.j d() {
        Iterator it = this.f12253a.entrySet().iterator();
        while (it.hasNext()) {
            l5.j jVar = (l5.j) ((Map.Entry) it.next()).getValue();
            if (jVar.f14191a.f14190b.h()) {
                return jVar;
            }
        }
        return null;
    }

    public final ArrayList e() {
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f12253a.entrySet().iterator();
        while (it.hasNext()) {
            l5.j jVar = (l5.j) ((Map.Entry) it.next()).getValue();
            if (!jVar.f14191a.f14190b.h()) {
                arrayList.add(jVar);
            }
        }
        return arrayList;
    }

    public final l5.j f(l5.i iVar, b5.m mVar, C0978a c0978a) {
        boolean z8;
        l5.j jVar = (l5.j) this.f12253a.get(iVar.f14190b);
        if (jVar != null) {
            return jVar;
        }
        boolean z9 = c0978a.f14162b;
        o5.m mVar2 = c0978a.f14161a;
        o5.s a2 = ((M) mVar.f9451b).a((C0764g) mVar.f9452c, z9 ? mVar2.f14685a : null, Collections.EMPTY_LIST, false);
        if (a2 != null) {
            z8 = true;
        } else {
            o5.s sVar = mVar2.f14685a;
            if (sVar == null) {
                sVar = o5.k.f14683e;
            }
            a2 = mVar.u(sVar);
            z8 = false;
        }
        return new l5.j(iVar, new l5.g(2, new C0978a(new o5.m(a2, iVar.f14190b.f14187g), z8, false), c0978a));
    }

    public final boolean g() {
        return d() != null;
    }

    public final l5.j h(l5.i iVar) {
        return iVar.f14190b.h() ? d() : (l5.j) this.f12253a.get(iVar.f14190b);
    }
}
