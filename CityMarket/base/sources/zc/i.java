package zc;

import okhttp3.logging.HttpLoggingInterceptor;

/* JADX INFO: compiled from: NetworkModule_ProvideHttpLoggingInterceptor$library_releaseFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public final class i implements dagger.internal.d {

    /* JADX INFO: compiled from: NetworkModule_ProvideHttpLoggingInterceptor$library_releaseFactory.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f38340a = new i();

        private a() {
        }
    }

    @Override // Yc.a
    public final Object get() {
        h.f38339a.getClass();
        HttpLoggingInterceptor level = new HttpLoggingInterceptor(null, 1, null).setLevel(HttpLoggingInterceptor.Level.BASIC);
        dagger.internal.c.b(level);
        return level;
    }
}
