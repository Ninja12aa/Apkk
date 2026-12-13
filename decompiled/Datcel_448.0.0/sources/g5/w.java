package g5;

import j5.AbstractC0876n;
import j5.C0869g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class w implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l5.i f12263a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC0763f f12264b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b5.c f12265c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f12266d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ E f12267e;

    public w(E e9, l5.i iVar, AbstractC0763f abstractC0763f, b5.c cVar, boolean z8) {
        this.f12267e = e9;
        this.f12263a = iVar;
        this.f12264b = abstractC0763f;
        this.f12265c = cVar;
        this.f12266d = z8;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        boolean z8;
        Object obj;
        l5.i iVar = this.f12263a;
        C0764g c0764g = iVar.f14189a;
        E e9 = this.f12267e;
        t tVar = (t) e9.f12137a.w(c0764g);
        ArrayList arrayList = new ArrayList();
        if (tVar == null) {
            return arrayList;
        }
        if (!iVar.c() && tVar.h(iVar) == null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        boolean g2 = tVar.g();
        boolean c3 = iVar.c();
        HashMap hashMap = tVar.f12253a;
        b5.c cVar = this.f12265c;
        AbstractC0763f abstractC0763f = this.f12264b;
        if (c3) {
            Iterator it = hashMap.entrySet().iterator();
            while (it.hasNext()) {
                l5.j jVar = (l5.j) ((Map.Entry) it.next()).getValue();
                arrayList3.addAll(jVar.b(abstractC0763f, cVar));
                if (jVar.f14194d.isEmpty()) {
                    it.remove();
                    l5.i iVar2 = jVar.f14191a;
                    if (!iVar2.f14190b.h()) {
                        arrayList2.add(iVar2);
                    }
                }
            }
        } else {
            l5.h hVar = iVar.f14190b;
            l5.j jVar2 = (l5.j) hashMap.get(hVar);
            if (jVar2 != null) {
                arrayList3.addAll(jVar2.b(abstractC0763f, cVar));
                if (jVar2.f14194d.isEmpty()) {
                    hashMap.remove(hVar);
                    l5.i iVar3 = jVar2.f14191a;
                    if (!iVar3.f14190b.h()) {
                        arrayList2.add(iVar3);
                    }
                }
            }
        }
        if (g2 && !tVar.g()) {
            arrayList2.add(l5.i.a(iVar.f14189a));
        }
        if (hashMap.isEmpty()) {
            e9.f12137a = e9.f12137a.z(c0764g);
        }
        Iterator it2 = arrayList2.iterator();
        loop1: while (true) {
            z8 = false;
            while (it2.hasNext()) {
                l5.i iVar4 = (l5.i) it2.next();
                e9.f12143g.l(iVar);
                if (z8 || iVar4.f14190b.h()) {
                    z8 = true;
                }
            }
        }
        if (this.f12266d) {
            return null;
        }
        C0869g c0869g = e9.f12137a;
        Object obj2 = c0869g.f13393a;
        boolean z9 = obj2 != null && ((t) obj2).g();
        d5.l lVar = new d5.l(c0764g);
        while (lVar.hasNext()) {
            c0869g = c0869g.x((o5.c) lVar.next());
            z9 = z9 || ((obj = c0869g.f13393a) != null && ((t) obj).g());
            if (z9 || c0869g.isEmpty()) {
                break;
            }
        }
        D d4 = e9.f12142f;
        if (z8 && !z9) {
            C0869g D8 = e9.f12137a.D(c0764g);
            if (!D8.isEmpty()) {
                ArrayList arrayList4 = new ArrayList();
                E.j(D8, arrayList4);
                Iterator it3 = arrayList4.iterator();
                while (it3.hasNext()) {
                    l5.j jVar3 = (l5.j) it3.next();
                    M m = new M(e9, jVar3);
                    d4.d(E.k(jVar3.f14191a), (F) m.f12162b, m, m);
                }
            }
        }
        if (!z9 && !arrayList2.isEmpty() && cVar == null) {
            if (z8) {
                d4.h(E.k(iVar));
            } else {
                Iterator it4 = arrayList2.iterator();
                while (it4.hasNext()) {
                    l5.i iVar5 = (l5.i) it4.next();
                    AbstractC0876n.c(e9.m(iVar5) != null);
                    d4.h(E.k(iVar5));
                }
            }
        }
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            l5.i iVar6 = (l5.i) it5.next();
            if (!iVar6.f14190b.h()) {
                F m2 = e9.m(iVar6);
                AbstractC0876n.c(m2 != null);
                e9.f12140d.remove(iVar6);
                e9.f12139c.remove(m2);
            }
        }
        return arrayList3;
    }
}
