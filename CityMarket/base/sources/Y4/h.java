package Y4;

import android.content.Context;

/* JADX INFO: compiled from: CreationContextFactory_Factory.java */
/* JADX INFO: loaded from: classes.dex */
public final class h implements Z4.b<g> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z4.d<Context> f9893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Z4.d<p100g5.a> f9894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Z4.d<p100g5.a> f9895c;

    private h(Z4.d<Context> dVar, Z4.d<p100g5.a> dVar2, Z4.d<p100g5.a> dVar3) {
        this.f9893a = dVar;
        this.f9894b = dVar2;
        this.f9895c = dVar3;
    }

    public static h a(Z4.c cVar, p100g5.b bVar, p100g5.c cVar2) {
        return new h(cVar, bVar, cVar2);
    }

    @Override // Yc.a
    public final Object get() {
        return new g(this.f9893a.get(), this.f9894b.get(), this.f9895c.get());
    }
}
