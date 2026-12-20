package Y7;

import p174kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: SessionFirelogPublisherImpl_Factory.java */
/* JADX INFO: loaded from: classes.dex */
public final class K implements p008a8.b<I> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p008a8.e<p183l7.f> f9945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p008a8.e<O7.e> f9946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p008a8.e<p024b8.k> f9947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p008a8.e<InterfaceC1287i> f9948d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p008a8.e<CoroutineContext> f9949e;

    private K(p008a8.e<p183l7.f> eVar, p008a8.e<O7.e> eVar2, p008a8.e<p024b8.k> eVar3, p008a8.e<InterfaceC1287i> eVar4, p008a8.e<CoroutineContext> eVar5) {
        this.f9945a = eVar;
        this.f9946b = eVar2;
        this.f9947c = eVar3;
        this.f9948d = eVar4;
        this.f9949e = eVar5;
    }

    public static K a(p008a8.c cVar, p008a8.c cVar2, p008a8.e eVar, p008a8.e eVar2, p008a8.c cVar3) {
        return new K(cVar, cVar2, eVar, eVar2, cVar3);
    }

    @Override // Yc.a
    public final Object get() {
        return new I(this.f9945a.get(), this.f9946b.get(), this.f9947c.get(), this.f9948d.get(), this.f9949e.get());
    }
}
