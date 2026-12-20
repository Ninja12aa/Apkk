package p024b8;

import Y7.C1280b;
import p008a8.b;
import p008a8.c;
import p008a8.e;
import p174kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: RemoteSettingsFetcher_Factory.java */
/* JADX INFO: loaded from: classes.dex */
public final class g implements b<e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e<C1280b> f16325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e<CoroutineContext> f16326b;

    private g(e<C1280b> eVar, e<CoroutineContext> eVar2) {
        this.f16325a = eVar;
        this.f16326b = eVar2;
    }

    public static g a(c cVar, e eVar) {
        return new g(eVar, cVar);
    }

    @Override // Yc.a
    public final Object get() {
        return new e(this.f16325a.get(), this.f16326b.get());
    }
}
