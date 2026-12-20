package Y7;

/* JADX INFO: compiled from: SessionGenerator_Factory.java */
/* JADX INFO: loaded from: classes.dex */
public final class M implements p008a8.b<L> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p008a8.e<U> f9952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p008a8.e<W> f9953b;

    private M(p008a8.e<U> eVar, p008a8.e<W> eVar2) {
        this.f9952a = eVar;
        this.f9953b = eVar2;
    }

    public static M a(p008a8.e<U> eVar, p008a8.e<W> eVar2) {
        return new M(eVar, eVar2);
    }

    @Override // Yc.a
    public final Object get() {
        return new L(this.f9952a.get(), this.f9953b.get());
    }
}
