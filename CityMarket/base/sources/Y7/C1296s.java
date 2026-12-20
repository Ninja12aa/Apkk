package Y7;

import p174kotlin.coroutines.CoroutineContext;

/* JADX INFO: renamed from: Y7.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FirebaseSessions_Factory.java */
/* JADX INFO: loaded from: classes.dex */
public final class C1296s implements p008a8.b<C1290l> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p008a8.e<p183l7.f> f10071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p008a8.e<p024b8.k> f10072b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p008a8.e<CoroutineContext> f10073c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p008a8.e<O> f10074d;

    private C1296s(p008a8.e<p183l7.f> eVar, p008a8.e<p024b8.k> eVar2, p008a8.e<CoroutineContext> eVar3, p008a8.e<O> eVar4) {
        this.f10071a = eVar;
        this.f10072b = eVar2;
        this.f10073c = eVar3;
        this.f10074d = eVar4;
    }

    public static C1296s a(p008a8.c cVar, p008a8.e eVar, p008a8.c cVar2, p008a8.e eVar2) {
        return new C1296s(cVar, eVar, cVar2, eVar2);
    }

    @Override // Yc.a
    public final Object get() {
        return new C1290l(this.f10071a.get(), this.f10072b.get(), this.f10073c.get(), this.f10074d.get());
    }
}
