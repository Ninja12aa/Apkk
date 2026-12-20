package zc;

import android.content.SharedPreferences;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppModule_ProvidePreferenceHelper$library_releaseFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public final class g implements dagger.internal.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f38337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Yc.a<SharedPreferences> f38338b;

    public g(c cVar, Yc.a<SharedPreferences> aVar) {
        this.f38337a = cVar;
        this.f38338b = aVar;
    }

    @Override // Yc.a
    public final Object get() {
        SharedPreferences preferences = this.f38338b.get();
        this.f38337a.getClass();
        Intrinsics.checkNotNullParameter(preferences, "preferences");
        return new p330uc.a(preferences);
    }
}
