package f8;

import aa.k;
import com.appsflyer.AppsFlyerProperties;
import ia.o0;
import ia.q;
import ia.s;
import ia.t;
import ia.u0;
import ia.v;
import java.util.concurrent.CancellationException;
import ka.d;
import r9.g;
import t9.b;
import z9.l;
import z9.p;

/* loaded from: classes3.dex */
public final class a implements o0 {

    /* renamed from: a, reason: collision with root package name */
    private final d f27847a;

    /* renamed from: b, reason: collision with root package name */
    private final t f27848b;

    public a(d dVar, t tVar) {
        k.g(dVar, AppsFlyerProperties.CHANNEL);
        k.g(tVar, "deferred");
        this.f27847a = dVar;
        this.f27848b = tVar;
    }

    @Override // r9.g.b, r9.g
    public Object a(Object obj, p pVar) {
        k.g(pVar, "operation");
        return this.f27848b.a(obj, pVar);
    }

    @Override // r9.g.b, r9.g
    public g b(g.c cVar) {
        k.g(cVar, "key");
        return this.f27848b.b(cVar);
    }

    @Override // r9.g.b, r9.g
    public g.b c(g.c cVar) {
        k.g(cVar, "key");
        return this.f27848b.c(cVar);
    }

    public Object g(Object obj, r9.d dVar) {
        this.f27848b.F(b.a(true));
        return this.f27847a.b(obj, dVar);
    }

    @Override // r9.g.b
    public g.c getKey() {
        return this.f27848b.getKey();
    }

    @Override // r9.g
    public g h(g gVar) {
        k.g(gVar, "context");
        return this.f27848b.h(gVar);
    }

    @Override // ia.k1
    public boolean isActive() {
        return this.f27848b.isActive();
    }

    @Override // ia.k1
    public CancellationException k() {
        return this.f27848b.k();
    }

    @Override // ia.k1
    public q n(s sVar) {
        k.g(sVar, "child");
        return this.f27848b.n(sVar);
    }

    @Override // ia.k1
    public u0 p(boolean z10, boolean z11, l lVar) {
        k.g(lVar, "handler");
        return this.f27848b.p(z10, z11, lVar);
    }

    @Override // ia.k1
    public boolean start() {
        return this.f27848b.start();
    }

    public /* synthetic */ a(d dVar, t tVar, int i10, aa.g gVar) {
        this((i10 & 1) != 0 ? new d() : dVar, (i10 & 2) != 0 ? v.b(null, 1, null) : tVar);
    }
}
