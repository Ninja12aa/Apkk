package X4;

/* JADX INFO: compiled from: TransportRuntime_Factory.java */
/* JADX INFO: loaded from: classes.dex */
public final class t implements Z4.b<r> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z4.d<p100g5.a> f9424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Z4.d<p100g5.a> f9425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Z4.d<p037c5.d> f9426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Z4.d<p053d5.d> f9427d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Z4.d<p053d5.f> f9428e;

    private t(Z4.d<p100g5.a> dVar, Z4.d<p100g5.a> dVar2, Z4.d<p037c5.d> dVar3, Z4.d<p053d5.d> dVar4, Z4.d<p053d5.f> dVar5) {
        this.f9424a = dVar;
        this.f9425b = dVar2;
        this.f9426c = dVar3;
        this.f9427d = dVar4;
        this.f9428e = dVar5;
    }

    public static t a(p100g5.b bVar, p100g5.c cVar, p037c5.c cVar2, p053d5.e eVar, p053d5.g gVar) {
        return new t(bVar, cVar, cVar2, eVar, gVar);
    }

    @Override // Yc.a
    public final Object get() {
        return new r(this.f9424a.get(), this.f9425b.get(), this.f9426c.get(), this.f9427d.get(), this.f9428e.get());
    }
}
