package Y7;

import P0.InterfaceC0992l;
import android.content.Context;
import com.google.firebase.sessions.SharedSessionRepositoryImpl;
import p174kotlin.coroutines.CoroutineContext;

/* JADX INFO: renamed from: Y7.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DaggerFirebaseSessionsComponent.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1284f implements InterfaceC1291m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p008a8.c f10033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p008a8.c f10034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p008a8.e<p024b8.b> f10035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p008a8.e<U> f10036d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p008a8.c f10037e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p008a8.e<C1280b> f10038f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p008a8.c f10039g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p008a8.e<p024b8.e> f10040h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p008a8.c f10041i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final p008a8.e<p024b8.k> f10042j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final p008a8.e<W> f10043k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final p008a8.e<L> f10044l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final p008a8.e<I> f10045m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final p008a8.e<InterfaceC0992l<B>> f10046n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final p008a8.e<SharedSessionRepositoryImpl> f10047o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final p008a8.e<C1290l> f10048p;

    public C1284f(Context context, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, p183l7.f fVar, O7.e eVar, N7.b<U4.j> bVar) {
        this.f10033a = p008a8.c.a(fVar);
        p008a8.c cVarA = p008a8.c.a(context);
        this.f10034b = cVarA;
        this.f10035c = p008a8.a.a(p024b8.c.a(cVarA));
        this.f10036d = p008a8.a.a(C1295q.a.f10069a);
        this.f10037e = p008a8.c.a(eVar);
        this.f10038f = p008a8.a.a(C1292n.a(this.f10033a));
        p008a8.c cVarA2 = p008a8.c.a(coroutineContext2);
        this.f10039g = cVarA2;
        this.f10040h = p008a8.a.a(p024b8.g.a(cVarA2, this.f10038f));
        this.f10041i = p008a8.c.a(coroutineContext);
        this.f10042j = p008a8.a.a(p024b8.m.a(this.f10035c, p008a8.a.a(p024b8.h.a(this.f10036d, this.f10037e, this.f10038f, this.f10040h, p008a8.a.a(p024b8.r.a(this.f10041i, this.f10036d, p008a8.a.a(C1293o.a(this.f10034b, this.f10039g))))))));
        p008a8.e<W> eVarA = p008a8.a.a(r.a.f10070a);
        this.f10043k = eVarA;
        this.f10044l = p008a8.a.a(M.a(this.f10036d, eVarA));
        this.f10045m = p008a8.a.a(K.a(this.f10033a, this.f10037e, this.f10042j, p008a8.a.a(C1288j.a(p008a8.c.a(bVar))), this.f10041i));
        this.f10046n = p008a8.a.a(C1294p.a(this.f10034b, this.f10039g, p008a8.a.a(D.a(this.f10044l))));
        p008a8.e<SharedSessionRepositoryImpl> eVarA2 = p008a8.a.a(S.a(this.f10042j, this.f10044l, this.f10045m, this.f10036d, this.f10046n, p008a8.a.a(y.a(this.f10034b, this.f10043k)), this.f10041i));
        this.f10047o = eVarA2;
        this.f10048p = p008a8.a.a(C1296s.a(this.f10033a, this.f10042j, this.f10041i, p008a8.a.a(P.a(eVarA2))));
    }

    @Override // Y7.InterfaceC1291m
    public final C1290l a() {
        return this.f10048p.get();
    }

    @Override // Y7.InterfaceC1291m
    public final Q b() {
        return this.f10047o.get();
    }
}
