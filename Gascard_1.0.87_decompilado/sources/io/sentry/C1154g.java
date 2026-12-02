package io.sentry;

import io.sentry.protocol.Contexts;
import io.sentry.protocol.FeatureFlags;
import java.util.Enumeration;
import java.util.Set;

/* compiled from: r8-map-id-8bee6037b34eec275c49ab102fd9a4a5c75f1557e6a8f0124796013fb9f7dec3 */
/* renamed from: io.sentry.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1154g extends Contexts {

    /* renamed from: M, reason: collision with root package name */
    public final Contexts f9907M;

    /* renamed from: Q, reason: collision with root package name */
    public final Contexts f9908Q;

    /* renamed from: X, reason: collision with root package name */
    public final Contexts f9909X;

    /* renamed from: Y, reason: collision with root package name */
    public final ScopeType f9910Y;

    public C1154g(Contexts contexts, Contexts contexts2, Contexts contexts3, ScopeType scopeType) {
        this.f9907M = contexts;
        this.f9908Q = contexts2;
        this.f9909X = contexts3;
        this.f9910Y = scopeType;
    }

    public final Contexts A() {
        Contexts contexts = new Contexts();
        contexts.m(this.f9907M);
        contexts.m(this.f9908Q);
        contexts.m(this.f9909X);
        return contexts;
    }

    @Override // io.sentry.protocol.Contexts
    public final void a() {
        z().a();
    }

    @Override // io.sentry.protocol.Contexts
    public final boolean b(Object obj) {
        if (!this.f9907M.b(obj) && !this.f9908Q.b(obj) && !this.f9909X.b(obj)) {
            return false;
        }
        return true;
    }

    @Override // io.sentry.protocol.Contexts
    public final Set c() {
        return A().f10001H.entrySet();
    }

    @Override // io.sentry.protocol.Contexts
    public final Object d(Object obj) {
        Object d6 = this.f9909X.d(obj);
        if (d6 != null) {
            return d6;
        }
        Object d7 = this.f9908Q.d(obj);
        if (d7 != null) {
            return d7;
        }
        return this.f9907M.d(obj);
    }

    @Override // io.sentry.protocol.Contexts
    public final io.sentry.protocol.a e() {
        io.sentry.protocol.a e5 = this.f9909X.e();
        if (e5 != null) {
            return e5;
        }
        io.sentry.protocol.a e6 = this.f9908Q.e();
        if (e6 != null) {
            return e6;
        }
        return this.f9907M.e();
    }

    @Override // io.sentry.protocol.Contexts
    public final io.sentry.protocol.f f() {
        io.sentry.protocol.f f2 = this.f9909X.f();
        if (f2 != null) {
            return f2;
        }
        io.sentry.protocol.f f6 = this.f9908Q.f();
        if (f6 != null) {
            return f6;
        }
        return this.f9907M.f();
    }

    @Override // io.sentry.protocol.Contexts
    public final FeatureFlags g() {
        FeatureFlags g6 = this.f9909X.g();
        if (g6 != null) {
            return g6;
        }
        FeatureFlags g7 = this.f9908Q.g();
        if (g7 != null) {
            return g7;
        }
        return this.f9907M.g();
    }

    @Override // io.sentry.protocol.Contexts
    public final io.sentry.protocol.l h() {
        io.sentry.protocol.l h6 = this.f9909X.h();
        if (h6 != null) {
            return h6;
        }
        io.sentry.protocol.l h7 = this.f9908Q.h();
        if (h7 != null) {
            return h7;
        }
        return this.f9907M.h();
    }

    @Override // io.sentry.protocol.Contexts
    public final io.sentry.protocol.o i() {
        io.sentry.protocol.o i6 = this.f9909X.i();
        if (i6 != null) {
            return i6;
        }
        io.sentry.protocol.o i7 = this.f9908Q.i();
        if (i7 != null) {
            return i7;
        }
        return this.f9907M.i();
    }

    @Override // io.sentry.protocol.Contexts
    public final w1 j() {
        w1 j = this.f9909X.j();
        if (j != null) {
            return j;
        }
        w1 j6 = this.f9908Q.j();
        if (j6 != null) {
            return j6;
        }
        return this.f9907M.j();
    }

    @Override // io.sentry.protocol.Contexts
    public final Enumeration k() {
        return A().f10001H.keys();
    }

    @Override // io.sentry.protocol.Contexts
    public final Object l(String str, Object obj) {
        return z().l(str, obj);
    }

    @Override // io.sentry.protocol.Contexts
    public final void m(Contexts contexts) {
        z().m(contexts);
    }

    @Override // io.sentry.protocol.Contexts
    public final Object n(Object obj) {
        return z().n(obj);
    }

    @Override // io.sentry.protocol.Contexts
    public final void o(io.sentry.protocol.a aVar) {
        z().o(aVar);
    }

    @Override // io.sentry.protocol.Contexts
    public final void p(io.sentry.protocol.d dVar) {
        z().p(dVar);
    }

    @Override // io.sentry.protocol.Contexts
    public final void q(io.sentry.protocol.f fVar) {
        z().q(fVar);
    }

    @Override // io.sentry.protocol.Contexts
    public final void r(FeatureFlags featureFlags) {
        z().r(featureFlags);
    }

    @Override // io.sentry.protocol.Contexts
    public final void s(io.sentry.protocol.i iVar) {
        z().s(iVar);
    }

    @Override // io.sentry.protocol.Contexts, io.sentry.T
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        A().serialize(objectWriter, iLogger);
    }

    @Override // io.sentry.protocol.Contexts
    public final void t(io.sentry.protocol.l lVar) {
        z().t(lVar);
    }

    @Override // io.sentry.protocol.Contexts
    public final void u(io.sentry.protocol.m mVar) {
        z().u(mVar);
    }

    @Override // io.sentry.protocol.Contexts
    public final void v(io.sentry.protocol.o oVar) {
        z().v(oVar);
    }

    @Override // io.sentry.protocol.Contexts
    public final void w(io.sentry.protocol.w wVar) {
        z().w(wVar);
    }

    @Override // io.sentry.protocol.Contexts
    public final void x(w1 w1Var) {
        z().x(w1Var);
    }

    public final Contexts z() {
        int i6 = AbstractC1152f.f9884a[this.f9910Y.ordinal()];
        Contexts contexts = this.f9909X;
        if (i6 != 1) {
            if (i6 != 2) {
                if (i6 != 3) {
                    return contexts;
                }
                return this.f9907M;
            }
            return this.f9908Q;
        }
        return contexts;
    }
}
