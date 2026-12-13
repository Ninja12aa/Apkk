package l5;

import O6.B;
import g5.AbstractC0763f;
import g5.C0764g;
import j5.AbstractC0876n;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import l0.C0938V;
import m5.InterfaceC0993b;
import o5.l;
import o5.m;
import o5.q;
import o5.s;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final i f14191a;

    /* renamed from: b, reason: collision with root package name */
    public final k f14192b;

    /* renamed from: c, reason: collision with root package name */
    public g f14193c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f14194d;

    /* renamed from: e, reason: collision with root package name */
    public final g f14195e;

    public j(i iVar, g gVar) {
        this.f14191a = iVar;
        h hVar = iVar.f14190b;
        Y6.f fVar = new Y6.f(hVar.f14187g, 20);
        InterfaceC0993b fVar2 = hVar.h() ? new Y6.f(hVar.f14187g, 20) : hVar.d() ? new B(hVar) : new C0938V(hVar);
        this.f14192b = new k(fVar2);
        C0978a c0978a = (C0978a) gVar.f14179c;
        m mVar = new m(o5.k.f14683e, iVar.f14190b.f14187g);
        m mVar2 = c0978a.f14161a;
        fVar.b(mVar, mVar2, null);
        C0978a c0978a2 = (C0978a) gVar.f14178b;
        this.f14193c = new g(2, new C0978a(fVar2.b(mVar, c0978a2.f14161a, null), c0978a2.f14162b, fVar2.d()), new C0978a(mVar2, c0978a.f14162b, false));
        this.f14194d = new ArrayList();
        this.f14195e = new g(iVar);
    }

    public final ArrayList a(ArrayList arrayList, m mVar, AbstractC0763f abstractC0763f) {
        List asList = abstractC0763f == null ? this.f14194d : Arrays.asList(abstractC0763f);
        g gVar = this.f14195e;
        gVar.getClass();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C0980c c0980c = (C0980c) it.next();
            if (B.j.a(c0980c.f14167a, 4)) {
                s sVar = c0980c.f14169c.f14685a;
                s sVar2 = c0980c.f14168b.f14685a;
                l lVar = (l) gVar.f14179c;
                o5.c cVar = o5.c.f14660b;
                if (lVar.compare(new q(cVar, sVar), new q(cVar, sVar2)) != 0) {
                    arrayList3.add(new C0980c(3, c0980c.f14168b, c0980c.f14170d, null, null));
                }
            }
        }
        gVar.f(arrayList2, 1, arrayList, asList, mVar);
        gVar.f(arrayList2, 2, arrayList, asList, mVar);
        gVar.f(arrayList2, 3, arrayList3, asList, mVar);
        gVar.f(arrayList2, 4, arrayList, asList, mVar);
        gVar.f(arrayList2, 5, arrayList, asList, mVar);
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
    public final List b(AbstractC0763f abstractC0763f, b5.c cVar) {
        ?? r22;
        ArrayList arrayList = this.f14194d;
        int i9 = 0;
        if (cVar != null) {
            r22 = new ArrayList();
            AbstractC0876n.b("A cancel should cancel all event registrations", abstractC0763f == null);
            C0764g c0764g = this.f14191a.f14189a;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                r22.add(new C0979b((AbstractC0763f) it.next(), cVar, c0764g));
            }
        } else {
            r22 = Collections.EMPTY_LIST;
        }
        if (abstractC0763f == null) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((AbstractC0763f) it2.next()).h();
            }
            arrayList.clear();
            return r22;
        }
        int i10 = -1;
        while (true) {
            if (i9 >= arrayList.size()) {
                i9 = i10;
                break;
            }
            AbstractC0763f abstractC0763f2 = (AbstractC0763f) arrayList.get(i9);
            if (abstractC0763f2.f(abstractC0763f)) {
                if (abstractC0763f2.f12189a.get()) {
                    break;
                }
                i10 = i9;
            }
            i9++;
        }
        if (i9 != -1) {
            AbstractC0763f abstractC0763f3 = (AbstractC0763f) arrayList.get(i9);
            arrayList.remove(i9);
            abstractC0763f3.h();
        }
        return r22;
    }
}
