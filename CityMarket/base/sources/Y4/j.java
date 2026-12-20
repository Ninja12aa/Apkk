package Y4;

import android.content.Context;

/* JADX INFO: compiled from: MetadataBackendRegistry_Factory.java */
/* JADX INFO: loaded from: classes.dex */
public final class j implements Z4.b<i> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z4.d<Context> f9901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Z4.d<g> f9902b;

    private j(Z4.d<Context> dVar, Z4.d<g> dVar2) {
        this.f9901a = dVar;
        this.f9902b = dVar2;
    }

    public static j a(Z4.c cVar, h hVar) {
        return new j(cVar, hVar);
    }

    @Override // Yc.a
    public final Object get() {
        return new i(this.f9901a.get(), this.f9902b.get());
    }
}
