package g5;

import N1.AbstractC0161w;
import j5.AbstractC0876n;
import j5.C0869g;
import j5.InterfaceC0863a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public final class E {

    /* renamed from: b, reason: collision with root package name */
    public final M f12138b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f12139c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f12140d;

    /* renamed from: e, reason: collision with root package name */
    public final HashSet f12141e;

    /* renamed from: f, reason: collision with root package name */
    public final D f12142f;

    /* renamed from: g, reason: collision with root package name */
    public final i5.b f12143g;

    /* renamed from: h, reason: collision with root package name */
    public final s3.k f12144h;

    /* renamed from: i, reason: collision with root package name */
    public long f12145i = 1;

    /* renamed from: a, reason: collision with root package name */
    public C0869g f12137a = C0869g.f13392d;

    public E(C0762e c0762e, i5.b bVar, D d4) {
        M m = new M();
        m.f12161a = C0759b.f12169b;
        m.f12162b = new ArrayList();
        m.f12163c = -1L;
        this.f12138b = m;
        this.f12139c = new HashMap();
        this.f12140d = new HashMap();
        this.f12141e = new HashSet();
        this.f12142f = d4;
        this.f12143g = bVar;
        this.f12144h = c0762e.b("SyncTree");
    }

    public static ArrayList a(E e9, AbstractC0161w abstractC0161w) {
        C0869g c0869g = e9.f12137a;
        C0764g c0764g = C0764g.f12192d;
        M m = e9.f12138b;
        m.getClass();
        return e9.f(abstractC0161w, c0869g, null, new b5.m(18, (Object) c0764g, (Object) m, false));
    }

    public static ArrayList b(E e9, l5.i iVar, AbstractC0161w abstractC0161w) {
        e9.getClass();
        C0869g c0869g = e9.f12137a;
        C0764g c0764g = iVar.f14189a;
        t tVar = (t) c0869g.w(c0764g);
        AbstractC0876n.b("Missing sync point for query tag that we're tracking", tVar != null);
        M m = e9.f12138b;
        m.getClass();
        return tVar.a(abstractC0161w, new b5.m(18, (Object) c0764g, (Object) m, false), null);
    }

    public static void j(C0869g c0869g, ArrayList arrayList) {
        t tVar = (t) c0869g.f13393a;
        if (tVar != null && tVar.g()) {
            arrayList.add(tVar.d());
            return;
        }
        if (tVar != null) {
            arrayList.addAll(tVar.e());
        }
        Iterator it = c0869g.f13394b.iterator();
        while (it.hasNext()) {
            j((C0869g) ((Map.Entry) it.next()).getValue(), arrayList);
        }
    }

    public static l5.i k(l5.i iVar) {
        return (!iVar.f14190b.h() || iVar.c()) ? iVar : l5.i.a(iVar.f14189a);
    }

    public final List c(long j9, boolean z8, boolean z9, InterfaceC0863a interfaceC0863a) {
        return (List) this.f12143g.e(new CallableC0756A(this, z9, j9, z8, interfaceC0863a));
    }

    public final List d(AbstractC0763f abstractC0763f, boolean z8) {
        return (List) this.f12143g.e(new v(this, abstractC0763f, z8));
    }

    public final ArrayList e(AbstractC0161w abstractC0161w, C0869g c0869g, o5.s sVar, b5.m mVar) {
        t tVar = (t) c0869g.f13393a;
        if (sVar == null && tVar != null) {
            sVar = tVar.c(C0764g.f12192d);
        }
        o5.s sVar2 = sVar;
        ArrayList arrayList = new ArrayList();
        c0869g.f13394b.z(new x(this, sVar2, mVar, abstractC0161w, arrayList));
        if (tVar != null) {
            arrayList.addAll(tVar.a(abstractC0161w, mVar, sVar2));
        }
        return arrayList;
    }

    public final ArrayList f(AbstractC0161w abstractC0161w, C0869g c0869g, o5.s sVar, b5.m mVar) {
        C0764g c0764g = (C0764g) abstractC0161w.f4691c;
        if (c0764g.isEmpty()) {
            return e(abstractC0161w, c0869g, sVar, mVar);
        }
        t tVar = (t) c0869g.f13393a;
        if (sVar == null && tVar != null) {
            sVar = tVar.c(C0764g.f12192d);
        }
        ArrayList arrayList = new ArrayList();
        o5.c z8 = c0764g.z();
        AbstractC0161w p9 = abstractC0161w.p(z8);
        C0869g c0869g2 = (C0869g) c0869g.f13394b.k(z8);
        if (c0869g2 != null && p9 != null) {
            arrayList.addAll(f(p9, c0869g2, sVar != null ? sVar.r(z8) : null, new b5.m(18, (Object) ((C0764g) mVar.f9452c).v(z8), mVar.f9451b, false)));
        }
        if (tVar != null) {
            arrayList.addAll(tVar.a(abstractC0161w, mVar, sVar));
        }
        return arrayList;
    }

    public final List g(C0764g c0764g, o5.s sVar) {
        return (List) this.f12143g.e(new CallableC0757B(this, c0764g, sVar));
    }

    public final List h(C0764g c0764g, o5.s sVar, o5.s sVar2, long j9, boolean z8, boolean z9) {
        AbstractC0876n.b("We shouldn't be persisting non-visible writes.", z8 || !z9);
        return (List) this.f12143g.e(new y(this, z9, c0764g, sVar, j9, sVar2, z8));
    }

    public final o5.s i(C0764g c0764g, ArrayList arrayList) {
        C0869g c0869g = this.f12137a;
        C0764g c0764g2 = C0764g.f12192d;
        o5.s sVar = null;
        C0764g c0764g3 = c0764g;
        do {
            o5.c z8 = c0764g3.z();
            c0764g3 = c0764g3.C();
            c0764g2 = c0764g2.v(z8);
            C0764g B8 = C0764g.B(c0764g2, c0764g);
            c0869g = z8 != null ? c0869g.x(z8) : C0869g.f13392d;
            t tVar = (t) c0869g.f13393a;
            if (tVar != null) {
                sVar = tVar.c(B8);
            }
            if (c0764g3.isEmpty()) {
                break;
            }
        } while (sVar == null);
        return this.f12138b.a(c0764g, sVar, arrayList, true);
    }

    public final List l(l5.i iVar, AbstractC0763f abstractC0763f, b5.c cVar, boolean z8) {
        return (List) this.f12143g.e(new w(this, iVar, abstractC0763f, cVar, z8));
    }

    public final F m(l5.i iVar) {
        return (F) this.f12140d.get(iVar);
    }
}
