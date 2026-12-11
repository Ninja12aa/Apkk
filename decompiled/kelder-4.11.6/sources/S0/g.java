package S0;

import G4.s;
import e.q;
import f5.B;
import f5.y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final B f3016a = new B(h.f3029a);

    /* renamed from: b, reason: collision with root package name */
    public final B f3017b;

    /* renamed from: c, reason: collision with root package name */
    public final y f3018c;

    /* renamed from: d, reason: collision with root package name */
    public final G4.i f3019d;

    /* renamed from: e, reason: collision with root package name */
    public final G4.i f3020e;

    /* renamed from: f, reason: collision with root package name */
    public q f3021f;

    /* renamed from: g, reason: collision with root package name */
    public int f3022g;

    /* renamed from: h, reason: collision with root package name */
    public f f3023h;

    /* renamed from: i, reason: collision with root package name */
    public final LinkedHashSet f3024i;
    public final LinkedHashSet j;

    /* renamed from: k, reason: collision with root package name */
    public final LinkedHashSet f3025k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f3026l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f3027m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f3028n;

    public g() {
        B b2 = new B(new d());
        this.f3017b = b2;
        this.f3018c = new y(b2);
        this.f3019d = new G4.i();
        this.f3020e = new G4.i();
        this.f3024i = new LinkedHashSet();
        this.j = new LinkedHashSet();
        this.f3025k = new LinkedHashSet();
    }

    public final void a(c dispatcher, f fVar, int i5) {
        kotlin.jvm.internal.l.f(dispatcher, "dispatcher");
        if (fVar.f3014a == null) {
            (i5 != 0 ? i5 != 1 ? this.f3024i : this.j : this.f3025k).add(fVar);
            fVar.f3014a = dispatcher;
            d history = (d) ((B) this.f3018c.f8911S).J();
            kotlin.jvm.internal.l.f(history, "history");
            fVar.b(i5 != 0 ? i5 != 1 ? this.f3028n : this.f3026l : this.f3027m);
            return;
        }
        throw new IllegalArgumentException(("Input '" + fVar + "' is already added to dispatcher " + fVar.f3014a + '.').toString());
    }

    public final void b() {
        boolean z2;
        boolean z6;
        d dVar;
        G4.i iVar = this.f3019d;
        if (iVar == null || !iVar.isEmpty()) {
            Iterator it = iVar.iterator();
            while (it.hasNext()) {
                if (((q) it.next()).f8496d) {
                    z2 = true;
                    break;
                }
            }
        }
        z2 = false;
        G4.i iVar2 = this.f3020e;
        if (iVar2 == null || !iVar2.isEmpty()) {
            Iterator it2 = iVar2.iterator();
            while (it2.hasNext()) {
                if (((q) it2.next()).f8496d) {
                    z6 = true;
                    break;
                }
            }
        }
        z6 = false;
        boolean z7 = z2 || z6;
        boolean z8 = this.f3027m != z2;
        boolean z9 = this.f3026l != z6;
        boolean z10 = this.f3028n != z7;
        LinkedHashSet linkedHashSet = this.f3025k;
        if (z8) {
            Iterator it3 = linkedHashSet.iterator();
            while (it3.hasNext()) {
                ((f) it3.next()).b(z2);
            }
        }
        LinkedHashSet linkedHashSet2 = this.j;
        if (z9) {
            Iterator it4 = linkedHashSet2.iterator();
            while (it4.hasNext()) {
                ((f) it4.next()).b(z6);
            }
        }
        LinkedHashSet linkedHashSet3 = this.f3024i;
        if (z10) {
            Iterator it5 = linkedHashSet3.iterator();
            while (it5.hasNext()) {
                ((f) it5.next()).b(z7);
            }
        }
        this.f3027m = z2;
        this.f3026l = z6;
        this.f3028n = z7;
        q qVar = this.f3021f;
        if (qVar == null) {
            qVar = c(0);
        }
        q qVar2 = this.f3021f;
        if (qVar2 == null) {
            qVar2 = c(0);
        }
        if (kotlin.jvm.internal.l.a(qVar2, qVar)) {
            if (qVar2 == null) {
                dVar = new d();
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator<E> it6 = iVar.iterator();
                while (it6.hasNext()) {
                    q qVar3 = (q) it6.next();
                    if (qVar3.f8496d) {
                        qVar3.f8494b.getClass();
                    }
                }
                Iterator<E> it7 = iVar2.iterator();
                while (it7.hasNext()) {
                    q qVar4 = (q) it7.next();
                    if (qVar4.f8496d) {
                        qVar4.f8494b.getClass();
                    }
                }
                s forwardInfo = qVar2.f8495c;
                e currentInfo = qVar2.f8493a;
                kotlin.jvm.internal.l.f(currentInfo, "currentInfo");
                kotlin.jvm.internal.l.f(forwardInfo, "forwardInfo");
                H4.c cVar = new H4.c(10);
                cVar.addAll(arrayList);
                cVar.add(currentInfo);
                cVar.addAll(forwardInfo);
                dVar = new d(G4.l.b(cVar), arrayList.size());
            }
            B b2 = this.f3017b;
            if (kotlin.jvm.internal.l.a((d) b2.J(), dVar)) {
                return;
            }
            b2.L(null, dVar);
            Iterator it8 = linkedHashSet.iterator();
            while (it8.hasNext()) {
                ((f) it8.next()).getClass();
            }
            Iterator it9 = linkedHashSet2.iterator();
            while (it9.hasNext()) {
                ((f) it9.next()).getClass();
            }
            Iterator it10 = linkedHashSet3.iterator();
            while (it10.hasNext()) {
                ((f) it10.next()).getClass();
            }
        }
    }

    public final q c(int i5) {
        Object obj;
        Object obj2;
        G4.i iVar = this.f3020e;
        G4.i iVar2 = this.f3019d;
        Object obj3 = null;
        if (i5 == -1) {
            Iterator it = iVar2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (((q) obj).f8496d) {
                    break;
                }
            }
            q qVar = (q) obj;
            if (qVar != null) {
                return qVar;
            }
            Iterator it2 = iVar.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                if (((q) next).f8496d) {
                    obj3 = next;
                    break;
                }
            }
            return (q) obj3;
        }
        if (i5 != 0) {
            if (i5 != 1) {
                throw new IllegalStateException(("Unsupported direction: '" + i5 + "'.").toString());
            }
            Iterator it3 = iVar2.iterator();
            while (it3.hasNext()) {
                ((q) it3.next()).getClass();
            }
            Iterator it4 = iVar.iterator();
            while (it4.hasNext()) {
                ((q) it4.next()).getClass();
            }
            return null;
        }
        Iterator it5 = iVar2.iterator();
        while (true) {
            if (!it5.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it5.next();
            if (((q) obj2).f8496d) {
                break;
            }
        }
        q qVar2 = (q) obj2;
        if (qVar2 != null) {
            return qVar2;
        }
        Iterator it6 = iVar.iterator();
        while (true) {
            if (!it6.hasNext()) {
                break;
            }
            Object next2 = it6.next();
            if (((q) next2).f8496d) {
                obj3 = next2;
                break;
            }
        }
        return (q) obj3;
    }
}
