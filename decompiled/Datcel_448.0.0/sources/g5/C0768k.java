package g5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import r2.AbstractC1195i;

/* renamed from: g5.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0768k implements G, D {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0771n f12209a;

    public /* synthetic */ C0768k(C0771n c0771n) {
        this.f12209a = c0771n;
    }

    @Override // g5.G
    public void a(String str) {
        C0771n c0771n = this.f12209a;
        c0771n.f12235i.t("Auth token changed, triggering auth token refresh", null, new Object[0]);
        e5.s sVar = c0771n.f12229c;
        sVar.f11654y.t("Auth token refreshed.", null, new Object[0]);
        sVar.f11646q = str;
        if (sVar.a()) {
            if (str != null) {
                sVar.j(false);
                return;
            }
            AbstractC1195i.k(sVar.a(), "Must be connected to send unauth.", new Object[0]);
            AbstractC1195i.k(sVar.f11646q == null, "Auth token must not be set.", new Object[0]);
            sVar.o("unauth", false, Collections.EMPTY_MAP, null);
        }
    }

    @Override // g5.D
    public void d(l5.i iVar, F f9, M m, M m2) {
        e5.s sVar = this.f12209a.f12229c;
        ArrayList i9 = iVar.f14189a.i();
        HashMap b9 = iVar.f14190b.b();
        Long valueOf = f9 != null ? Long.valueOf(f9.f12146a) : null;
        b5.m mVar = new b5.m(16, (Object) this, (Object) m2, false);
        sVar.getClass();
        e5.r rVar = new e5.r(i9, b9);
        s3.k kVar = sVar.f11654y;
        if (kVar.N()) {
            kVar.t("Listening on " + rVar, null, new Object[0]);
        }
        HashMap hashMap = sVar.f11645p;
        AbstractC1195i.k(!hashMap.containsKey(rVar), "listen() called twice for same QuerySpec.", new Object[0]);
        if (kVar.N()) {
            kVar.t("Adding listen query: " + rVar, null, new Object[0]);
        }
        e5.p pVar = new e5.p(mVar, rVar, valueOf, m);
        hashMap.put(rVar, pVar);
        if (sVar.a()) {
            sVar.l(pVar);
        }
        sVar.b();
    }

    @Override // g5.D
    public void h(l5.i iVar) {
        e5.s sVar = this.f12209a.f12229c;
        ArrayList i9 = iVar.f14189a.i();
        HashMap b9 = iVar.f14190b.b();
        sVar.getClass();
        e5.r rVar = new e5.r(i9, b9);
        s3.k kVar = sVar.f11654y;
        if (kVar.N()) {
            kVar.t("unlistening on " + rVar, null, new Object[0]);
        }
        e5.p f9 = sVar.f(rVar);
        if (f9 != null && sVar.a()) {
            HashMap hashMap = new HashMap();
            e5.r rVar2 = f9.f11615b;
            hashMap.put("p", AbstractC1195i.o(rVar2.f11622a));
            Long l = f9.f11617d;
            if (l != null) {
                hashMap.put("q", rVar2.f11623b);
                hashMap.put("t", l);
            }
            sVar.o("n", false, hashMap, null);
        }
        sVar.b();
    }
}
