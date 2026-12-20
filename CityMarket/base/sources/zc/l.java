package zc;

import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetworkModule_ProvideRequestInterceptor$library_releaseFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public final class l implements dagger.internal.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Yc.a<p330uc.a> f38344a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Yc.a<p346vc.a> f38345b;

    public l(Yc.a<p330uc.a> aVar, Yc.a<p346vc.a> aVar2) {
        this.f38344a = aVar;
        this.f38345b = aVar2;
    }

    @Override // Yc.a
    public final Object get() {
        p330uc.a prefHelper = this.f38344a.get();
        p346vc.a configMemoryHolder = this.f38345b.get();
        h.f38339a.getClass();
        Intrinsics.checkNotNullParameter(prefHelper, "prefHelper");
        Intrinsics.checkNotNullParameter(configMemoryHolder, "configMemoryHolder");
        return new p314tc.a(prefHelper, configMemoryHolder);
    }
}
