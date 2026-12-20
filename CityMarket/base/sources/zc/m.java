package zc;

import com.squareup.moshi.Moshi;
import okhttp3.OkHttpClient;
import p174kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava2.RxJava2CallAdapterFactory;
import retrofit2.converter.moshi.MoshiConverterFactory;

/* JADX INFO: compiled from: NetworkModule_ProvideRetrofit$library_releaseFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public final class m implements dagger.internal.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Yc.a<OkHttpClient> f38346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Yc.a<Moshi> f38347b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Yc.a<p330uc.a> f38348c;

    public m(Yc.a<OkHttpClient> aVar, Yc.a<Moshi> aVar2, Yc.a<p330uc.a> aVar3) {
        this.f38346a = aVar;
        this.f38347b = aVar2;
        this.f38348c = aVar3;
    }

    @Override // Yc.a
    public final Object get() {
        OkHttpClient okHttpClient = this.f38346a.get();
        Moshi moshi = this.f38347b.get();
        p330uc.a preferencesHelper = this.f38348c.get();
        h.f38339a.getClass();
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Intrinsics.checkNotNullParameter(moshi, "moshi");
        Intrinsics.checkNotNullParameter(preferencesHelper, "preferencesHelper");
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl(preferencesHelper.f36573a.getString("service_scheme", "https") + "://" + preferencesHelper.f36573a.getString("service_url", "")).client(okHttpClient).addConverterFactory(MoshiConverterFactory.create(moshi)).addCallAdapterFactory(RxJava2CallAdapterFactory.createWithScheduler(Wc.a.f9169b)).build();
        Intrinsics.checkNotNullExpressionValue(retrofitBuild, "Builder()\n            .b…()))\n            .build()");
        dagger.internal.c.b(retrofitBuild);
        return retrofitBuild;
    }
}
