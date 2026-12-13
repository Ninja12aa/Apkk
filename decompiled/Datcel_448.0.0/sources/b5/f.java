package b5;

import L0.w;
import g5.C0764g;
import g5.C0770m;
import g5.C0771n;
import g5.J;
import g5.L;
import g5.RunnableC0766i;
import j5.C0874l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import o5.s;
import r2.AbstractC1198l;

/* loaded from: classes.dex */
public final class f implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ D0.k f9436a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f9437b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f9438c;

    public f(g gVar, D0.k kVar, boolean z8) {
        this.f9438c = gVar;
        this.f9436a = kVar;
        this.f9437b = z8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c a2;
        D2.p pVar;
        g gVar = this.f9438c;
        C0771n c0771n = (C0771n) gVar.f819b;
        s3.k kVar = c0771n.f12235i;
        boolean N8 = kVar.N();
        C0764g c0764g = (C0764g) gVar.f820c;
        if (N8) {
            kVar.t("transaction: " + c0764g, null, new Object[0]);
        }
        if (c0771n.f12237k.N()) {
            kVar.t("transaction: " + c0764g, null, new Object[0]);
        }
        if (c0771n.f12234h.f12186i && !c0771n.f12239o) {
            c0771n.f12239o = true;
            s3.k kVar2 = c0771n.f12236j;
            String V4 = kVar2.V("runTransaction() usage detected while persistence is enabled. Please be aware that transactions *will not* be persisted across database restarts.  See https://www.firebase.com/docs/android/guide/offline-capabilities.html#section-handling-transactions-offline for more details.", new Object[0]);
            System.currentTimeMillis();
            ((w) kVar2.f16021b).j((String) kVar2.f16022c, 2, V4);
        }
        g gVar2 = new g(c0771n, c0764g);
        Y7.b bVar = new Y7.b(16);
        c0771n.f(new J(c0771n, bVar, gVar2.k()));
        long j9 = c0771n.f12240p;
        c0771n.f12240p = j9 + 1;
        C0770m c0770m = new C0770m();
        c0770m.f12215a = c0764g;
        D0.k kVar3 = this.f9436a;
        c0770m.f12216b = kVar3;
        c0770m.f12217c = bVar;
        c0770m.f12218d = 1;
        c0770m.f12221t = 0;
        boolean z8 = this.f9437b;
        c0770m.f12220f = z8;
        c0770m.f12219e = j9;
        c0770m.f12222u = null;
        c0770m.f12224w = null;
        c0770m.f12225x = null;
        c0770m.f12226y = null;
        s i9 = c0771n.f12238n.i(c0764g, new ArrayList());
        if (i9 == null) {
            i9 = o5.k.f14683e;
        }
        c0770m.f12224w = i9;
        try {
            pVar = kVar3.h(new l(i9));
            a2 = null;
        } catch (Throwable th) {
            kVar.z("Caught Throwable.", th);
            a2 = c.a(th);
            pVar = new D2.p(false, (s) null);
        }
        if (!pVar.f1424b) {
            c0770m.f12225x = null;
            c0770m.f12226y = null;
            c0771n.l(new RunnableC0766i(kVar3, a2, new C0445b(gVar2, o5.m.k(c0770m.f12224w)), 0));
            return;
        }
        c0770m.f12218d = 2;
        p2.b F5 = c0771n.f12232f.F(c0764g);
        List list = ((C0874l) F5.f14914d).f13401b;
        if (list == null) {
            list = new ArrayList();
        }
        list.add(c0770m);
        ((C0874l) F5.f14914d).f13401b = list;
        F5.G();
        HashMap f9 = AbstractC1198l.f(c0771n.f12228b);
        s sVar = c0770m.f12224w;
        s sVar2 = (s) pVar.f1425c;
        s y8 = AbstractC1198l.y(sVar2, new L(sVar), f9);
        c0770m.f12225x = sVar2;
        c0770m.f12226y = y8;
        long j10 = c0771n.l;
        c0771n.l = j10 + 1;
        c0770m.f12223v = j10;
        c0771n.m(c0771n.f12238n.h(c0764g, sVar2, y8, j10, z8, false));
        p2.b bVar2 = c0771n.f12232f;
        c0771n.n(bVar2);
        c0771n.r(bVar2);
    }
}
