package Y7;

/* JADX INFO: compiled from: SessionDataSerializer_Factory.java */
/* JADX INFO: loaded from: classes.dex */
public final class D implements p008a8.b<C> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p008a8.e<L> f9915a;

    private D(p008a8.e<L> eVar) {
        this.f9915a = eVar;
    }

    public static D a(p008a8.e<L> eVar) {
        return new D(eVar);
    }

    @Override // Yc.a
    public final Object get() {
        return new C(this.f9915a.get());
    }
}
