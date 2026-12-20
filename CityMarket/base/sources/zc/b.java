package zc;

import p174kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;

/* JADX INFO: compiled from: ApiModule_ProvideConstructorApi$library_releaseFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements dagger.internal.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Yc.a<Retrofit> f38331a;

    public b(Yc.a<Retrofit> aVar) {
        this.f38331a = aVar;
    }

    @Override // Yc.a
    public final Object get() {
        Retrofit retrofit = this.f38331a.get();
        a.f38330a.getClass();
        Intrinsics.checkNotNullParameter(retrofit, "retrofit");
        Object objCreate = retrofit.create(p377xc.a.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "retrofit.create(ConstructorApi::class.java)");
        p377xc.a aVar = (p377xc.a) objCreate;
        dagger.internal.c.b(aVar);
        return aVar;
    }
}
