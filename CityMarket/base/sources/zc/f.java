package zc;

import android.content.Context;

/* JADX INFO: compiled from: AppModule_ProvideContext$library_releaseFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public final class f implements dagger.internal.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f38336a;

    public f(c cVar) {
        this.f38336a = cVar;
    }

    @Override // Yc.a
    public final Object get() {
        Context context = this.f38336a.f38332a;
        dagger.internal.c.b(context);
        return context;
    }
}
