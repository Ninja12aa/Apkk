package g5;

import I.RunnableC0054c;
import a7.C0363a;
import android.os.Handler;
import b5.C0445b;
import j5.AbstractC0876n;
import j5.C0864b;
import j5.C0874l;
import j5.C0875m;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.tika.utils.StringUtils;
import r2.AbstractC1195i;
import r2.AbstractC1198l;

/* renamed from: g5.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0771n {

    /* renamed from: a, reason: collision with root package name */
    public final o f12227a;

    /* renamed from: b, reason: collision with root package name */
    public final a1.u f12228b;

    /* renamed from: c, reason: collision with root package name */
    public e5.s f12229c;

    /* renamed from: d, reason: collision with root package name */
    public C0363a f12230d;

    /* renamed from: e, reason: collision with root package name */
    public s f12231e;

    /* renamed from: f, reason: collision with root package name */
    public p2.b f12232f;

    /* renamed from: g, reason: collision with root package name */
    public final l5.g f12233g;

    /* renamed from: h, reason: collision with root package name */
    public final C0762e f12234h;

    /* renamed from: i, reason: collision with root package name */
    public final s3.k f12235i;

    /* renamed from: j, reason: collision with root package name */
    public final s3.k f12236j;

    /* renamed from: k, reason: collision with root package name */
    public final s3.k f12237k;
    public long l;
    public E m;

    /* renamed from: n, reason: collision with root package name */
    public E f12238n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f12239o;

    /* renamed from: p, reason: collision with root package name */
    public long f12240p;

    public C0771n(C0762e c0762e, o oVar) {
        new Y7.b(23);
        a1.u uVar = new a1.u();
        uVar.f8384a = 0L;
        this.f12228b = uVar;
        this.l = 1L;
        this.f12239o = false;
        this.f12240p = 0L;
        this.f12227a = oVar;
        this.f12234h = c0762e;
        this.f12235i = c0762e.b("RepoOperation");
        this.f12236j = c0762e.b("Transaction");
        this.f12237k = c0762e.b("DataOperation");
        this.f12233g = new l5.g(c0762e);
        q(new RunnableC0767j(this, 0));
    }

    public static b5.c c(String str, String str2) {
        if (str != null) {
            return b5.c.b(str, str2);
        }
        return null;
    }

    public static void d(C0771n c0771n, String str, C0764g c0764g, b5.c cVar) {
        int i9;
        c0771n.getClass();
        if (cVar == null || (i9 = cVar.f9429a) == -1 || i9 == -25) {
            return;
        }
        StringBuilder c3 = B.j.c(str, " at ");
        c3.append(c0764g.toString());
        c3.append(" failed: ");
        c3.append(cVar.toString());
        c0771n.f12235i.X(c3.toString());
    }

    public static void e(C0771n c0771n, long j9, C0764g c0764g, b5.c cVar) {
        c0771n.getClass();
        if (cVar == null || cVar.f9429a != -25) {
            List c3 = c0771n.f12238n.c(j9, !(cVar == null), true, c0771n.f12228b);
            if (c3.size() > 0) {
                c0771n.p(c0764g);
            }
            c0771n.m(c3);
        }
    }

    public static void g(ArrayList arrayList, p2.b bVar) {
        List list = ((C0874l) bVar.f14914d).f13401b;
        if (list != null) {
            arrayList.addAll(list);
        }
        for (Object obj : ((C0874l) bVar.f14914d).f13400a.entrySet().toArray()) {
            Map.Entry entry = (Map.Entry) obj;
            g(arrayList, new p2.b((o5.c) entry.getKey(), bVar, (C0874l) entry.getValue(), 27));
        }
    }

    public static ArrayList h(p2.b bVar) {
        ArrayList arrayList = new ArrayList();
        g(arrayList, bVar);
        Collections.sort(arrayList);
        return arrayList;
    }

    public final C0764g a(C0764g c0764g, int i9) {
        C0764g r9 = j(c0764g).r();
        if (this.f12236j.N()) {
            this.f12235i.t("Aborting transactions for path: " + c0764g + ". Affected: " + r9, null, new Object[0]);
        }
        p2.b F5 = this.f12232f.F(c0764g);
        for (p2.b bVar = (p2.b) F5.f14913c; bVar != null; bVar = (p2.b) bVar.f14913c) {
            b(bVar, i9);
        }
        b(F5, i9);
        L0.w wVar = new L0.w(this, i9);
        for (Object obj : ((C0874l) F5.f14914d).f13400a.entrySet().toArray()) {
            Map.Entry entry = (Map.Entry) obj;
            new p2.b((o5.c) entry.getKey(), F5, (C0874l) entry.getValue(), 27).p(wVar, true);
        }
        return r9;
    }

    public final void b(p2.b bVar, int i9) {
        b5.c cVar;
        int i10;
        List list = ((C0874l) bVar.f14914d).f13401b;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            ArrayList arrayList2 = new ArrayList();
            int i11 = -9;
            int i12 = -25;
            if (i9 == -9) {
                cVar = b5.c.b("overriddenBySet", null);
            } else {
                AbstractC0876n.b("Unknown transaction abort reason: " + i9, i9 == -25);
                HashMap hashMap = b5.c.f9427d;
                if (!hashMap.containsKey(-25)) {
                    throw new IllegalArgumentException("Invalid Firebase Database error code: -25");
                }
                cVar = new b5.c(-25, (String) hashMap.get(-25));
            }
            int i13 = 0;
            int i14 = -1;
            while (i13 < list.size()) {
                C0770m c0770m = (C0770m) list.get(i13);
                int i15 = c0770m.f12218d;
                if (i15 == 5) {
                    i10 = i12;
                } else if (i15 == 3) {
                    AbstractC0876n.c(i14 == i13 + (-1));
                    c0770m.f12218d = 5;
                    c0770m.f12222u = cVar;
                    i10 = i12;
                    i14 = i13;
                } else {
                    AbstractC0876n.c(i15 == 2);
                    o(new J(this, c0770m.f12217c, l5.i.a(c0770m.f12215a)));
                    if (i9 == i11) {
                        arrayList.addAll(this.f12238n.c(c0770m.f12223v, true, false, this.f12228b));
                        i10 = -25;
                    } else {
                        i10 = i12;
                        AbstractC0876n.b("Unknown transaction abort reason: " + i9, i9 == i10);
                    }
                    arrayList2.add(new RunnableC0054c(25, c0770m, cVar));
                }
                i13++;
                i12 = i10;
                i11 = -9;
            }
            if (i14 == -1) {
                ((C0874l) bVar.f14914d).f13401b = null;
                bVar.G();
            } else {
                ((C0874l) bVar.f14914d).f13401b = list.subList(0, i14 + 1);
                bVar.G();
            }
            m(arrayList);
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                l((Runnable) it.next());
            }
        }
    }

    public final void f(AbstractC0763f abstractC0763f) {
        o5.c z8 = abstractC0763f.e().f14189a.z();
        m((z8 == null || !z8.equals(AbstractC0760c.f12171a)) ? this.f12238n.d(abstractC0763f, false) : this.m.d(abstractC0763f, false));
    }

    public final void i(C0875m c0875m, b5.c cVar, C0764g c0764g) {
        if (c0875m != null) {
            o5.c y8 = c0764g.y();
            l(new RunnableC0054c(c0875m, cVar, (y8 == null || !y8.equals(o5.c.f14662d)) ? new b5.g(this, c0764g) : new b5.g(this, c0764g.A())));
        }
    }

    public final p2.b j(C0764g c0764g) {
        p2.b bVar = this.f12232f;
        while (!c0764g.isEmpty() && ((C0874l) bVar.f14914d).f13401b == null) {
            bVar = bVar.F(new C0764g(c0764g.z()));
            c0764g = c0764g.C();
        }
        return bVar;
    }

    public final void k(l5.i iVar, boolean z8, boolean z9) {
        C0764g c0764g = iVar.f14189a;
        AbstractC0876n.c(c0764g.isEmpty() || !c0764g.z().equals(AbstractC0760c.f12171a));
        E e9 = this.f12238n;
        HashSet hashSet = e9.f12141e;
        if (z8 && !hashSet.contains(iVar)) {
            e9.d(new C(iVar), z9);
            hashSet.add(iVar);
        } else {
            if (z8 || !hashSet.contains(iVar)) {
                return;
            }
            C c3 = new C(iVar);
            e9.l(c3.f12136d, c3, null, z9);
            hashSet.remove(iVar);
        }
    }

    public final void l(Runnable runnable) {
        ((Handler) this.f12234h.f12179b.f8065b).post(runnable);
    }

    public final void m(List list) {
        if (list.isEmpty()) {
            return;
        }
        l5.g gVar = this.f12233g;
        s3.k kVar = (s3.k) gVar.f14179c;
        if (kVar.N()) {
            kVar.t("Raising " + list.size() + " event(s)", null, new Object[0]);
        }
        ((Handler) ((Y6.f) gVar.f14178b).f8065b).post(new RunnableC0054c(27, gVar, new ArrayList(list), false));
    }

    public final void n(p2.b bVar) {
        List list = ((C0874l) bVar.f14914d).f13401b;
        if (list != null) {
            int i9 = 0;
            while (i9 < list.size()) {
                if (((C0770m) list.get(i9)).f12218d == 4) {
                    list.remove(i9);
                } else {
                    i9++;
                }
            }
            if (list.size() > 0) {
                ((C0874l) bVar.f14914d).f13401b = list;
                bVar.G();
            } else {
                ((C0874l) bVar.f14914d).f13401b = null;
                bVar.G();
            }
        }
        for (Object obj : ((C0874l) bVar.f14914d).f13400a.entrySet().toArray()) {
            Map.Entry entry = (Map.Entry) obj;
            n(new p2.b((o5.c) entry.getKey(), bVar, (C0874l) entry.getValue(), 27));
        }
    }

    public final void o(AbstractC0763f abstractC0763f) {
        List l;
        if (AbstractC0760c.f12171a.equals(abstractC0763f.e().f14189a.z())) {
            E e9 = this.m;
            e9.getClass();
            l = e9.l(abstractC0763f.e(), abstractC0763f, null, false);
        } else {
            E e10 = this.f12238n;
            e10.getClass();
            l = e10.l(abstractC0763f.e(), abstractC0763f, null, false);
        }
        m(l);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0146 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x003e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C0764g p(C0764g c0764g) {
        b5.c cVar;
        b5.c cVar2;
        boolean z8;
        b5.c a2;
        D2.p pVar;
        p2.b j9 = j(c0764g);
        C0764g r9 = j9.r();
        ArrayList h9 = h(j9);
        if (!h9.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = h9.iterator();
            while (it.hasNext()) {
                arrayList2.add(Long.valueOf(((C0770m) it.next()).f12223v));
            }
            Iterator it2 = h9.iterator();
            while (it2.hasNext()) {
                C0770m c0770m = (C0770m) it2.next();
                C0764g B8 = C0764g.B(r9, c0770m.f12215a);
                ArrayList arrayList3 = new ArrayList();
                AbstractC0876n.c(B8 != null);
                int i9 = c0770m.f12218d;
                C0764g c0764g2 = c0770m.f12215a;
                a1.u uVar = this.f12228b;
                if (i9 == 6) {
                    cVar2 = c0770m.f12222u;
                    if (cVar2.f9429a != -25) {
                        arrayList3.addAll(this.f12238n.c(c0770m.f12223v, true, false, uVar));
                    }
                } else {
                    if (i9 != 2) {
                        cVar = null;
                    } else if (c0770m.f12221t >= 25) {
                        cVar2 = b5.c.b("maxretries", null);
                        arrayList3.addAll(this.f12238n.c(c0770m.f12223v, true, false, uVar));
                    } else {
                        o5.s i10 = this.f12238n.i(c0764g2, arrayList2);
                        if (i10 == null) {
                            i10 = o5.k.f14683e;
                        }
                        o5.s sVar = i10;
                        c0770m.f12224w = sVar;
                        try {
                            pVar = c0770m.f12216b.h(new b5.l(sVar));
                            a2 = null;
                        } catch (Throwable th) {
                            this.f12235i.z("Caught Throwable.", th);
                            a2 = b5.c.a(th);
                            pVar = new D2.p(false, (o5.s) null);
                        }
                        if (pVar.f1424b) {
                            long j10 = c0770m.f12223v;
                            Long valueOf = Long.valueOf(j10);
                            HashMap f9 = AbstractC1198l.f(uVar);
                            o5.s sVar2 = (o5.s) pVar.f1425c;
                            o5.s y8 = AbstractC1198l.y(sVar2, new L(sVar), f9);
                            c0770m.f12225x = sVar2;
                            c0770m.f12226y = y8;
                            long j11 = this.l;
                            this.l = j11 + 1;
                            c0770m.f12223v = j11;
                            arrayList2.remove(valueOf);
                            arrayList3.addAll(this.f12238n.h(c0770m.f12215a, sVar2, y8, c0770m.f12223v, c0770m.f12220f, false));
                            cVar = null;
                            arrayList3.addAll(this.f12238n.c(j10, true, false, uVar));
                        } else {
                            arrayList3.addAll(this.f12238n.c(c0770m.f12223v, true, false, uVar));
                            z8 = true;
                            cVar2 = a2;
                            m(arrayList3);
                            if (z8) {
                                c0770m.f12218d = 4;
                                C0445b c0445b = new C0445b(new b5.g(this, c0764g2), o5.m.k(c0770m.f12224w));
                                q(new RunnableC0054c(24, this, c0770m, false));
                                arrayList.add(new RunnableC0766i(c0770m, cVar2, c0445b, 1));
                            }
                        }
                    }
                    cVar2 = cVar;
                    z8 = false;
                    m(arrayList3);
                    if (z8) {
                    }
                }
                z8 = true;
                m(arrayList3);
                if (z8) {
                }
            }
            n(this.f12232f);
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                l((Runnable) arrayList.get(i11));
            }
            p2.b bVar = this.f12232f;
            n(bVar);
            r(bVar);
        }
        return r9;
    }

    public final void q(Runnable runnable) {
        ((C0864b) this.f12234h.f12182e.f14912b).execute(runnable);
    }

    public final void r(p2.b bVar) {
        C0874l c0874l = (C0874l) bVar.f14914d;
        if (c0874l.f13401b == null) {
            if (c0874l.f13400a.isEmpty()) {
                return;
            }
            for (Object obj : ((C0874l) bVar.f14914d).f13400a.entrySet().toArray()) {
                Map.Entry entry = (Map.Entry) obj;
                r(new p2.b((o5.c) entry.getKey(), bVar, (C0874l) entry.getValue(), 27));
            }
            return;
        }
        ArrayList h9 = h(bVar);
        AbstractC0876n.c(h9.size() > 0);
        Boolean bool = Boolean.TRUE;
        Iterator it = h9.iterator();
        while (true) {
            if (it.hasNext()) {
                if (((C0770m) it.next()).f12218d != 2) {
                    bool = Boolean.FALSE;
                    break;
                }
            } else {
                break;
            }
        }
        if (bool.booleanValue()) {
            C0764g r9 = bVar.r();
            ArrayList arrayList = new ArrayList();
            Iterator it2 = h9.iterator();
            while (it2.hasNext()) {
                arrayList.add(Long.valueOf(((C0770m) it2.next()).f12223v));
            }
            o5.s i9 = this.f12238n.i(r9, arrayList);
            if (i9 == null) {
                i9 = o5.k.f14683e;
            }
            String u6 = i9.u();
            Iterator it3 = h9.iterator();
            while (it3.hasNext()) {
                C0770m c0770m = (C0770m) it3.next();
                AbstractC0876n.c(c0770m.f12218d == 2);
                c0770m.f12218d = 3;
                c0770m.f12221t++;
                i9 = i9.f(C0764g.B(r9, c0770m.f12215a), c0770m.f12225x);
            }
            this.f12229c.e("p", r9.i(), i9.s(true), u6, new J5.B(this, r9, (Object) h9, (Object) this, 27));
        }
    }

    public final void s(C0764g c0764g, o5.s sVar, C0875m c0875m) {
        s3.k kVar = this.f12235i;
        if (kVar.N()) {
            kVar.t("set: " + c0764g, null, new Object[0]);
        }
        s3.k kVar2 = this.f12237k;
        if (kVar2.N()) {
            kVar2.t("set: " + c0764g + StringUtils.SPACE + sVar, null, new Object[0]);
        }
        o5.s y8 = AbstractC1198l.y(sVar, new L(this.f12238n.i(c0764g, new ArrayList())), AbstractC1198l.f(this.f12228b));
        long j9 = this.l;
        this.l = 1 + j9;
        m(this.f12238n.h(c0764g, sVar, y8, j9, true, true));
        this.f12229c.e("p", c0764g.i(), sVar.s(true), null, new C0765h(this, c0764g, j9, c0875m, 1));
        p(a(c0764g, -9));
    }

    public final void t(o5.c cVar, Object obj) {
        if (cVar.equals(AbstractC0760c.f12172b)) {
            this.f12228b.f8384a = ((Long) obj).longValue();
        }
        C0764g c0764g = new C0764g(AbstractC0760c.f12171a, cVar);
        try {
            o5.s a2 = AbstractC1195i.a(obj, o5.k.f14683e);
            C0363a c0363a = this.f12230d;
            c0363a.f8461b = ((o5.s) c0363a.f8461b).f(c0764g, a2);
            m(this.m.g(c0764g, a2));
        } catch (b5.d e9) {
            this.f12235i.z("Failed to parse info update", e9);
        }
    }

    public final String toString() {
        return this.f12227a.toString();
    }
}
