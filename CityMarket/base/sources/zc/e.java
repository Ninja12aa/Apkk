package zc;

import android.content.Context;
import android.content.SharedPreferences;
import p174kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AppModule_ProvideConfigPreferences$library_releaseFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public final class e implements dagger.internal.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f38334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Yc.a<Context> f38335b;

    public e(c cVar, Yc.a<Context> aVar) {
        this.f38334a = cVar;
        this.f38335b = aVar;
    }

    @Override // Yc.a
    public final Object get() {
        Context context = this.f38335b.get();
        this.f38334a.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("constructor_pref_file", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "context.getSharedPrefere…e\", Context.MODE_PRIVATE)");
        dagger.internal.c.b(sharedPreferences);
        return sharedPreferences;
    }
}
