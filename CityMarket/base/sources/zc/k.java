package zc;

import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetworkModule_ProvideOkHttpClient$library_releaseFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public final class k implements dagger.internal.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Yc.a<HttpLoggingInterceptor> f38342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Yc.a<p314tc.a> f38343b;

    public k(Yc.a<HttpLoggingInterceptor> aVar, Yc.a<p314tc.a> aVar2) {
        this.f38342a = aVar;
        this.f38343b = aVar2;
    }

    @Override // Yc.a
    public final Object get() {
        HttpLoggingInterceptor httpLoggingInterceptor = this.f38342a.get();
        p314tc.a requestInterceptor = this.f38343b.get();
        h.f38339a.getClass();
        Intrinsics.checkNotNullParameter(httpLoggingInterceptor, "httpLoggingInterceptor");
        Intrinsics.checkNotNullParameter(requestInterceptor, "requestInterceptor");
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        builder.addInterceptor(requestInterceptor);
        OkHttpClient okHttpClientBuild = builder.build();
        dagger.internal.c.b(okHttpClientBuild);
        return okHttpClientBuild;
    }
}
